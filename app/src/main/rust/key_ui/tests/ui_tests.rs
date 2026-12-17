use std::sync::atomic::{AtomicBool, Ordering};

use key_ui::draw::*;
use key_ui::ui::*;

// ---- decodificador do formato de `draw` (valida que o fluxo de bytes é íntegro) -------------

#[derive(Debug)]
#[allow(dead_code)]
struct Decoded {
    flags: u8,
    input: [f32; 6],
    action: [f32; 6],
    ops: Vec<u8>,
    texts: Vec<String>,
    boxes: Vec<String>,
    /// Geometria de cada `text_box`: [x, y, largura] em dp.
    box_rects: Vec<[f32; 3]>,
}

fn rd_f32(b: &[u8], at: &mut usize) -> f32 {
    let v = f32::from_le_bytes(b[*at..*at + 4].try_into().unwrap());
    *at += 4;
    v
}

fn decode(bytes: &[u8]) -> Decoded {
    assert!(bytes.len() >= HEADER_LEN, "quadro menor que o cabeçalho");
    assert_eq!(bytes[0], MAGIC);
    assert_eq!(bytes[1], VERSION);
    let flags = bytes[2];
    let mut at = 4;
    let mut input = [0f32; 6];
    let mut action = [0f32; 6];
    for v in input.iter_mut() {
        *v = rd_f32(bytes, &mut at);
    }
    for v in action.iter_mut() {
        *v = rd_f32(bytes, &mut at);
    }
    let count = u16::from_le_bytes(bytes[at..at + 2].try_into().unwrap()) as usize;
    at += 4;
    assert_eq!(at, HEADER_LEN);
    let (mut ops, mut texts, mut boxes, mut box_rects) = (vec![], vec![], vec![], vec![]);
    for _ in 0..count {
        let op = bytes[at];
        at += 1;
        ops.push(op);
        let floats = match op {
            OP_FILL_RECT => 4,
            OP_FILL_ROUND_RECT => 5,
            OP_STROKE_ROUND_RECT => 6,
            OP_FILL_CIRCLE => 3,
            OP_STROKE_CIRCLE => 4,
            OP_STROKE_ARC => 6,
            OP_LINE => 5,
            OP_TEXT => 4,
            OP_TEXT_BOX => 7,
            other => panic!("opcode desconhecido {other}"),
        };
        let mut box_floats = [0f32; 7];
        for i in 0..floats {
            let v = rd_f32(bytes, &mut at);
            assert!(v.is_finite(), "valor não finito em opcode {op}");
            if op == OP_TEXT_BOX && i < 7 {
                box_floats[i] = v;
            }
        }
        match op {
            OP_TEXT => {
                at += 2 + 4; // peso + alinhamento + cor
                let len = u16::from_le_bytes(bytes[at..at + 2].try_into().unwrap()) as usize;
                at += 2;
                texts.push(String::from_utf8(bytes[at..at + len].to_vec()).unwrap());
                at += len;
            }
            OP_TEXT_BOX => {
                at += 8;
                let len = u16::from_le_bytes(bytes[at..at + 2].try_into().unwrap()) as usize;
                at += 2;
                boxes.push(String::from_utf8(bytes[at..at + len].to_vec()).unwrap());
                at += len;
                box_rects.push([box_floats[0], box_floats[1], box_floats[2]]);
            }
            _ => at += 4,
        }
    }
    assert_eq!(at, bytes.len(), "sobraram bytes depois dos comandos");
    Decoded { flags, input, action, ops, texts, boxes, box_rects }
}

// ---- utilitários ----------------------------------------------------------------------------

const W: f32 = 411.0;
const H: f32 = 860.0;

fn run(ui: &mut Ui, from_ms: &mut i64, frames: usize, step_ms: i64, w: f32, h: f32) -> Vec<u8> {
    run_in(ui, from_ms, frames, step_ms, w, h, 0.0)
}

/// Como `run`, mas dentro da área útil `[top, top + h]` medida pelo Android.
fn run_in(ui: &mut Ui, from_ms: &mut i64, frames: usize, step_ms: i64, w: f32, h: f32, top: f32) -> Vec<u8> {
    let mut last = Vec::new();
    for _ in 0..frames {
        *from_ms += step_ms;
        last = ui.frame_in(*from_ms, w, h, top);
    }
    last
}

fn settle(ui: &mut Ui, t: &mut i64) -> Decoded {
    decode(&run(ui, t, 90, 16, W, H))
}

// ---- testes ---------------------------------------------------------------------------------

#[test]
fn boot_draws_only_the_background() {
    let mut ui = Ui::new();
    let mut t = 0;
    let d = decode(&run(&mut ui, &mut t, 5, 16, W, H));
    assert_eq!(d.ops, vec![OP_FILL_RECT]);
    assert_eq!(d.flags & FLAG_ANIMATING, 0);
    assert_eq!(d.flags & FLAG_INPUT_VISIBLE, 0);
}

#[test]
fn streams_are_well_formed_for_every_scene_and_size() {
    for &(w, h) in &[(320.0, 480.0), (360.0, 640.0), (411.0, 860.0), (800.0, 360.0), (411.0, 250.0)] {
        for scene in [Scene::Boot, Scene::Key, Scene::Verify] {
            for step in 0..=6 {
                let mut ui = Ui::new();
                ui.set_state(scene, step, FLAG_HAS_TEXT | FLAG_FOCUSED, "Chave não encontrada. Confira os caracteres.");
                let mut t = 0;
                // Quadros intermediários da transição e quadro final.
                for _ in 0..40 {
                    t += 16;
                    decode(&ui.frame(t, w, h));
                }
            }
        }
    }
}

#[test]
fn progress_never_regresses_and_reaches_one_hundred() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Verify, 0, 0, "");
    let mut last_pct = -1.0f32;
    let mut last_step = -1;
    // Sequência real de etapas, com ruído: o Android ainda manda etapas antigas de volta.
    let reports = [0, 0, 1, 1, 0, 2, 3, 2, 3, 4, 4, 3, 5, 5, 6, 4, 6];
    for &step in &reports {
        ui.set_state(Scene::Verify, step, 0, "");
        for _ in 0..25 {
            t += 16;
            ui.frame(t, W, H);
            assert!(ui.shown_percent() + 1e-4 >= last_pct, "porcentagem regrediu");
            assert!(ui.step() >= last_step, "etapa regrediu");
            last_pct = ui.shown_percent();
            last_step = ui.step();
        }
    }
    for _ in 0..200 {
        t += 16;
        ui.frame(t, W, H);
    }
    assert_eq!(ui.shown_percent().round() as i32, 100);
    assert_eq!(ui.step(), 6);
}

#[test]
fn shown_percent_never_exceeds_completed_steps() {
    // Nada de porcentagem inventada: nunca passa do que as etapas concluídas representam.
    let mut ui = Ui::new();
    let mut t = 0;
    for step in 0..=6 {
        ui.set_state(Scene::Verify, step, 0, "");
        for _ in 0..200 {
            t += 16;
            ui.frame(t, W, H);
            assert!(ui.shown_percent() <= pct_for_step(step) + 1e-3);
        }
    }
}

#[test]
fn a_new_verification_starts_from_zero() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Verify, 4, 0, "");
    run(&mut ui, &mut t, 120, 16, W, H);
    assert!(ui.shown_percent() > 60.0);
    // Falhou: volta para a KEY com mensagem.
    ui.set_state(Scene::Key, 4, FLAG_HAS_TEXT, "Licença revogada.");
    run(&mut ui, &mut t, 60, 16, W, H);
    // Nova tentativa.
    ui.set_state(Scene::Verify, 0, 0, "");
    assert_eq!(ui.shown_percent(), 0.0);
    assert_eq!(ui.step(), 0);
    assert_eq!(ui.target_percent(), 0.0);
}

#[test]
fn verify_screen_lists_only_the_real_steps() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Verify, 2, 0, "");
    let d = settle(&mut ui, &mut t);
    for title in STEP_TITLES {
        assert!(d.texts.iter().any(|s| s == title), "etapa ausente: {title}");
    }
    assert_eq!(STEP_TITLES.len(), STEP_COUNT);
    assert_eq!(STEP_DETAILS.len(), STEP_COUNT);
    // Etapa 2 em andamento: título e detalhe correspondentes aparecem em destaque.
    assert!(d.texts.iter().any(|s| s == STEP_DETAILS[2]));
    assert!(d.texts.iter().any(|s| s == "33%"));
    assert_ne!(d.flags & FLAG_ANIMATING, 0, "etapa em andamento deve animar");
}

#[test]
fn finished_verification_shows_done_and_stops_animating() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Verify, 0, 0, "");
    run(&mut ui, &mut t, 10, 16, W, H);
    ui.set_state(Scene::Verify, 6, 0, "");
    let d = decode(&run(&mut ui, &mut t, 300, 16, W, H));
    assert!(d.texts.iter().any(|s| s == "Tudo pronto"));
    assert!(d.texts.iter().any(|s| s == "100%"));
    assert_eq!(d.flags & FLAG_ANIMATING, 0);
}

#[test]
fn idle_key_screen_does_not_keep_redrawing() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, 0, "");
    let d = settle(&mut ui, &mut t);
    assert_eq!(d.flags & FLAG_ANIMATING, 0);
    assert_ne!(d.flags & FLAG_INPUT_VISIBLE, 0);
    assert_ne!(d.flags & FLAG_ACTION_VISIBLE, 0);
    assert_eq!(d.flags & FLAG_ACTION_ENABLED, 0, "sem texto o botão fica desabilitado");
    assert!(d.texts.iter().any(|s| s == "Continuar"));
}

#[test]
fn continue_button_follows_text_and_lookup_state() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    let d = settle(&mut ui, &mut t);
    assert_ne!(d.flags & FLAG_ACTION_ENABLED, 0);

    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT | FLAG_LOOKING_UP, "");
    let d = settle(&mut ui, &mut t);
    assert_eq!(d.flags & FLAG_ACTION_ENABLED, 0, "durante a consulta não aceita novo toque");
    assert_ne!(d.flags & FLAG_ANIMATING, 0);
    assert!(d.texts.iter().any(|s| s == "Consultando chave…"));
}

#[test]
fn error_message_is_a_wrapped_box_and_clears() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "Chave não encontrada.");
    let d = settle(&mut ui, &mut t);
    assert_eq!(d.boxes, vec!["Chave não encontrada.".to_string()]);

    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    let d = settle(&mut ui, &mut t);
    assert!(d.boxes.is_empty());
    assert_eq!(d.flags & FLAG_ANIMATING, 0);
}

#[test]
fn error_box_stays_fully_inside_the_screen() {
    // A caixa de erro (único `text_box` do app) nunca pode sair da tela:
    // nem pela base, nem pelo topo, nem pela lateral — em telas curtas,
    // com teclado aberto (altura útil pequena) e com mensagens longas.
    let long = "Não foi possível concluir a solicitação agora. Confira a chave digitada, sua conexão e tente novamente em alguns instantes.";
    let very_long = "O servidor aceitou a chave e registrou o dispositivo, mas a assinatura de autorização não corresponde à chave pública deste APK. O administrador precisa conferir a configuração Ed25519 do Worker.";
    for &(w, h) in &[
        (320.0, 480.0),
        (360.0, 640.0),
        (360.0, 380.0),
        (360.0, 320.0),
        (360.0, 290.0),
        (411.0, 380.0),
        (411.0, 290.0),
        (393.0, 640.0),
        (320.0, 250.0),
    ] {
        for msg in ["Chave não encontrada.", long, very_long] {
            let mut ui = Ui::new();
            let mut t = 0;
            ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, msg);
            let d = decode(&run(&mut ui, &mut t, 120, 16, w, h));
            assert!(!d.box_rects.is_empty(), "sem caixa de erro em {w}x{h} para {msg}");
            let box_h = error_box_height(w, h, msg);
            for rect in &d.box_rects {
                assert!(rect[1] >= 0.0, "caixa acima da tela em {w}x{h}: y={}", rect[1]);
                assert!(
                    rect[1] + box_h <= h + 0.01,
                    "caixa cortada embaixo em {w}x{h}: y={} box_h={box_h} h={h}",
                    rect[1]
                );
                assert!(
                    rect[0] >= 0.0 && rect[0] + rect[2] <= w + 0.01,
                    "caixa fora da largura em {w}x{h}: x={} w={}",
                    rect[0], rect[2]
                );
            }
        }
    }
}

#[test]
fn key_to_verify_transition_is_continuous() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    settle(&mut ui, &mut t);
    ui.set_state(Scene::Verify, 0, 0, "");
    let mut saw_both = false;
    let mut input_alpha_prev = 1.0f32;
    for _ in 0..40 {
        t += 16;
        let d = decode(&ui.frame(t, W, H));
        let has_key = d.texts.iter().any(|s| s == "Ativação");
        let has_verify = d.texts.iter().any(|s| s == "VERIFICAÇÃO DE SEGURANÇA");
        saw_both |= has_key && has_verify;
        // A opacidade do campo só cai (o Android o esconde junto com a cena).
        assert!(d.input[5] <= input_alpha_prev + 1e-4);
        input_alpha_prev = d.input[5];
    }
    assert!(saw_both, "as duas telas precisam se sobrepor durante a transição");
    let d = decode(&ui.frame(t + 16, W, H));
    assert_eq!(d.flags & FLAG_INPUT_VISIBLE, 0, "campo escondido depois da transição");
}

#[test]
fn layouts_fit_the_screen() {
    for &w in &[320.0f32, 360.0, 393.0, 411.0, 480.0, 800.0] {
        let mut h = 200.0f32;
        while h <= 900.0 {
            let k = key_layout(w, h);
            assert!(k.field.x >= 0.0 && k.field.x + k.field.w <= w, "campo fora da largura {w}x{h}");
            assert!(k.button.y >= k.field.y + k.field.h, "botão sobre o campo {w}x{h}");
            assert!(k.button.y + k.button.h <= h, "botão fora da altura {w}x{h}");
            assert!(k.input.x + k.input.w <= k.field.x + k.field.w);
            assert!(k.input.y >= k.field.y && k.input.y + k.input.h <= k.field.y + k.field.h);
            if k.mode != Mode::Minimal {
                assert!(k.title_y > 0.0 && k.sub2_y < k.field.y, "texto sobre o campo {w}x{h}");
            }
            let v = verify_layout(w, h);
            assert!(v.ring_cy - v.ring_r > 0.0, "anel cortado em cima {w}x{h}");
            if v.mode == Mode::Minimal {
                assert!(v.detail_y + 8.0 <= h, "detalhe fora da altura {w}x{h}");
            } else {
                assert!(v.card.y + v.card.h <= h, "cartão fora da altura {w}x{h}");
                assert!(v.card.x >= 0.0 && v.card.x + v.card.w <= w);
                assert!(v.footer_y + 8.0 <= h, "rodapé fora da altura {w}x{h}");
                assert!(v.detail_y + 10.0 < v.card.y, "detalhe sobre o cartão {w}x{h}");
            }
            h += 20.0;
        }
    }
}

#[test]
fn theme_needs_all_colors() {
    assert!(Theme::from_slice(&[0; 7]).is_none());
    assert!(Theme::from_slice(&[0; 8]).is_some());
}

// ---- animação especial da primeira verificação (uma vez por sessão) ---------------------------

fn count_op(d: &Decoded, op: u8) -> usize {
    d.ops.iter().filter(|&&o| o == op).count()
}

const CLICK: i32 = FLAG_HAS_TEXT | FLAG_LOOKING_UP;

#[test]
fn intro_plays_on_first_continue_and_never_again_in_the_session() {
    static GATE: AtomicBool = AtomicBool::new(false);
    let mut ui = Ui::with_session_gate(&GATE);
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    settle(&mut ui, &mut t);
    assert!(!ui.session_intro_active(), "sem clique não há animação");

    // Primeiro Continuar: a animação começa e o quadro ganha comandos de vinheta e de luz.
    ui.set_state(Scene::Key, 0, CLICK, "");
    assert!(ui.session_intro_active());
    let d = decode(&run(&mut ui, &mut t, 60, 16, W, H));
    assert!(ui.session_intro_active());
    assert_ne!(d.flags & FLAG_ANIMATING, 0);

    // Ela termina sozinha, mesmo com a consulta ainda em andamento.
    run(&mut ui, &mut t, 200, 16, W, H);
    assert!(!ui.session_intro_active(), "a animação tem duração finita");
    assert!(GATE.load(Ordering::SeqCst), "o controle da sessão foi consumido");

    // KEY errada: o erro aparece direto, sem animação, e o quadro volta a ser estático.
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "Chave não encontrada.");
    let d = settle(&mut ui, &mut t);
    assert!(!ui.session_intro_active());
    assert_eq!(d.boxes, vec!["Chave não encontrada.".to_string()]);
    assert_eq!(d.flags & FLAG_ANIMATING, 0, "depois da animação nada continua redesenhando");

    // Novas tentativas na mesma sessão não repetem a animação.
    for _ in 0..3 {
        ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
        run(&mut ui, &mut t, 10, 16, W, H);
        ui.set_state(Scene::Key, 0, CLICK, "");
        assert!(!ui.session_intro_active());
        run(&mut ui, &mut t, 10, 16, W, H);
        ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "Chave não encontrada.");
        run(&mut ui, &mut t, 10, 16, W, H);
        assert!(!ui.session_intro_active());
    }
}

#[test]
fn intro_is_available_again_when_a_new_session_starts() {
    // Cada `static` representa uma sessão (processo): um novo processo começa com o controle livre.
    static SESSION_ONE: AtomicBool = AtomicBool::new(false);
    static SESSION_TWO: AtomicBool = AtomicBool::new(false);
    let mut t = 0;

    let mut first = Ui::with_session_gate(&SESSION_ONE);
    first.set_state(Scene::Key, 0, CLICK, "");
    assert!(first.session_intro_active());
    run(&mut first, &mut t, 200, 16, W, H);
    assert!(!first.session_intro_active());

    let mut second = Ui::with_session_gate(&SESSION_TWO);
    second.set_state(Scene::Key, 0, CLICK, "");
    assert!(second.session_intro_active(), "nova sessão libera a animação outra vez");
}

#[test]
fn recreated_view_in_the_same_session_does_not_replay_the_intro() {
    static GATE: AtomicBool = AtomicBool::new(false);
    let mut t = 0;
    let mut a = Ui::with_session_gate(&GATE);
    a.set_state(Scene::Key, 0, CLICK, "");
    assert!(a.session_intro_active());
    run(&mut a, &mut t, 10, 16, W, H);

    // Ex.: rotação da tela recria a view nativa durante a consulta; o controle é do processo.
    let mut b = Ui::with_session_gate(&GATE);
    b.set_state(Scene::Key, 0, CLICK, "");
    assert!(!b.session_intro_active());
}

#[test]
fn default_ui_instances_share_one_process_wide_gate() {
    let mut a = Ui::new();
    let mut b = Ui::new();
    a.set_state(Scene::Key, 0, CLICK, "");
    b.set_state(Scene::Key, 0, CLICK, "");
    assert!(!(a.session_intro_active() && b.session_intro_active()), "só uma instância pode tocar");
}

#[test]
fn intro_only_adds_edge_strokes_and_light_lines_and_is_well_formed() {
    static GATE: AtomicBool = AtomicBool::new(false);
    static USED: AtomicBool = AtomicBool::new(true);
    for (w, h) in [(W, H), (360.0, 640.0), (H, W), (320.0, 480.0), (1.0, 1.0)] {
        GATE.store(false, Ordering::SeqCst);
        let (mut with, mut without) = (Ui::with_session_gate(&GATE), Ui::with_session_gate(&USED));
        let (mut t1, mut t2) = (0, 0);
        with.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
        without.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
        run(&mut with, &mut t1, 40, 16, w, h);
        run(&mut without, &mut t2, 40, 16, w, h);
        with.set_state(Scene::Key, 0, CLICK, "");
        without.set_state(Scene::Key, 0, CLICK, "");
        // Meio da animação (~1,3 s): intensidade cheia.
        let a = decode(&run(&mut with, &mut t1, 80, 16, w, h));
        let b = decode(&run(&mut without, &mut t2, 80, 16, w, h));
        if w.min(h) >= 100.0 {
            // Em telas reais a vinheta e a luz aparecem; em tamanhos degenerados só o formato importa.
            assert!(with.session_intro_active());
            assert!(count_op(&a, OP_STROKE_ROUND_RECT) > count_op(&b, OP_STROKE_ROUND_RECT));
            assert!(count_op(&a, OP_LINE) > count_op(&b, OP_LINE));
        }
        for op in [OP_FILL_RECT, OP_FILL_ROUND_RECT, OP_FILL_CIRCLE, OP_STROKE_CIRCLE, OP_STROKE_ARC, OP_TEXT, OP_TEXT_BOX] {
            assert_eq!(count_op(&a, op), count_op(&b, op), "a animação não altera outros elementos (opcode {op})");
        }
        assert_eq!(a.texts, b.texts, "o texto da tela continua legível e igual");
    }
}

#[test]
fn intro_does_not_hide_or_delay_the_error_message() {
    static GATE: AtomicBool = AtomicBool::new(false);
    let mut ui = Ui::with_session_gate(&GATE);
    let mut t = 0;
    ui.set_state(Scene::Key, 0, CLICK, "");
    run(&mut ui, &mut t, 20, 16, W, H);
    assert!(ui.session_intro_active());
    // A resposta do servidor chega com a animação ainda rodando: o erro aparece na hora.
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "Chave não encontrada.");
    let d = decode(&run(&mut ui, &mut t, 20, 16, W, H));
    assert_eq!(d.boxes, vec!["Chave não encontrada.".to_string()]);
    assert!(!d.texts.iter().any(|s| s == "Consultando chave…"));
}

#[test]
fn intro_survives_a_move_to_the_verification_screen_and_still_ends() {
    static GATE: AtomicBool = AtomicBool::new(false);
    let mut ui = Ui::with_session_gate(&GATE);
    let mut t = 0;
    ui.set_state(Scene::Key, 0, CLICK, "");
    run(&mut ui, &mut t, 10, 16, W, H);
    ui.set_state(Scene::Verify, 1, 0, "");
    run(&mut ui, &mut t, 20, 16, W, H);
    let d = decode(&run(&mut ui, &mut t, 1, 16, W, H));
    assert!(!d.texts.is_empty());
    run(&mut ui, &mut t, 200, 16, W, H);
    assert!(!ui.session_intro_active());
}

// ---- posição do campo ao abrir o teclado ------------------------------------------------------

/// Posição vertical do campo da KEY como o Android a recebe: retângulo mais o deslocamento do quadro.
fn field_y(d: &Decoded) -> f32 {
    d.input[1] + d.input[4]
}

fn max_step(values: &[f32]) -> f32 {
    values.windows(2).map(|p| (p[1] - p[0]).abs()).fold(0.0, f32::max)
}

#[test]
fn field_moves_smoothly_while_the_keyboard_opens_and_closes() {
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    settle(&mut ui, &mut t);

    // A altura útil encolhe 6 dp por quadro, como na animação do teclado (cruza 440 dp e 300 dp).
    let mut ys = Vec::new();
    let mut h = H;
    while h > 260.0 {
        t += 16;
        ys.push(field_y(&decode(&ui.frame(t, W, h))));
        h -= 6.0;
    }
    while h < H {
        t += 16;
        ys.push(field_y(&decode(&ui.frame(t, W, h))));
        h += 6.0;
    }
    assert!(max_step(&ys) <= 14.0, "salto do campo ao abrir/fechar o teclado: {}", max_step(&ys));
}

#[test]
fn field_does_not_jump_when_a_long_error_message_appears() {
    let mut ui = Ui::new();
    let mut t = 0;
    let h = 380.0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
    let mut before = Vec::new();
    for _ in 0..90 {
        t += 16;
        before = ui.frame(t, W, h);
    }
    let long = "Não foi possível concluir a solicitação agora. Confira a chave digitada, sua conexão e tente novamente em alguns instantes.";
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, long);
    let mut ys = vec![field_y(&decode(&before))];
    for _ in 0..90 {
        t += 16;
        ys.push(field_y(&decode(&ui.frame(t, W, h))));
    }
    assert!(max_step(&ys) <= 6.0, "salto do campo quando a mensagem aparece: {}", max_step(&ys));
}

#[test]
fn field_settles_at_the_same_place_as_the_static_layout() {
    for &h in &[860.0f32, 520.0, 445.0, 439.0, 380.0, 320.0, 290.0] {
        let mut ui = Ui::new();
        let mut t = 0;
        ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, "");
        run(&mut ui, &mut t, 120, 16, W, h + 60.0);
        let d = decode(&run(&mut ui, &mut t, 120, 16, W, h));
        let expected = key_layout(W, h).input.y;
        assert!((field_y(&d) - expected).abs() < 0.01, "posição final mudou em {h}: {} vs {expected}", field_y(&d));
        assert_eq!(d.flags & FLAG_ANIMATING, 0, "ainda animando em {h}");
    }
}

// ---- área útil medida (SM-A055M real): a correção da mensagem fora da tela ------------------

/// Mensagens reais que o app mostra na tela de KEY (LicenseClient).
const REAL_MESSAGES: [&str; 4] = [
    "Chave não encontrada. Confira os caracteres e tente novamente.",
    "O servidor está com instabilidade no momento. Tente novamente em instantes.",
    "O servidor aceitou a chave e registrou o dispositivo, mas a assinatura de autorização não corresponde à chave pública deste APK. O administrador precisa conferir a configuração Ed25519 do Worker.",
    "A chave pública deste APK NÃO corresponde à chave privada do Worker. A ativação foi interrompida antes de cadastrar o dispositivo. O administrador precisa alinhar LICENSE_SIGNING_PUBLIC_KEY com KEY_SIGNING_SECRET.",
];

/// Altura da caixa de erro no pior caso realista (o que o StaticLayout do Android mediria
/// com glifos largos): 8 dp por caractere, 20 dp por linha, 20 dp de padding. A estimativa
/// do Rust (7 dp/caractere + 1 linha extra) tem que deixar folga para ela: o teste falha
/// se a caixa real (pior caso) sair da área útil, mesmo que a estimativa caiba.
fn worst_case_box_height(w: f32, message: &str) -> f32 {
    let cw = (w - 48.0).min(420.0).max(200.0).min((w - 16.0).max(1.0));
    let inner = (cw - 24.0).max(1.0);
    let chars_per_line = (inner / 8.0).floor().max(1.0) as usize;
    let chars = message.chars().count();
    let lines = ((chars + chars_per_line - 1) / chars_per_line).max(1);
    lines as f32 * 20.0 + 20.0
}

/// A caixa de erro decodificada está inteira dentro da área útil `[top, top + h]`,
/// mesmo no pior caso de quebra de linha. `w` é a largura em dp.
fn assert_box_inside(d: &Decoded, w: f32, h: f32, top: f32, msg: &str) {
    assert!(!d.box_rects.is_empty(), "caixa de erro sumiu em {w}x{h}+{top}");
    let worst = worst_case_box_height(w, msg);
    for rect in &d.box_rects {
        assert!(rect[1] >= top - 0.01, "caixa acima da área útil em {w}x{h}+{top}: y={}", rect[1]);
        assert!(
            rect[1] + worst <= top + h + 0.01,
            "caixa cortada embaixo em {w}x{h}+{top}: y={} pior-caso={worst} h={h}",
            rect[1]
        );
        assert!(
            rect[0] >= 0.0 && rect[0] + rect[2] <= w + 0.01,
            "caixa fora da largura em {w}x{h}: x={} w={}",
            rect[0], rect[2]
        );
    }
}

#[test]
fn error_box_y_never_leaves_the_usable_area() {
    // Varredura exaustiva da regra pura: cabe abaixo do botão, falta pouco (sobe sem
    // cobrir o botão), não cabe (vai ao meio), deslocamentos de animação, caixa maior
    // que a área útil.
    for top in [0.0f32, 24.0] {
        let mut h = 120.0f32;
        while h <= 900.0 {
            for box_h in [40.0f32, 86.0, 140.0, 158.0, 200.0] {
                for button_bottom in [top + 100.0, top + 300.0, top + h - 100.0] {
                    for dy in [-120.0f32, -6.0, 0.0, 19.0, 120.0] {
                        let y = error_box_y(top, h, button_bottom, box_h, dy);
                        let safe_bottom = top + h - ERROR_BOTTOM_MARGIN_DP;
                        let rest_below = button_bottom + 14.0;
                        assert!(y >= top - 0.01, "caixa acima da área útil: top={top} h={h} box_h={box_h} y={y}");
                        if box_h <= h - ERROR_BOTTOM_MARGIN_DP {
                            assert!(
                                y + box_h <= safe_bottom + 0.01,
                                "caixa sem a margem inferior: top={top} h={h} box_h={box_h} y={y}"
                            );
                        } else {
                            assert!((y - top).abs() < 0.01, "caixa maior que a área deveria ancorar no topo: y={y}");
                        }
                        if dy == 0.0 && rest_below + box_h <= safe_bottom {
                            assert!((y - rest_below).abs() < 0.01, "deveria ficar abaixo do botão: y={y} esperado {rest_below}");
                        }
                        if dy == 0.0
                            && rest_below + box_h > safe_bottom
                            && safe_bottom - box_h >= button_bottom
                        {
                            assert!(
                                (y - (safe_bottom - box_h)).abs() < 0.01,
                                "deveria subir até a base segura sem cobrir o botão: y={y}"
                            );
                        }
                        if dy == 0.0
                            && rest_below + box_h > safe_bottom
                            && safe_bottom - box_h < button_bottom
                            && box_h <= h - 2.0 * ERROR_BOTTOM_MARGIN_DP
                        {
                            let expected = top + (h - box_h) / 2.0;
                            assert!((y - expected).abs() < 0.01, "deveria ir ao meio da área útil: y={y} esperado {expected}");
                        }
                    }
                }
            }
            h += 40.0;
        }
    }
}

#[test]
fn error_box_stays_inside_the_measured_usable_area_on_real_device() {
    // SM-A055M: 720x1612 px. Densidade 2.0 -> 360x806 dp; densidade 1.75 -> 411x921 dp.
    // `top` é a barra de status e `h` é a altura ÚTIL (sem status, navegação e teclado).
    // A regressão que este teste trava: com o teclado aberto a caixa era desenhada com a
    // base exatamente na borda inferior da janela (sob a barra de navegação) ou sob o
    // próprio teclado — fora da tela no aparelho real. Aqui cada quadro é verificado
    // (não só o final): o `dy` de suavização e a entrada da mensagem também contam.
    let cases: &[(f32, f32, f32)] = &[
        (360.0, 806.0, 0.0),  // tela cheia, sem insets
        (360.0, 758.0, 24.0), // sem status (24) e sem navegação (24)
        (360.0, 446.0, 24.0), // teclado aberto: 806 - 24 - 16 - 320
        (360.0, 380.0, 24.0), // teclado alto
        (360.0, 300.0, 24.0), // teclado alto + tela curta
        (360.0, 250.0, 24.0), // área útil mínima
        (360.0, 200.0, 24.0), // área útil menor que botão + caixa
        (411.0, 921.0, 0.0),  // densidade 1.75, tela cheia
        (411.0, 560.0, 28.0), // densidade 1.75, teclado aberto
        (320.0, 568.0, 20.0), // aparelho pequeno, tela cheia
        (320.0, 320.0, 20.0), // aparelho pequeno, teclado aberto
    ];
    for &(w, h, top) in cases {
        for msg in REAL_MESSAGES {
            let mut ui = Ui::new();
            let mut t = 0;
            ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, msg);
            // Todos os quadros da entrada da mensagem, não só o assentado.
            for _ in 0..120 {
                t += 16;
                let d = decode(&ui.frame_in(t, w, h, top));
                if !d.box_rects.is_empty() {
                    assert_box_inside(&d, w, h, top, msg);
                }
            }
            let d = decode(&ui.frame_in(t + 16, w, h, top));
            assert_box_inside(&d, w, h, top, msg);
        }
    }
}

#[test]
fn error_box_goes_to_the_middle_when_it_cannot_fit_below_the_button() {
    // Área útil curta demais para botão + caixa: a caixa vai para o MEIO da área útil,
    // em vez de ser cortada embaixo. Casos escolhidos para a caixa caber centrada sem
    // bater na trava final (altura estimada <= h - 32).
    let cases: &[(f32, f32, f32, &str)] = &[
        (360.0, 200.0, 24.0, REAL_MESSAGES[2]),
        (360.0, 150.0, 0.0, REAL_MESSAGES[0]),
        (320.0, 220.0, 20.0, REAL_MESSAGES[1]),
    ];
    for &(w, h, top, msg) in cases {
        let mut ui = Ui::new();
        let mut t = 0;
        ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, msg);
        let d = decode(&run_in(&mut ui, &mut t, 120, 16, w, h, top));
        assert!(!d.box_rects.is_empty(), "sem caixa de erro em {w}x{h}+{top}");
        let est = error_box_height(w, h, msg);
        let expected = top + (h - est) / 2.0;
        for rect in &d.box_rects {
            assert!(
                (rect[1] - expected).abs() < 1.0,
                "caixa deveria estar no meio da área útil em {w}x{h}+{top}: y={} esperado {expected}",
                rect[1]
            );
        }
        assert_box_inside(&d, w, h, top, msg);
    }
}

#[test]
fn error_box_stays_visible_while_the_keyboard_opens_and_closes() {
    // O caso real do usuário: o erro está na tela e o teclado abre/fecha — a área útil
    // encolhe e cresce a cada quadro, cruzando os limites de modo do layout. A caixa
    // precisa ficar dentro da área útil em TODOS os quadros, não só no final.
    let msg = REAL_MESSAGES[0];
    let mut ui = Ui::new();
    let mut t = 0;
    ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, msg);
    run_in(&mut ui, &mut t, 90, 16, 360.0, 758.0, 24.0); // assenta com o teclado fechado
    // Teclado abrindo: altura útil 758 -> 446 em passos de 6 dp.
    let mut h = 758.0f32;
    while h > 446.0 {
        t += 16;
        let d = decode(&ui.frame_in(t, 360.0, h, 24.0));
        assert_box_inside(&d, 360.0, h, 24.0, msg);
        h -= 6.0;
    }
    // Teclado fechando: volta a 758.
    while h < 758.0 {
        t += 16;
        let d = decode(&ui.frame_in(t, 360.0, h, 24.0));
        assert_box_inside(&d, 360.0, h, 24.0, msg);
        h += 6.0;
    }
}

#[test]
fn key_layout_in_stays_inside_the_usable_area() {
    // O layout da KEY com origem (barra de status) fica inteiro dentro da área útil,
    // em qualquer tamanho — inclusive o botão, que antes podia ficar sob a navegação.
    for &w in &[320.0f32, 360.0, 393.0, 411.0] {
        for top in [0.0f32, 24.0] {
            let mut h = 150.0f32;
            while h <= 900.0 {
                for msg in REAL_MESSAGES {
                    let k = key_layout_in(w, h, top, msg);
                    assert!(k.field.x >= 0.0 && k.field.x + k.field.w <= w, "campo fora da largura {w}x{h}+{top}");
                    assert!(k.button.y + k.button.h <= top + h + 0.01, "botão fora da área útil {w}x{h}+{top}");
                    assert!(k.button.y >= k.field.y + k.field.h, "botão sobre o campo {w}x{h}+{top}");
                    assert!(k.field.y >= top - 0.01, "campo acima da área útil {w}x{h}+{top}");
                    let est = error_box_height(w, h, msg);
                    let below = k.button.y + k.button.h + 14.0 + est;
                    // Quando o ramo da reserva governa o `top` do layout (e a reserva cabe),
                    // botão + caixa cabem na área útil com a margem de segurança.
                    let total = match k.mode {
                        Mode::Full => 320.0,
                        Mode::Compact => 228.0,
                        Mode::Minimal => 122.0,
                    };
                    let reserve = est + 14.0;
                    let centered_top = (h - total) / 2.0 - 14.0;
                    let reserved_top = h - total - reserve - ERROR_BOTTOM_MARGIN_DP;
                    if centered_top >= reserved_top && reserved_top >= 0.0 {
                        assert!(
                            below <= top + h - ERROR_BOTTOM_MARGIN_DP + 0.01,
                            "botão + caixa sem margem em {w}x{h}+{top}: below={below}"
                        );
                    }
                }
                h += 30.0;
            }
        }
    }
}

#[test]
fn frame_in_with_status_bar_offset_keeps_input_and_action_inside() {
    // Com o topo da área útil deslocado (barra de status), campo e botão — que o Android
    // posiciona a partir dos slots do quadro — continuam dentro da área visível.
    for &(w, h, top) in &[(360.0, 758.0, 24.0), (360.0, 446.0, 24.0), (411.0, 560.0, 28.0)] {
        let mut ui = Ui::new();
        let mut t = 0;
        ui.set_state(Scene::Key, 0, FLAG_HAS_TEXT, REAL_MESSAGES[0]);
        let d = decode(&run_in(&mut ui, &mut t, 120, 16, w, h, top));
        let input_top = d.input[1] + d.input[4];
        let input_bottom = input_top + d.input[3];
        let action_top = d.action[1] + d.action[4];
        let action_bottom = action_top + d.action[3];
        assert!(input_top >= top - 0.01, "campo acima da área útil em {w}x{h}+{top}: {input_top}");
        assert!(input_bottom <= top + h + 0.01, "campo abaixo da área útil em {w}x{h}+{top}: {input_bottom}");
        assert!(action_top >= top - 0.01, "botão acima da área útil em {w}x{h}+{top}: {action_top}");
        assert!(action_bottom <= top + h + 0.01, "botão abaixo da área útil em {w}x{h}+{top}: {action_bottom}");
        assert_box_inside(&d, w, h, top, REAL_MESSAGES[0]);
    }
}
