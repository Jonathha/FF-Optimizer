pub const STEP_COUNT: usize = 6;

pub const STEP_TITLES: [&str; STEP_COUNT] = [
    "Conferindo o servidor",
    "Identidade do dispositivo",
    "Integridade do aplicativo",
    "Validando a licença",
    "Confirmando a autorização",
    "Atualizações da interface",
];

pub const STEP_DETAILS: [&str; STEP_COUNT] = [
    "Conferindo a assinatura do servidor",
    "Gerando a prova do dispositivo",
    "Atestando hardware e assinatura do app",
    "Registrando a licença no dispositivo",
    "Conferindo a autorização assinada",
    "Buscando atualizações obrigatórias",
];

pub const FLAG_LOOKING_UP: i32 = 1;
pub const FLAG_HAS_TEXT: i32 = 2;
pub const FLAG_FOCUSED: i32 = 4;
pub const FLAG_PRESSED: i32 = 8;

pub(super) const SCENE_SECONDS: f32 = 0.34;
pub(super) const KEY_SHIFT_DP: f32 = -14.0; // a tela da KEY sai para cima e volta de cima
pub(super) const VERIFY_SHIFT_DP: f32 = 14.0; // a verificação entra de baixo e sai para baixo

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Scene {
    Boot,
    Key,
    Verify,
}

impl Scene {
    pub fn from_i32(v: i32) -> Scene {
        match v {
            1 => Scene::Key,
            2 => Scene::Verify,
            _ => Scene::Boot,
        }
    }
}
