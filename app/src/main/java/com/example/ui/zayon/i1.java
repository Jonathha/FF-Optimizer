package com.example.ui.zayon;

import com.example.R;

import android.content.BroadcastReceiver;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.zayon.optimize.overlay.ResolutionManager$RevertReceiver;
import com.zayon.optimize.ui.gamelab.StepperView;
import com.example.ui.zayon.gamespace.GsBackdropView;
import com.example.ui.zayon.modemain.HoldButtonView;
import java.util.regex.Matcher;

public final /* synthetic */ class i1 implements FloatTweenCallback, AdbConnectCallback, ShellLineCallback, dt0 {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ i1(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // defpackage.ShellLineCallback
    public void b(String str) {
        String str2;
        String strTrim;
        int iIndexOf;
        int i;
        int i2 = this.h;
        boolean z = false;
        int i3 = 1;
        Object obj = this.i;
        switch (i2) {
            case 4:
                ForegroundAppWatcher jxVar = (ForegroundAppWatcher) obj;
                if (!jxVar.h) {
                    int iIndexOf2 = str.indexOf(91);
                    int iLastIndexOf = str.lastIndexOf(93);
                    if (iIndexOf2 >= 0 && iLastIndexOf > iIndexOf2) {
                        jxVar.g = true;
                        String[] strArrSplit = str.substring(iIndexOf2 + 1, iLastIndexOf).split(",");
                        if (str.contains("set_resumed_activity")) {
                            if (strArrSplit.length >= 2 && (iIndexOf = (strTrim = strArrSplit[1].trim()).indexOf(47)) > 0) {
                                String strSubstring = strTrim.substring(0, iIndexOf);
                                if (strSubstring.equals(jxVar.b)) {
                                    jxVar.i = true;
                                }
                                jxVar.d.post(new ForegroundAppUpdateRunnable(jxVar, strSubstring, i3));
                            }
                            break;
                        } else {
                            int i4 = 3;
                            if (str.contains("am_crash")) {
                                if (Build.VERSION.SDK_INT >= 34 && "1".equals(strArrSplit[strArrSplit.length - 1].trim())) {
                                    z = true;
                                }
                                if (strArrSplit.length >= 3 && jxVar.i && (str2 = jxVar.b) != null && str2.equals(strArrSplit[2].trim()) && !z) {
                                    jxVar.j = true;
                                    break;
                                }
                            } else if (str.contains("am_proc_died") && strArrSplit.length >= 3 && jxVar.b != null && jxVar.i && jxVar.b.equals(strArrSplit[2].trim())) {
                                boolean z2 = jxVar.j;
                                jxVar.j = false;
                                jxVar.d.post(new r1(jxVar, z2, i4));
                                break;
                            }
                        }
                    }
                }
                break;
            case 10:
                NetworkPingMonitor pingMonitor = (NetworkPingMonitor) obj;
                Matcher matcher = NetworkPingMonitor.PING_TIME_PATTERN.matcher(str);
                if (matcher.find()) {
                    try {
                        pingMonitor.lastPingMs = Float.parseFloat(matcher.group(1));
                        pingMonitor.pingSampleReady = true;
                    } catch (NumberFormatException unused) {
                        return;
                    }
                }
                break;
            default:
                int[] iArr = (int[]) obj;
                try {
                    i = Integer.parseInt(str.trim());
                } catch (NumberFormatException unused2) {
                    i = -1;
                }
                iArr[0] = i;
                break;
        }
    }

    @Override // defpackage.dt0
    public void e(boolean z, boolean z2) {
        BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.i;
        int i = ResolutionManager$RevertReceiver.a;
        pendingResult.finish();
    }

    @Override // defpackage.FloatTweenCallback
    public void h(float f) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 0:
                LinearLayout linearLayout = ((m1) obj).e;
                linearLayout.setScaleX(f);
                linearLayout.setScaleY(f);
                break;
            case 6:
                ((wf0) obj).setAlpha(f);
                break;
            case 7:
                ((GsBackdropView) obj).setImageOpacity(f);
                break;
            case 9:
                HoldButtonView holdButtonView = ((GameLaunchSheet) obj).D;
                holdButtonView.fillProgress = f;
                holdButtonView.stripeOffset = 0.0f;
                holdButtonView.invalidate();
                break;
            case 13:
                OverlayControlsView yl0Var = (OverlayControlsView) obj;
                yl0Var.o = f;
                yl0Var.invalidate();
                break;
            case 14:
                ((TouchSensitivityPanelView) obj).invalidate();
                break;
            case 18:
                ((FrameLayout) obj).setAlpha(f);
                break;
            case 21:
                StepperView stepperView = (StepperView) obj;
                int i2 = StepperView.E;
                stepperView.B = f;
                stepperView.invalidate();
                break;
            default:
                View view = ((TextureSegmentedTabHelper) obj).a;
                view.setScaleX(f);
                view.setScaleY(f);
                break;
        }
    }

    @Override // defpackage.AdbConnectCallback
    public void j(String str, boolean z) {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 1:
                ((PrivilegeManager) obj).h();
                break;
            case 12:
                vl0 vl0Var = (vl0) obj;
                vl0Var.q = false;
                vl0Var.m.setText(com.example.R.string.gl_pair_connect);
                vl0Var.g(str, !z);
                if (z) {
                    vl0Var.d.postDelayed(new AdbPairSheetRunnable(vl0Var, 1), 1200L);
                }
                break;
        }
    }
}
