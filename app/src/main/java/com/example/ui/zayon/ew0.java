package com.example.ui.zayon;

import com.zayon.optimize.core.ZyCore;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public final /* synthetic */ class ew0 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ew0(int i, Object obj) {
        this.h = i;
        this.i = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.h;
        Object obj = this.i;
        switch (i) {
            case 2:
                InputStream inputStream = (InputStream) obj;
                byte[] bArr = new byte[1024];
                while (true) {
                    try {
                        if (inputStream.read(bArr) < 0) {
                            return;
                        }
                    } catch (IOException | RuntimeException unused) {
                        return;
                    }
                }
            case 12:
                UsbAdbBridge bridge = (UsbAdbBridge) obj;
                try {
                    Socket socketAccept = bridge.l.accept();
                    socketAccept.setTcpNoDelay(true);
                    bridge.m = socketAccept;
                    Thread threadUp = new Thread(new UsbAdbRelayRunnable(bridge, socketAccept, 0), "zayon-otg-up");
                    Thread threadDown = new Thread(new UsbAdbRelayRunnable(bridge, socketAccept, 1), "zayon-otg-down");
                    threadUp.setDaemon(true);
                    threadDown.setDaemon(true);
                    threadUp.start();
                    threadDown.start();
                    return;
                } catch (IOException unused2) {
                    bridge.close();
                    return;
                }
            default:
                Runnable runnable = (Runnable) obj;
                ZyCore.sync();
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
