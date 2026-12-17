//! Funções JNI de `com.example.license.RustKeyUi`. Todas rodam na thread principal do Android.
//! Nenhuma delas deixa um pânico atravessar a fronteira JNI.

use std::panic::{catch_unwind, AssertUnwindSafe};

use jni::objects::{JClass, JIntArray, JString};
use jni::sys::{jbyteArray, jfloat, jint, jlong};
use jni::JNIEnv;

use crate::ui::{Scene, Theme, Ui};

fn with_ui<T>(handle: jlong, default: T, f: impl FnOnce(&mut Ui) -> T) -> T {
    if handle == 0 {
        return default;
    }
    catch_unwind(AssertUnwindSafe(|| {
        // SAFETY: `handle` vem de `nativeCreate` e só é usado na thread principal até `nativeDestroy`.
        let ui = unsafe { &mut *(handle as *mut Ui) };
        f(ui)
    }))
    .unwrap_or(default)
}

#[no_mangle]
pub extern "system" fn Java_com_example_license_RustKeyUi_nativeCreate(_env: JNIEnv, _class: JClass) -> jlong {
    catch_unwind(|| Box::into_raw(Box::new(Ui::new())) as jlong).unwrap_or(0)
}

#[no_mangle]
pub extern "system" fn Java_com_example_license_RustKeyUi_nativeDestroy(_env: JNIEnv, _class: JClass, handle: jlong) {
    if handle != 0 {
        // SAFETY: ponteiro criado por `nativeCreate`; o Kotlin zera o handle depois de destruir.
        let _ = catch_unwind(|| unsafe { drop(Box::from_raw(handle as *mut Ui)) });
    }
}

#[no_mangle]
pub extern "system" fn Java_com_example_license_RustKeyUi_nativeSetTheme(
    env: JNIEnv,
    _class: JClass,
    handle: jlong,
    colors: JIntArray,
) {
    let len = match env.get_array_length(&colors) {
        Ok(len) if len as usize >= Theme::LEN => len as usize,
        _ => return,
    };
    let mut buf = vec![0i32; len];
    if env.get_int_array_region(&colors, 0, &mut buf).is_err() {
        return;
    }
    if let Some(theme) = Theme::from_slice(&buf) {
        with_ui(handle, (), |ui| ui.set_theme(theme));
    }
}

#[no_mangle]
pub extern "system" fn Java_com_example_license_RustKeyUi_nativeSetState(
    mut env: JNIEnv,
    _class: JClass,
    handle: jlong,
    scene: jint,
    step: jint,
    flags: jint,
    message: JString,
) {
    let text: String = match env.get_string(&message) {
        Ok(s) => s.into(),
        Err(_) => String::new(),
    };
    with_ui(handle, (), |ui| ui.set_state(Scene::from_i32(scene), step, flags, &text));
}

#[no_mangle]
pub extern "system" fn Java_com_example_license_RustKeyUi_nativeFrame(
    env: JNIEnv,
    _class: JClass,
    handle: jlong,
    now_ms: jlong,
    width_dp: jfloat,
    height_dp: jfloat,
    top_inset_dp: jfloat,
) -> jbyteArray {
    // `width_dp`/`height_dp` são a ÁREA ÚTIL medida pelo Kotlin (sem barra de status,
    // barra de navegação e teclado) e `top_inset_dp` é o topo dessa área na view.
    // O nome JNI não muda (não há sobrecarga): só a assinatura ganha um parâmetro.
    let data = with_ui(handle, Vec::new(), |ui| ui.frame_in(now_ms, width_dp, height_dp, top_inset_dp));
    match env.byte_array_from_slice(&data) {
        Ok(array) => array.into_raw(),
        Err(_) => std::ptr::null_mut(),
    }
}
