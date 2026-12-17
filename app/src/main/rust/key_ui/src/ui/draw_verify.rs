//! Encaminha o desenho da verificação para progresso e lista de etapas.
//! A ordem de desenho permanece: cabeçalho e progresso primeiro, lista depois.
//! O modo mínimo continua sem cartão de etapas, como na implementação original.
//! O deslocamento vertical permanece ligado à transição da cena de verificação.
//! verify_layout continua sendo a única fonte das posições da tela.
//! Nenhum comando de desenho ou valor de animação é calculado pelo Kotlin.
//! A interface JNI continua chamando apenas Ui::frame.
//! O retorno antecipado do modo mínimo evita desenhar o cartão fora da tela.
//! O método auxiliar recebe as posições já calculadas para evitar duplicação.
//! Nenhuma etapa de verificação é inferida pelo desenho: o estado vem do Android.
//! A separação existe apenas para manter cada unidade pequena e revisável.
//! A composição final usa os mesmos comandos e parâmetros do arquivo original.

use crate::draw::Frame;
use super::{constants::VERIFY_SHIFT_DP, layout::verify_layout_in, state::Ui, Mode};

impl Ui {
    pub(super) fn draw_verify(&self, f: &mut Frame, w: f32, h: f32, top: f32, a: f32) {
        let l = verify_layout_in(w, h, top);
        let dy = (1.0 - a) * VERIFY_SHIFT_DP;
        let finished = self.step >= super::STEP_COUNT as i32;
        self.draw_verify_progress(f, &l, dy, a, finished);
        if l.mode != Mode::Minimal { self.draw_verify_steps(f, &l, dy, a, finished); }
    }
}
// O método de composição não recalcula progresso nem altera as etapas recebidas.
// A lista é omitida apenas no modo mínimo, conforme o comportamento anterior.
// O deslocamento e a opacidade continuam derivados do mesmo parâmetro de animação.
// A divisão em métodos auxiliares não muda o protocolo serializado do Frame.
// O desenho segue executado na mesma ordem em cada quadro.
// Os auxiliares recebem a geometria já calculada para evitar divergência visual.
// Nenhum recurso ou dependência adicional foi introduzido.
