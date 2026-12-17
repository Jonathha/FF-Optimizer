//! Geometria compartilhada pelas telas de ativação e verificação.
//! As medidas permanecem em dp e os limites de largura preservam o layout original.
//! Mode escolhe o nível de conteúdo conforme a altura disponível.
//! KeyLayout e VerifyLayout mantêm os mesmos campos públicos.
//! Os cálculos específicos ficam nos módulos key e verify.
//! A largura é compartilhada para evitar divergência entre as duas telas.
//! O layout compacto e o mínimo continuam usando os mesmos limites de altura.
//! O cartão de verificação só ocupa espaço nos modos que já o exibiam.
//! A geometria não depende de densidade, pois recebe dimensões em dp.
//! O módulo não cria estado nem altera o protocolo de desenho.

mod key;
mod verify;

pub use key::key_layout;
pub use key::key_layout_with_message;
pub use key::key_layout_in;
pub use key::error_box_height;
pub use key::error_box_y;
pub use key::ERROR_BOTTOM_MARGIN_DP;
pub(super) use key::{key_layout_at, key_mode};
pub use verify::verify_layout;
pub use verify::verify_layout_in;
pub use key::KeyLayout;
pub use verify::VerifyLayout;

#[derive(Clone, Copy, Debug, PartialEq, Eq)]
pub enum Mode { Full, Compact, Minimal }

pub(super) fn content_width(w: f32) -> f32 {
    let cw = (w - 48.0).min(420.0).max(200.0);
    cw.min((w - 16.0).max(1.0))
}
// A função content_width continua compartilhada pelas duas telas.
// O layout não acessa dados de licença, dispositivo ou rede.
// Os valores calculados continuam em dp, como no contrato do Canvas Android.
// As estruturas de layout seguem copiáveis e mantêm os mesmos campos.
// O modo mínimo continua sem o cartão de etapas.
// Os módulos filhos não armazenam estado entre quadros.
