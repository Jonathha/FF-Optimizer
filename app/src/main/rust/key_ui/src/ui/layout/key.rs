use crate::draw::Rect;
use super::{content_width, Mode};

/// Margem de segurança entre a base da caixa de erro e a borda inferior da área útil (dp).
/// A caixa nunca encosta na borda da tela: nem na barra de navegação/gestos (o app é
/// edge-to-edge e desenha sob ela) nem no topo do teclado. É também a folga que absorve
/// uma eventual subestimativa da altura real da caixa (quebra por largura de glifo).
pub const ERROR_BOTTOM_MARGIN_DP: f32 = 16.0;

#[derive(Clone, Copy, Debug)]
pub struct KeyLayout {
    pub mode: Mode,
    pub left: f32,
    pub cw: f32,
    /// Topo da área útil (dp, coordenadas da view): origem vertical de todo o conteúdo.
    pub usable_top: f32,
    pub badge_cy: f32,
    pub title_y: f32,
    pub sub1_y: f32,
    pub sub2_y: f32,
    pub field: Rect,
    pub input: Rect,
    pub button: Rect,
}
pub fn key_layout(w: f32, h: f32) -> KeyLayout {
    key_layout_with_message(w, h, "")
}

pub fn key_layout_with_message(w: f32, h: f32, message: &str) -> KeyLayout {
    key_layout_in(w, h, 0.0, message)
}

/// Geometria da tela da KEY dentro da área útil `[top, top + h]` (dp, coordenadas da view).
/// `top` é o topo da área útil medido pelo Android (abaixo da barra de status) e `h` é a
/// altura útil (sem barra de status, barra de navegação e teclado). Passar a altura bruta
/// da janela aqui foi o bug: com o teclado aberto a caixa era desenhada sob o teclado
/// ou com a base exatamente na borda inferior, sob a barra de navegação.
pub fn key_layout_in(w: f32, h: f32, top: f32, message: &str) -> KeyLayout {
    let (mode, error_reserve) = key_mode(w, h, message);
    key_layout_at(w, h, top, mode, error_reserve, !message.is_empty())
}

/// Escolhe o nível de conteúdo e a altura reservada para a mensagem (decisão discreta do layout).
pub fn key_mode(w: f32, h: f32, message: &str) -> (Mode, f32) {
    let cw = content_width(w);
    // Mensagens longas precisam de mais espaço abaixo do botão. O layout reduz
    // um nível de conteúdo quando necessário e reserva a altura estimada da caixa.
    // A reserva é conservadora de propósito: o Android quebra o texto pela
    // largura real dos glifos (mais larga que 8 dp por caractere em média) e
    // a caixa real inclui paddings. Por isso a conta usa 7 dp por caractere
    // e uma linha extra de folga. A reserva cobre o vão de 14 dp entre o
    // botão e a caixa mais a altura da caixa (`error_box_height`).
    let error_reserve = if message.is_empty() {
        84.0
    } else {
        let chars_per_line = ((cw - 28.0) / 7.0).floor().max(1.0) as usize;
        let chars = message.chars().count();
        let lines = ((chars + chars_per_line - 1) / chars_per_line).max(1);
        (14.0 + (lines + 1) as f32 * 18.0 + 20.0 + 12.0).max(96.0)
    };
    let mode = if message.is_empty() {
        if h >= 440.0 { Mode::Full } else if h >= 300.0 { Mode::Compact } else { Mode::Minimal }
    } else if h >= (320.0 + error_reserve + 12.0).max(440.0) {
        Mode::Full
    } else if h >= (228.0 + error_reserve + 12.0).max(300.0) {
        Mode::Compact
    } else {
        Mode::Minimal
    };
    (mode, error_reserve)
}

/// Altura estimada da caixa de erro (texto + paddings), já com folga.
/// É a mesma altura usada pelo desenho e pelos testes: fonte única de verdade
/// para afirmar que a caixa cabe na tela.
pub fn error_box_height(w: f32, h: f32, message: &str) -> f32 {
    let (_, reserve) = key_mode(w, h, message);
    (reserve - 14.0).max(0.0)
}

/// Posição Y da caixa de erro dentro da área útil `[top, top + h]` (dp, coordenadas da view).
///
/// 1. Se a caixa cabe abaixo do botão, ela fica lá (posição natural), com a base pelo
///    menos `ERROR_BOTTOM_MARGIN_DP` acima da borda inferior da área útil — nunca colada
///    na borda, nunca sob a barra de navegação.
/// 2. Se falta pouco, ela sobe só o necessário até a base segura, sem cobrir o botão:
///    a base continua na margem de segurança e o vão até o botão só diminui.
/// 3. Se nem colada no botão ela cabe (tela curta demais para botão + caixa, mesmo no
///    modo mínimo), ela vai para o MEIO da área útil — visível e legível — em vez de
///    ser cortada embaixo ou colada na borda.
/// `dy` é o deslocamento transitório de suavização/entrada. A decisão (abaixo do botão
/// ou no meio) usa a posição de repouso, para o `dy` não provocar saltos; a trava final
/// impede que o `dy` empurre a caixa para fora da área útil em qualquer caso.
pub fn error_box_y(top: f32, h: f32, button_bottom: f32, box_h: f32, dy: f32) -> f32 {
    let safe_bottom = top + h - ERROR_BOTTOM_MARGIN_DP;
    let rest_below = button_bottom + 14.0;
    let y = if rest_below + box_h <= safe_bottom {
        rest_below + dy
    } else if safe_bottom - box_h >= button_bottom {
        // Falta pouco: sobe até a base segura, sem cobrir o botão.
        safe_bottom - box_h
    } else {
        // Não cabe abaixo do botão nem colada nele: meio da área útil.
        top + (h - box_h) / 2.0
    };
    y.min((safe_bottom - box_h).max(top)).max(top)
}

/// Geometria da tela da KEY para um modo e uma reserva de mensagem já escolhidos.
/// `origin` é o topo da área útil; todas as posições saem em coordenadas absolutas da view.
pub fn key_layout_at(w: f32, h: f32, origin: f32, mode: Mode, error_reserve: f32, has_message: bool) -> KeyLayout {
    let cw = content_width(w);
    let left = ((w - cw) / 2.0).max(8.0).min((w - cw - 8.0).max(8.0));
    let total = match mode {
        Mode::Full => 320.0,
        Mode::Compact => 228.0,
        Mode::Minimal => 122.0,
    };
    // Centro óptico um pouco acima do meio; reserva espaço para a mensagem de erro abaixo do botão.
    // A reserva inclui a margem de segurança inferior: a base da caixa nunca encosta na borda
    // da área útil (antes o `top` limitava a base exatamente em `h`, sob a barra de navegação).
    let min_top = if has_message { 0.0 } else { 12.0 };
    let top = origin + ((h - total) / 2.0 - 14.0).min(h - total - error_reserve - ERROR_BOTTOM_MARGIN_DP).max(min_top);

    let (badge_cy, title_y, sub1_y, field_y) = match mode {
        Mode::Full => (
            top + 32.0,
            top + 64.0 + 20.0 + 17.0,
            top + 64.0 + 20.0 + 34.0 + 8.0 + 11.0,
            top + 198.0,
        ),
        Mode::Compact => (
            top,
            top + 17.0,
            top + 34.0 + 8.0 + 11.0,
            top + 106.0,
        ),
        Mode::Minimal => (top, top, top, top),
    };
    let field = Rect { x: left, y: field_y, w: cw, h: 56.0 };
    let input = Rect { x: field.x + 50.0, y: field.y + 4.0, w: (field.w - 50.0 - 16.0).max(1.0), h: 48.0 };
    let button = Rect { x: left, y: field.y + 56.0 + 14.0, w: cw, h: 52.0 };
    KeyLayout { mode, left, cw, usable_top: origin, badge_cy, title_y, sub1_y, sub2_y: sub1_y + 22.0, field, input, button }
}
