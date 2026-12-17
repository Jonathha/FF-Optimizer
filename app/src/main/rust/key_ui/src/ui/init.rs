use std::sync::atomic::AtomicBool;

use super::{constants::{Scene, STEP_COUNT}, intro::SESSION_INTRO_USED, state::Ui, theme::Theme};

// Inicializa todos os valores com os mesmos padrões usados pela tela original.
// A construção permanece centralizada para que Default e JNI usem a mesma inicialização.
impl Ui {
    pub fn new() -> Self {
        Self::with_session_gate(&SESSION_INTRO_USED)
    }

    /// Cria a UI com um controle próprio da animação de sessão (usado para testar o controle sem
    /// depender do estado global do processo). `new` usa o controle do processo inteiro.
    pub fn with_session_gate(gate: &'static AtomicBool) -> Self {
        Ui {
            theme: Theme::default(),
            scene: Scene::Boot,
            step: 0,
            looking_up: false,
            has_text: false,
            focused: false,
            pressed: false,
            message: String::new(),
            shown_message: String::new(),
            last_ms: None,
            clock: 0.0,
            key_t: 0.0,
            verify_t: 0.0,
            msg_t: 0.0,
            enabled_t: 0.0,
            busy_t: 0.0,
            press_t: 0.0,
            focus_t: 0.0,
            swap_t: 1.0,
            layout_dy: 0.0,
            layout_prev: None,
            shown_pct: 0.0,
            target_pct: 0.0,
            done_t: [0.0; STEP_COUNT],
            intro_gate: gate,
            intro_active: false,
            intro_t: 0.0,
        }
    }
}
