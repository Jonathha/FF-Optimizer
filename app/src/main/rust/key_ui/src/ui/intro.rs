//! Animação especial da primeira verificação da KEY: vinheta que escurece as bordas, luz sutil
//! percorrendo as extremidades e pulso suave. O centro da tela permanece livre.
//!
//! Tudo é desenhado com os comandos já suportados pelo Canvas Android (nenhum recurso novo).
//! A animação roda no máximo uma vez por sessão do processo: o controle é um `AtomicBool` em
//! memória, nunca persistido; um novo processo do aplicativo começa com ele liberado.

use std::sync::atomic::{AtomicBool, Ordering};

use crate::draw::*;
use super::{math::{clamp01, ease_in_out, ease_out}, state::Ui};

/// Controle da sessão: `true` depois que a animação foi disparada neste processo.
pub(super) static SESSION_INTRO_USED: AtomicBool = AtomicBool::new(false);

pub(super) const INTRO_SECONDS: f32 = 2.6;
const FADE_IN: f32 = 0.45;
const FADE_OUT: f32 = 0.75;
const PULSE_SECONDS: f32 = 1.3;
const SWEEP_SECONDS: f32 = 1.9;
const BAND_LAYERS: usize = 14;
const BAND_FRACTION: f32 = 0.20; // largura da vinheta, relativa ao menor lado da tela
const MAX_DARK: f32 = 0.5;
const TAIL_SEGMENTS: usize = 28;
const TAIL_FRACTION: f32 = 0.16; // comprimento da cauda de luz, relativo ao perímetro
const EDGE_MARGIN_DP: f32 = 6.0;

/// Intensidade de 0 a 1 ao longo da animação (entra, pulsa e sai suavemente).
pub(super) fn intro_level(t: f32) -> f32 {
    let fade_in = ease_out(t / FADE_IN);
    let fade_out = ease_in_out((INTRO_SECONDS - t) / FADE_OUT);
    let pulse = 0.9 + 0.1 * (t * std::f32::consts::TAU / PULSE_SECONDS).sin();
    clamp01(fade_in.min(fade_out) * pulse)
}

fn perimeter_point(s: f32, x0: f32, y0: f32, x1: f32, y1: f32) -> (f32, f32) {
    let (rw, rh) = (x1 - x0, y1 - y0);
    let mut d = s.rem_euclid(1.0) * 2.0 * (rw + rh);
    if d < rw {
        return (x0 + d, y0);
    }
    d -= rw;
    if d < rh {
        return (x1, y0 + d);
    }
    d -= rh;
    if d < rw {
        return (x1 - d, y1);
    }
    d -= rw;
    (x0, y1 - d)
}

impl Ui {
    /// Dispara a animação se ainda não foi usada nesta sessão do processo. Só uma chamada, em
    /// todo o processo, consegue o controle; as demais não fazem nada.
    pub(super) fn start_session_intro(&mut self) {
        if self.intro_active {
            return;
        }
        if self
            .intro_gate
            .compare_exchange(false, true, Ordering::AcqRel, Ordering::Acquire)
            .is_ok()
        {
            self.intro_active = true;
            self.intro_t = 0.0;
        }
    }

    /// Indica se a animação especial está em execução neste momento.
    pub fn session_intro_active(&self) -> bool {
        self.intro_active
    }

    pub(super) fn draw_intro(&self, f: &mut Frame, w: f32, h: f32) {
        let level = intro_level(self.intro_t);
        if level <= 0.002 {
            return;
        }

        // Vinheta: faixas concêntricas só na borda, cada uma mais fraca que a de fora.
        let band = (w.min(h) * BAND_FRACTION).max(24.0);
        let step = band / BAND_LAYERS as f32;
        let black = argb(255, 0, 0, 0);
        for i in 0..BAND_LAYERS {
            let inset = (i as f32 + 0.5) * step;
            let (rw, rh) = (w - 2.0 * inset, h - 2.0 * inset);
            if rw <= 0.0 || rh <= 0.0 {
                break;
            }
            let falloff = 1.0 - i as f32 / BAND_LAYERS as f32;
            let alpha = MAX_DARK * falloff * falloff * level;
            f.stroke_round_rect(Rect { x: inset, y: inset, w: rw, h: rh }, 0.0, step * 1.15, with_alpha(black, alpha));
        }

        // Luz sutil: uma cauda que percorre as extremidades da tela.
        let (x0, y0, x1, y1) = (EDGE_MARGIN_DP, EDGE_MARGIN_DP, w - EDGE_MARGIN_DP, h - EDGE_MARGIN_DP);
        if x1 - x0 <= 1.0 || y1 - y0 <= 1.0 {
            return;
        }
        let head = self.intro_t / SWEEP_SECONDS;
        let seg = TAIL_FRACTION / TAIL_SEGMENTS as f32;
        let light = self.theme.primary;
        for k in 0..TAIL_SEGMENTS {
            let fade = 1.0 - k as f32 / TAIL_SEGMENTS as f32;
            let a = fade * fade * 0.55 * level;
            let s_from = head - k as f32 * seg;
            let (ax, ay) = perimeter_point(s_from, x0, y0, x1, y1);
            let (bx, by) = perimeter_point(s_from - seg, x0, y0, x1, y1);
            f.line(ax, ay, bx, by, 7.0, with_alpha(light, a * 0.25));
            f.line(ax, ay, bx, by, 2.4, with_alpha(light, a));
        }
    }
}
