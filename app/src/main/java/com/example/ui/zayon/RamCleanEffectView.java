package com.example.ui.zayon;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.example.R;
import java.util.Locale;

/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/defpackage/pf.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/pf.smali
 *
 * Full-screen RAM clean crystal-orb & burst celebration overlay view.
 * Recovered onDraw(Canvas) from pf.smali and renamed from pf.
 */
/**
 * View de tela cheia com a animação de "limpeza de RAM concluída": vinheta escura, raios radiais,
 * onda em anel, um orbe de cristal que voa até o botão do painel e o contador "NN% / +X,X GB".
 * Não tem layout: tudo é desenhado em {@link #onDraw(Canvas)}.
 *
 * <p><b>Ciclo de vida</b>: criada por OverlayPanelController (após a limpeza, com o resultado
 * RamCleanResult e a posição do botão como destino do orbe), adicionada ao WindowManager e
 * guardada em {@code S0}; logo em seguida {@link #animator} é iniciado. Cada quadro do animator é
 * tratado por x5 (case 3), que grava {@link #elapsedMs}, dispara o haptic (476 ms,
 * {@link #HAPTIC_PATTERN}), o toast de resultado (1400 ms), a conclusão (2280 ms ->
 * OverlayPanelController.s(true)) e chama invalidate(). OverlayPanelController.s(boolean) cancela
 * o animator e marca {@link #isFinished}.
 *
 * <p><b>Linha do tempo</b> ({@code elapsedMs}, 0..2300 ms, interpolador linear):
 * <ul>
 *   <li>0-2000 ms: vinheta radial (colorDim75 -> colorDim35) com alpha 0 -> 1 -> 1 -> 0.</li>
 *   <li>rayStartDelays[i] .. +650 ms: 28 raios em gradiente (colorAccent -> transparente), cada um
 *       com ângulo, raio final, comprimento e atraso pseudo-aleatórios (pseudoRandom, determinístico);
 *       o raio encolhe em X e faz fade in/out.</li>
 *   <li>760-1360 ms: anel de choque (círculo só com contorno) que cresce de 0,6x a 3,2x e some.</li>
 *   <li>até 2280 ms: orbe de cristal no centro (disco colorOverlayHex, meia-lua colorOrbHighlight
 *       obtida por Path.op DIFFERENCE e 5 polígonos). Pulsa entre 500 e 1200 ms e, de 1680 a 2280 ms,
 *       voa até (orbTargetX, orbTargetY) encolhendo.</li>
 *   <li>800-1750 ms: texto "NN%" (uso de RAM, de ramUsageBeforePercent a ramUsageAfterPercent com
 *       ease-out cúbico) e "+X,X GB" (freedGigabytes, vírgula decimal). Entra com escala/alpha
 *       até 1200 ms e sai (fade + deslize) entre 1500 e 1750 ms.</li>
 * </ul>
 *
 * <p>As cores colorXxx vêm de com.example.R.color.zy_* (resolveColor); {@code uiScale} é a escala do tema
 * (OverlayTheme.e) e multiplica todas as medidas em "unidades de design".
 */
public final class RamCleanEffectView extends View {
    public static final long[] HAPTIC_PATTERN = {0, 8, 30, 8, 30, 8, 200, 40};  // padrão de vibração (ms): três toques curtos e um final mais longo
    public final int colorIce;
    public final int colorAccent50;
    public final int colorOverlayHex;
    public final int colorOrbHighlight;
    public final int colorDim75;
    public final int colorDim35;
    public RadialGradient vignetteGradient;  // degradê radial da vinheta
    public int vignetteGradientWidth;  // largura para a qual vignetteGradient foi criado (-1 = recriar)
    public final ValueAnimator animator;  // linha do tempo 0..2300 ms (linear); iniciada pelo OverlayPanelController
    public float elapsedMs;  // tempo decorrido (ms), gravado por x5 case 3
    public boolean toastShown;  // toast de resultado já exibido (1400 ms)
    public boolean hapticTriggered;  // vibração já disparada (476 ms)
    public boolean isFinished;  // true ao concluir (2280 ms) ou ao ser cancelada
    public final float uiScale;  // escala do tema (OverlayTheme.e)
    public final eg2 completionContext;  // eg2: i = RamCleanResult, j = OverlayPanelController
    public final int ramUsageBeforePercent;  // RamCleanResult.b - uso de RAM antes (%)
    public final int ramUsageAfterPercent;  // RamCleanResult.c - uso de RAM depois (%)
    public final float freedGigabytes;  // RamCleanResult.d (bytes liberados) convertido para GB
    public final float orbTargetX;  // X (px) do botão para onde o orbe voa
    public final float orbTargetY;  // Y (px) do botão para onde o orbe voa
    public final float[] rayAngles;  // ângulo de cada raio (graus)
    public final float[] rayEndRadii;  // raio final de cada raio (unid. de design)
    public final float[] rayLengths;  // comprimento de cada raio (unid. de design)
    public final float[] rayStartDelays;  // atraso de início de cada raio (ms, 0..300)
    public final Paint fillPaint;
    public final Paint ringPaint;
    public final Paint percentTextPaint;
    public final Paint freedTextPaint;
    public final Path scratchPath;  // Path de trabalho (polígonos e orbe)
    public final Path cutoutPath;  // Path do recorte que forma a meia-lua do orbe
    public final Matrix gradientMatrix;  // achata a vinheta radial em elipse
    public final int colorAccent;

    public RamCleanEffectView(OverlayTheme theme, RamCleanResult result, float orbTargetX, float orbTargetY, eg2 completionContext) {
        super(theme.a);
        this.rayAngles = new float[28];
        this.rayEndRadii = new float[28];
        this.rayLengths = new float[28];
        this.rayStartDelays = new float[28];
        this.fillPaint = new Paint(1);
        Paint ringPaint = new Paint(1);
        this.ringPaint = ringPaint;
        this.scratchPath = new Path();
        this.cutoutPath = new Path();
        this.gradientMatrix = new Matrix();
        this.vignetteGradientWidth = -1;
        float uiScale = theme.e;
        this.uiScale = uiScale;
        this.completionContext = completionContext;
        this.ramUsageBeforePercent = result.b;
        this.ramUsageAfterPercent = result.c;
        this.freedGigabytes = result.d / 1.0737418E9f;
        this.orbTargetX = orbTargetX;
        this.orbTargetY = orbTargetY;
        ringPaint.setStyle(Paint.Style.STROKE);
        this.colorAccent = resolveColor(com.example.R.color.zy_accent);
        this.colorIce = resolveColor(com.example.R.color.zy_ice);
        this.colorAccent50 = resolveColor(com.example.R.color.zy_accent_50);
        this.colorOverlayHex = resolveColor(com.example.R.color.zy_ov_hex);
        this.colorOrbHighlight = resolveColor(com.example.R.color.zy_cr_orb_hi);
        this.colorDim75 = resolveColor(com.example.R.color.zy_cr_dim_75);
        this.colorDim35 = resolveColor(com.example.R.color.zy_cr_dim_35);
        Typeface typeface = theme.p;
        this.percentTextPaint = OverlayTheme.l(typeface, 34.0f, 0.0f, resolveColor(com.example.R.color.zy_text), uiScale);
        this.freedTextPaint = OverlayTheme.l(typeface, 18.0f, 0.0f, resolveColor(com.example.R.color.zy_ov_green), uiScale);
        for (int i = 0; i < 28; i++) {
            this.rayAngles[i] = Math.round(pseudoRandom(i, 4) * 360.0f);
            this.rayEndRadii[i] = Math.round((pseudoRandom(i, 5) * 160.0f) + 260.0f);
            this.rayLengths[i] = Math.round((pseudoRandom(i, 6) * 50.0f) + 40.0f);
            this.rayStartDelays[i] = Math.round(pseudoRandom(i, 7) * 300.0f);
        }
        ValueAnimator timeline = ValueAnimator.ofFloat(0.0f, 2300.0f);
        this.animator = timeline;
        timeline.setDuration(2300L);
        timeline.setInterpolator(new LinearInterpolator());
        timeline.addUpdateListener(new x5(3, this));
    }

    /** Ruído determinístico em [0,1) a partir de (index, channel); gera os parâmetros fixos dos 28 raios. */
    public static float pseudoRandom(int index, int channel) {
        double hash = Math.sin((((double) channel) * 78.233d) + (((double) index) * 12.9898d)) * 43758.5453d;
        return (float) (hash - Math.floor(hash));
    }

    /** Resolve um com.example.R.color.* pelo HueShiftContextWrapper. */
    public final int resolveColor(int colorResId) {
        return HueShiftContextWrapper.a(getContext(), colorResId);
    }

    /** Preenche com color o polígono fechado dado por pares x,y consecutivos em points (usa scratchPath). */
    public final void drawPolygon(Canvas canvas, int color, float... points) {
        Path path = this.scratchPath;
        path.reset();
        path.moveTo(points[0], points[1]);
        for (int pointIndex = 2; pointIndex < points.length; pointIndex += 2) {
            path.lineTo(points[pointIndex], points[pointIndex + 1]);
        }
        path.close();
        Paint paint = this.fillPaint;
        paint.setColor(color);
        canvas.drawPath(path, paint);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float textAlphaProgress;
        float textScale;
        float textOffsetY;
        int width = getWidth();
        int height = getHeight();
        float viewWidth = width;
        float centerX = viewWidth / 2.0f;
        float viewHeight = height;
        float centerY = viewHeight / 2.0f;
        if (this.vignetteGradientWidth != width) {
            this.vignetteGradientWidth = width;
            float vignetteRadiusX = viewWidth * 0.4f;
            float vignetteRadiusY = viewHeight * 0.5f;
            RadialGradient radialGradient = new RadialGradient(centerX, centerY, vignetteRadiusX, this.colorDim75, this.colorDim35, Shader.TileMode.CLAMP);
            Matrix matrix = this.gradientMatrix;
            matrix.setScale(1.0f, vignetteRadiusY / vignetteRadiusX, centerX, centerY);
            radialGradient.setLocalMatrix(matrix);
            this.vignetteGradient = radialGradient;
        }
        float vignetteAlpha = td1.m(td1.r(this.elapsedMs, 0.0f, 2000.0f), AnimInterpolators.h, new float[]{0.0f, 0.1f, 0.8f, 1.0f}, new float[]{0.0f, 1.0f, 1.0f, 0.0f});
        Paint paint = this.fillPaint;
        if (vignetteAlpha > 0.0f) {
            paint.setShader(this.vignetteGradient);
            paint.setAlpha(Math.round(vignetteAlpha * 255.0f));
            canvas.drawRect(0.0f, 0.0f, viewWidth, viewHeight, paint);
            paint.setShader(null);
            paint.setAlpha(255);
        }
        float uiScale = this.uiScale;
        for (int i = 0; i < 28; i++) {
            float elapsedForRay = this.elapsedMs;
            float rayDelay = this.rayStartDelays[i];
            if (elapsedForRay >= rayDelay && elapsedForRay <= rayDelay + 650.0f) {
                float rayProgress = td1.r(elapsedForRay, rayDelay, 650.0f);
                PathInterpolator rayInterpolator = AnimInterpolators.e;
                float rayScaleX = (rayInterpolator.getInterpolation(rayProgress) * (-0.96f)) + 1.0f;
                float rayAlpha = td1.m(rayProgress, rayInterpolator, new float[]{0.0f, 0.25f, 1.0f}, new float[]{0.0f, 1.0f, 0.0f});
                if (rayAlpha > 0.0f) {
                    float rayEndRadius = this.rayEndRadii[i] * uiScale;
                    float rayLength = this.rayLengths[i] * uiScale;
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.rotate(this.rayAngles[i]);
                    canvas.scale(rayScaleX, 1.0f);
                    float rayStartRadius = rayEndRadius - rayLength;
                    int rayColor = this.colorAccent;
                    paint.setShader(new LinearGradient(rayStartRadius, 0.0f, rayEndRadius, 0.0f, rayColor, rayColor & 0xffffff, Shader.TileMode.CLAMP));
                    paint.setAlpha(Math.round(rayAlpha * 255.0f));
                    canvas.drawRect(rayStartRadius, (-3.0f) * uiScale, rayEndRadius, uiScale * 2.0f, paint);
                    paint.setShader(null);
                    paint.setAlpha(255);
                    canvas.restore();
                }
            }
        }
        float elapsedForRing = this.elapsedMs;
        int accentColor = this.colorAccent;
        if (elapsedForRing >= 760.0f && elapsedForRing <= 1360.0f) {
            float ringProgress = AnimInterpolators.c.getInterpolation(td1.r(elapsedForRing, 760.0f, 600.0f));
            float ringScale = (ringProgress * 2.6f) + 0.6f;
            float ringAlpha = (1.0f - ringProgress) * 0.9f;
            Paint ringPaint = this.ringPaint;
            ringPaint.setColor(accentColor);
            ringPaint.setAlpha(Math.round(ringAlpha * 255.0f));
            ringPaint.setStrokeWidth(3.0f * ringScale * uiScale);
            canvas.drawCircle(centerX, centerY, ringScale * 48.5f * uiScale, ringPaint);
            ringPaint.setAlpha(255);
        }
        float elapsedForOrb = this.elapsedMs;
        if (elapsedForOrb < 2280.0f) {
            float orbPulseScale = td1.m(td1.r(elapsedForOrb, 500.0f, 700.0f), AnimInterpolators.h, new float[]{0.0f, 0.4f, 0.75f, 1.0f}, new float[]{1.0f, 0.88f, 1.1f, 1.0f});
            float flyProgress = AnimInterpolators.f.getInterpolation(td1.r(this.elapsedMs, 1680.0f, 600.0f));
            float orbX = pj.w(this.orbTargetX, centerX, flyProgress, centerX);
            float orbY = pj.w(this.orbTargetY, centerY, flyProgress, centerY);
            float orbShrinkScale = (flyProgress * (-0.46666664f)) + 1.0f;
            canvas.save();
            canvas.translate(orbX, orbY);
            float orbScale = orbShrinkScale * orbPulseScale;
            canvas.scale(orbScale, orbScale);
            float orbRadius = 60.0f * uiScale;
            paint.setColor(this.colorOverlayHex);
            canvas.drawCircle(0.0f, 0.0f, orbRadius, paint);
            Path scratchPath = this.scratchPath;
            scratchPath.reset();
            Path.Direction direction = Path.Direction.CW;
            scratchPath.addCircle(0.0f, 0.0f, orbRadius, direction);
            Path cutoutPath = this.cutoutPath;
            cutoutPath.reset();
            cutoutPath.addCircle(0.0f, uiScale * 2.0f, orbRadius, direction);
            scratchPath.op(cutoutPath, Path.Op.DIFFERENCE);
            paint.setColor(this.colorOrbHighlight);
            canvas.drawPath(scratchPath, paint);
            float crystalSize = 70.0f * uiScale;
            float crystalScale = crystalSize / 100.0f;
            canvas.save();
            float crystalOffset = (-crystalSize) / 2.0f;
            canvas.translate(crystalOffset, crystalOffset);
            canvas.scale(crystalScale, crystalScale);
            int iceColor = this.colorIce;
            drawPolygon(canvas, iceColor, 34.0f, 22.0f, 84.0f, 22.0f, 76.0f, 34.0f, 26.0f, 34.0f);
            drawPolygon(canvas, accentColor, 62.0f, 40.0f, 74.0f, 40.0f, 44.0f, 62.0f, 32.0f, 62.0f);
            drawPolygon(canvas, iceColor, 14.0f, 68.0f, 64.0f, 68.0f, 56.0f, 80.0f, 6.0f, 80.0f);
            int accent50Color = this.colorAccent50;
            drawPolygon(canvas, accent50Color, 70.0f, 68.0f, 82.0f, 68.0f, 74.0f, 80.0f, 62.0f, 80.0f);
            drawPolygon(canvas, accent50Color, 88.0f, 22.0f, 94.0f, 22.0f, 86.0f, 34.0f, 80.0f, 34.0f);
            canvas.restore();
            canvas.restore();
        }
        float elapsedForText = this.elapsedMs;
        if (elapsedForText < 800.0f || elapsedForText > 1750.0f) {
            return;
        }
        float countProgress = 1.0f - ((float) Math.pow(1.0f - td1.r(elapsedForText, 600.0f, 700.0f), 3.0d));
        String percentText = Math.round(this.ramUsageBeforePercent - ((this.ramUsageBeforePercent - this.ramUsageAfterPercent) * countProgress)) + "%";
        String freedText = "+" + String.format(Locale.US, "%.1f", Float.valueOf(this.freedGigabytes * countProgress)).replace('.', ',') + " GB";
        float elapsedForTextPhase = this.elapsedMs;
        if (elapsedForTextPhase < 1500.0f) {
            float textInProgress = td1.r(elapsedForTextPhase, 800.0f, 400.0f);
            PathInterpolator textInInterpolator = AnimInterpolators.b;
            textAlphaProgress = td1.m(textInProgress, textInInterpolator, new float[]{0.0f, 0.6f, 1.0f}, new float[]{0.0f, 1.0f, 1.0f});
            textScale = td1.m(textInProgress, textInInterpolator, new float[]{0.0f, 0.6f, 1.0f}, new float[]{0.6f, 1.06f, 1.0f});
            textOffsetY = 0.0f;
        } else {
            float textOutProgress = AnimInterpolators.h.getInterpolation(td1.r(elapsedForTextPhase, 1500.0f, 250.0f));
            textAlphaProgress = 1.0f - textOutProgress;
            textOffsetY = textOutProgress * 8.0f;
            textScale = 1.0f;
        }
        float textAlpha = td1.e(textAlphaProgress);
        if (textAlpha <= 0.0f) {
            return;
        }
        float textAnchorY = centerY + (80.0f * uiScale);
        Paint percentPaint = this.percentTextPaint;
        float textLineHeight = OverlayTheme.k(percentPaint, true);
        float textBaselineY = OverlayTheme.c(percentPaint, true, textAnchorY);
        float percentWidth = percentPaint.measureText(percentText);
        Paint freedPaint = this.freedTextPaint;
        float freedWidth = freedPaint.measureText(freedText);
        float textGap = uiScale * 14.0f;
        float textStartX = centerX - (((percentWidth + textGap) + freedWidth) / 2.0f);
        int textLayer = canvas.saveLayerAlpha(0.0f, textAnchorY - textLineHeight, viewWidth, (textLineHeight * 2.0f) + textAnchorY + (8.0f * uiScale), Math.round(textAlpha * 255.0f));
        canvas.translate(0.0f, textOffsetY * uiScale);
        canvas.scale(textScale, textScale, centerX, (textLineHeight / 2.0f) + textAnchorY);
        OverlayTheme.d(canvas, percentPaint, percentText, textStartX, textBaselineY);
        OverlayTheme.d(canvas, freedPaint, freedText, textStartX + percentWidth + textGap, textBaselineY);
        canvas.restoreToCount(textLayer);
    }
}
