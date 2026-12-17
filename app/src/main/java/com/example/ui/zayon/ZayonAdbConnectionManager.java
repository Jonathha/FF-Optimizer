package com.example.ui.zayon;

import android.content.Context;
import android.os.Build;
import io.github.muntashirakon.adb.AbsAdbConnectionManager;
import io.github.muntashirakon.adb.AdbConnection;
import io.github.muntashirakon.adb.android.AdbMdns;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.math.BigInteger;
import java.nio.file.Files;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.cert.jcajce.JcaX509v3CertificateBuilder;
import org.bouncycastle.operator.ContentSigner;
import org.bouncycastle.operator.jcajce.JcaContentSignerBuilder;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/z4.smali
 *   CODIGO_DESCOMPILADO/java/defpackage/z4.java (JADX)
 *
 * Original obfuscated name: z4
 */
/**
 * Gerenciador singleton da conexão ADB sem fio (e via ponte OTG loopback) do aplicativo.
 *
 * <p>Na inicialização, carrega o par de chaves RSA (2048 bits) e o certificado autoassinado X.509
 * ({@code adbkey} e {@code adbkey.crt}) do diretório interno {@code files/adb/}; caso não existam
 * ou falhem na leitura, gera um novo par RSA, assina um certificado X.509 válido por 20 anos com
 * {@code SHA512withRSA} e persiste ambos em disco. Define timeout padrão de 60 segundos.
 */
public final class ZayonAdbConnectionManager extends AbsAdbConnectionManager {
    /** Instância singleton compartilhada, inicializada sob demanda em {@link #getInstance(Context)}. */
    public static ZayonAdbConnectionManager instance;
    /** Chave privada RSA usada na autenticação ADB. */
    public final PrivateKey privateKey;
    /** Certificado X.509 correspondente enviado ao daemon ADB. */
    public final Certificate certificate;

    public ZayonAdbConnectionManager(Context context) throws Exception {
        setApi(Build.VERSION.SDK_INT);
        File adbDir = new File(context.getFilesDir(), AdbMdns.SERVICE_TYPE_ADB);
        adbDir.mkdirs();
        File privateKeyFile = new File(adbDir, "adbkey");
        File certificateFile = new File(adbDir, "adbkey.crt");
        PrivateKey loadedPrivateKey = null;
        Certificate loadedCertificate = null;
        if (privateKeyFile.exists() && certificateFile.exists()) {
            try {
                loadedPrivateKey = KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Files.readAllBytes(privateKeyFile.toPath())));
                loadedCertificate = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(Files.readAllBytes(certificateFile.toPath())));
            } catch (Exception unused) {
                loadedPrivateKey = null;
                loadedCertificate = null;
            }
        }
        if (loadedPrivateKey == null || loadedCertificate == null) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048, SecureRandom.getInstance("SHA1PRNG"));
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            long now = System.currentTimeMillis();
            X500Name subject = new X500Name(d60.f("190d4219c6632114be348a21fe2be9dce6f0d2fab3"));
            Date notBefore = new Date(now - 86400000L);
            Date notAfter = new Date(now + 630720000000L);
            JcaX509v3CertificateBuilder certBuilder = new JcaX509v3CertificateBuilder(subject, BigInteger.valueOf(now), notBefore, notAfter, subject, keyPair.getPublic());
            ContentSigner signer = new JcaContentSignerBuilder("SHA512withRSA").build(keyPair.getPrivate());
            X509Certificate cert = new JcaX509CertificateConverter().getCertificate(certBuilder.build(signer));
            Files.write(privateKeyFile.toPath(), keyPair.getPrivate().getEncoded());
            Files.write(certificateFile.toPath(), cert.getEncoded());
            loadedPrivateKey = keyPair.getPrivate();
            loadedCertificate = cert;
        }
        this.privateKey = loadedPrivateKey;
        this.certificate = loadedCertificate;
        setTimeout(60L, TimeUnit.SECONDS);
    }

    /** Retorna a instância singleton de {@link ZayonAdbConnectionManager}, criando-a com o ApplicationContext se necessário. */
    public static synchronized ZayonAdbConnectionManager getInstance(Context context) throws Exception {
        ZayonAdbConnectionManager manager = instance;
        if (manager == null) {
            manager = new ZayonAdbConnectionManager(context.getApplicationContext());
            instance = manager;
        }
        return manager;
    }

    /** Verifica se existe uma {@link AdbConnection} ativa com handshake ADB concluído. */
    public final boolean isConnectionEstablished() {
        AdbConnection adbConnection = getAdbConnection();
        return adbConnection != null && adbConnection.isConnected() && adbConnection.isConnectionEstablished();
    }

    /** Fecha a {@link AdbConnection} atual caso exista mas não esteja estabelecida (estado obsoleto/pendente). */
    public final void disconnectIfStale() {
        if (getAdbConnection() == null || isConnectionEstablished()) {
            return;
        }
        try {
            disconnect();
        } catch (Throwable unused) {
        }
    }

    @Override // io.github.muntashirakon.adb.AbsAdbConnectionManager
    public final Certificate getCertificate() {
        return this.certificate;
    }

    @Override // io.github.muntashirakon.adb.AbsAdbConnectionManager
    public final String getDeviceName() {
        return "ZAYON";
    }

    @Override // io.github.muntashirakon.adb.AbsAdbConnectionManager
    public final PrivateKey getPrivateKey() {
        return this.privateKey;
    }
}
