package com.example.ui.zayon;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public final /* synthetic */ class n1 implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ PrivilegeManager i;

    public /* synthetic */ n1(PrivilegeManager v1Var, int i) {
        this.h = i;
        this.i = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PrivilegeManager v1Var = this.i;
        switch (this.h) {
            case 0:
                if (!v1Var.g() || v1Var.g.d || v1Var.g.d()) {
                    return;
                }
                try {
                    Socket socket = new Socket();
                    try {
                        socket.connect(new InetSocketAddress("127.0.0.1", 5555), 300);
                        socket.close();
                        v1Var.b.post(new n1(v1Var, 1));
                        return;
                    } catch (Throwable th) {
                        try {
                            socket.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                    return;
                }
            case 1:
                if (v1Var.g.d) {
                    return;
                }
                v1Var.g.c(5555, new i1(1, v1Var));
                return;
            case 2:
                iu iuVarB = v1Var.d.b("id -u");
                v1Var.b.post(new r1(v1Var, iuVarB.a() && iuVarB.a.trim().equals("0"), 0));
                return;
            default:
                v1Var.h();
                return;
        }
    }
}
