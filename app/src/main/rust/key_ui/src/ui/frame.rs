use crate::draw::*;
use super::{constants::KEY_SHIFT_DP, layout::{key_layout_at, key_layout_in, key_mode}, math::ease_in_out, state::Ui};

impl Ui {
    pub fn frame(&mut self, now_ms: i64, w: f32, h: f32) -> Vec<u8> {
        self.frame_in(now_ms, w, h, 0.0)
    }

    /// Quadro da UI dentro da área útil `[top, top + h]` (dp, coordenadas da view).
    /// `top` e `h` são medidos pelo Android a cada quadro: topo da área visível (abaixo
    /// da barra de status) e altura visível (sem barra de status, barra de navegação e
    /// teclado). Sem essa medição o layout usava a altura bruta da janela e a caixa de
    /// erro da KEY era desenhada sob o teclado ou sob a barra de navegação — fora da tela
    /// no aparelho real, mesmo com as travas anteriores (elas travavam na borda errada).
    /// O fundo cobre a view inteira (`top + h`); a faixa sob a barra de navegação mostra
    /// a cor de fundo do Compose, que é a mesma cor do tema.
    pub fn frame_in(&mut self, now_ms: i64, w: f32, h: f32, top: f32) -> Vec<u8> {
        let dt = match self.last_ms {
            Some(last) => ((now_ms - last).max(0) as f32 / 1000.0).min(0.05),
            None => 0.0,
        };
        self.last_ms = Some(now_ms);
        let w = w.max(1.0);
        let h = h.max(1.0);
        let top = top.max(0.0);
        self.advance(dt);
        self.smooth_key_layout(w, h, top, dt);

        let mut f = Frame::new();
        f.fill_rect(Rect { x: 0.0, y: 0.0, w, h: top + h }, self.theme.background);

        let kv = ease_in_out(self.key_t);
        let vv = ease_in_out(self.verify_t);
        if kv > 0.002 {
            self.draw_key(&mut f, w, h, top, kv);
        }
        if vv > 0.002 {
            self.draw_verify(&mut f, w, h, top, vv);
        }
        if self.intro_active {
            self.draw_intro(&mut f, w, top + h);
        }

        let l = key_layout_in(w, h, top, &self.shown_message);
        let dy = (1.0 - kv) * KEY_SHIFT_DP + self.layout_dy;
        let input = Slot { rect: l.input, dy, alpha: kv };
        let action = Slot { rect: l.button, dy, alpha: kv };
        let mut flags = 0u8;
        if self.is_animating() {
            flags |= FLAG_ANIMATING;
        }
        if kv > 0.01 {
            flags |= FLAG_INPUT_VISIBLE | FLAG_ACTION_VISIBLE;
        }
        if self.has_text && !self.looking_up {
            flags |= FLAG_ACTION_ENABLED;
        }
        f.finish(flags, input, action)
    }

    /// O layout da KEY escolhe o nível de conteúdo pela altura útil, e o teclado a encolhe a cada quadro.
    /// Ao cruzar um limite (ou quando a mensagem pede mais espaço) a posição daria um salto. Aqui o salto
    /// vira um deslocamento que parte da posição anterior e decai a zero: a posição final não muda.
    fn smooth_key_layout(&mut self, w: f32, h: f32, top: f32, dt: f32) {
        const MAX_DY: f32 = 120.0;
        const SECONDS: f32 = 0.09;
        if self.layout_dy != 0.0 {
            self.layout_dy *= (-dt / SECONDS).exp();
            if self.layout_dy.abs() < 0.05 {
                self.layout_dy = 0.0;
            }
        }
        let (mode, reserve) = key_mode(w, h, &self.shown_message);
        match self.layout_prev {
            // Mesma largura: troca de orientação não anima.
            Some((prev_mode, prev_reserve, prev_w)) if (prev_w - w).abs() < 0.5 => {
                if prev_mode != mode || (prev_reserve - reserve).abs() > 0.01 {
                    let before = key_layout_at(w, h, top, prev_mode, prev_reserve, !self.shown_message.is_empty());
                    let after = key_layout_at(w, h, top, mode, reserve, !self.shown_message.is_empty());
                    self.layout_dy = (self.layout_dy + before.field.y - after.field.y).clamp(-MAX_DY, MAX_DY);
                }
            }
            _ => self.layout_dy = 0.0,
        }
        self.layout_prev = Some((mode, reserve, w));
    }

    // -----------------------------------------------------------------------------------------
    // Tela da KEY
    // -----------------------------------------------------------------------------------------
}
