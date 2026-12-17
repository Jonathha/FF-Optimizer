//! Renderiza o anel de progresso e a descrição da etapa atual.
use crate::draw::*;
use super::{math::ease_out, state::Ui, layout::VerifyLayout, STEP_COUNT, STEP_TITLES, STEP_DETAILS, Mode};

impl Ui {
    pub(super) fn draw_verify_progress(&self, f: &mut Frame, l: &VerifyLayout, dy: f32, a: f32, finished: bool) {
        let t = self.theme;
        let step_idx = self.step.clamp(0, STEP_COUNT as i32 - 1) as usize;
        f.text("VERIFICAÇÃO DE SEGURANÇA", l.cx, l.caption_y + dy, 12.0, WEIGHT_MEDIUM, ALIGN_CENTER, 0.12, with_alpha(t.muted, a));
        let stroke = if l.mode == Mode::Full { 10.0 } else { 8.0 };
        let cy = l.ring_cy + dy;
        f.stroke_circle(l.cx, cy, l.ring_r, stroke, with_alpha(t.on_background, 0.10 * a));
        if !finished {
            let seg = 360.0 / STEP_COUNT as f32;
            let start = -90.0 + seg * self.step as f32;
            let pulse = 0.16 + 0.12 * (self.clock * 3.2).sin();
            f.stroke_arc(l.cx, cy, l.ring_r, start, seg, stroke, with_alpha(t.primary, pulse * a));
        }
        let sweep = 360.0 * (self.shown_pct / 100.0).clamp(0.0, 1.0);
        if sweep >= 359.5 { f.stroke_circle(l.cx, cy, l.ring_r, stroke, with_alpha(t.primary, a)); }
        else { f.stroke_arc(l.cx, cy, l.ring_r, -90.0, sweep, stroke, with_alpha(t.primary, a)); }
        let pct_size = if l.mode == Mode::Full { 34.0 } else { 28.0 };
        f.text(&format!("{}%", self.shown_pct.round() as i32), l.cx, cy, pct_size, WEIGHT_SEMIBOLD, ALIGN_CENTER, 0.0, with_alpha(t.on_background, a));
        let (title, detail) = if finished { ("Tudo pronto", "Licença verificada") } else { (STEP_TITLES[step_idx], STEP_DETAILS[step_idx]) };
        let swap = ease_out(self.swap_t);
        let sa = a * swap;
        let sy = (1.0 - swap) * 6.0;
        let title_size = if l.mode == Mode::Full { 20.0 } else { 18.0 };
        f.text(title, l.cx, l.title_y + dy + sy, title_size, WEIGHT_SEMIBOLD, ALIGN_CENTER, 0.0, with_alpha(t.on_background, sa));
        f.text(detail, l.cx, l.detail_y + dy + sy, 14.0, WEIGHT_REGULAR, ALIGN_CENTER, 0.0, with_alpha(t.muted, sa));
    }
}
