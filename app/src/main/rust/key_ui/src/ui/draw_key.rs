use crate::draw::*;
use super::{constants::KEY_SHIFT_DP, helpers::{key_glyph, spinner}, layout::{error_box_height, error_box_y, key_layout_in}, math::{ease_out, lerp}, state::Ui, Mode};

impl Ui {
    pub(super) fn draw_key(&self, f: &mut Frame, w: f32, h: f32, top: f32, a: f32) {
        let t = self.theme;
        let l = key_layout_in(w, h, top, &self.shown_message);
        let cx = w / 2.0;
        let dy = (1.0 - a) * KEY_SHIFT_DP + self.layout_dy;

        if l.mode != Mode::Minimal {
            f.text("Ativação", cx, l.title_y + dy, 28.0, WEIGHT_SEMIBOLD, ALIGN_CENTER, 0.0, with_alpha(t.on_background, a));
            f.text("Informe sua chave de licença", cx, l.sub1_y + dy, 15.0, WEIGHT_REGULAR, ALIGN_CENTER, 0.0, with_alpha(t.muted, a));
            f.text("para liberar o aplicativo.", cx, l.sub2_y + dy, 15.0, WEIGHT_REGULAR, ALIGN_CENTER, 0.0, with_alpha(t.muted, a));
        }

        // Campo da KEY: o Android desenha o texto digitado por cima da área `input`.
        let focus = ease_out(self.focus_t);
        let err = ease_out(self.msg_t);
        let border = lerp_color(lerp_color(t.outline, t.primary, focus), t.error, err);
        let field = Rect { y: l.field.y + dy, ..l.field };
        f.stroke_round_rect(field, 14.0, lerp(1.5, 2.0, focus), with_alpha(border, a));
        let icon = lerp_color(t.muted, t.primary, focus);
        key_glyph(f, field.x + 16.0 + 11.0, field.y + field.h / 2.0, 0.9, with_alpha(icon, a));

        // Botão principal.
        let press = ease_out(self.press_t);
        let enabled = ease_out(self.enabled_t);
        let busy = ease_out(self.busy_t);
        let shrink = l.button.w * 0.012 * press;
        let btn = Rect {
            x: l.button.x + shrink,
            y: l.button.y + dy + 52.0 * 0.012 * press,
            w: l.button.w - 2.0 * shrink,
            h: l.button.h - 2.0 * 52.0 * 0.012 * press,
        };
        let active_bg = lerp_color(t.primary, t.on_primary, 0.14 * press);
        let bg = lerp_color(with_alpha(t.on_background, 0.12), active_bg, enabled.max(busy));
        f.fill_round_rect(btn, 14.0, with_alpha(bg, a));
        let label = lerp_color(with_alpha(t.on_background, 0.38), t.on_primary, enabled.max(busy));
        let bcx = btn.x + btn.w / 2.0;
        let bcy = btn.y + btn.h / 2.0;
        f.text("Continuar", bcx, bcy, 16.0, WEIGHT_SEMIBOLD, ALIGN_CENTER, 0.0, with_alpha(label, a * (1.0 - busy)));
        if busy > 0.01 {
            f.text("Consultando chave…", bcx + 12.0 * busy, bcy, 16.0, WEIGHT_SEMIBOLD, ALIGN_CENTER, 0.0, with_alpha(label, a * busy));
            spinner(f, btn.x + 24.0, bcy, 8.0, 2.2, self.clock, with_alpha(t.on_primary, a * busy), with_alpha(t.on_primary, 0.22 * a * busy));
        }

        // Mensagem de erro logo abaixo do botão (altura definida pelo Android).
        // Posição decidida por `error_box_y`, dentro da área útil medida `[top, top + h]`:
        // abaixo do botão com margem de segurança embaixo, ou no MEIO da área útil quando
        // não cabe abaixo do botão. A trava antiga (`y.min(h - box_h)`) colocava a base
        // exatamente na borda inferior da janela: com o teclado aberto a caixa ficava sob
        // a barra de navegação/gestos (edge-to-edge), e quando a janela não encolhia para
        // o teclado ela ficava sob o próprio teclado — fora da tela no aparelho real.
        if err > 0.002 && !self.shown_message.is_empty() {
            let ma = err * a;
            let box_h = error_box_height(w, h, &self.shown_message);
            let y = error_box_y(l.usable_top, h, l.button.y + 52.0, box_h, dy + (1.0 - err) * -6.0);
            f.text_box(
                &self.shown_message, l.left, y, l.cw, 14.0,
                with_alpha(t.error, ma), with_alpha(t.error, 0.10 * ma), 12.0, 14.0, 10.0,
            );
        }
    }

    // -----------------------------------------------------------------------------------------
    // Tela de verificação
    // -----------------------------------------------------------------------------------------
}
