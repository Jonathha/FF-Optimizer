//! Lista de comandos de desenho enviada ao Android a cada quadro.
//!
//! O Rust decide *o que* desenhar (layout, animação, cores já com alpha aplicado); o Kotlin só
//! executa estes comandos em um `android.graphics.Canvas`. Todas as medidas estão em dp.
//! Formato: little-endian, sem alinhamento.
//!
//! Cabeçalho (`HEADER_LEN` bytes):
//! ```text
//! u8  magic (0xA7)      u8 versão (1)     u8 flags      u8 reservado
//! f32 input.x  input.y  input.w  input.h   (área editável da KEY, posição de repouso)
//! f32 input.dy input.alpha                 (deslocamento e opacidade animados)
//! f32 action.x action.y action.w action.h  (botão principal, posição de repouso)
//! f32 action.dy action.alpha
//! u16 quantidade de comandos   u16 reservado
//! ```

pub type Color = u32; // ARGB

pub const MAGIC: u8 = 0xA7;
pub const VERSION: u8 = 1;
pub const HEADER_LEN: usize = 4 + 4 * 6 + 4 * 6 + 4;

pub const FLAG_ANIMATING: u8 = 1 << 0;
pub const FLAG_INPUT_VISIBLE: u8 = 1 << 1;
pub const FLAG_ACTION_VISIBLE: u8 = 1 << 2;
pub const FLAG_ACTION_ENABLED: u8 = 1 << 3;

pub const OP_FILL_RECT: u8 = 1;
pub const OP_FILL_ROUND_RECT: u8 = 2;
pub const OP_STROKE_ROUND_RECT: u8 = 3;
pub const OP_FILL_CIRCLE: u8 = 4;
pub const OP_STROKE_CIRCLE: u8 = 5;
pub const OP_STROKE_ARC: u8 = 6;
pub const OP_LINE: u8 = 7;
pub const OP_TEXT: u8 = 8;
pub const OP_TEXT_BOX: u8 = 9;

pub const WEIGHT_REGULAR: u8 = 0;
pub const WEIGHT_MEDIUM: u8 = 1;
pub const WEIGHT_SEMIBOLD: u8 = 2;

pub const ALIGN_LEFT: u8 = 0;
pub const ALIGN_CENTER: u8 = 1;

#[derive(Clone, Copy, Debug, Default, PartialEq)]
pub struct Rect {
    pub x: f32,
    pub y: f32,
    pub w: f32,
    pub h: f32,
}

/// Região controlada pelo Android (campo de texto / botão) que o Rust posiciona e anima.
#[derive(Clone, Copy, Debug, Default, PartialEq)]
pub struct Slot {
    pub rect: Rect,
    pub dy: f32,
    pub alpha: f32,
}

pub fn argb(a: u8, r: u8, g: u8, b: u8) -> Color {
    ((a as u32) << 24) | ((r as u32) << 16) | ((g as u32) << 8) | b as u32
}

/// Multiplica o alpha da cor por `factor` (0..1).
pub fn with_alpha(color: Color, factor: f32) -> Color {
    let a = ((color >> 24) & 0xff) as f32 * factor.clamp(0.0, 1.0);
    (color & 0x00ff_ffff) | ((a.round() as u32) << 24)
}

pub fn lerp_color(from: Color, to: Color, t: f32) -> Color {
    let t = t.clamp(0.0, 1.0);
    let mix = |shift: u32| {
        let a = ((from >> shift) & 0xff) as f32;
        let b = ((to >> shift) & 0xff) as f32;
        (a + (b - a) * t).round() as u32
    };
    (mix(24) << 24) | (mix(16) << 16) | (mix(8) << 8) | mix(0)
}

pub struct Frame {
    buf: Vec<u8>,
    count: u16,
}

impl Frame {
    pub fn new() -> Self {
        Frame { buf: vec![0u8; HEADER_LEN], count: 0 }
    }

    fn op(&mut self, code: u8) {
        self.buf.push(code);
        self.count = self.count.saturating_add(1);
    }

    fn f(&mut self, v: f32) {
        self.buf.extend_from_slice(&v.to_le_bytes());
    }

    fn c(&mut self, v: Color) {
        self.buf.extend_from_slice(&v.to_le_bytes());
    }

    fn text_bytes(&mut self, s: &str) {
        let bytes = s.as_bytes();
        let len = bytes.len().min(u16::MAX as usize);
        self.buf.extend_from_slice(&(len as u16).to_le_bytes());
        self.buf.extend_from_slice(&bytes[..len]);
    }

    pub fn fill_rect(&mut self, r: Rect, color: Color) {
        self.op(OP_FILL_RECT);
        for v in [r.x, r.y, r.w, r.h] {
            self.f(v);
        }
        self.c(color);
    }

    pub fn fill_round_rect(&mut self, r: Rect, radius: f32, color: Color) {
        if (color >> 24) == 0 {
            return;
        }
        self.op(OP_FILL_ROUND_RECT);
        for v in [r.x, r.y, r.w, r.h, radius] {
            self.f(v);
        }
        self.c(color);
    }

    pub fn stroke_round_rect(&mut self, r: Rect, radius: f32, width: f32, color: Color) {
        if (color >> 24) == 0 {
            return;
        }
        self.op(OP_STROKE_ROUND_RECT);
        for v in [r.x, r.y, r.w, r.h, radius, width] {
            self.f(v);
        }
        self.c(color);
    }

    pub fn fill_circle(&mut self, cx: f32, cy: f32, radius: f32, color: Color) {
        if (color >> 24) == 0 || radius <= 0.0 {
            return;
        }
        self.op(OP_FILL_CIRCLE);
        for v in [cx, cy, radius] {
            self.f(v);
        }
        self.c(color);
    }

    pub fn stroke_circle(&mut self, cx: f32, cy: f32, radius: f32, width: f32, color: Color) {
        if (color >> 24) == 0 || radius <= 0.0 {
            return;
        }
        self.op(OP_STROKE_CIRCLE);
        for v in [cx, cy, radius, width] {
            self.f(v);
        }
        self.c(color);
    }

    /// Arco com ponta arredondada. Ângulos em graus; 0° = 3 horas, sentido horário.
    pub fn stroke_arc(&mut self, cx: f32, cy: f32, radius: f32, start: f32, sweep: f32, width: f32, color: Color) {
        if (color >> 24) == 0 || radius <= 0.0 || sweep.abs() < 0.01 {
            return;
        }
        self.op(OP_STROKE_ARC);
        for v in [cx, cy, radius, start, sweep, width] {
            self.f(v);
        }
        self.c(color);
    }

    pub fn line(&mut self, x1: f32, y1: f32, x2: f32, y2: f32, width: f32, color: Color) {
        if (color >> 24) == 0 {
            return;
        }
        self.op(OP_LINE);
        for v in [x1, y1, x2, y2, width] {
            self.f(v);
        }
        self.c(color);
    }

    /// Texto de uma linha. `y` é o centro vertical da linha; `x` é a âncora conforme `align`.
    pub fn text(&mut self, text: &str, x: f32, y: f32, size: f32, weight: u8, align: u8, spacing: f32, color: Color) {
        if (color >> 24) == 0 || text.is_empty() {
            return;
        }
        self.op(OP_TEXT);
        for v in [x, y, size, spacing] {
            self.f(v);
        }
        self.buf.push(weight);
        self.buf.push(align);
        self.c(color);
        self.text_bytes(text);
    }

    /// Caixa de mensagem com quebra de linha, centralizada em `x + w/2`. A altura é do Android
    /// (depende da fonte do sistema); por isso nada deve ser posicionado abaixo dela.
    pub fn text_box(&mut self, text: &str, x: f32, y: f32, w: f32, size: f32, text_color: Color, bg: Color, radius: f32, pad_h: f32, pad_v: f32) {
        if (text_color >> 24) == 0 || text.is_empty() {
            return;
        }
        self.op(OP_TEXT_BOX);
        for v in [x, y, w, size, radius, pad_h, pad_v] {
            self.f(v);
        }
        self.c(text_color);
        self.c(bg);
        self.text_bytes(text);
    }

    pub fn finish(mut self, flags: u8, input: Slot, action: Slot) -> Vec<u8> {
        let mut h = Vec::with_capacity(HEADER_LEN);
        h.push(MAGIC);
        h.push(VERSION);
        h.push(flags);
        h.push(0);
        for v in [
            input.rect.x, input.rect.y, input.rect.w, input.rect.h, input.dy, input.alpha,
            action.rect.x, action.rect.y, action.rect.w, action.rect.h, action.dy, action.alpha,
        ] {
            h.extend_from_slice(&v.to_le_bytes());
        }
        h.extend_from_slice(&self.count.to_le_bytes());
        h.extend_from_slice(&0u16.to_le_bytes());
        debug_assert_eq!(h.len(), HEADER_LEN);
        self.buf[..HEADER_LEN].copy_from_slice(&h);
        self.buf
    }
}

impl Default for Frame {
    fn default() -> Self {
        Self::new()
    }
}
