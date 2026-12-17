package com.example.ui.zayon;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Arrays;
import java.util.regex.Pattern;

/*
 * Recovered from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ci0.smali
 *   CODIGO_DESCOMPILADO/java/defpackage/ci0.java
 *
 * Network & ping monitor for the active game UID in the overlay network card.
 * Original class name: ci0.
 */
/**
 * Monitor de rede e ping do jogo ativo, que alimenta o cartão de rede do painel overlay.
 * Esta classe guarda apenas o estado e a infraestrutura; a lógica de cada amostragem está em
 * {@code s1} (case 14, método {@code b()}), que lê os campos daqui.
 *
 * <p><b>Ciclo de vida</b>: criada por OverlayPanelView (ao abrir o cartão de rede) com o pacote do
 * jogo e um {@link OverlayDnsFailureCallback}; o monitor é guardado em
 * {@code OverlayPanelController.O0}, {@link #running} vira true, a thread {@link #workerThread}
 * ("zayon-net") é iniciada e {@link #sampleRunnable} é postado nela. Para parar,
 * OverlayPanelController.m() zera {@link #running}, remove os callbacks e posta {@code u6}
 * (case 26) na thread, que fecha {@link #pingProcess} e chama quitSafely().
 *
 * <p><b>Cada amostragem</b> ({@code s1} case 14, repetida a cada 2000 ms na thread de trabalho):
 * <ol>
 *   <li>lê o tipo de rede (Wi-Fi/celular), banda, RSSI, velocidade do link e nível de sinal pelo
 *       ConnectivityManager/WifiManager/TelephonyManager;</li>
 *   <li>sem conexão ADB privilegiada ({@code PrivilegeManager.n() == null}) marca o snapshot como
 *       "sem acesso" e fecha {@link #pingProcess};</li>
 *   <li>com acesso, resolve uma única vez o SSID e a geração móvel ({@link #networkInfoResolved});
 *       a cada 5 ciclos ({@link #tickCount}), ou enquanto não há {@link #remoteIp}, varre
 *       /proc/net/udp, udp6, tcp e tcp6 atrás de um socket do {@link #gameUid} com IPv4 público;
 *       se o IP mudou zera o histórico e chama {@link #restartPingProcess()}, e se o processo
 *       morreu apenas o reinicia;</li>
 *   <li>empurra a última amostra de ping em {@link #pingHistory} (janela de 15), calcula ping,
 *       jitter e perda e publica o {@code NetworkPingSnapshot} na thread principal
 *       ({@link #mainHandler}, {@code u6} case 27).</li>
 * </ol>
 *
 * <p>O ping em si é um processo {@code ping -i 2 -W 1 <ip>} executado pelo PrivilegeManager; cada
 * linha de saída é tratada por {@code i1} (case 10), que extrai "time=NN.N" com
 * {@link #PING_TIME_PATTERN} e grava {@link #lastPingMs}/{@link #pingSampleReady}.
 */
public final class NetworkPingMonitor {
    /** Extrai o tempo em ms ("time=NN.N") de uma linha de saída do comando ping. */
    public static final Pattern PING_TIME_PATTERN = Pattern.compile("time=([0-9.]+)");
    /** Contexto da aplicação (getApplicationContext do contexto recebido). */
    public final Context appContext;
    /** Gerenciador de acesso privilegiado (ADB), usado para rodar shell e o processo de ping. */
    public final PrivilegeManager privilegeManager;
    /** Callback do painel; {@code dnsFailureCallback.h} é o OverlayPanelController que recebe o snapshot (u6 case 27). */
    public final OverlayDnsFailureCallback dnsFailureCallback;
    /** UID do aplicativo do jogo (de getApplicationInfo(pacote).uid), ou -1 se não há pacote/não foi encontrado. */
    public final int gameUid;
    /** Thread de trabalho "zayon-net" onde roda a amostragem; null quando parado. */
    public HandlerThread workerThread;
    /** Handler da {@link #workerThread}, que agenda {@link #sampleRunnable} a cada 2000 ms; null quando parado. */
    public Handler workerHandler;
    /** true enquanto o monitor está iniciado (guarda de start/stop e de cada ciclo de amostragem). */
    public boolean running;
    /** Contador de ciclos de amostragem (incrementado ao fim de cada um); a cada 5, ou sem IP, a varredura de sockets é refeita. */
    public long tickCount;
    /** IPv4 público remoto encontrado nos sockets do jogo, alvo do ping; null enquanto não detectado. */
    public String remoteIp;
    /** SSID da rede Wi-Fi atual (de "cmd wifi status"), usado no rótulo "Wi-Fi · SSID"; null se não obtido. */
    public String wifiSsid;
    /** Geração da rede móvel ("2G", "3G", "4G" ou "5G", de mDataNetworkType); null se não obtida. */
    public String mobileGeneration;
    /** true depois que {@link #wifiSsid} e {@link #mobileGeneration} foram consultados (consulta única via shell). */
    public boolean networkInfoResolved;
    /** Handle do processo de ping em execução; null se não há processo. */
    public ShellProcessHandle pingProcess;
    /** true quando chegou uma amostra nova em {@link #lastPingMs} desde o último ciclo (volátil); consumido a cada ciclo. */
    public volatile boolean pingSampleReady;
    /** true logo após (re)iniciar o processo de ping: o próximo ciclo descarta a amostra em vez de registrá-la. */
    public boolean skipNextSample;
    /** Quantidade de posições válidas em {@link #pingHistory} (0..15); zerada quando o IP muda. */
    public int pingHistoryCount;
    /** Handler da thread principal, usado para publicar o snapshot na UI. */
    public final Handler mainHandler = new Handler(Looper.getMainLooper());
    /** Último ping lido da saída do processo, em ms (volátil: escrito pela thread do shell); -1 se nenhum. */
    public volatile float lastPingMs = -1.0f;
    /** Janela deslizante com os últimos 15 pings em ms; -1 indica amostra perdida/ausente. */
    public final int[] pingHistory = new int[15];
    /** Runnable de amostragem ({@code s1} case 14), reagendado a cada 2000 ms na {@link #workerHandler}. */
    public final s1 sampleRunnable = new s1(14, this);

    /**
     * @param context Context usado só para obter o contexto da aplicação
     * @param gamePackageName pacote do jogo monitorado; null (ou não instalado) deixa {@link #gameUid} em -1
     * @param dnsFailureCallback callback do painel (guarda o OverlayPanelController)
     */
    public NetworkPingMonitor(Context context, String gamePackageName, OverlayDnsFailureCallback dnsFailureCallback) {
        int uid;
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        this.privilegeManager = PrivilegeManager.e(applicationContext);
        this.dnsFailureCallback = dnsFailureCallback;
        if (gamePackageName != null) {
            try {
                uid = applicationContext.getPackageManager().getApplicationInfo(gamePackageName, 0).uid;
            } catch (PackageManager.NameNotFoundException unused) {
                uid = -1;
            }
        } else {
            uid = -1;
        }
        this.gameUid = uid;
        Arrays.fill(this.pingHistory, -1);
    }

    /**
     * Formata a intensidade de sinal para exibição: o número em dBm, com o sinal de menos
     * tipográfico (U+2212) quando negativo, seguido de " dBm" (ex.: "−67 dBm").
     *
     * @param signalDbm RSSI do Wi-Fi ou dBm da célula móvel
     */
    public static String formatSignalDbm(int signalDbm) {
        String signalText;
        StringBuilder textBuilder = new StringBuilder();
        if (signalDbm < 0) {
            signalText = "\u2212" + (-signalDbm);
        } else {
            signalText = String.valueOf(signalDbm);
        }
        return pj.o(textBuilder, signalText, " dBm");
    }

    /**
     * (Re)inicia o processo de ping: fecha o processo anterior (ignorando erros) e, havendo
     * {@link #remoteIp}, marca {@link #pingSampleReady} = false e {@link #skipNextSample} = true e
     * abre {@code ping -i 2 -W 1 <ip>} pelo PrivilegeManager, com as linhas de saída tratadas por
     * {@code i1} (case 10). Sem IP, apenas deixa o processo fechado. Se a abertura falhar,
     * {@link #pingProcess} fica null.
     */
    public final void restartPingProcess() {
        ShellProcessHandle previousProcess = this.pingProcess;
        this.pingProcess = null;
        if (previousProcess != null) {
            try {
                previousProcess.close();
            } catch (Throwable unused) {
            }
        }
        if (this.remoteIp == null) {
            return;
        }
        this.pingSampleReady = false;
        this.skipNextSample = true;
        try {
            this.pingProcess = this.privilegeManager.p("ping -i 2 -W 1 " + this.remoteIp, new i1(10, this), null);
        } catch (Throwable unused2) {
            this.pingProcess = null;
        }
    }
}
