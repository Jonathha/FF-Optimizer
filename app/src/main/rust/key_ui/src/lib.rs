//! Interfaces de KEY e de verificação do aplicativo, em Rust.
//!
//! - `ui`: estado, layout, animação, etapas e progresso.
//! - `draw`: lista compacta de comandos de desenho que o Android executa em um Canvas.
//! - `bridge`: funções JNI (somente tipos primitivos, strings e arrays).
//!
//! Rede, criptografia, atestação e licença continuam no Kotlin; este crate não toma nenhuma
//! decisão de autorização.

pub mod draw;
pub mod ui;

mod bridge;
