package com.example.ui.zayon;

public final /* synthetic */ class GameLaunchSheetRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ GameLaunchSheet i;

    public /* synthetic */ GameLaunchSheetRunnable(GameLaunchSheet gameLaunchSheet, int i) {
        this.h = i;
        this.i = gameLaunchSheet;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        GameLaunchSheet gameLaunchSheet = this.i;
        switch (i) {
            case 0:
                gameLaunchSheet.l.animate().alpha(0.0f).translationY(gameLaunchSheet.h * (-12.0f)).setDuration(350L).setInterpolator(AnimInterpolators.a).start();
                gameLaunchSheet.N = false;
                gameLaunchSheet.Q = 0.0f;
                gameLaunchSheet.a(true);
                break;
            default:
                gameLaunchSheet.g();
                break;
        }
    }
}
