//! Interface pública da UI de KEY e verificação.
//! A divisão abaixo mantém o módulo consumido pelo bridge JNI.
//! Cada submódulo concentra uma responsabilidade visual ou de estado.
//! O contrato externo permanece em ui::{Ui, Theme, Scene} e nas funções de layout.
//! O protocolo binário continua definido exclusivamente em draw.
//! O Android continua responsável por rede, criptografia, licença e atestação.
//! Este módulo apenas transforma fatos recebidos em comandos de desenho.
//! Os módulos internos não mudam os tipos usados pelo bridge JNI.
//! A ordem dos módulos deixa explícitas as dependências da composição visual.

mod constants;
mod theme;
mod math;
mod layout;
mod state;
mod init;
mod inputs;
mod animation;
mod frame;
mod intro;
mod draw_key;
mod draw_verify;
mod verify_progress;
mod verify_steps;
mod helpers;

pub use constants::{Scene, STEP_COUNT, STEP_DETAILS, STEP_TITLES, FLAG_LOOKING_UP, FLAG_HAS_TEXT, FLAG_FOCUSED, FLAG_PRESSED};
pub use theme::Theme;
pub use layout::{Mode, KeyLayout, VerifyLayout, key_layout, key_layout_in, verify_layout, verify_layout_in, error_box_height, error_box_y, ERROR_BOTTOM_MARGIN_DP};
pub use math::pct_for_step;
pub use state::Ui;
// Os tipos e funções reexportados mantêm os caminhos públicos usados pelo crate.
// O estado visual continua sendo atualizado exclusivamente por Ui::set_state e Ui::frame.
