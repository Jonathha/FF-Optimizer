use crate::draw::Rect;
use super::{content_width, Mode};

#[derive(Clone, Copy, Debug)]
pub struct VerifyLayout {
    pub mode: Mode,
    pub cx: f32,
    pub left: f32,
    pub cw: f32,
    pub caption_y: f32,
    pub ring_cy: f32,
    pub ring_r: f32,
    pub title_y: f32,
    pub detail_y: f32,
    pub card: Rect,
    pub row_h: f32,
    pub footer_y: f32,
}

pub fn verify_layout(w: f32, h: f32) -> VerifyLayout {
    verify_layout_in(w, h, 0.0)
}

/// Geometria da verificação dentro da área útil `[top, top + h]` (dp, coordenadas da view).
/// `top` é o topo da área útil medido pelo Android; sem ele o conteúdo era centrado na
/// altura bruta da janela e podia ficar sob a barra de status/navegação ou o teclado.
pub fn verify_layout_in(w: f32, h: f32, top: f32) -> VerifyLayout {
    let cw = content_width(w);
    let left = (w - cw) / 2.0;
    let cx = w / 2.0;
    let mode = if h >= 640.0 { Mode::Full } else if h >= 480.0 { Mode::Compact } else { Mode::Minimal };
    match mode {
        Mode::Full => full(mode, cx, left, cw, h, top),
        Mode::Compact => compact(mode, cx, left, cw, h, top),
        Mode::Minimal => minimal(mode, cx, left, cw, h, top),
    }
}
fn full(mode: Mode, cx: f32, left: f32, cw: f32, h: f32, top: f32) -> VerifyLayout {
    let top = top + ((h - 584.0) / 2.0).max(16.0);
    let card_y = top + 296.0;
    VerifyLayout { mode, cx, left, cw, caption_y: top + 8.0, ring_cy: top + 118.0,
        ring_r: 74.0 - 5.0, title_y: top + 229.0, detail_y: top + 258.0,
        card: Rect { x: left, y: card_y, w: cw, h: 256.0 }, row_h: 40.0,
        footer_y: card_y + 256.0 + 18.0 + 8.0 }
}
fn compact(mode: Mode, cx: f32, left: f32, cw: f32, h: f32, top: f32) -> VerifyLayout {
    let top = top + ((h - 466.0) / 2.0).max(10.0);
    let card_y = top + 222.0;
    let title_y = top + 16.0 + 16.0 + 112.0 + 16.0 + 12.0;
    VerifyLayout { mode, cx, left, cw, caption_y: top + 8.0,
        ring_cy: top + 16.0 + 16.0 + 56.0, ring_r: 56.0 - 5.0, title_y,
        detail_y: title_y + 12.0 + 4.0 + 9.0,
        card: Rect { x: left, y: card_y, w: cw, h: 220.0 }, row_h: 34.0,
        footer_y: card_y + 220.0 + 12.0 + 8.0 }
}
fn minimal(mode: Mode, cx: f32, left: f32, cw: f32, h: f32, top: f32) -> VerifyLayout {
    let top = top + ((h - 176.0) / 2.0).max(8.0);
    let title_y = top + 16.0 + 12.0 + 96.0 + 12.0 + 11.0;
    VerifyLayout { mode, cx, left, cw, caption_y: top + 8.0,
        ring_cy: top + 16.0 + 12.0 + 48.0, ring_r: 48.0 - 4.0, title_y,
        detail_y: title_y + 11.0 + 2.0 + 8.0, card: Rect::default(),
        row_h: 0.0, footer_y: 0.0 }
}
