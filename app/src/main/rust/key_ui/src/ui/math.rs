use super::constants::STEP_COUNT;

pub(super) fn clamp01(v: f32) -> f32 {
    v.clamp(0.0, 1.0)
}

pub(super) fn approach(cur: f32, target: f32, step: f32) -> f32 {
    if cur < target {
        (cur + step).min(target)
    } else {
        (cur - step).max(target)
    }
}

pub(super) fn ease_out(t: f32) -> f32 {
    let t = clamp01(t);
    1.0 - (1.0 - t).powi(3)
}

pub(super) fn ease_in_out(t: f32) -> f32 {
    let t = clamp01(t);
    if t < 0.5 {
        4.0 * t * t * t
    } else {
        1.0 - (-2.0 * t + 2.0).powi(3) / 2.0
    }
}

pub(super) fn lerp(a: f32, b: f32, t: f32) -> f32 {
    a + (b - a) * t
}

pub(super) fn settled(cur: f32, target: f32) -> bool {
    (cur - target).abs() < 1e-3
}

pub fn pct_for_step(step: i32) -> f32 {
    step.clamp(0, STEP_COUNT as i32) as f32 * 100.0 / STEP_COUNT as f32
}

// ---------------------------------------------------------------------------------------------
// Layout (dp)
// ---------------------------------------------------------------------------------------------
