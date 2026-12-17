package com.zayon.optimize.ui.gamelab;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;

import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.R;
import com.example.ui.zayon.ZyBox;

import java.util.Arrays;
import java.util.Locale;


/*
 * Reconstructed from:
 *   CODIGO_DESCOMPILADO/java/com/zayon/optimize/ui/gamelab/TouchTestActivity.java (JADX)
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/smali/com/zayon/optimize/ui/gamelab/TouchTestActivity.smali
 * Layout and ids:
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/res/layout/activity_touch_test.xml
 *   ORIGINAIS/Zayon_v1.0.6(14)_src/res/values/public.xml
 *
 * Every numeric resource id was replaced by its named R constant. The R8 merged
 * dispatchers s1/oh0/ew0 were replaced by the behaviour they encoded. The result
 * calculation of x() follows the Smali, not the JADX control flow (JADX lost the
 * separate mode-4 branch).
 *
 * FF adaptation: public AndroidX activity, inset and back-dispatch APIs replace
 * the original app's shared obfuscated window helpers.
 */
public class TouchTestActivity extends ComponentActivity {

    /** Titles per test mode: grid, ghost, multi, samp, jit. */
    public static final int[] P = {
            R.string.gl_test_title_grid,
            R.string.gl_test_title_ghost,
            R.string.gl_test_title_multi,
            R.string.gl_test_title_samp,
            R.string.gl_test_title_jit
    };

    /** Hints per test mode: grid, ghost, multi, samp, jit. */
    public static final int[] Q = {
            R.string.gl_tt_hint_grid,
            R.string.gl_tt_hint_ghost,
            R.string.gl_tt_hint_multi,
            R.string.gl_tt_hint_samp,
            R.string.gl_tt_hint_jit
    };

    /** Shared-preferences mode keys, recovered from td1.m. */
    private static final String[] MODE_KEYS = {"grid", "ghost", "multi", "samp", "jit"};

    private static final PathInterpolator EASE_DEFAULT =
            new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f); // AnimInterpolators.h
    private static final PathInterpolator EASE_OUT =
            new PathInterpolator(0.32f, 0.72f, 0.0f, 1.0f); // AnimInterpolators.a
    private static final PathInterpolator OVERSHOOT =
            new PathInterpolator(0.34f, 1.56f, 0.64f, 1.0f); // AnimInterpolators.b

    public TouchTestView G;
    public TextView H;
    public View I;
    public View J;
    public int K;
    public int L;
    public boolean M;
    public ValueAnimator N;
    public final Handler F = new Handler(Looper.getMainLooper());

    /**
     * Session poll, reconstructed from s1.c(): trims the sample window in mode 3,
     * refreshes the live metric and schedules itself every 50 ms until the grid
     * is complete or the ghost countdown ends.
     */
    public final Runnable O = new Runnable() {
        @Override
        public void run() {
            TouchTestView view = TouchTestActivity.this.G;
            if (view.H == 3 && !view.V.isEmpty()) {
                long now = SystemClock.uptimeMillis();
                while (!view.V.isEmpty() && now - view.V.peekFirst().longValue() >= 1000) {
                    view.V.removeFirst();
                }
                view.W = view.V.size();
            }
            TouchTestActivity.this.y();
            if (TouchTestActivity.this.K != 1 || TouchTestActivity.this.M
                    || TouchTestActivity.this.G.b() > 0) {
                TouchTestActivity.this.F.postDelayed(this, 50L);
            } else {
                TouchTestActivity.this.x();
            }
        }
    };

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_touch_test);
        applyEdgeToEdge();
        this.K = Math.max(0, Math.min(P.length - 1, getIntent().getIntExtra("test", 0)));
        this.L = Math.max(1, Math.min(10, getIntent().getIntExtra("max_fingers", 10)));
        this.G = (TouchTestView) findViewById(R.id.tt_area);
        this.H = (TextView) findViewById(R.id.tt_metric);
        this.I = findViewById(R.id.tt_result);
        this.J = findViewById(R.id.tt_done);
        this.G.setListener(this);
        findViewById(R.id.tt_close).setOnClickListener(view -> w(0));
        findViewById(R.id.tt_close2).setOnClickListener(view -> w(0));
        this.J.setOnClickListener(view -> x());
        findViewById(R.id.tt_retry).setOnClickListener(view -> v());
        // FF does not expose a matching, nonprivileged "fix" action here.
        findViewById(R.id.tt_tofix).setVisibility(View.GONE);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() { w(0); }
        });
        View root = findViewById(R.id.tt_root);
        root.setAlpha(0.0f);
        root.setScaleX(1.04f);
        root.setScaleY(1.04f);
        root.animate().alpha(1.0f).setDuration(300L).setInterpolator(EASE_DEFAULT).start();
        root.animate().scaleX(1.0f).scaleY(1.0f).setDuration(400L).setInterpolator(EASE_OUT).start();
        v();
    }

    /** Compatibility adapter for the recovered app's shared Android window helpers. */
    private void applyEdgeToEdge() {
        final View root = findViewById(R.id.tt_root);
        final int topClearance = Math.round(48f * getResources().getDisplayMetrics().density);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, windowInsets) -> {
            Insets bars = windowInsets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(bars.left, Math.max(0, bars.top - topClearance), bars.right, bars.bottom);
            return windowInsets;
        });
        ViewCompat.requestApplyInsets(root);
    }

    @Override
    public final void onDestroy() {
        this.F.removeCallbacksAndMessages(null);
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.G != null) {
            this.G.K = false;
            // Delayed grid completion uses the View queue, separate from F.
            this.G.setListener(null);
        }
        super.onDestroy();
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.F.removeCallbacks(this.O);
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.M) {
            return;
        }
        this.F.removeCallbacks(this.O);
        this.F.post(this.O);
    }

    /** Resets the current mode and starts a fresh run. */
    public final void v() {
        this.M = false;
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.I.animate().cancel();
        this.I.setAlpha(0.0f);
        this.I.setVisibility(View.GONE);
        ((TextView) findViewById(R.id.tt_title)).setText(P[this.K]);
        ((TextView) findViewById(R.id.tt_hint)).setText(Q[this.K]);
        this.J.setVisibility(this.K != 1 ? View.VISIBLE : View.GONE);
        TouchTestView touchTestView = this.G;
        touchTestView.H = this.K;
        touchTestView.J = false;
        touchTestView.K = true;
        Arrays.fill(touchTestView.L, false);
        touchTestView.N = 0;
        touchTestView.O = false;
        touchTestView.Q.clear();
        touchTestView.R = false;
        touchTestView.S.clear();
        touchTestView.T = 0;
        touchTestView.U.clear();
        touchTestView.V.clear();
        touchTestView.a0 = 0;
        touchTestView.W = 0;
        touchTestView.b0 = -1.0f;
        touchTestView.P = SystemClock.uptimeMillis();
        touchTestView.postInvalidateOnAnimation();
        y();
        this.F.removeCallbacks(this.O);
        this.F.post(this.O);
    }

    public final void w(int i) {
        setResult(i);
        finish();
        overridePendingTransition(0, android.R.anim.fade_out);
    }

    /**
     * Ends the run, persists the result and shows the result sheet.
     *
     * rawValue is what is stored in "<mode>_n"; score is the 0..100 ring value.
     * They differ in modes 1..4, exactly as in the Smali.
     */
    public final void x() {
        if (this.M) {
            return;
        }
        this.M = true;
        this.F.removeCallbacks(this.O);
        TouchTestView touchTestView = this.G;
        touchTestView.J = true;
        if (touchTestView.H == 0) {
            touchTestView.O = true;
        }
        touchTestView.S.clear();
        touchTestView.invalidate();

        final int rawValue;
        final int score;
        final String value;
        final String detail;
        final boolean ok;

        switch (this.K) {
            case 0: {
                rawValue = Math.round((touchTestView.N * 100.0f) / touchTestView.L.length);
                int missing = touchTestView.L.length - touchTestView.N;
                ok = rawValue >= 98;
                value = rawValue + "%";
                detail = ok
                        ? getString(R.string.gl_tt_grid_ok)
                        : getString(R.string.gl_tt_grid_bad_fmt, missing);
                score = rawValue;
                break;
            }
            case 1: {
                rawValue = touchTestView.Q.size();
                score = Math.max(0, 100 - (rawValue * 25));
                ok = rawValue == 0;
                value = getString(R.string.gl_tt_ghost_count_fmt, rawValue);
                detail = rawValue > 0
                        ? getString(R.string.gl_tt_ghost_bad_fmt, rawValue)
                        : getString(R.string.gl_tt_ghost_ok);
                break;
            }
            case 2: {
                rawValue = touchTestView.T;
                score = Math.min(100, rawValue * 10);
                ok = rawValue >= 5;
                value = getString(R.string.gl_tt_fingers_fmt, rawValue);
                detail = getString(R.string.gl_tt_multi_detail_fmt, rawValue, this.L);
                break;
            }
            case 3: {
                rawValue = Math.max(touchTestView.a0, touchTestView.W);
                score = Math.min(100, Math.round((rawValue / 240.0f) * 100.0f));
                ok = rawValue >= 100;
                value = rawValue + " Hz";
                detail = getString(R.string.gl_tt_samp_detail_fmt, rawValue);
                break;
            }
            default: {
                float deviation = touchTestView.b0;
                if (deviation < 0.0f) {
                    detail = getString(R.string.gl_tt_jit_none);
                    value = "\u2014";
                    rawValue = -1;
                    score = 0;
                    ok = false;
                } else {
                    score = Math.max(0, Math.round(100.0f - (3.0f * deviation)));
                    ok = deviation <= 8.0f;
                    value = String.format(Locale.US, "%.1f px", Float.valueOf(deviation));
                    rawValue = Math.round(10.0f * deviation);
                    detail = getString(R.string.gl_tt_jit_detail_fmt,
                            String.format(Locale.US, "%.1f", Float.valueOf(deviation)));
                }
                break;
            }
        }

        String mode = MODE_KEYS[this.K];
        Intent battery = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
        boolean charging = battery != null && battery.getIntExtra("plugged", 0) != 0;
        getSharedPreferences("zayon_touch_test", Context.MODE_PRIVATE).edit()
                .putBoolean(mode + "_has", true)
                .putBoolean(mode + "_ok", ok)
                .putString(mode + "_v", value)
                .putInt(mode + "_n", rawValue)
                .putBoolean(mode + "_chg", charging)
                .apply();

        // Compatibility with the existing FF chooser and its previously saved data.
        String ffMode = "mode_" + this.K;
        getSharedPreferences("ff_touch_test", Context.MODE_PRIVATE).edit()
                .putBoolean(ffMode + "_has", true)
                .putBoolean(ffMode + "_ok", ok)
                .putInt(ffMode + "_score", score)
                .putString(ffMode + "_detail", detail)
                .apply();

        if (this.K == 0) {
            this.F.postDelayed(() -> z(score, detail, ok), 700L);
        } else {
            z(score, detail, ok);
        }
    }

    /** Refreshes the live metric shown in tt_metric. */
    public final void y() {
        String string;
        int i = this.K;
        if (i == 0) {
            string = Math.round((this.G.N * 100.0f) / this.G.L.length) + "%";
        } else if (i != 1) {
            TouchTestView touchTestView = this.G;
            if (i == 2) {
                string = getString(R.string.gl_tt_fingers_fmt, touchTestView.S.size());
            } else if (i != 3) {
                float f = touchTestView.b0;
                string = f < 0.0f
                        ? "\u2014 px"
                        : String.format(Locale.US, "%.1f px", Float.valueOf(f));
            } else {
                string = touchTestView.W + " Hz";
            }
        } else {
            string = getString(R.string.gl_tt_seconds_fmt, this.G.b());
        }
        if (string.contentEquals(this.H.getText())) {
            return;
        }
        this.H.setText(string);
    }

    /** Shows the result sheet and animates the score ring. */
    public final void z(final int i, String str, boolean z) {
        if (isFinishing()) {
            return;
        }
        final int color = getColor(z ? R.color.zy_pf_green : R.color.zy_pf_hot);
        ZyBox zyBox = (ZyBox) findViewById(R.id.tt_pill);
        zyBox.setBg(getColor(z ? R.color.zy_gl_green_10 : R.color.zy_gl_red_10));
        zyBox.setBorderColor(getColor(z ? R.color.zy_gl_green_40 : R.color.zy_gl_red_45));
        ImageView imageView = (ImageView) findViewById(R.id.tt_pill_icon);
        imageView.setImageResource(z ? R.drawable.ic_check_circle : R.drawable.ic_error);
        imageView.setColorFilter(color);
        TextView textView = (TextView) findViewById(R.id.tt_pill_text);
        textView.setText(z ? R.string.gl_state_normal : R.string.gl_state_problem);
        textView.setTextColor(color);
        ((TextView) findViewById(R.id.tt_detail)).setText(str);
        this.I.setVisibility(View.VISIBLE);
        this.I.animate().alpha(1.0f).setDuration(350L).setInterpolator(EASE_DEFAULT).start();
        View viewFindViewById = findViewById(R.id.tt_ring_box);
        viewFindViewById.setScaleX(0.8f);
        viewFindViewById.setScaleY(0.8f);
        viewFindViewById.animate().scaleX(1.0f).scaleY(1.0f)
                .setDuration(500L).setInterpolator(OVERSHOOT).start();
        final ScoreRingView scoreRingView = (ScoreRingView) findViewById(R.id.tt_ring);
        final TextView textView2 = (TextView) findViewById(R.id.tt_score);
        scoreRingView.a(color, 0.0f);
        textView2.setText("0");
        ValueAnimator valueAnimator = this.N;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.N = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.N.setInterpolator(new DecelerateInterpolator(1.5f));
        this.N.addUpdateListener(animation -> {
            float fraction = ((Float) animation.getAnimatedValue()).floatValue();
            float target = i;
            scoreRingView.a(color, (target / 100.0f) * fraction);
            textView2.setText(String.valueOf(Math.round(target * fraction)));
        });
        this.N.start();
    }
}
