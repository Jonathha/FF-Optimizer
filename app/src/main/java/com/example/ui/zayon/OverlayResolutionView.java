package com.example.ui.zayon;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.example.R;
import java.util.Locale;
import java.util.Objects;

/*
 * Reconstructed from:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/zs0.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/ys0.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/xs0.smali
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/sk0.smali
 *   CODIGO_DESCOMPILADO/java/defpackage/zs0.java
 *
 * Floating overlay window for display resolution/DPI presets, custom dimensions,
 * validation diagnostics, confirmation dialog, and countdown preview revert bar.
 * Semantically renamed from zs0 -> OverlayResolutionView (with ys0/xs0/sk0 inlined).
 */
/**
 * Janela flutuante (overlay em tela cheia) que altera a resolução e o DPI da tela do aparelho.
 * É criada por OverlayPanelView (botão de resolução) e adicionada ao WindowManager pelo
 * OverlayPanelController, que a guarda em {@code T0}. Toda a interface é desenhada à mão em
 * Canvas (dispatchDraw/onDraw); só os três campos numéricos são Views reais (EditText).
 *
 * <p><b>Escala</b>: o desenho usa "unidades de design" (base 1280 px, ver onSizeChanged);
 * {@code uiScale = max(largura, altura) / 1280}. Os métodos toPanelX/Y, toConfirmCardX/Y e
 * toPreviewBarX/Y convertem unidades de design em pixels para cada um dos três modos.
 *
 * <p><b>screenMode</b> (alterado por setScreenMode):
 * <ul>
 *   <li>0 - painel principal 836x528 alinhado à direita: presets de aparelhos (gt0.d, 8 cartões
 *       roláveis com fling), campos largura x altura, botão de trocar L/A, prévia da proporção,
 *       linha de validação, campo de DPI com interruptor "DPI recomendado" e rodapé
 *       Restablecer / Cancelar / Guardar.</li>
 *   <li>1 - diálogo de confirmação 620x420: resolução atual x nova, 3 passos explicativos,
 *       aviso (gravidade 1), caixa "Entiendo el riesgo" e botões Cancelar / Probar 8 segundos.
 *       "Probar" só funciona com a caixa marcada.</li>
 *   <li>2 - barra de pré-visualização 560x76 no topo, com mostrador circular de 8 s e botões
 *       Revertir / Mantener. A contagem é avançada por OverlayPanelTicker (case 0), que escreve
 *       countdownSecondsLeft e dispara countdownArcTween / countdownWarnTween (vira coral nos
 *       3 s finais).</li>
 * </ul>
 *
 * <p><b>Estado</b>: targetWidth/targetHeight/manualDpi guardam o valor digitado; se
 * autoDpiEnabled, o DPI efetivo vem de baseDisplayInfo.e(largura, altura) (getEffectiveDpi).
 * Qualquer mudança passa por onResolutionInputChanged, que recalcula a validação
 * (updateValidationStatus: gravidade 0 ok, 1 aviso, 2 erro - erro desabilita Guardar), anima a
 * proporção e redesenha. O interruptor de DPI automático é persistido em "set_rec".
 *
 * <p><b>Animação</b>: cada InterpolatedFloat (xxxTween) é uma transição por tempo; onDraw/
 * dispatchDraw leem o valor com a(now) e pedem novo quadro com postInvalidateOnAnimation enquanto
 * algum tween estiver ativo (b()).
 *
 * <p><b>Cores e textos</b>: campos colorXxx são resolvidos de com.example.R.color.zy_* por resolveColor
 * (HueShiftContextWrapper); campos xxxText vêm de com.example.R.string.hd_res_* / mo_res_*; os Paints de texto
 * são recriados por rebuildPaints quando a escala muda.
 *
 * <p><b>Toque</b>: onTouchEvent usa hitTestMainPanel (modo 0: 1 fechar, 2 lista de presets,
 * 3 trocar, 4 DPI automático, 6 restablecer, 7 cancelar, 8 guardar) ou hitTestDialog (modo 1:
 * 1 caixa de risco, 2 cancelar, 3 probar; modo 2: 4 reverter, 5 mantener). A ação só dispara se
 * o alvo do ACTION_UP for igual ao do ACTION_DOWN. A aplicação real da resolução fica em
 * DisplayResolutionApplier, chamada por OverlayPanelController através de {@link OverlayResolutionBridge}.
 */
public final class OverlayResolutionView extends FrameLayout {
    public final Paint fadeMaskPaint;
    public final int colorWhite06;
    public final String keepText;
    public final Path shapePath;  // Path reutilizado no desenho
    public final int colorWhite10;
    public final String revertText;
    public final RectF tempRect;  // RectF reutilizado no desenho
    public final int colorWhite14;
    public final String customPresetSubtitleText;
    public Paint titlePaint;
    public final int colorResWhite30;
    public final String[][] confirmStepParts;  // partes dos 3 passos; índices ímpares usam stepEmphasisPaint
    public Paint warningTextPaint;
    public final int colorAccent10;
    public final InterpolatedFloat presetSelectionTween;
    public Paint sectionLabelPaint;
    public final int colorAccent16;
    public int previousPresetIndex;  // preset anterior, para a animação de saída
    public Paint presetHintPaint;
    public final int colorAccent25;
    public final InterpolatedFloat swapRotationTween;
    public Paint presetNamePaint;
    public final int colorAccent35;
    public final InterpolatedFloat ratioWidthTween;
    public Paint presetSubtitlePaint;
    public final int colorGreen;
    public final InterpolatedFloat ratioHeightTween;
    public Paint dimensionLabelPaint;
    public final int colorRed;
    public final InterpolatedFloat statusColorTween;
    public Paint unitTextPaint;
    public final int colorYellow;
    public int statusColorFrom;  // cor de origem da transição da linha de status
    public Paint aspectRatioLabelPaint;
    public final int colorWarnText;
    public int statusColorTarget;  // cor de destino da transição da linha de status
    public Paint statusTitlePaint;
    public final int colorPanelTop;
    public final InterpolatedFloat dpiBoxAlphaTween;
    public Paint statusDetailPaint;
    public final int colorPanelBottom;
    public final InterpolatedFloat dpiSwitchColorTween;
    public Paint dpiRangeHintPaint;
    public final int colorDim25;
    public final InterpolatedFloat dpiSwitchThumbTween;
    public Paint dpiToggleTitlePaint;
    public final int colorDim70;
    public final InterpolatedFloat saveDisabledTween;
    public Paint dpiToggleSubtitlePaint;
    public final int colorConfirmCardTop;
    public final InterpolatedFloat panelAlphaTween;
    public Paint keepResolutionTitlePaint;
    public final int colorConfirmCardBottom;
    public final InterpolatedFloat panelSlideTween;
    public Paint keepResolutionSubtitlePaint;
    public final int colorConfirmHexInner;
    public final InterpolatedFloat sideDimTween;
    public Paint secondaryButtonTextPaint;
    public final int colorYellow08;
    public final InterpolatedFloat riskAckTween;
    public Paint primaryButtonTextPaint;
    public final int colorYellow35;
    public final InterpolatedFloat trialButtonTween;
    public Paint confirmTitlePaint;
    public final int colorYellow70;
    public final InterpolatedFloat countdownArcTween;
    public Paint confirmSubtitlePaint;
    public final int colorPreviewBar;
    public final InterpolatedFloat countdownWarnTween;
    public final int colorAccent15;
    public final EditText widthEditText;
    public final int colorWhite04;
    public final EditText heightEditText;
    public final int colorWhite08;
    public final EditText dpiEditText;
    public Paint compareLabelPaint;
    public LinearGradient sideDimGradient;  // degradê de escurecimento lateral atrás do painel
    public final OverScroller presetScroller;  // fling da lista de presets
    public Paint currentResolutionPaint;
    public int sideDimGradientWidth;  // largura para a qual sideDimGradient foi criado (-1 = invalidar)
    public final int touchSlopPx;  // limiar de arrasto (ViewConfiguration)
    public Paint newResolutionPaint;
    public final String titleText;
    public VelocityTracker flingVelocityTracker;  // velocidade do arrasto dos presets
    public Paint stepTextPaint;
    public final String warningText;
    public float presetScrollX;  // deslocamento horizontal da lista de presets (px)
    public Paint stepEmphasisPaint;
    public final String presetLabelText;
    public float touchDownX;  // X do ACTION_DOWN
    public Paint stepNumberPaint;
    public final String presetHintText;
    public float presetScrollXAtTouchDown;  // presetScrollX no ACTION_DOWN
    public Paint confirmWarningTextPaint;
    public final String resolutionLabelText;
    public boolean isDraggingPresets;  // true após passar touchSlopPx
    public final OverlayTheme theme;  // paleta, fontes e escala do overlay
    public Paint riskAckLabelPaint;
    public final String widthLabelText;
    public int mainTouchTarget;  // alvo do ACTION_DOWN no painel (ver hitTestMainPanel)
    public float uiScale;  // px por unidade de design
    public Paint confirmCancelTextPaint;
    public final String heightLabelText;
    public EditText pendingFocusEditText;  // EditText a focar quando a janela ganhar foco (onWindowFocusChanged)
    public final gt0 baseDisplayInfo;  // resolução/DPI originais do aparelho (gt0)
    public Paint previewTitlePaint;
    public final String dpiLabelText;
    public int dialogTouchTarget;  // alvo do ACTION_DOWN nos modos 1/2 (ver hitTestDialog)
    public final OverlayResolutionBridge bridge;  // ponte para o OverlayPanelController
    public Paint previewSubtitlePaint;
    public final String dpiAutoFormatText;
    public int targetWidth;  // largura alvo (px)
    public Paint countdownNumberPaint;
    public final String dpiManualText;
    public int targetHeight;  // altura alvo (px)
    public Paint revertButtonTextPaint;
    public final String useRecommendedDpiText;
    public int manualDpi;  // DPI manual (vale quando autoDpiEnabled = false)
    public Paint keepButtonTextPaint;
    public final String keepResolutionTitleText;
    public boolean autoDpiEnabled;  // true = DPI recomendado calculado da resolução
    public final int colorAccent;
    public final String keepResolutionSubtitleText;
    public int selectedPresetIndex;  // preset selecionado (0 = personalizado)
    public final int colorIce;
    public final String resetText;
    public float swapRotationAngle;  // ângulo acumulado do ícone de trocar (+180° por toque)
    public final int colorOverlayHex;
    public final String cancelText;
    public boolean isClosing;  // true durante a animação de fechamento (bloqueia toques)
    public final int colorResHexInner;
    public final String saveText;
    public boolean isUpdatingEditTexts;  // evita realimentação do TextWatcher em atualizações por código
    public final int colorText;
    public final String confirmTitleText;
    public int screenMode;  // 0 painel, 1 confirmação, 2 prévia com contagem
    public final int colorTextHigh;
    public final String confirmSubtitleText;
    public boolean riskAcknowledged;  // caixa "Entiendo el riesgo" marcada
    public final int colorTextSoft;
    public final String currentLabelText;
    public int countdownSecondsLeft;  // segundos restantes (8..0) da prévia
    public final int colorTextDim;
    public final String newLabelText;
    public tt1 validationStatus;  // h = gravidade 0/1/2, i = título, j = detalhe
    public final int colorTextMute;
    public final String riskAckText;
    public final Paint fillPaint;
    public final int colorCoral;
    public final String trialButtonText;
    public final Paint strokePaint;
    public final int colorCoralInk;
    public final String previewTitleText;
    public final Paint iconPaint;
    public final int colorOnAccent;
    public final String previewSubtitleText;

    /**
     * TextWatcher dos três EditText (fieldIndex 0 = largura, 1 = altura, 2 = DPI). Atualiza
     * targetWidth/targetHeight/manualDpi, volta o preset para 0 (personalizado), limita o DPI
     * digitado a 800 e chama onResolutionInputChanged. Ignora mudanças feitas por código
     * (isUpdatingEditTexts).
     */
    private final class DimensionTextWatcher implements TextWatcher {
        private final int fieldIndex;

        private DimensionTextWatcher(int fieldIndex) {
            this.fieldIndex = fieldIndex;
        }

        @Override
        public void afterTextChanged(Editable editable) {
            if (OverlayResolutionView.this.isUpdatingEditTexts) {
                return;
            }
            int parsed = 0;
            try {
                parsed = Math.max(0, Integer.parseInt(editable.toString().trim()));
            } catch (NumberFormatException unused) {
            }
            if (this.fieldIndex == 0) {
                OverlayResolutionView.this.targetWidth = parsed;
                OverlayResolutionView.this.startPresetSelectionTween(0);
                OverlayResolutionView.this.selectedPresetIndex = 0;
            } else if (this.fieldIndex == 1) {
                OverlayResolutionView.this.targetHeight = parsed;
                OverlayResolutionView.this.startPresetSelectionTween(0);
                OverlayResolutionView.this.selectedPresetIndex = 0;
            } else {
                if (OverlayResolutionView.this.autoDpiEnabled) {
                    return;
                }
                int clamped = Math.min(800, parsed);
                OverlayResolutionView.this.manualDpi = clamped;
                OverlayResolutionView.this.startPresetSelectionTween(0);
                OverlayResolutionView.this.selectedPresetIndex = 0;
                if (clamped != parsed) {
                    OverlayResolutionView.this.isUpdatingEditTexts = true;
                    editable.replace(0, editable.length(), String.valueOf(clamped));
                    OverlayResolutionView.this.isUpdatingEditTexts = false;
                }
            }
            if (this.fieldIndex != 2 && OverlayResolutionView.this.autoDpiEnabled) {
                OverlayResolutionView.this.isUpdatingEditTexts = true;
                setEditTextNumber(OverlayResolutionView.this.dpiEditText, OverlayResolutionView.this.getEffectiveDpi());
                OverlayResolutionView.this.isUpdatingEditTexts = false;
            }
            OverlayResolutionView.this.onResolutionInputChanged();
        }

        @Override
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }

    public OverlayResolutionView(OverlayTheme theme, final gt0 baseInfo, int[] currentMetrics, final boolean autoDpi, OverlayResolutionBridge bridge) {
        super(theme.a);
        Context context = theme.a;
        this.autoDpiEnabled = true;
        this.selectedPresetIndex = 0;
        this.screenMode = 0;
        this.countdownSecondsLeft = 8;
        this.fillPaint = new Paint(1);
        Paint strokePaint = new Paint(1);
        this.strokePaint = strokePaint;
        this.iconPaint = new Paint(1);
        Paint maskPaint = new Paint(1);
        this.fadeMaskPaint = maskPaint;
        this.shapePath = new Path();
        this.tempRect = new RectF();
        this.sideDimGradientWidth = -1;
        PathInterpolator pathInterpolator = AnimInterpolators.h;
        this.presetSelectionTween = new InterpolatedFloat(200, pathInterpolator, 1.0f);
        this.previousPresetIndex = -1;
        PathInterpolator pathInterpolator2 = AnimInterpolators.a;
        this.swapRotationTween = new InterpolatedFloat(350, pathInterpolator2, 0.0f);
        InterpolatedFloat ratioWTween = new InterpolatedFloat(300, pathInterpolator2, 0.0f);
        this.ratioWidthTween = ratioWTween;
        InterpolatedFloat ratioHTween = new InterpolatedFloat(300, pathInterpolator2, 0.0f);
        this.ratioHeightTween = ratioHTween;
        this.statusColorTween = new InterpolatedFloat(200, pathInterpolator, 1.0f);
        InterpolatedFloat dpiBoxAlpha = new InterpolatedFloat(250, pathInterpolator, 0.55f);
        this.dpiBoxAlphaTween = dpiBoxAlpha;
        InterpolatedFloat switchColorTween = new InterpolatedFloat(250, pathInterpolator, 1.0f);
        this.dpiSwitchColorTween = switchColorTween;
        InterpolatedFloat switchThumbTween = new InterpolatedFloat(300, AnimInterpolators.b, 1.0f);
        this.dpiSwitchThumbTween = switchThumbTween;
        InterpolatedFloat saveDisableTween = new InterpolatedFloat(200, pathInterpolator, 0.0f);
        this.saveDisabledTween = saveDisableTween;
        this.panelAlphaTween = new InterpolatedFloat(250, pathInterpolator, 1.0f);
        this.panelSlideTween = new InterpolatedFloat(300, pathInterpolator2, 0.0f);
        this.sideDimTween = new InterpolatedFloat(300, pathInterpolator, 1.0f);
        this.riskAckTween = new InterpolatedFloat(200, pathInterpolator, 0.0f);
        this.trialButtonTween = new InterpolatedFloat(200, pathInterpolator, 0.0f);
        this.countdownArcTween = new InterpolatedFloat(1000, new LinearInterpolator(), 0.0f);
        this.countdownWarnTween = new InterpolatedFloat(300, pathInterpolator, 0.0f);
        this.mainTouchTarget = 0;
        this.dialogTouchTarget = 0;
        this.theme = theme;
        float scale = theme.e;
        this.uiScale = scale <= 0.0f ? 1.0f : scale;
        this.baseDisplayInfo = baseInfo;
        this.bridge = bridge;
        setWillNotDraw(false);
        setClipChildren(false);
        strokePaint.setStyle(Paint.Style.STROKE);
        maskPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.presetScroller = new OverScroller(context);
        this.touchSlopPx = ViewConfiguration.get(context).getScaledTouchSlop();

        this.colorAccent = resolveColor(com.example.R.color.zy_accent);
        this.colorIce = resolveColor(com.example.R.color.zy_ice);
        this.colorOverlayHex = resolveColor(com.example.R.color.zy_ov_hex);
        this.colorResHexInner = resolveColor(com.example.R.color.zy_res_hex_in);
        this.colorText = resolveColor(com.example.R.color.zy_text);
        this.colorTextHigh = resolveColor(com.example.R.color.zy_text_hi);
        this.colorTextSoft = resolveColor(com.example.R.color.zy_text_soft);
        this.colorTextDim = resolveColor(com.example.R.color.zy_text_dim);
        this.colorTextMute = resolveColor(com.example.R.color.zy_text_mute);
        this.colorCoral = resolveColor(com.example.R.color.zy_ov_coral);
        this.colorCoralInk = resolveColor(com.example.R.color.zy_ov_coral_ink);
        this.colorOnAccent = resolveColor(com.example.R.color.zy_on_accent);
        this.colorWhite06 = resolveColor(com.example.R.color.zy_white_06);
        this.colorWhite10 = resolveColor(com.example.R.color.zy_white_10);
        this.colorWhite14 = resolveColor(com.example.R.color.zy_white_14);
        this.colorResWhite30 = resolveColor(com.example.R.color.zy_res_white_30);
        this.colorAccent10 = resolveColor(com.example.R.color.zy_accent_10);
        this.colorAccent16 = resolveColor(com.example.R.color.zy_accent_16);
        this.colorAccent25 = resolveColor(com.example.R.color.zy_accent_25);
        this.colorAccent35 = resolveColor(com.example.R.color.zy_accent_35);
        int greenColor = resolveColor(com.example.R.color.zy_ov_green);
        this.colorGreen = greenColor;
        int redColor = resolveColor(com.example.R.color.zy_ov_red);
        this.colorRed = redColor;
        int yellowColor = resolveColor(com.example.R.color.zy_res_yellow);
        this.colorYellow = yellowColor;
        this.colorWarnText = resolveColor(com.example.R.color.zy_res_warn_text);
        this.colorPanelTop = resolveColor(com.example.R.color.zy_rec_panel_0);
        this.colorPanelBottom = resolveColor(com.example.R.color.zy_res_panel_1);
        this.colorDim25 = resolveColor(com.example.R.color.zy_res_dim_25);
        this.colorDim70 = resolveColor(com.example.R.color.zy_res_dim_70);
        this.colorConfirmCardTop = resolveColor(com.example.R.color.zy_res_cf_0);
        this.colorConfirmCardBottom = resolveColor(com.example.R.color.zy_res_cf_1);
        this.colorConfirmHexInner = resolveColor(com.example.R.color.zy_res_cf_hex_in);
        this.colorYellow08 = resolveColor(com.example.R.color.zy_res_yellow_08);
        this.colorYellow35 = resolveColor(com.example.R.color.zy_res_yellow_35);
        this.colorYellow70 = resolveColor(com.example.R.color.zy_res_yellow_70);
        this.colorPreviewBar = resolveColor(com.example.R.color.zy_res_bar);
        this.colorAccent15 = resolveColor(com.example.R.color.zy_accent_15);
        this.colorWhite04 = resolveColor(com.example.R.color.zy_white_04);
        this.colorWhite08 = resolveColor(com.example.R.color.zy_white_08);

        rebuildPaints();
        Context ctx = getContext();
        this.titleText = ctx.getString(com.example.R.string.hd_res_title);
        this.warningText = ctx.getString(com.example.R.string.hd_res_warn);
        this.presetLabelText = ctx.getString(com.example.R.string.hd_res_preset_label);
        this.presetHintText = ctx.getString(com.example.R.string.hd_res_preset_hint);
        this.resolutionLabelText = ctx.getString(com.example.R.string.hd_res_resolution);
        this.widthLabelText = ctx.getString(com.example.R.string.hd_res_width);
        this.heightLabelText = ctx.getString(com.example.R.string.hd_res_height);
        this.dpiLabelText = ctx.getString(com.example.R.string.hd_res_dpi_label);
        this.dpiAutoFormatText = ctx.getString(com.example.R.string.hd_res_dpi_auto);
        this.dpiManualText = ctx.getString(com.example.R.string.hd_res_dpi_manual);
        this.useRecommendedDpiText = ctx.getString(com.example.R.string.hd_res_use_rec);
        this.keepResolutionTitleText = ctx.getString(com.example.R.string.hd_res_stays_title);
        this.keepResolutionSubtitleText = ctx.getString(com.example.R.string.hd_res_stays_sub);
        this.resetText = ctx.getString(com.example.R.string.hd_res_reset);
        this.cancelText = ctx.getString(com.example.R.string.hd_res_cancel);
        this.saveText = ctx.getString(com.example.R.string.hd_res_save);
        this.confirmTitleText = ctx.getString(com.example.R.string.hd_res_cf_title_change);
        this.confirmSubtitleText = ctx.getString(com.example.R.string.hd_res_cf_sub);
        this.currentLabelText = ctx.getString(com.example.R.string.hd_res_now);
        this.newLabelText = ctx.getString(com.example.R.string.hd_res_new);
        this.riskAckText = ctx.getString(com.example.R.string.hd_res_ack);
        this.trialButtonText = ctx.getString(com.example.R.string.hd_res_try);
        this.previewTitleText = ctx.getString(com.example.R.string.hd_res_pv_title);
        this.previewSubtitleText = ctx.getString(com.example.R.string.hd_res_pv_sub);
        this.keepText = ctx.getString(com.example.R.string.hd_res_keep);
        this.revertText = ctx.getString(com.example.R.string.hd_res_revert);
        this.customPresetSubtitleText = ctx.getString(com.example.R.string.mo_res_preset_custom_sub);
        this.confirmStepParts = new String[][]{
            new String[]{ctx.getString(com.example.R.string.hd_res_step1a), ctx.getString(com.example.R.string.hd_res_step1b), "."},
            new String[]{ctx.getString(com.example.R.string.hd_res_step2a), this.keepText, ctx.getString(com.example.R.string.hd_res_step2c), this.revertText, "."},
            new String[]{ctx.getString(com.example.R.string.hd_res_step3a), ctx.getString(com.example.R.string.hd_res_step3b), ctx.getString(com.example.R.string.hd_res_step3c)}
        };

        this.targetWidth = baseInfo.a;
        this.targetHeight = baseInfo.b;
        this.manualDpi = baseInfo.c;
        this.autoDpiEnabled = autoDpi;
        if (currentMetrics != null) {
            this.targetWidth = currentMetrics[0];
            this.targetHeight = currentMetrics[1];
            this.manualDpi = currentMetrics[2];
        }
        float switchInit = autoDpi ? 1.0f : 0.0f;
        switchColorTween.e = switchInit;
        switchColorTween.d = switchInit;
        switchThumbTween.e = switchInit;
        switchThumbTween.d = switchInit;

        EditText widthEdit = createNumericEditText(5);
        this.widthEditText = widthEdit;
        EditText heightEdit = createNumericEditText(5);
        this.heightEditText = heightEdit;
        EditText dpiEdit = createNumericEditText(4);
        this.dpiEditText = dpiEdit;
        addView(widthEdit);
        addView(heightEdit);
        addView(dpiEdit);
        syncEditTextsFromState();

        float initRatioW = computeRatioPreviewWidth();
        ratioWTween.e = initRatioW;
        ratioWTween.d = initRatioW;
        float initRatioH = computeRatioPreviewHeight();
        ratioHTween.e = initRatioH;
        ratioHTween.d = initRatioH;

        updateValidationStatus();
        int severity = this.validationStatus.h;
        int initStatusColor;
        if (severity == 0) {
            initStatusColor = greenColor;
        } else if (severity == 1) {
            initStatusColor = yellowColor;
        } else {
            initStatusColor = redColor;
        }
        this.statusColorTarget = initStatusColor;
        this.statusColorFrom = initStatusColor;
        float saveDisableInit = severity == 2 ? 1.0f : 0.0f;
        saveDisableTween.d = saveDisableInit;
        saveDisableTween.e = saveDisableInit;

        float dpiAlphaInit = autoDpi ? 0.55f : 1.0f;
        dpiBoxAlpha.e = dpiAlphaInit;
        dpiBoxAlpha.d = dpiAlphaInit;
        dpiEdit.setAlpha(dpiAlphaInit);
        dpiEdit.setEnabled(!autoDpi);

        widthEdit.addTextChangedListener(new DimensionTextWatcher(0));
        heightEdit.addTextChangedListener(new DimensionTextWatcher(1));
        dpiEdit.addTextChangedListener(new DimensionTextWatcher(2));
        dpiEdit.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View view, boolean hasFocus) {
                if (hasFocus || autoDpi) {
                    return;
                }
                OverlayResolutionView.this.manualDpi = Math.min(800, Math.max(Math.min(380, baseInfo.c), OverlayResolutionView.this.manualDpi));
                OverlayResolutionView.this.syncEditTextsFromState();
                OverlayResolutionView.this.onResolutionInputChanged();
            }
        });
        setAlpha(0.0f);
        animate().alpha(1.0f).setDuration(120L).setInterpolator(pathInterpolator).start();
    }

    /** Aplica alpha e translationX ao EditText só quando mudam; fica INVISIBLE com alpha ~0. */
    public static void applyEditTextAlphaAndOffset(EditText editText, float alpha, float translationX) {
        if (Math.abs(editText.getAlpha() - alpha) > 0.001f) {
            editText.setAlpha(alpha);
        }
        if (Math.abs(editText.getTranslationX() - translationX) > 0.5f) {
            editText.setTranslationX(translationX);
        }
        int visibility = alpha <= 0.001f ? 4 : 0;
        if (editText.getVisibility() != visibility) {
            editText.setVisibility(visibility);
        }
    }

    /** Escreve o número no EditText se o texto diferir; mantém o cursor no fim se tiver foco. */
    public static void setEditTextNumber(EditText editText, int value) {
        String text = String.valueOf(value);
        if (text.contentEquals(editText.getText())) {
            return;
        }
        editText.setText(text);
        if (editText.hasFocus()) {
            editText.setSelection(text.length());
        }
    }

    /** Desenha texto em x com a linha de base calculada para centralizar em centerY. isNumericText escolhe a métrica de dígitos. */
    public static void drawTextCenteredVertically(Canvas canvas, Paint paint, boolean isNumericText, String text, float x, float centerY) {
        OverlayTheme.d(canvas, paint, text, x, OverlayTheme.c(paint, isNumericText, pj.d(paint, isNumericText, 2.0f, centerY)));
    }

    /** Corta o texto com "…" para caber em maxWidth. */
    public static String ellipsizeToWidth(Paint paint, String text, float maxWidth) {
        return paint.measureText(text) <= maxWidth ? text : text.substring(0, paint.breakText(text, true, Math.max(0.0f, maxWidth - paint.measureText("…")), null)).concat("…");
    }

    /** Teste de ponto dentro do retângulo (left, top, width, height). */
    public static boolean isPointInRect(float x, float y, float left, float top, float width, float height) {
        return x >= left && x <= left + width && y >= top && y <= top + height;
    }

    /** Linha de base do texto dentro de uma linha de altura lineHeight começando em top (métrica de dígitos ou de texto). */
    public static float computeTextBaselineY(Paint paint, boolean isNumericText, float top, float lineHeight) {
        float textSize = paint.getTextSize();
        return ((lineHeight - ((isNumericText ? 1.0f : 1.3f) * textSize)) / 2.0f) + top + ((isNumericText ? 0.79f : 0.992f) * textSize);
    }

    /** Monta em path um retângulo com os quatro cantos cortados em chanfro. */
    public static void buildChamferedRectPath(Path path, float left, float top, float width, float height, float chamfer) {
        path.reset();
        float leftInset = left + chamfer;
        path.moveTo(leftInset, top);
        float right = width + left;
        float rightInset = right - chamfer;
        path.lineTo(rightInset, top);
        float topInset = top + chamfer;
        path.lineTo(right, topInset);
        float bottom = top + height;
        float bottomInset = bottom - chamfer;
        path.lineTo(right, bottomInset);
        path.lineTo(rightInset, bottom);
        path.lineTo(leftInset, bottom);
        path.lineTo(left, bottomInset);
        path.lineTo(left, topInset);
        path.close();
    }

    /** Hit-test dos modos 1 e 2: modo 1 -> 1 caixa de risco, 2 cancelar, 3 probar; modo 2 -> 4 reverter, 5 mantener; 0 = nada. */
    public final int hitTestDialog(float rawX, float rawY) {
        int mode = this.screenMode;
        if (mode != 1) {
            if (mode != 2) {
                return 0;
            }
            float width = getWidth();
            float scale = this.uiScale;
            float barX = (rawX - ((width - (560.0f * scale)) / 2.0f)) / scale;
            float barY = (rawY / scale) - 20.0f;
            if (isPointInRect(barX, barY, 270.0f, 16.0f, 124.0f, 44.0f)) {
                return 4;
            }
            return isPointInRect(barX, barY, 408.0f, 16.0f, 140.0f, 44.0f) ? 5 : 0;
        }
        float width2 = getWidth();
        float scale2 = this.uiScale;
        float cardX = (rawX - ((width2 - (620.0f * scale2)) / 2.0f)) / scale2;
        float height = getHeight();
        float scale3 = this.uiScale;
        float cardY = (rawY - ((height - (420.0f * scale3)) / 2.0f)) / scale3;
        if (isPointInRect(cardX, cardY, 30.0f, 348.0f, 246.0f, 46.0f)) {
            return 1;
        }
        if (isPointInRect(cardX, cardY, 288.0f, 348.0f, 120.0f, 46.0f)) {
            return 2;
        }
        return isPointInRect(cardX, cardY, 420.0f, 348.0f, 170.0f, 46.0f) ? 3 : 0;
    }

    /** Caminho do botão inclinado (paralelogramo) do rodapé do painel principal (y 452..500). */
    public final void buildFooterButtonPath(Path path, float left, float width, float skew, float inset) {
        float startX = toPanelX(left + inset);
        float topY = toPanelY(452.0f + inset);
        float endX = toPanelX((left + width) - inset);
        float bottomY = toPanelY(500.0f - inset);
        path.reset();
        path.moveTo((this.uiScale * skew) + startX, topY);
        path.lineTo(endX, topY);
        path.lineTo(endX - (skew * this.uiScale), bottomY);
        path.lineTo(startX, bottomY);
        path.close();
    }

    /** Altura (mín. 10, máx. 36) do retângulo de prévia da proporção. */
    public final float computeRatioPreviewHeight() {
        return Math.max(10, Math.round((this.targetHeight / Math.max(Math.max(this.targetWidth, this.targetHeight), 1)) * 36.0f));
    }

    /** Largura (mín. 10, máx. 36) do retângulo de prévia da proporção. */
    public final float computeRatioPreviewWidth() {
        return Math.max(10, Math.round((this.targetWidth / Math.max(Math.max(this.targetWidth, this.targetHeight), 1)) * 36.0f));
    }

    /** Valida largura/altura/DPI contra o aparelho e grava em validationStatus (gravidade 0 ok, 1 aviso, 2 erro). */
    public final void updateValidationStatus() {
        tt1 status;
        Context context = getContext();
        int width = this.targetWidth;
        int height = this.targetHeight;
        int dpi = getEffectiveDpi();
        gt0 baseInfo = this.baseDisplayInfo;
        int baseDpi = baseInfo.c;
        int minDim = Math.min(width, height);
        int maxDim = Math.max(width, height);
        float ratio = maxDim / Math.max(1, minDim);
        int baseW = baseInfo.a;
        int baseH = baseInfo.b;
        float areaScale = (width * height) / ((float) (baseW * baseH));
        int recDpi = baseInfo.e(width, height);

        if (width == 0 || height == 0) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_incomplete_title), 2, context.getString(com.example.R.string.mo_res_st_incomplete_msg));
        } else if (minDim < 480 || maxDim > 4320) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_unsafe_title), 2, context.getString(com.example.R.string.mo_res_st_size_msg));
        } else if (ratio > 2.8f) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_unsafe_title), 2, context.getString(com.example.R.string.mo_res_st_ratio_long_msg, gt0.c(ratio)));
        } else if (dpi < Math.min(380, baseDpi) || dpi > 800) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_dpi_range_title), 2, context.getString(com.example.R.string.mo_res_st_dpi_range_msg, Integer.valueOf(Math.min(380, baseDpi))));
        } else if (areaScale > 2.4f) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_heavy_title), 1, context.getString(com.example.R.string.mo_res_st_heavy_msg, String.format(Locale.US, "%.1f", Float.valueOf(areaScale))));
        } else if (areaScale < 0.45f) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_small_title), 1, context.getString(com.example.R.string.mo_res_st_small_msg));
        } else if (Math.abs(ratio - (baseH / ((float) Math.max(1, baseW)))) > 0.4f) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_ratio_diff_title), 1, context.getString(com.example.R.string.mo_res_st_ratio_diff_msg, gt0.c(ratio), gt0.c(baseH / ((float) Math.max(1, baseW)))));
        } else if (Math.abs(dpi - recDpi) / ((float) recDpi) > 0.35f) {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_dpi_odd_title), 1, context.getString(com.example.R.string.mo_res_st_dpi_odd_msg, Integer.valueOf(recDpi)));
        } else {
            status = new tt1(context.getString(com.example.R.string.mo_res_st_ok_title), 0, context.getString(com.example.R.string.mo_res_st_ok_msg));
        }
        this.validationStatus = status;
    }

    /** Troca entre painel (0), confirmação (1) e prévia com contagem (2), animando alpha/deslocamento dos painéis. */
    public final void setScreenMode(int mode) {
        long now = SystemClock.uptimeMillis();
        this.screenMode = mode;
        float mainAlpha;
        if (mode == 0) {
            mainAlpha = 1.0f;
        } else {
            mainAlpha = mode == 1 ? 0.35f : 0.0f;
        }
        this.panelAlphaTween.c(mainAlpha, now);
        this.panelSlideTween.c(mode == 2 ? 40.0f : 0.0f, now);
        this.sideDimTween.c(mode == 2 ? 0.0f : 1.0f, now);
        if (mode != 2) {
            this.countdownSecondsLeft = 8;
            InterpolatedFloat arcTween = this.countdownArcTween;
            arcTween.e = 0.0f;
            arcTween.d = 0.0f;
            arcTween.f = -1L;
            InterpolatedFloat warnTween = this.countdownWarnTween;
            warnTween.e = 0.0f;
            warnTween.d = 0.0f;
            warnTween.f = -1L;
        }
        invalidate();
    }

    /** Liga/desliga o DPI automático e anima o interruptor e o campo de DPI. Ao desligar, parte do DPI recomendado. */
    public final void setAutoDpi(boolean autoDpi) {
        long now = SystemClock.uptimeMillis();
        if (!autoDpi) {
            this.manualDpi = this.baseDisplayInfo.e(this.targetWidth, this.targetHeight);
        }
        this.autoDpiEnabled = autoDpi;
        EditText dpiEdit = this.dpiEditText;
        if (autoDpi && dpiEdit.hasFocus()) {
            dismissKeyboardAndClearFocus();
        }
        dpiEdit.setEnabled(!autoDpi);
        this.dpiSwitchColorTween.c(autoDpi ? 1.0f : 0.0f, now);
        this.dpiSwitchThumbTween.c(autoDpi ? 1.0f : 0.0f, now);
        this.dpiBoxAlphaTween.c(autoDpi ? 0.55f : 1.0f, now);
    }

    /** Reinicia a animação de seleção do preset quando o índice muda (guarda o anterior em previousPresetIndex). */
    public final void startPresetSelectionTween(int presetIndex) {
        int prev = this.selectedPresetIndex;
        if (presetIndex != prev) {
            this.previousPresetIndex = prev;
            InterpolatedFloat tween = this.presetSelectionTween;
            tween.d = 0.0f;
            tween.e = 1.0f;
            tween.f = SystemClock.uptimeMillis();
        }
    }

    /** Tamanho do texto e cursor (API 29+) dos EditText, proporcionais a uiScale. */
    public final void styleEditText(EditText editText) {
        editText.setTextSize(0, this.uiScale * 22.0f);
        if (Build.VERSION.SDK_INT >= 29) {
            GradientDrawable cursor = new GradientDrawable();
            cursor.setColor(this.colorText);
            cursor.setSize(Math.max(1, Math.round(this.uiScale)), Math.round(this.uiScale * 22.0f));
            editText.setTextCursorDrawable(cursor);
        }
    }

    /** Copia largura, altura e DPI efetivo para os EditText sem disparar o TextWatcher. */
    public final void syncEditTextsFromState() {
        this.isUpdatingEditTexts = true;
        setEditTextNumber(this.widthEditText, this.targetWidth);
        setEditTextNumber(this.heightEditText, this.targetHeight);
        setEditTextNumber(this.dpiEditText, getEffectiveDpi());
        this.isUpdatingEditTexts = false;
    }

    /** X em pixels de uma coordenada da barra de pré-visualização (560 unidades, centrada). */
    public final float toPreviewBarX(float x) {
        float width = getWidth();
        float scale = this.uiScale;
        return (x * scale) + pj.b(scale, 560.0f, width, 2.0f);
    }

    /** Y em pixels de uma coordenada da barra de pré-visualização (deslocada 20 unidades do topo). */
    public final float toPreviewBarY(float y) {
        return (y + 20.0f) * this.uiScale;
    }

    /** X em pixels de uma coordenada do cartão de confirmação (620 unidades, centrado). */
    public final float toConfirmCardX(float x) {
        float width = getWidth();
        float scale = this.uiScale;
        return (x * scale) + pj.b(scale, 620.0f, width, 2.0f);
    }

    /** Y em pixels de uma coordenada do cartão de confirmação (420 unidades, centrado). */
    public final float toConfirmCardY(float y) {
        float height = getHeight();
        float scale = this.uiScale;
        return (y * scale) + pj.b(scale, 420.0f, height, 2.0f);
    }

    @Override
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        long now = SystemClock.uptimeMillis();
        int mode = this.screenMode;
        Paint fillPaint = this.fillPaint;
        Paint strokePaint = this.strokePaint;
        RectF rectF = this.tempRect;
        Path path = this.shapePath;
        Paint iconPaint = this.iconPaint;
        int accent = this.colorAccent;
        int onAccent = this.colorOnAccent;

        if (mode == 1) {
            tt1 status = this.validationStatus;
            boolean isWarn = status.h == 1;
            int yellow = this.colorYellow;
            int headerAccent = isWarn ? yellow : accent;
            canvas.drawColor(this.colorDim70);

            float cardX = toConfirmCardX(0.0f);
            float cardY = toConfirmCardY(0.0f);
            float scale = this.uiScale;
            buildChamferedRectPath(path, cardX, cardY, scale * 620.0f, scale * 420.0f, scale * 20.0f);
            fillPaint.setShader(new LinearGradient(0.0f, toConfirmCardY(0.0f), 0.0f, toConfirmCardY(420.0f), this.colorConfirmCardTop, this.colorConfirmCardBottom, Shader.TileMode.CLAMP));
            canvas.drawPath(path, fillPaint);
            fillPaint.setShader(null);

            float inset = this.uiScale * 0.75f;
            float scale2 = this.uiScale;
            float twiceInset = inset * 2.0f;
            buildChamferedRectPath(path, toConfirmCardX(0.0f) + inset, toConfirmCardY(0.0f) + inset, (620.0f * scale2) - twiceInset, (scale2 * 420.0f) - twiceInset, (scale2 * 20.0f) - (inset * 0.6f));
            strokePaint.setColor(isWarn ? this.colorYellow70 : accent);
            strokePaint.setStrokeWidth(this.uiScale * 1.5f);
            canvas.drawPath(path, strokePaint);

            float hexX = toConfirmCardX(30.0f);
            float hexY = toConfirmCardY(26.125f);
            float scale3 = this.uiScale;
            OverlayTheme.h(path, hexX, hexY, scale3 * 50.0f, scale3 * 44.0f);
            fillPaint.setColor(headerAccent);
            canvas.drawPath(path, fillPaint);

            float hexInset = this.uiScale * 1.5f;
            float scale4 = this.uiScale;
            float hexDouble = hexInset * 2.0f;
            OverlayTheme.h(path, toConfirmCardX(30.0f) + hexInset, toConfirmCardY(26.125f) + hexInset, (50.0f * scale4) - hexDouble, (scale4 * 44.0f) - hexDouble);
            fillPaint.setColor(this.colorConfirmHexInner);
            canvas.drawPath(path, fillPaint);

            iconPaint.setColor(headerAccent);
            OverlayTheme.i(canvas, isWarn ? "warning" : "aspect_ratio", toConfirmCardX(55.0f), toConfirmCardY(48.125f), this.uiScale * 22.0f, iconPaint);
            OverlayTheme.d(canvas, this.confirmTitlePaint, this.confirmTitleText, toConfirmCardX(94.0f), pj.c(this.confirmTitlePaint, 0.992f, toConfirmCardY(26.0f)));
            OverlayTheme.d(canvas, this.confirmSubtitlePaint, this.confirmSubtitleText, toConfirmCardX(94.0f), pj.c(this.confirmSubtitlePaint, 0.992f, toConfirmCardY(54.0f)));

            rectF.set(toConfirmCardX(30.0f), toConfirmCardY(88.25f), toConfirmCardX(590.0f), toConfirmCardY(149.25f));
            fillPaint.setColor(this.colorWhite04);
            float cmpBoxRadius = this.uiScale * 12.0f;
            canvas.drawRoundRect(rectF, cmpBoxRadius, cmpBoxRadius, fillPaint);
            float cmpBoxHalfStroke = this.uiScale * 0.5f;
            rectF.inset(cmpBoxHalfStroke, cmpBoxHalfStroke);
            strokePaint.setColor(this.colorWhite08);
            strokePaint.setStrokeWidth(this.uiScale);
            float cmpBoxInnerRadius = this.uiScale * 11.5f;
            canvas.drawRoundRect(rectF, cmpBoxInnerRadius, cmpBoxInnerRadius, strokePaint);

            OverlayTheme.d(canvas, this.compareLabelPaint, this.currentLabelText, toConfirmCardX(47.0f), pj.c(this.compareLabelPaint, 0.992f, toConfirmCardY(101.25f)));
            OverlayTheme.d(canvas, this.currentResolutionPaint, this.bridge.a(), toConfirmCardX(47.0f), OverlayTheme.c(this.currentResolutionPaint, true, toConfirmCardY(116.25f)));
            OverlayTheme.d(canvas, this.compareLabelPaint, this.newLabelText, toConfirmCardX(573.0f) - this.compareLabelPaint.measureText(this.newLabelText), pj.c(this.compareLabelPaint, 0.992f, toConfirmCardY(101.25f)));
            String targetText = formatTargetResolution();
            OverlayTheme.d(canvas, this.newResolutionPaint, targetText, toConfirmCardX(573.0f) - this.newResolutionPaint.measureText(targetText), OverlayTheme.c(this.newResolutionPaint, true, toConfirmCardY(116.25f)));
            iconPaint.setColor(accent);
            OverlayTheme.i(canvas, "arrow_forward", toConfirmCardX(310.0f), toConfirmCardY(118.75f), this.uiScale * 22.0f, iconPaint);

            for (int row = 0; row < 3; row++) {
                float rowY = (row * 27.5f) + 163.25f;
                String stepNum = String.valueOf(row + 1);
                OverlayTheme.d(canvas, this.stepNumberPaint, stepNum, toConfirmCardX(30.0f), computeTextBaselineY(this.stepNumberPaint, true, toConfirmCardY(rowY), this.uiScale * 19.5f));
                float curX = (this.uiScale * 10.0f) + this.stepNumberPaint.measureText(stepNum) + toConfirmCardX(30.0f);
                String[] parts = this.confirmStepParts[row];
                for (int col = 0; col < parts.length; col++) {
                    Paint partPaint = col % 2 == 1 ? this.stepEmphasisPaint : this.stepTextPaint;
                    OverlayTheme.d(canvas, partPaint, parts[col], curX, computeTextBaselineY(partPaint, false, toConfirmCardY(rowY), this.uiScale * 19.5f));
                    curX += partPaint.measureText(parts[col]);
                }
            }

            if (isWarn) {
                rectF.set(toConfirmCardX(30.0f), toConfirmCardY(249.75f), toConfirmCardX(590.0f), toConfirmCardY(285.75f));
                fillPaint.setColor(this.colorYellow08);
                float warnBoxRadius = this.uiScale * 10.0f;
                canvas.drawRoundRect(rectF, warnBoxRadius, warnBoxRadius, fillPaint);
                float warnInset = this.uiScale * 0.5f;
                rectF.inset(warnInset, warnInset);
                strokePaint.setColor(this.colorYellow35);
                strokePaint.setStrokeWidth(this.uiScale);
                float warnBoxInnerRadius = this.uiScale * 9.5f;
                canvas.drawRoundRect(rectF, warnBoxInnerRadius, warnBoxInnerRadius, strokePaint);
                float warnMidY = toConfirmCardY(267.75f);
                iconPaint.setColor(yellow);
                OverlayTheme.i(canvas, "warning", toConfirmCardX(52.0f), warnMidY, this.uiScale * 18.0f, iconPaint);
                float warnTextX = toConfirmCardX(69.0f);
                drawTextCenteredVertically(canvas, this.confirmWarningTextPaint, false, ellipsizeToWidth(this.confirmWarningTextPaint, (String) status.j, toConfirmCardX(577.0f) - warnTextX), warnTextX, warnMidY);
            }

            InterpolatedFloat ackTween = this.riskAckTween;
            float ackProgress = ackTween.a(now);
            rectF.set(toConfirmCardX(30.0f), toConfirmCardY(360.0f), toConfirmCardX(52.0f), toConfirmCardY(382.0f));
            fillPaint.setColor(hd.n(ackProgress, accent & 16777215, accent));
            float cbRadius = this.uiScale * 5.0f;
            canvas.drawRoundRect(rectF, cbRadius, cbRadius, fillPaint);
            float cbInset = this.uiScale * 0.75f;
            rectF.inset(cbInset, cbInset);
            strokePaint.setColor(hd.n(ackProgress, this.colorResWhite30, accent));
            strokePaint.setStrokeWidth(this.uiScale * 1.5f);
            float cbInnerRadius = this.uiScale * 4.25f;
            canvas.drawRoundRect(rectF, cbInnerRadius, cbInnerRadius, strokePaint);
            if (this.riskAcknowledged) {
                iconPaint.setColor(onAccent);
                OverlayTheme.i(canvas, "check", toConfirmCardX(41.0f), toConfirmCardY(371.0f), this.uiScale * 16.0f, iconPaint);
            }
            drawTextCenteredVertically(canvas, this.riskAckLabelPaint, false, this.riskAckText, toConfirmCardX(62.0f), toConfirmCardY(371.0f));

            buildConfirmButtonPath(288.0f, 120.0f, 12.0f, 0.0f);
            fillPaint.setColor(this.colorWhite14);
            canvas.drawPath(path, fillPaint);
            buildConfirmButtonPath(288.0f, 120.0f, 11.0f, 1.5f);
            fillPaint.setColor(this.colorOverlayHex);
            canvas.drawPath(path, fillPaint);
            drawTextCenteredVertically(canvas, this.confirmCancelTextPaint, false, this.cancelText, toConfirmCardX(348.0f) - (this.confirmCancelTextPaint.measureText(this.cancelText) / 2.0f), toConfirmCardY(371.0f));

            InterpolatedFloat tryTween = this.trialButtonTween;
            int trySave = canvas.saveLayerAlpha(toConfirmCardX(420.0f) - 1.0f, toConfirmCardY(348.0f) - 1.0f, toConfirmCardX(590.0f) + 1.0f, toConfirmCardY(394.0f) + 1.0f, Math.round(((tryTween.a(now) * 0.6f) + 0.4f) * 255.0f));
            buildConfirmButtonPath(420.0f, 170.0f, 12.0f, 0.0f);
            fillPaint.setColor(accent);
            canvas.drawPath(path, fillPaint);
            float iconSize = this.uiScale * 18.0f;
            float iconGap = this.uiScale * 6.0f;
            float tryStartX = toConfirmCardX(505.0f) - (((iconSize + iconGap) + this.primaryButtonTextPaint.measureText(this.trialButtonText)) / 2.0f);
            iconPaint.setColor(onAccent);
            OverlayTheme.i(canvas, "timer", (iconSize / 2.0f) + tryStartX, toConfirmCardY(371.0f), iconSize, iconPaint);
            drawTextCenteredVertically(canvas, this.primaryButtonTextPaint, false, this.trialButtonText, tryStartX + iconSize + iconGap, toConfirmCardY(371.0f));
            canvas.restoreToCount(trySave);
            if (!ackTween.b() && !tryTween.b()) {
                return;
            }
        } else {
            if (mode != 2) {
                return;
            }
            float barX = toPreviewBarX(0.0f);
            float barY = toPreviewBarY(0.0f);
            float scale = this.uiScale;
            buildChamferedRectPath(path, barX, barY, scale * 560.0f, scale * 76.0f, scale * 14.0f);
            fillPaint.setColor(this.colorPreviewBar);
            canvas.drawPath(path, fillPaint);

            float barInset = this.uiScale * 0.75f;
            float scale2 = this.uiScale;
            float barDoubleInset = barInset * 2.0f;
            buildChamferedRectPath(path, toPreviewBarX(0.0f) + barInset, toPreviewBarY(0.0f) + barInset, (560.0f * scale2) - barDoubleInset, (76.0f * scale2) - barDoubleInset, (scale2 * 14.0f) - (barInset * 0.6f));
            strokePaint.setColor(accent);
            strokePaint.setStrokeWidth(this.uiScale * 1.5f);
            canvas.drawPath(path, strokePaint);

            float dialY = toPreviewBarY(38.0f);
            float dialX = toPreviewBarX(39.0f);
            InterpolatedFloat warnColorTween = this.countdownWarnTween;
            int coral = this.colorCoral;
            int dialColor = hd.n(warnColorTween.a(now), accent, coral);
            strokePaint.setStrokeWidth(this.uiScale * 3.0f);
            strokePaint.setColor(this.colorAccent15);
            canvas.drawCircle(dialX, dialY, this.uiScale * 21.0f, strokePaint);

            InterpolatedFloat arcTween = this.countdownArcTween;
            float sweepAngle = (1.0f - (arcTween.a(now) / 131.9f)) * 360.0f;
            if (sweepAngle > 0.0f) {
                strokePaint.setColor(dialColor);
                strokePaint.setStrokeCap(Paint.Cap.ROUND);
                float dialRadius = this.uiScale * 21.0f;
                rectF.set(dialX - dialRadius, dialY - dialRadius, dialX + dialRadius, dialY + dialRadius);
                canvas.drawArc(rectF, -90.0f, sweepAngle, false, strokePaint);
                strokePaint.setStrokeCap(Paint.Cap.BUTT);
            }

            this.countdownNumberPaint.setColor(dialColor);
            String secText = String.valueOf(this.countdownSecondsLeft);
            OverlayTheme.d(canvas, this.countdownNumberPaint, secText, dialX - (this.countdownNumberPaint.measureText(secText) / 2.0f), OverlayTheme.c(this.countdownNumberPaint, true, pj.d(this.countdownNumberPaint, true, 2.0f, dialY)));
            OverlayTheme.d(canvas, this.previewTitlePaint, this.previewTitleText, toPreviewBarX(78.0f), pj.c(this.previewTitlePaint, 0.992f, toPreviewBarY(19.75f)));
            String previewSub = formatTargetResolution() + this.previewSubtitleText;
            OverlayTheme.d(canvas, this.previewSubtitlePaint, ellipsizeToWidth(this.previewSubtitlePaint, previewSub, toPreviewBarX(256.0f) - toPreviewBarX(78.0f)), toPreviewBarX(78.0f), OverlayTheme.c(this.previewSubtitlePaint, true, toPreviewBarY(41.25f)));

            buildPreviewBarButtonPath(270.0f, 124.0f, 11.0f, 0.0f);
            fillPaint.setColor(coral);
            canvas.drawPath(path, fillPaint);
            buildPreviewBarButtonPath(270.0f, 124.0f, 10.0f, 1.5f);
            fillPaint.setColor(this.colorCoralInk);
            canvas.drawPath(path, fillPaint);

            float btnIconSize = this.uiScale * 18.0f;
            float btnGap = this.uiScale * 6.0f;
            float btnIconPlusGap = btnIconSize + btnGap;
            float revertStartX = toPreviewBarX(332.0f) - ((this.revertButtonTextPaint.measureText(this.revertText) + btnIconPlusGap) / 2.0f);
            iconPaint.setColor(coral);
            float halfIcon = btnIconSize / 2.0f;
            OverlayTheme.i(canvas, "undo", revertStartX + halfIcon, dialY, btnIconSize, iconPaint);
            drawTextCenteredVertically(canvas, this.revertButtonTextPaint, false, this.revertText, revertStartX + btnIconSize + btnGap, dialY);

            buildPreviewBarButtonPath(408.0f, 140.0f, 11.0f, 0.0f);
            fillPaint.setColor(accent);
            canvas.drawPath(path, fillPaint);
            float keepStartX = toPreviewBarX(478.0f) - ((btnIconPlusGap + this.keepButtonTextPaint.measureText(this.keepText)) / 2.0f);
            iconPaint.setColor(onAccent);
            OverlayTheme.i(canvas, "check", keepStartX + halfIcon, dialY, btnIconSize, iconPaint);
            drawTextCenteredVertically(canvas, this.keepButtonTextPaint, false, this.keepText, keepStartX + btnIconSize + btnGap, dialY);

            if (!arcTween.b() && !warnColorTween.b()) {
                return;
            }
        }
        postInvalidateOnAnimation();
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        if (event.getKeyCode() != 4 || event.getAction() != 1 || findFocus() == null || this.screenMode != 0) {
            return super.dispatchKeyEvent(event);
        }
        dismissKeyboardAndClearFocus();
        return true;
    }

    /** X em pixels de uma coordenada do painel principal (alinhado à direita, origem em 420 unidades). */
    public final float toPanelX(float x) {
        float scale = this.uiScale;
        return (x * scale) + (420.0f * scale);
    }

    /** Y em pixels de uma coordenada do painel principal (528 unidades, centrado na vertical). */
    public final float toPanelY(float y) {
        float height = getHeight();
        float scale = this.uiScale;
        return (y * scale) + pj.b(scale, 528.0f, height, 2.0f);
    }

    /** Caminho do botão inclinado da barra de pré-visualização (y 16..60). */
    public final void buildPreviewBarButtonPath(float left, float width, float skew, float inset) {
        float startX = toPreviewBarX(left + inset);
        float topY = toPreviewBarY(16.0f + inset);
        float endX = toPreviewBarX((left + width) - inset);
        float bottomY = toPreviewBarY(60.0f - inset);
        Path path = this.shapePath;
        path.reset();
        path.moveTo((this.uiScale * skew) + startX, topY);
        path.lineTo(endX, topY);
        path.lineTo(endX - (skew * this.uiScale), bottomY);
        path.lineTo(startX, bottomY);
        path.close();
    }

    /** Limpa foco, esconde o teclado e torna a janela não focável de novo (bridge.b(false)). */
    public final void dismissKeyboardAndClearFocus() {
        this.pendingFocusEditText = null;
        View focused = findFocus();
        InputMethodManager imm = (InputMethodManager) getContext().getSystemService("input_method");
        if (imm != null && getWindowToken() != null) {
            imm.hideSoftInputFromWindow(getWindowToken(), 0);
        }
        if (focused != null) {
            focused.clearFocus();
        }
        this.bridge.b(false);
    }

    /** (Re)cria todos os Paints de texto com fonte, tamanho, espaçamento e cor; chamado no construtor e quando uiScale muda. */
    public final void rebuildPaints() {
        OverlayTheme theme = this.theme;
        float s = this.uiScale;
        int textColor = this.colorText;
        this.titlePaint = OverlayTheme.l(theme.m, 22.0f, 0.0f, textColor, s);
        this.warningTextPaint = OverlayTheme.l(theme.j, 12.5f, 0.0f, this.colorWarnText, this.uiScale);
        Typeface reg = theme.j;
        int dimColor = this.colorTextDim;
        this.sectionLabelPaint = OverlayTheme.l(reg, 11.0f, 0.24f, dimColor, this.uiScale);
        this.presetHintPaint = OverlayTheme.l(reg, 11.0f, 0.0f, dimColor, this.uiScale);
        int hiColor = this.colorTextHigh;
        this.presetNamePaint = OverlayTheme.l(theme.l, 13.0f, 0.0f, hiColor, this.uiScale);
        int muteColor = this.colorTextMute;
        this.presetSubtitlePaint = OverlayTheme.l(theme.n, 11.0f, 0.0f, muteColor, this.uiScale);
        this.dimensionLabelPaint = OverlayTheme.l(reg, 11.0f, 0.2f, dimColor, this.uiScale);
        this.unitTextPaint = OverlayTheme.l(reg, 12.0f, 0.0f, dimColor, this.uiScale);
        int softColor = this.colorTextSoft;
        this.aspectRatioLabelPaint = OverlayTheme.l(theme.o, 13.0f, 0.0f, softColor, this.uiScale);
        this.statusTitlePaint = OverlayTheme.l(theme.l, 12.5f, 0.0f, this.colorGreen, this.uiScale);
        this.statusDetailPaint = OverlayTheme.l(reg, 12.0f, 0.0f, muteColor, this.uiScale);
        this.dpiRangeHintPaint = OverlayTheme.l(theme.n, 11.0f, 0.0f, dimColor, this.uiScale);
        this.dpiToggleTitlePaint = OverlayTheme.l(theme.l, 14.0f, 0.0f, hiColor, this.uiScale);
        this.dpiToggleSubtitlePaint = OverlayTheme.l(reg, 11.5f, 0.0f, muteColor, this.uiScale);
        this.keepResolutionTitlePaint = OverlayTheme.l(theme.l, 13.0f, 0.0f, hiColor, this.uiScale);
        this.keepResolutionSubtitlePaint = OverlayTheme.l(reg, 11.0f, 0.0f, muteColor, this.uiScale);
        this.secondaryButtonTextPaint = OverlayTheme.l(theme.l, 14.0f, 0.0f, softColor, this.uiScale);
        int onAccentColor = this.colorOnAccent;
        this.primaryButtonTextPaint = OverlayTheme.l(theme.m, 14.0f, 0.0f, onAccentColor, this.uiScale);
        this.confirmTitlePaint = OverlayTheme.l(theme.m, 20.0f, 0.0f, textColor, this.uiScale);
        this.confirmSubtitlePaint = OverlayTheme.l(reg, 12.5f, 0.0f, muteColor, this.uiScale);
        this.compareLabelPaint = OverlayTheme.l(reg, 10.0f, 0.2f, dimColor, this.uiScale);
        this.currentResolutionPaint = OverlayTheme.l(theme.p, 16.0f, 0.0f, softColor, this.uiScale);
        int accentColor = this.colorAccent;
        this.newResolutionPaint = OverlayTheme.l(theme.p, 16.0f, 0.0f, accentColor, this.uiScale);
        this.stepTextPaint = OverlayTheme.l(reg, 13.0f, 0.0f, softColor, this.uiScale);
        this.stepEmphasisPaint = OverlayTheme.l(theme.m, 13.0f, 0.0f, softColor, this.uiScale);
        this.stepNumberPaint = OverlayTheme.l(theme.p, 13.0f, 0.0f, accentColor, this.uiScale);
        this.confirmWarningTextPaint = OverlayTheme.l(reg, 12.5f, 0.0f, this.colorYellow, this.uiScale);
        this.riskAckLabelPaint = OverlayTheme.l(reg, 13.0f, 0.0f, hiColor, this.uiScale);
        this.confirmCancelTextPaint = OverlayTheme.l(theme.l, 14.0f, 0.0f, softColor, this.uiScale);
        this.previewTitlePaint = OverlayTheme.l(theme.m, 15.0f, 0.0f, textColor, this.uiScale);
        this.previewSubtitlePaint = OverlayTheme.l(theme.n, 12.0f, 0.0f, muteColor, this.uiScale);
        this.countdownNumberPaint = OverlayTheme.l(theme.p, 20.0f, 0.0f, accentColor, this.uiScale);
        this.revertButtonTextPaint = OverlayTheme.l(theme.m, 13.0f, 0.0f, this.colorCoral, this.uiScale);
        this.keepButtonTextPaint = OverlayTheme.l(theme.m, 13.0f, 0.0f, onAccentColor, this.uiScale);
        if (this.widthEditText != null) {
            styleEditText(this.widthEditText);
            styleEditText(this.heightEditText);
            styleEditText(this.dpiEditText);
        }
    }

    /** Caminho do botão inclinado do cartão de confirmação (y 348..394). */
    public final void buildConfirmButtonPath(float left, float width, float skew, float inset) {
        float startX = toConfirmCardX(left + inset);
        float topY = toConfirmCardY(348.0f + inset);
        float endX = toConfirmCardX((left + width) - inset);
        float bottomY = toConfirmCardY(394.0f - inset);
        Path path = this.shapePath;
        path.reset();
        path.moveTo((this.uiScale * skew) + startX, topY);
        path.lineTo(endX, topY);
        path.lineTo(endX - (skew * this.uiScale), bottomY);
        path.lineTo(startX, bottomY);
        path.close();
    }

    /** Reage a qualquer mudança de largura/altura/DPI: retarget das animações, revalida e redesenha. */
    public final void onResolutionInputChanged() {
        long now = SystemClock.uptimeMillis();
        this.ratioWidthTween.c(computeRatioPreviewWidth(), now);
        this.ratioHeightTween.c(computeRatioPreviewHeight(), now);
        updateValidationStatus();
        tt1 status = this.validationStatus;
        int severity = status.h;
        int targetColor;
        if (severity == 0) {
            targetColor = this.colorGreen;
        } else {
            targetColor = severity == 1 ? this.colorYellow : this.colorRed;
        }
        int curTarget = this.statusColorTarget;
        if (targetColor != curTarget) {
            InterpolatedFloat colorTween = this.statusColorTween;
            this.statusColorFrom = hd.n(colorTween.a(now), this.statusColorFrom, curTarget);
            this.statusColorTarget = targetColor;
            colorTween.d = 0.0f;
            colorTween.e = 1.0f;
            colorTween.f = now;
        }
        this.saveDisabledTween.c(severity != 2 ? 0.0f : 1.0f, now);
        invalidate();
    }

    /** Resolve um com.example.R.color.* pelo HueShiftContextWrapper do contexto. */
    public final int resolveColor(int resId) {
        return HueShiftContextWrapper.a(getContext(), resId);
    }

    /** DPI em uso: manualDpi, ou o recomendado por baseDisplayInfo.e(...) quando autoDpiEnabled. */
    public final int getEffectiveDpi() {
        if (!this.autoDpiEnabled) {
            return this.manualDpi;
        }
        return this.baseDisplayInfo.e(this.targetWidth, this.targetHeight);
    }

    /** Desenha a caixa de um campo (borda borderColor + preenchimento interno chanfrado) no painel principal. */
    public final void drawInputBox(Canvas canvas, float x, float y, float width, int borderColor) {
        float px = toPanelX(x);
        float py = toPanelY(y);
        float scale = this.uiScale;
        Path path = this.shapePath;
        buildChamferedRectPath(path, px, py, width * scale, 58.0f * scale, 10.0f * scale);
        Paint paint = this.fillPaint;
        paint.setColor(borderColor);
        canvas.drawPath(path, paint);
        float inset = this.uiScale * 1.5f;
        float doubleInset = inset * 2.0f;
        buildChamferedRectPath(path, toPanelX(x) + inset, toPanelY(y) + inset, (width * scale) - doubleInset, (58.0f * scale) - doubleInset, scale * 9.0f);
        paint.setColor(this.colorOverlayHex);
        canvas.drawPath(path, paint);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        long now = SystemClock.uptimeMillis();
        OverScroller scroller = this.presetScroller;
        if (scroller.computeScrollOffset()) {
            this.presetScrollX = scroller.getCurrX();
        }
        if (this.sideDimGradientWidth != getWidth()) {
            this.sideDimGradientWidth = getWidth();
            this.sideDimGradient = new LinearGradient(0.0f, 0.0f, getWidth() * 0.4f, 0.0f, this.colorDim25, this.colorDim70, Shader.TileMode.CLAMP);
        }

        InterpolatedFloat bgDimTween = this.sideDimTween;
        float bgDim = bgDimTween.a(now);
        Paint fillPaint = this.fillPaint;
        if (bgDim > 0.0f) {
            fillPaint.setShader(this.sideDimGradient);
            fillPaint.setAlpha(Math.round(bgDim * 255.0f));
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fillPaint);
            fillPaint.setAlpha(255);
            fillPaint.setShader(null);
        }

        InterpolatedFloat panelAlphaTween = this.panelAlphaTween;
        float panelAlpha = panelAlphaTween.a(now);
        InterpolatedFloat panelSlideTween = this.panelSlideTween;
        float panelSlide = panelSlideTween.a(now) * this.uiScale;
        long now2 = SystemClock.uptimeMillis();
        InterpolatedFloat dpiAlphaTween = this.dpiBoxAlphaTween;
        float dpiBoxAlpha = dpiAlphaTween.a(now2);
        applyEditTextAlphaAndOffset(this.widthEditText, panelAlpha, panelSlide);
        applyEditTextAlphaAndOffset(this.heightEditText, panelAlpha, panelSlide);
        applyEditTextAlphaAndOffset(this.dpiEditText, dpiBoxAlpha * panelAlpha, panelSlide);

        if (panelAlpha <= 0.0f) {
            if (bgDimTween.b() || panelAlphaTween.b() || !scroller.isFinished()) {
                postInvalidateOnAnimation();
            }
            return;
        }

        int layerSave = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(panelAlpha * 255.0f));
        canvas.translate(panelSlide, 0.0f);

        float panelLeft = toPanelX(0.0f);
        float panelTop = toPanelY(0.0f);
        float scale = this.uiScale;
        Path path = this.shapePath;
        buildChamferedRectPath(path, panelLeft, panelTop, scale * 836.0f, scale * 528.0f, scale * 24.0f);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        fillPaint.setShader(new LinearGradient(0.0f, toPanelY(0.0f), 0.0f, toPanelY(528.0f), this.colorPanelTop, this.colorPanelBottom, tileMode));
        canvas.drawPath(path, fillPaint);
        fillPaint.setShader(null);

        float inset = this.uiScale * 0.75f;
        float doubleInset = inset * 2.0f;
        buildChamferedRectPath(path, toPanelX(0.0f) + inset, toPanelY(0.0f) + inset, (836.0f * scale) - doubleInset, (528.0f * scale) - doubleInset, (scale * 24.0f) - (inset * 0.6f));
        Paint strokePaint = this.strokePaint;
        int accent = this.colorAccent;
        strokePaint.setColor(accent);
        strokePaint.setStrokeWidth(this.uiScale * 1.5f);
        canvas.drawPath(path, strokePaint);

        float lineStart = toPanelX(300.0f);
        float lineEnd = toPanelX(536.0f);
        int ice = this.colorIce;
        int iceClear = ice & 16777215;
        fillPaint.setShader(new LinearGradient(lineStart, 0.0f, lineEnd, 0.0f, new int[]{iceClear, ice, iceClear}, null, tileMode));
        canvas.drawRect(toPanelX(300.0f), toPanelY(0.0f), toPanelX(536.0f), toPanelY(1.0f), fillPaint);
        fillPaint.setShader(null);

        drawHexIconBadge(canvas, 34.0f, 26.425f, 54.0f, 47.0f, accent, this.colorResHexInner, "aspect_ratio", 24.0f);
        OverlayTheme.d(canvas, this.titlePaint, this.titleText, toPanelX(102.0f), pj.c(this.titlePaint, 0.992f, toPanelY(26.0f)));
        Paint iconPaint = this.iconPaint;
        iconPaint.setColor(this.colorWarnText);
        OverlayTheme.i(canvas, "warning", toPanelX(110.0f), toPanelY(65.725f), this.uiScale * 16.0f, iconPaint);
        drawTextCenteredVertically(canvas, this.warningTextPaint, false, this.warningText, toPanelX(124.0f), toPanelY(65.725f));
        drawHexIconBadge(canvas, 756.0f, 29.925f, 46.0f, 40.0f, this.colorCoral, this.colorCoralInk, "close", 20.0f);

        OverlayTheme.d(canvas, this.sectionLabelPaint, this.presetLabelText, toPanelX(34.0f), OverlayTheme.c(this.sectionLabelPaint, false, toPanelY(89.85f)));
        OverlayTheme.d(canvas, this.presetHintPaint, this.presetHintText, toPanelX(802.0f) - this.presetHintPaint.measureText(this.presetHintText), OverlayTheme.c(this.presetHintPaint, false, toPanelY(89.85f)));

        float clipLeft = toPanelX(34.0f);
        float clipTop = toPanelY(114.149994f);
        float clipRight = toPanelX(802.0f);
        float clipBottom = toPanelY(186.15f) + 1.0f;
        int presetsLayer = canvas.saveLayer(clipLeft, clipTop, clipRight, clipBottom, null);
        InterpolatedFloat presetTween = this.presetSelectionTween;
        float presetAnim = presetTween.a(now);
        int mute = this.colorTextMute;
        int white10 = this.colorWhite10;

        for (int idx = 0; idx < 8; idx++) {
            float itemX = ((idx * 160.0f) + 34.0f) - (this.presetScrollX / this.uiScale);
            if (itemX + 150.0f >= 33.0f && itemX <= 803.0f) {
                float selWeight;
                if (idx == this.selectedPresetIndex) {
                    selWeight = presetAnim;
                } else {
                    selWeight = idx == this.previousPresetIndex ? 1.0f - presetAnim : 0.0f;
                }
                ft0 preset = gt0.d[idx];
                float cardX = toPanelX(itemX);
                float cardY = toPanelY(114.149994f);
                float ps = this.uiScale;
                buildChamferedRectPath(path, cardX, cardY, ps * 150.0f, ps * 72.0f, ps * 10.0f);
                fillPaint.setColor(hd.n(selWeight, white10, accent));
                canvas.drawPath(path, fillPaint);

                float pInset = this.uiScale * 1.5f;
                float pDoubleInset = pInset * 2.0f;
                buildChamferedRectPath(path, toPanelX(itemX) + pInset, toPanelY(114.149994f) + pInset, (150.0f * ps) - pDoubleInset, (72.0f * ps) - pDoubleInset, ps * 9.0f);
                fillPaint.setColor(this.colorOverlayHex);
                canvas.drawPath(path, fillPaint);

                if (selWeight > 0.0f) {
                    int fillHl = this.colorAccent16;
                    fillPaint.setColor(fillHl);
                    fillPaint.setAlpha(Math.round(Color.alpha(fillHl) * selWeight));
                    canvas.drawPath(path, fillPaint);
                    fillPaint.setAlpha(255);
                }

                iconPaint.setColor(hd.n(selWeight, mute, accent));
                float iconCenterLeft = itemX + 12.0f;
                OverlayTheme.i(canvas, preset.e, toPanelX(iconCenterLeft + 12.0f), toPanelY(150.15f), this.uiScale * 24.0f, iconPaint);
                float textX = iconCenterLeft + 24.0f + 10.0f;
                this.presetNamePaint.setColor(hd.n(selWeight, this.colorTextHigh, accent));
                OverlayTheme.d(canvas, this.presetNamePaint, ellipsizeToWidth(this.presetNamePaint, preset.a, (138.0f - (textX - itemX)) * this.uiScale), toPanelX(textX), pj.c(this.presetNamePaint, 0.992f, toPanelY(133.325f)));
                int presetW = preset.b;
                String subText = presetW == 0 ? this.customPresetSubtitleText : (presetW + "×" + preset.c + " · " + preset.d);
                OverlayTheme.d(canvas, this.presetSubtitlePaint, subText, toPanelX(textX), OverlayTheme.c(this.presetSubtitlePaint, true, toPanelY(153.22499f)));
            }
        }

        LinearGradient fadeMask = new LinearGradient(clipLeft, 0.0f, clipRight, 0.0f, new int[]{-16777216, -16777216, 0}, new float[]{0.0f, 0.88f, 1.0f}, Shader.TileMode.CLAMP);
        Paint maskPaint = this.fadeMaskPaint;
        maskPaint.setShader(fadeMask);
        canvas.drawRect(clipLeft, clipTop, clipRight, clipBottom, maskPaint);
        maskPaint.setShader(null);
        canvas.restoreToCount(presetsLayer);

        boolean animating = presetTween.b();
        OverlayTheme.d(canvas, this.sectionLabelPaint, this.resolutionLabelText, toPanelX(34.0f), OverlayTheme.c(this.sectionLabelPaint, false, toPanelY(202.15f)));
        drawDimensionField(canvas, 34.0f, this.widthLabelText);
        drawDimensionField(canvas, 398.0f, this.heightLabelText);

        float swapX = toPanelX(364.0f);
        float swapY = toPanelY(255.45f);
        fillPaint.setColor(this.colorAccent10);
        canvas.drawCircle(swapX, swapY, this.uiScale * 22.0f, fillPaint);
        int borderAccent35 = this.colorAccent35;
        strokePaint.setColor(borderAccent35);
        strokePaint.setStrokeWidth(this.uiScale);
        canvas.drawCircle(swapX, swapY, this.uiScale * 21.5f, strokePaint);
        canvas.save();
        InterpolatedFloat swapTween = this.swapRotationTween;
        canvas.rotate(swapTween.a(now), swapX, swapY);
        iconPaint.setColor(accent);
        OverlayTheme.i(canvas, "swap_horiz", swapX, swapY, this.uiScale * 22.0f, iconPaint);
        canvas.restore();

        InterpolatedFloat rwTween = this.ratioWidthTween;
        float ratioW = rwTween.a(now);
        InterpolatedFloat rhTween = this.ratioHeightTween;
        float ratioH = rhTween.a(now);
        int curW = this.targetWidth;
        int curH = this.targetHeight;
        int gcd = gt0.d(curW, curH);
        if (gcd == 0) {
            gcd = 1;
        }
        int rw = curW / gcd;
        int rh = curH / gcd;
        String ratioLabel;
        if (rw > 40 || rh > 40) {
            ratioLabel = gt0.c(Math.max(curW, curH) / ((float) Math.max(1, Math.min(curW, curH)))).concat(":1");
        } else {
            ratioLabel = rw + ":" + rh;
        }
        float previewStart = ((96.0f - ((ratioW + 10.0f) + (this.aspectRatioLabelPaint.measureText(ratioLabel) / this.uiScale))) / 2.0f) + 706.0f;
        float halfRh = ratioH / 2.0f;
        float ratioRight = previewStart + ratioW;
        RectF rectF = this.tempRect;
        rectF.set(toPanelX(previewStart + 0.75f), toPanelY((255.45f - halfRh) + 0.75f), toPanelX(ratioRight - 0.75f), toPanelY((halfRh + 255.45f) - 0.75f));
        strokePaint.setColor(accent);
        strokePaint.setStrokeWidth(this.uiScale * 1.5f);
        float ratioCorner = this.uiScale * 3.25f;
        canvas.drawRoundRect(rectF, ratioCorner, ratioCorner, strokePaint);
        drawTextCenteredVertically(canvas, this.aspectRatioLabelPaint, true, ratioLabel, toPanelX(ratioRight + 10.0f), toPanelY(255.45f));
        animating |= swapTween.b() || rwTween.b() || rhTween.b();

        tt1 status = this.validationStatus;
        InterpolatedFloat statusColorTween = this.statusColorTween;
        int statusColor = hd.n(statusColorTween.a(now), this.statusColorFrom, this.statusColorTarget);
        float statusY = toPanelY(305.45f);
        iconPaint.setColor(statusColor);
        int sev = status.h;
        String statusIcon = sev == 0 ? "verified" : (sev == 1 ? "warning" : "block");
        OverlayTheme.i(canvas, statusIcon, toPanelX(43.0f), statusY, this.uiScale * 18.0f, iconPaint);
        this.statusTitlePaint.setColor(statusColor);
        float titleX = toPanelX(60.0f);
        drawTextCenteredVertically(canvas, this.statusTitlePaint, false, (String) status.i, titleX, statusY);
        float detailX = (this.uiScale * 8.0f) + this.statusTitlePaint.measureText((String) status.i) + titleX;
        drawTextCenteredVertically(canvas, this.statusDetailPaint, false, ellipsizeToWidth(this.statusDetailPaint, (String) status.j, toPanelX(802.0f) - detailX), detailX, statusY);
        animating |= statusColorTween.b();

        OverlayTheme.d(canvas, this.sectionLabelPaint, this.dpiLabelText, toPanelX(34.0f), OverlayTheme.c(this.sectionLabelPaint, false, toPanelY(330.45f)));
        String dpiRangeHint = Math.min(380, this.baseDisplayInfo.c) + " – 800";
        OverlayTheme.d(canvas, this.dpiRangeHintPaint, dpiRangeHint, toPanelX(368.22223f) - this.dpiRangeHintPaint.measureText(dpiRangeHint), OverlayTheme.c(this.dpiRangeHintPaint, true, toPanelY(330.725f)));

        int dpiSave = canvas.saveLayerAlpha(toPanelX(34.0f) - 1.0f, toPanelY(354.75f) - 1.0f, toPanelX(368.22223f) + 1.0f, toPanelY(412.75f) + 1.0f, Math.round(dpiBoxAlpha * 255.0f));
        drawInputBox(canvas, 34.0f, 354.75f, 334.22223f, this.autoDpiEnabled ? white10 : borderAccent35);
        float dpiCenterY = toPanelY(383.75f);
        iconPaint.setColor(this.colorTextDim);
        OverlayTheme.i(canvas, this.autoDpiEnabled ? "lock" : "edit", toPanelX(62.0f), dpiCenterY, 20.0f * this.uiScale, iconPaint);
        drawTextCenteredVertically(canvas, this.unitTextPaint, false, "dpi", toPanelX(350.22223f) - this.unitTextPaint.measureText("dpi"), dpiCenterY);
        canvas.restoreToCount(dpiSave);

        drawInputBox(canvas, 384.22223f, 354.75f, 417.77777f, white10);
        int curDpi = getEffectiveDpi();
        String dpiSub = this.autoDpiEnabled ? String.format(Locale.US, this.dpiAutoFormatText, Integer.valueOf(curDpi)) : this.dpiManualText;
        OverlayTheme.d(canvas, this.dpiToggleTitlePaint, this.useRecommendedDpiText, toPanelX(402.22223f), pj.c(this.dpiToggleTitlePaint, 0.992f, toPanelY(366.175f)));
        OverlayTheme.d(canvas, this.dpiToggleSubtitlePaint, dpiSub, toPanelX(402.22223f), pj.c(this.dpiToggleSubtitlePaint, 0.992f, toPanelY(386.375f)));

        InterpolatedFloat swColorTween = this.dpiSwitchColorTween;
        float swColor = swColorTween.a(now);
        InterpolatedFloat swThumbTween = this.dpiSwitchThumbTween;
        float swThumb = swThumbTween.a(now);
        rectF.set(toPanelX(736.0f), toPanelY(368.75f), toPanelX(788.0f), toPanelY(398.75f));
        fillPaint.setColor(hd.n(swColor, this.colorWhite06, this.colorAccent25));
        float pillR = this.uiScale * 15.0f;
        canvas.drawRoundRect(rectF, pillR, pillR, fillPaint);
        float pillInset = this.uiScale * 0.5f;
        rectF.inset(pillInset, pillInset);
        strokePaint.setColor(hd.n(swColor, this.colorWhite14, accent));
        strokePaint.setStrokeWidth(this.uiScale);
        float pillInnerR = this.uiScale * 14.5f;
        canvas.drawRoundRect(rectF, pillInnerR, pillInnerR, strokePaint);
        fillPaint.setColor(hd.n(swColor, mute, accent));
        canvas.drawCircle(toPanelX(737.0f + (swThumb * 22.0f) + 3.0f + 11.0f), toPanelY(383.75f), this.uiScale * 11.0f, fillPaint);
        animating |= dpiAlphaTween.b() || swColorTween.b() || swThumbTween.b();

        OverlayTheme.d(canvas, this.keepResolutionTitlePaint, this.keepResolutionTitleText, toPanelX(34.0f), pj.c(this.keepResolutionTitlePaint, 0.992f, toPanelY(459.4f)));
        OverlayTheme.d(canvas, this.keepResolutionSubtitlePaint, ellipsizeToWidth(this.keepResolutionSubtitlePaint, this.keepResolutionSubtitleText, this.uiScale * 300.0f), toPanelX(34.0f), pj.c(this.keepResolutionSubtitlePaint, 0.992f, toPanelY(478.3f)));

        drawFooterSecondaryButton(canvas, 346.0f);
        float footerIconSize = this.uiScale * 18.0f;
        float footerGap = this.uiScale * 6.0f;
        float footerPlus = footerIconSize + footerGap;
        float resetStartX = toPanelX(412.0f) - ((this.secondaryButtonTextPaint.measureText(this.resetText) + footerPlus) / 2.0f);
        iconPaint.setColor(this.colorTextSoft);
        float footerHalfIcon = footerIconSize / 2.0f;
        OverlayTheme.i(canvas, "restart_alt", resetStartX + footerHalfIcon, toPanelY(476.0f), footerIconSize, iconPaint);
        drawTextCenteredVertically(canvas, this.secondaryButtonTextPaint, false, this.resetText, resetStartX + footerIconSize + footerGap, toPanelY(476.0f));

        drawFooterSecondaryButton(canvas, 490.0f);
        drawTextCenteredVertically(canvas, this.secondaryButtonTextPaint, false, this.cancelText, toPanelX(556.0f) - (this.secondaryButtonTextPaint.measureText(this.cancelText) / 2.0f), toPanelY(476.0f));

        InterpolatedFloat saveDisableTween = this.saveDisabledTween;
        float saveDisable = saveDisableTween.a(now);
        int saveLayer = canvas.saveLayerAlpha(toPanelX(634.0f) - 1.0f, toPanelY(452.0f) - 1.0f, toPanelX(802.0f) + 1.0f, toPanelY(500.0f) + 1.0f, Math.round((1.0f - (saveDisable * 0.5f)) * 255.0f));
        buildFooterButtonPath(path, 634.0f, 168.0f, 12.0f, 0.0f);
        fillPaint.setColor(hd.n(saveDisable, accent, borderAccent35));
        canvas.drawPath(path, fillPaint);
        float saveStartX = toPanelX(718.0f) - ((footerPlus + this.primaryButtonTextPaint.measureText(this.saveText)) / 2.0f);
        iconPaint.setColor(this.colorOnAccent);
        OverlayTheme.i(canvas, "check", saveStartX + footerHalfIcon, toPanelY(476.0f), footerIconSize, iconPaint);
        drawTextCenteredVertically(canvas, this.primaryButtonTextPaint, false, this.saveText, saveStartX + footerIconSize + footerGap, toPanelY(476.0f));
        canvas.restoreToCount(saveLayer);

        boolean anyAnimating = saveDisableTween.b() | animating;
        canvas.restoreToCount(layerSave);
        if (anyAnimating || bgDimTween.b() || panelAlphaTween.b() || panelSlideTween.b() || !scroller.isFinished()) {
            postInvalidateOnAnimation();
        }
    }

    @Override
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return this.screenMode != 0 || this.isClosing;
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            float[] bounds = computeEditTextBounds(child, bottom - top);
            int childLeft = Math.round(bounds[0]);
            int childTop = Math.round(bounds[1]);
            child.layout(childLeft, childTop, child.getMeasuredWidth() + childLeft, child.getMeasuredHeight() + childTop);
        }
    }

    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredWidth = View.MeasureSpec.getSize(widthMeasureSpec);
        int measuredHeight = View.MeasureSpec.getSize(heightMeasureSpec);
        setMeasuredDimension(measuredWidth, measuredHeight);
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            float[] bounds = computeEditTextBounds(child, measuredHeight);
            child.measure(
                View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.round(bounds[2] - bounds[0])), MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(Math.max(0, Math.round(bounds[3] - bounds[1])), MeasureSpec.EXACTLY)
            );
        }
    }

    @Override
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        float scale = Math.max(width, height) / 1280.0f;
        if (scale <= 0.0f || Math.abs(scale - this.uiScale) <= 1.0E-4f) {
            return;
        }
        this.uiScale = scale;
        rebuildPaints();
        this.sideDimGradientWidth = -1;
        this.presetScrollX = Math.min(this.presetScrollX, Math.max(0.0f, 502.0f * this.uiScale));
        requestLayout();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (this.isClosing) {
            return true;
        }
        int mode = this.screenMode;
        InterpolatedFloat tryTween = this.trialButtonTween;
        InterpolatedFloat ackTween = this.riskAckTween;
        final OverlayResolutionBridge bridge = this.bridge;

        if (mode != 0) {
            int action = event.getActionMasked();
            if (action == 0) {
                this.dialogTouchTarget = hitTestDialog(event.getX(), event.getY());
                return true;
            }
            if (action == 1) {
                int hit = hitTestDialog(event.getX(), event.getY());
                if (hit == this.dialogTouchTarget) {
                    long now = SystemClock.uptimeMillis();
                    if (hit == 1) {
                        boolean prevAck = this.riskAcknowledged;
                        this.riskAcknowledged = !prevAck;
                        ackTween.c(!prevAck ? 1.0f : 0.0f, now);
                        tryTween.c(this.riskAcknowledged ? 1.0f : 0.0f, now);
                        invalidate();
                    } else if (hit == 2) {
                        setScreenMode(0);
                    } else if (hit == 3) {
                        if (this.riskAcknowledged) {
                            this.countdownSecondsLeft = 8;
                            setScreenMode(2);
                            int width = this.targetWidth;
                            int height = this.targetHeight;
                            int dpi = getEffectiveDpi();
                            final OverlayPanelController controller = bridge.a;
                            controller.V0 = true;
                            controller.W0 = 8;
                            controller.X0 = DisplayResolutionApplier.a(controller.a);
                            DisplayResolutionApplier.l(width, height, dpi, new dt0() {
                                @Override
                                public void e(boolean success, boolean needsAccess) {
                                    if (!controller.V0 || controller.M) {
                                        return;
                                    }
                                    if (!success) {
                                        controller.V0 = false;
                                        OverlayResolutionView view = controller.T0;
                                        if (view != null && view.screenMode == 2) {
                                            view.setScreenMode(0);
                                        }
                                        controller.X(3, controller.a.getString(needsAccess ? com.example.R.string.hd_need_access : com.example.R.string.hd_res_change_fail));
                                    } else {
                                        controller.l.postDelayed(controller.Y0, 1000L);
                                    }
                                }
                            }, controller.a, false);
                        }
                    } else if (hit == 4) {
                        OverlayPanelController controller = bridge.a;
                        controller.u(controller.a.getString(com.example.R.string.hd_res_reverted), false);
                    } else if (hit == 5) {
                        int width = this.targetWidth;
                        int height = this.targetHeight;
                        int dpi = getEffectiveDpi();
                        String desc = formatTargetResolution();
                        OverlayPanelController controller = bridge.a;
                        if (controller.V0) {
                            Context ctx = controller.a;
                            gt0 base = gt0.a(ctx);
                            boolean isDefault = Math.min(width, height) == base.a && Math.max(width, height) == base.b && dpi == base.c;
                            controller.u(isDefault ? ctx.getString(com.example.R.string.hd_res_back_original) : ctx.getString(com.example.R.string.hd_res_saved, desc), true);
                        }
                    }
                }
                this.dialogTouchTarget = 0;
                return true;
            }
            if (action == 3) {
                this.dialogTouchTarget = 0;
                return true;
            }
            return true;
        }

        int action = event.getActionMasked();
        OverScroller scroller = this.presetScroller;
        if (action == 0) {
            if (findFocus() != null) {
                dismissKeyboardAndClearFocus();
            }
            this.mainTouchTarget = hitTestMainPanel(event.getX(), event.getY());
            this.touchDownX = event.getX();
            event.getY();
            this.isDraggingPresets = false;
            if (this.mainTouchTarget == 2) {
                scroller.forceFinished(true);
                this.presetScrollXAtTouchDown = this.presetScrollX;
                VelocityTracker tracker = VelocityTracker.obtain();
                this.flingVelocityTracker = tracker;
                tracker.addMovement(event);
            }
            return true;
        }

        if (action == 1) {
            int downTarget = this.mainTouchTarget;
            gt0 baseInfo = this.baseDisplayInfo;
            if (downTarget == 2) {
                this.flingVelocityTracker.addMovement(event);
                if (this.isDraggingPresets) {
                    this.flingVelocityTracker.computeCurrentVelocity(1000);
                    scroller.fling(Math.round(this.presetScrollX), 0, -Math.round(this.flingVelocityTracker.getXVelocity()), 0, 0, Math.round(Math.max(0.0f, this.uiScale * 502.0f)), 0, 0);
                    invalidate();
                } else {
                    float scale = this.uiScale;
                    float localX = (((event.getX() - (420.0f * scale)) + this.presetScrollX) / scale) - 34.0f;
                    int idx = (int) Math.floor(localX / 160.0f);
                    if (localX >= 0.0f && idx < 8 && localX - (idx * 160.0f) <= 150.0f) {
                        ft0 preset = gt0.d[idx];
                        if (preset.b == 0) {
                            startPresetSelectionTween(idx);
                            this.selectedPresetIndex = idx;
                            invalidate();
                        } else {
                            startPresetSelectionTween(idx);
                            this.selectedPresetIndex = idx;
                            this.targetWidth = preset.b;
                            this.targetHeight = preset.c;
                            this.manualDpi = Math.min(800, Math.max(Math.min(380, baseInfo.c), preset.d));
                            if (this.autoDpiEnabled) {
                                setAutoDpi(false);
                            }
                            syncEditTextsFromState();
                            onResolutionInputChanged();
                        }
                    }
                }
                this.flingVelocityTracker.recycle();
                this.flingVelocityTracker = null;
            } else {
                int upTarget = hitTestMainPanel(event.getX(), event.getY());
                if (upTarget == downTarget) {
                    if (downTarget == 1 || downTarget == 7) {
                        if (!this.isClosing) {
                            this.isClosing = true;
                            dismissKeyboardAndClearFocus();
                            setPivotX(getWidth() / 2.0f);
                            setPivotY(getHeight() / 2.0f);
                            ViewPropertyAnimator anim = animate().alpha(0.0f).scaleX(0.97f).scaleY(0.97f).setDuration(160L).setInterpolator(AnimInterpolators.a);
                            Objects.requireNonNull(bridge);
                            anim.withEndAction(new y4(28, bridge)).start();
                        }
                    } else if (downTarget == 3) {
                        int tmp = this.targetWidth;
                        this.targetWidth = this.targetHeight;
                        this.targetHeight = tmp;
                        float nextAngle = this.swapRotationAngle + 180.0f;
                        this.swapRotationAngle = nextAngle;
                        this.swapRotationTween.c(nextAngle, SystemClock.uptimeMillis());
                        syncEditTextsFromState();
                        onResolutionInputChanged();
                    } else if (downTarget == 4) {
                        setAutoDpi(!this.autoDpiEnabled);
                        this.isUpdatingEditTexts = true;
                        setEditTextNumber(this.dpiEditText, getEffectiveDpi());
                        this.isUpdatingEditTexts = false;
                        onResolutionInputChanged();
                        DisplayResolutionApplier.i(bridge.a.a).edit().putBoolean("set_rec", this.autoDpiEnabled).apply();
                    } else if (downTarget == 6) {
                        startPresetSelectionTween(0);
                        this.selectedPresetIndex = 0;
                        this.targetWidth = baseInfo.a;
                        this.targetHeight = baseInfo.b;
                        this.manualDpi = baseInfo.c;
                        syncEditTextsFromState();
                        onResolutionInputChanged();
                        final OverlayPanelController controller = bridge.a;
                        if (!DisplayResolutionApplier.f(controller.a)) {
                            controller.X(3, getContext().getString(com.example.R.string.hd_need_access));
                        } else if (!controller.V0) {
                            DisplayResolutionApplier.j(controller.a, new dt0() {
                                @Override
                                public void e(boolean success, boolean needsAccess) {
                                    if (controller.M) {
                                        return;
                                    }
                                    if (success) {
                                        controller.X(1, controller.a.getString(com.example.R.string.hd_res_back_original));
                                    } else if (needsAccess) {
                                        controller.X(3, controller.a.getString(com.example.R.string.hd_need_access));
                                    } else {
                                        controller.X(3, controller.a.getString(com.example.R.string.hd_res_restore_fail));
                                    }
                                }
                            });
                        }
                    } else if (downTarget == 8 && this.validationStatus.h != 2) {
                        String target = formatTargetResolution();
                        String active = bridge.a();
                        OverlayPanelController controller = bridge.a;
                        if (target.equals(active)) {
                            controller.X(1, getContext().getString(com.example.R.string.hd_res_in_use));
                        } else if (DisplayResolutionApplier.f(controller.a)) {
                            dismissKeyboardAndClearFocus();
                            this.riskAcknowledged = false;
                            ackTween.e = 0.0f;
                            ackTween.d = 0.0f;
                            ackTween.f = -1L;
                            tryTween.e = 0.0f;
                            tryTween.d = 0.0f;
                            tryTween.f = -1L;
                            setScreenMode(1);
                        } else {
                            controller.X(3, getContext().getString(com.example.R.string.hd_need_access));
                        }
                    }
                }
            }
            this.mainTouchTarget = 0;
            this.isDraggingPresets = false;
            return true;
        }

        if (action == 2) {
            if (this.mainTouchTarget == 2) {
                this.flingVelocityTracker.addMovement(event);
                float dx = event.getX() - this.touchDownX;
                if (!this.isDraggingPresets && Math.abs(dx) > this.touchSlopPx) {
                    this.isDraggingPresets = true;
                }
                if (this.isDraggingPresets) {
                    this.presetScrollX = Math.max(0.0f, Math.min(Math.max(0.0f, 502.0f * this.uiScale), this.presetScrollXAtTouchDown - dx));
                    invalidate();
                    return true;
                }
            }
        } else if (action == 3) {
            VelocityTracker tracker = this.flingVelocityTracker;
            if (tracker != null) {
                tracker.recycle();
                this.flingVelocityTracker = null;
            }
            this.mainTouchTarget = 0;
            this.isDraggingPresets = false;
            return true;
        }
        return true;
    }

    @Override
    public void onWindowFocusChanged(boolean hasWindowFocus) {
        EditText pending;
        super.onWindowFocusChanged(hasWindowFocus);
        if (!hasWindowFocus || (pending = this.pendingFocusEditText) == null) {
            return;
        }
        this.pendingFocusEditText = null;
        post(new ik0(this, 16, pending));
    }

    /** Caixa de largura/altura com o rótulo à esquerda e "px" à direita (y 226.45). */
    public final void drawDimensionField(Canvas canvas, float x, String label) {
        drawInputBox(canvas, x, 226.45f, 296.0f, this.colorAccent35);
        float centerY = toPanelY(255.45f);
        drawTextCenteredVertically(canvas, this.dimensionLabelPaint, false, label, toPanelX(x + 18.0f), centerY);
        drawTextCenteredVertically(canvas, this.unitTextPaint, false, "px", toPanelX((x + 296.0f) - 18.0f) - this.unitTextPaint.measureText("px"), centerY);
    }

    /** Retângulo (esq, topo, dir, base) em pixels onde cada EditText (largura, altura ou DPI) é posicionado. */
    public final float[] computeEditTextBounds(View child, int height) {
        float leftPad;
        float top;
        float width;
        String unit;
        float scale = this.uiScale;
        float topBase = pj.b(scale, 528.0f, height, 2.0f);
        float leftBase = scale * 420.0f;
        float x = 34.0f;
        if (child == this.dpiEditText) {
            top = 354.75f;
            width = 334.22223f;
            leftPad = 48.0f;
            unit = "dpi";
        } else {
            EditText widthEdit = this.widthEditText;
            x = child != widthEdit ? 398.0f : 34.0f;
            leftPad = (this.dimensionLabelPaint.measureText(child == widthEdit ? this.widthLabelText : this.heightLabelText) / this.uiScale) + 18.0f + 10.0f;
            top = 226.45f;
            width = 296.0f;
            unit = "px";
        }
        float unitWidth = this.unitTextPaint.measureText(unit);
        float scale2 = this.uiScale;
        return new float[]{
            ((leftPad + x) * scale2) + leftBase,
            (top * scale2) + topBase,
            ((x + (((width - 18.0f) - (unitWidth / scale2)) - 10.0f)) * scale2) + leftBase,
            ((top + 58.0f) * scale2) + topBase
        };
    }

    /** Cria um EditText numérico sem fundo, com limite de dígitos, cursor/handles na cor de destaque e listeners de IME/toque. */
    public final EditText createNumericEditText(int maxLength) {
        EditText editText = new EditText(getContext());
        editText.setBackground(null);
        editText.setPadding(0, 0, 0, 0);
        editText.setIncludeFontPadding(false);
        editText.setSingleLine(true);
        editText.setGravity(8388629);
        editText.setTypeface(this.theme.p);
        editText.setTextColor(this.colorText);
        editText.setHighlightColor(this.colorAccent35);
        Context context = getContext();
        if ((context instanceof HueShiftContextWrapper) && Build.VERSION.SDK_INT >= 29) {
            Drawable handle = editText.getTextSelectHandle();
            Drawable handleLeft = editText.getTextSelectHandleLeft();
            Drawable handleRight = editText.getTextSelectHandleRight();
            int accent = this.colorAccent;
            if (handle != null) {
                Drawable mutated = handle.mutate();
                mutated.setTint(accent);
                editText.setTextSelectHandle(mutated);
            }
            if (handleLeft != null) {
                Drawable mutatedLeft = handleLeft.mutate();
                mutatedLeft.setTint(accent);
                editText.setTextSelectHandleLeft(mutatedLeft);
            }
            if (handleRight != null) {
                Drawable mutatedRight = handleRight.mutate();
                mutatedRight.setTint(accent);
                editText.setTextSelectHandleRight(mutatedRight);
            }
        }
        styleEditText(editText);
        editText.setInputType(2);
        editText.setImeOptions(301989894);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(maxLength)});
        editText.setOnEditorActionListener(new MergedEditorActionListener(2, this));
        editText.setOnTouchListener(new MergedTouchListener(3, this));
        return editText;
    }

    /** Botão secundário (Restablecer / Cancelar) do rodapé na posição x. */
    public final void drawFooterSecondaryButton(Canvas canvas, float x) {
        Path path = this.shapePath;
        buildFooterButtonPath(path, x, 132.0f, 12.0f, 0.0f);
        Paint paint = this.fillPaint;
        paint.setColor(this.colorWhite14);
        canvas.drawPath(path, paint);
        buildFooterButtonPath(path, x, 132.0f, 11.0f, 1.5f);
        paint.setColor(this.colorOverlayHex);
        canvas.drawPath(path, paint);
    }

    /** Emblema hexagonal com borda, preenchimento e ícone centralizado (cabeçalho e botão de fechar). */
    public final void drawHexIconBadge(Canvas canvas, float x, float y, float width, float height, int accentColor, int innerColor, String iconName, float iconSize) {
        float px = toPanelX(x);
        float py = toPanelY(y);
        float scale = this.uiScale;
        Path path = this.shapePath;
        OverlayTheme.h(path, px, py, width * scale, scale * height);
        Paint fillPaint = this.fillPaint;
        fillPaint.setColor(accentColor);
        canvas.drawPath(path, fillPaint);
        float inset = this.uiScale * 1.5f;
        float doubleInset = inset * 2.0f;
        OverlayTheme.h(path, toPanelX(x) + inset, toPanelY(y) + inset, (width * scale) - doubleInset, (scale * height) - doubleInset);
        fillPaint.setColor(innerColor);
        canvas.drawPath(path, fillPaint);
        Paint iconPaint = this.iconPaint;
        iconPaint.setColor(accentColor);
        OverlayTheme.i(canvas, iconName, toPanelX((width / 2.0f) + x), toPanelY((height / 2.0f) + y), this.uiScale * iconSize, iconPaint);
    }

    /** Hit-test do painel principal: 1 fechar, 2 lista de presets, 3 trocar, 4 DPI automático, 6 restablecer, 7 cancelar, 8 guardar; 0 = nada. */
    public final int hitTestMainPanel(float rawX, float rawY) {
        float scale = this.uiScale;
        float x = pj.b(scale, 420.0f, rawX, scale);
        float height = getHeight();
        float scale2 = this.uiScale;
        float y = (rawY - ((height - (528.0f * scale2)) / 2.0f)) / scale2;
        if (isPointInRect(x, y, 756.0f, 29.925f, 46.0f, 40.0f)) {
            return 1;
        }
        if (isPointInRect(x, y, 34.0f, 114.149994f, 768.0f, 72.0f)) {
            return 2;
        }
        float dx = x - 364.0f;
        float dy = y - 255.45f;
        if ((dy * dy) + (dx * dx) <= 484.0f) {
            return 3;
        }
        if (isPointInRect(x, y, 384.22223f, 354.75f, 417.77777f, 58.0f)) {
            return 4;
        }
        if (isPointInRect(x, y, 346.0f, 452.0f, 132.0f, 48.0f)) {
            return 6;
        }
        if (isPointInRect(x, y, 490.0f, 452.0f, 132.0f, 48.0f)) {
            return 7;
        }
        return isPointInRect(x, y, 634.0f, 452.0f, 168.0f, 48.0f) ? 8 : 0;
    }

    /** Texto "L × A · DPI dpi" da resolução alvo. */
    public final String formatTargetResolution() {
        return this.targetWidth + " × " + this.targetHeight + " · " + getEffectiveDpi() + " dpi";
    }
}
