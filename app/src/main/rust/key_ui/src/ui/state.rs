use std::sync::atomic::AtomicBool;

use super::{constants::{Scene, STEP_COUNT}, layout::Mode, theme::Theme};

pub struct Ui {
    pub(super) theme: Theme,
    // Fatos vindos do Android
    pub(super) scene: Scene,
    pub(super) step: i32,
    pub(super) looking_up: bool,
    pub(super) has_text: bool,
    pub(super) focused: bool,
    pub(super) pressed: bool,
    pub(super) message: String,
    pub(super) shown_message: String,
    // Animação
    pub(super) last_ms: Option<i64>,
    pub(super) clock: f32,
    pub(super) key_t: f32,
    pub(super) verify_t: f32,
    pub(super) msg_t: f32,
    pub(super) enabled_t: f32,
    pub(super) busy_t: f32,
    pub(super) press_t: f32,
    pub(super) focus_t: f32,
    pub(super) swap_t: f32,
    // Suaviza os saltos do layout da KEY (troca de modo, mensagem longa): deslocamento em dp que decai a zero.
    pub(super) layout_dy: f32,
    pub(super) layout_prev: Option<(Mode, f32, f32)>, // modo, reserva da mensagem e largura do quadro anterior
    pub(super) shown_pct: f32,
    pub(super) target_pct: f32,
    pub(super) done_t: [f32; STEP_COUNT],
    // Animação especial da primeira verificação (uma vez por sessão do processo)
    pub(super) intro_gate: &'static AtomicBool,
    pub(super) intro_active: bool,
    pub(super) intro_t: f32,
}

impl Default for Ui {
    fn default() -> Self {
        Self::new()
    }
}
