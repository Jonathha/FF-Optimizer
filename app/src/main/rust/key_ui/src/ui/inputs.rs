use super::{constants::{Scene, FLAG_LOOKING_UP, FLAG_HAS_TEXT, FLAG_FOCUSED, FLAG_PRESSED}, math::pct_for_step, state::Ui, theme::Theme, STEP_COUNT};

impl Ui {
    pub fn set_theme(&mut self, theme: Theme) {
        self.theme = theme;
    }

    pub fn set_state(&mut self, scene: Scene, step: i32, flags: i32, message: &str) {
        let entering_verify = scene == Scene::Verify && self.scene != Scene::Verify;
        let step = step.clamp(0, STEP_COUNT as i32);
        if entering_verify {
            self.step = step;
            self.target_pct = pct_for_step(step);
            self.shown_pct = 0.0;
            self.done_t = [0.0; STEP_COUNT];
            self.swap_t = 1.0;
        } else if scene == Scene::Verify && step > self.step {
            // Etapa e porcentagem só avançam dentro da mesma verificação.
            self.step = step;
            self.target_pct = self.target_pct.max(pct_for_step(step));
            self.swap_t = 0.0;
        }
        // Primeiro toque em Continuar da sessão do processo: dispara a animação especial (uma vez).
        let lookup_started = scene == Scene::Key && flags & FLAG_LOOKING_UP != 0 && !self.looking_up;
        self.scene = scene;
        self.looking_up = flags & FLAG_LOOKING_UP != 0;
        self.has_text = flags & FLAG_HAS_TEXT != 0;
        self.focused = flags & FLAG_FOCUSED != 0;
        self.pressed = flags & FLAG_PRESSED != 0;
        if self.message != message {
            self.message = message.to_string();
        }
        if !self.message.is_empty() {
            self.shown_message = self.message.clone();
        }
        if lookup_started {
            self.start_session_intro();
        }
    }

    pub fn step(&self) -> i32 {
        self.step
    }

    pub fn shown_percent(&self) -> f32 {
        self.shown_pct
    }

    pub fn target_percent(&self) -> f32 {
        self.target_pct
    }
}
