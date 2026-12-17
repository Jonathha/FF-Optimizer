use crate::draw::*;
use super::{helpers::spinner, math::ease_out, state::Ui, layout::VerifyLayout, STEP_COUNT, STEP_TITLES};

impl Ui {
    pub(super) fn draw_verify_steps(&self, f: &mut Frame, l: &VerifyLayout, dy: f32, a: f32, finished: bool) {
        let t = self.theme;
        f.fill_round_rect(Rect { y: l.card.y + dy, ..l.card }, 20.0, with_alpha(t.container, a));
        for i in 0..STEP_COUNT {
            let row_y = l.card.y + 8.0 + i as f32 * l.row_h + dy;
            let cy = row_y + l.row_h / 2.0;
            let active = !finished && i as i32 == self.step;
            if active { f.fill_round_rect(Rect { x: l.card.x + 8.0, y: row_y + 2.0, w: l.card.w - 16.0, h: l.row_h - 4.0 }, 12.0, with_alpha(t.primary, 0.10 * a)); }
            let icx = l.card.x + 16.0 + 11.0;
            let done = ease_out(self.done_t[i]);
            if done < 0.999 {
                let ring = if active { 0.0 } else { 0.25 * (1.0 - done) };
                f.stroke_circle(icx, cy, 10.25, 1.75, with_alpha(t.on_background, ring * a));
            }
            if done > 0.001 {
                f.fill_circle(icx, cy, 11.0 * done, with_alpha(t.primary, a));
                let c = with_alpha(t.on_primary, a * done);
                f.line(icx - 4.5, cy + 0.5, icx - 1.5, cy + 3.5, 2.0, c);
                f.line(icx - 1.5, cy + 3.5, icx + 4.5, cy - 3.5, 2.0, c);
            }
            if active { spinner(f, icx, cy, 10.0, 2.4, self.clock, with_alpha(t.primary, a), with_alpha(t.on_background, 0.12 * a)); }
            let (color, weight) = if active { (t.on_background, WEIGHT_SEMIBOLD) }
                else if (i as i32) < self.step { (t.muted, WEIGHT_REGULAR) }
                else { (with_alpha(t.muted, 0.6), WEIGHT_REGULAR) };
            f.text(STEP_TITLES[i], l.card.x + 16.0 + 22.0 + 14.0, cy, 15.0, weight, ALIGN_LEFT, 0.0, with_alpha(color, a));
        }
        if !finished { f.text("Não feche o aplicativo durante a validação.", l.cx, l.footer_y + dy, 12.0, WEIGHT_REGULAR, ALIGN_CENTER, 0.0, with_alpha(t.muted, a)); }
    }
}
