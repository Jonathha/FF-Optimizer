use crate::draw::{argb, Color};

#[derive(Clone, Copy, Debug)]
pub struct Theme {
    pub background: Color,
    pub on_background: Color,
    pub muted: Color,
    pub primary: Color,
    pub on_primary: Color,
    pub error: Color,
    pub outline: Color,
    pub container: Color,
}

impl Theme {
    pub const LEN: usize = 8;

    pub fn from_slice(c: &[i32]) -> Option<Theme> {
        if c.len() < Self::LEN {
            return None;
        }
        let u = |i: usize| c[i] as u32;
        Some(Theme {
            background: u(0),
            on_background: u(1),
            muted: u(2),
            primary: u(3),
            on_primary: u(4),
            error: u(5),
            outline: u(6),
            container: u(7),
        })
    }
}

impl Default for Theme {
    fn default() -> Self {
        Theme {
            background: argb(255, 16, 18, 20),
            on_background: argb(255, 230, 232, 235),
            muted: argb(255, 160, 166, 174),
            primary: argb(255, 120, 170, 255),
            on_primary: argb(255, 10, 30, 70),
            error: argb(255, 255, 120, 110),
            outline: argb(255, 120, 126, 134),
            container: argb(255, 28, 31, 35),
        }
    }
}
