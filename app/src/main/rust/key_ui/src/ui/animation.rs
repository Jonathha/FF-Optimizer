use super::{constants::{Scene, STEP_COUNT, SCENE_SECONDS}, intro::INTRO_SECONDS, math::{approach, settled}, state::Ui};

impl Ui {
    pub(super) fn advance(&mut self, dt: f32) {
        self.clock += dt;
        let (key_target, verify_target) = match self.scene {
            Scene::Key => (1.0, 0.0),
            Scene::Verify => (0.0, 1.0),
            Scene::Boot => (0.0, 0.0),
        };
        self.key_t = approach(self.key_t, key_target, dt / SCENE_SECONDS);
        self.verify_t = approach(self.verify_t, verify_target, dt / SCENE_SECONDS);
        let msg_target = if self.message.is_empty() { 0.0 } else { 1.0 };
        self.msg_t = approach(self.msg_t, msg_target, dt / 0.22);
        self.enabled_t = approach(self.enabled_t, if self.has_text { 1.0 } else { 0.0 }, dt / 0.16);
        self.busy_t = approach(self.busy_t, if self.looking_up { 1.0 } else { 0.0 }, dt / 0.18);
        self.press_t = approach(self.press_t, if self.pressed { 1.0 } else { 0.0 }, dt / 0.09);
        self.focus_t = approach(self.focus_t, if self.focused { 1.0 } else { 0.0 }, dt / 0.15);
        self.swap_t = approach(self.swap_t, 1.0, dt / 0.22);
        if self.intro_active {
            self.intro_t += dt;
            if self.intro_t >= INTRO_SECONDS {
                // Terminou: não volta a rodar neste processo (o controle de sessão já foi consumido).
                self.intro_active = false;
                self.intro_t = 0.0;
            }
        }
        if self.scene == Scene::Verify {
            // Aproximação exponencial: nunca ultrapassa o alvo, portanto nunca regride.
            let k = 1.0 - (-dt * 7.0).exp();
            self.shown_pct += (self.target_pct - self.shown_pct) * k;
            if (self.target_pct - self.shown_pct).abs() < 0.05 {
                self.shown_pct = self.target_pct;
            }
            for i in 0..STEP_COUNT {
                let target = if (i as i32) < self.step { 1.0 } else { 0.0 };
                self.done_t[i] = approach(self.done_t[i], target, dt / 0.26);
            }
        }
    }

    pub(super) fn is_animating(&self) -> bool {
        let (key_target, verify_target) = match self.scene {
            Scene::Key => (1.0, 0.0),
            Scene::Verify => (0.0, 1.0),
            Scene::Boot => (0.0, 0.0),
        };
        let msg_target = if self.message.is_empty() { 0.0 } else { 1.0 };
        let mut animating = !settled(self.key_t, key_target)
            || !settled(self.verify_t, verify_target)
            || !settled(self.msg_t, msg_target)
            || !settled(self.enabled_t, if self.has_text { 1.0 } else { 0.0 })
            || !settled(self.busy_t, if self.looking_up { 1.0 } else { 0.0 })
            || !settled(self.press_t, if self.pressed { 1.0 } else { 0.0 })
            || !settled(self.focus_t, if self.focused { 1.0 } else { 0.0 })
            || !settled(self.swap_t, 1.0)
            || self.layout_dy != 0.0
            || self.intro_active
            || self.looking_up;
        if self.scene == Scene::Verify {
            let finished = self.step >= STEP_COUNT as i32;
            animating = animating || !finished || !settled(self.shown_pct, self.target_pct);
            for i in 0..STEP_COUNT {
                let target = if (i as i32) < self.step { 1.0 } else { 0.0 };
                animating = animating || !settled(self.done_t[i], target);
            }
        }
        animating
    }
}
