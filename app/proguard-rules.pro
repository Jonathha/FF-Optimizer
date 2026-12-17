# Preserve JNI registration targets and Shizuku reflection entry points.
-keep class com.example.security.NativeGuard { *; }

-keep class rikka.shizuku.Shizuku {
    private static rikka.shizuku.ShizukuRemoteProcess newProcess(java.lang.String[], java.lang.String[], java.lang.String);
}
-keep class rikka.shizuku.** { *; }

# Ed25519 provider algorithms are discovered by the JCA at runtime.
-keep class org.bouncycastle.** { *; }

# BC's LDAP certificate-store implementation references Java SE JNDI,
# which is not part of Android. Ed25519 verification does not use that path.
-dontwarn javax.naming.**

# Conscrypt pre-API-24 platform socket adapters reference internal Android JSSE classes
# absent from compileSdk; minSdk is 24 so those adapters are unused.
-dontwarn com.android.org.conscrypt.SSLParametersImpl
-dontwarn org.apache.harmony.xnet.provider.jsse.SSLParametersImpl

# Feature screens are delivered as signed declarative data from R2.
# Fail the Release shrink step if an obsolete Kotlin screen survives into the APK.
-checkdiscard class com.example.ui.screens.**

# Rust key_ui: registro JNI de com.example.license.RustKeyUi (R8 não pode renomear/remover).
-keep class com.example.license.RustKeyUi { *; }

# Telas do Zayon portadas (com.example.ui.zayon.**): as views são infladas por
# NOME a partir dos XMLs de layout (LayoutInflater usa reflexão por nome de
# classe), então o R8 não pode renomear/remover essas classes nem os
# construtores (Context, AttributeSet) usados na inflação. Os métodos e campos
# públicos chamados pelo binder Kotlin/Java são referências normais e o R8 já
# os preserva pelo grafo de chamadas; só a inflação por nome precisa de keep.
# Não há JNI, métodos native, System.loadLibrary nem serialização no código
# portado (verificado por grep): ZyCore/libzycore.so NÃO foram copiados.
-keep public class com.example.ui.zayon.** extends android.view.View {
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
-keep public class com.example.ui.zayon.** extends android.view.ViewGroup {
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
