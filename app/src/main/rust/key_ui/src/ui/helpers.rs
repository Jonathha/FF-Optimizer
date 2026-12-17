//! Desenhos vetoriais reutilizados nas telas de KEY e verificação.
//! key_glyph representa o símbolo da licença no cabeçalho e no campo.
//! spinner indica operações em andamento sem depender de imagens externas.
//! As funções recebem cor e escala já calculadas pelo estado visual.
//! O Frame continua responsável por serializar cada comando de desenho.
//! O Android apenas executa os comandos no Canvas nativo.
//! Nenhuma decisão de licença ou de segurança é tomada neste módulo.
//! A geometria e a velocidade do indicador permanecem iguais às originais.

use crate::draw::{Frame, Color};

pub(super) fn key_glyph(f: &mut Frame, cx: f32, cy: f32, scale: f32, color: Color) {
    let (sin, cos) = (-45.0f32).to_radians().sin_cos();
    let p = |x: f32, y: f32| (cx + (x * cos - y * sin) * scale, cy + (x * sin + y * cos) * scale);
    let sw = 2.2 * scale;
    let (bx, by) = p(-6.0, 0.0);
    f.stroke_circle(bx, by, 5.0 * scale, sw, color);
    for (x1, y1, x2, y2) in [(-1.0, 0.0, 9.0, 0.0), (6.0, 0.0, 6.0, 3.6), (9.0, 0.0, 9.0, 3.0)] {
        let (ax, ay) = p(x1, y1);
        let (bx2, by2) = p(x2, y2);
        f.line(ax, ay, bx2, by2, sw, color);
    }
}

pub(super) fn spinner(f: &mut Frame, cx: f32, cy: f32, r: f32, width: f32, clock: f32, color: Color, track: Color) {
    f.stroke_circle(cx, cy, r, width, track);
    f.stroke_arc(cx, cy, r, clock * 400.0, 110.0, width, color);
}
// As primitivas continuam usando apenas comandos já suportados pelo Canvas Android.
// Os parâmetros de escala e cor são definidos pelos chamadores de cada tela.
// Não há alocação de estado persistente nestes auxiliares.
// O desenho é reproduzido a cada quadro pela estrutura Frame.
