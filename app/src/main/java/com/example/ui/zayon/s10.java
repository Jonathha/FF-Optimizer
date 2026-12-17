package com.example.ui.zayon;

import android.content.res.AssetFileDescriptor;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.example.ui.zayon.gamespace.GameSpaceActivity;

/* JADX INFO: loaded from: ORIGINAIS/Zayon_v1.0.6(14)_src/smali/s10.smali */
public final class s10 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ GameSpaceActivity h;

    public s10(GameSpaceActivity gameSpaceActivity) {
        this.h = gameSpaceActivity;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        boolean z = GameSpaceActivity.V0;
        final GameSpaceActivity gameSpaceActivity = this.h;
        if (gameSpaceActivity.h0) {
            return;
        }
        try {
            gameSpaceActivity.f0 = new MediaPlayer();
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = gameSpaceActivity.getResources().openRawResourceFd(com.example.R.raw.splash_game);
            try {
                gameSpaceActivity.f0.setDataSource(assetFileDescriptorOpenRawResourceFd.getFileDescriptor(), assetFileDescriptorOpenRawResourceFd.getStartOffset(), assetFileDescriptorOpenRawResourceFd.getLength());
                assetFileDescriptorOpenRawResourceFd.close();
                Surface surface = new Surface(surfaceTexture);
                gameSpaceActivity.g0 = surface;
                gameSpaceActivity.f0.setSurface(surface);
                gameSpaceActivity.f0.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
                gameSpaceActivity.f0.setLooping(false);
                gameSpaceActivity.f0.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: i10
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer) {
                        boolean z2 = GameSpaceActivity.V0;
                        int videoWidth = mediaPlayer.getVideoWidth();
                        int videoHeight = mediaPlayer.getVideoHeight();
                        GameSpaceActivity gameSpaceActivity2 = gameSpaceActivity;
                        int width = gameSpaceActivity2.L.getWidth();
                        int height = gameSpaceActivity2.L.getHeight();
                        if (videoWidth > 0 && videoHeight > 0 && width > 0 && height > 0) {
                            float f = videoWidth;
                            float f2 = videoHeight;
                            float fMin = Math.min(width / f, height / f2);
                            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gameSpaceActivity2.U.getLayoutParams();
                            layoutParams.width = Math.round(f * fMin);
                            layoutParams.height = Math.round(f2 * fMin);
                            gameSpaceActivity2.U.setLayoutParams(layoutParams);
                        }
                        mediaPlayer.start();
                    }
                });
                gameSpaceActivity.f0.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: j10
                    @Override // android.media.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer) {
                        boolean z2 = GameSpaceActivity.V0;
                        gameSpaceActivity.y(true);
                    }
                });
                gameSpaceActivity.f0.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: k10
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer, int i3, int i4) {
                        boolean z2 = GameSpaceActivity.V0;
                        gameSpaceActivity.y(true);
                        return true;
                    }
                });
                gameSpaceActivity.f0.prepareAsync();
            } catch (Throwable th) {
                if (assetFileDescriptorOpenRawResourceFd == null) {
                    throw th;
                }
                try {
                    assetFileDescriptorOpenRawResourceFd.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (Exception unused) {
            gameSpaceActivity.y(true);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        boolean z = GameSpaceActivity.V0;
        this.h.H();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
