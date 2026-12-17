package com.example.ui.zayon;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final /* synthetic */ class UsbAdbRelayRunnable implements Runnable {
    public final /* synthetic */ int h;
    public final /* synthetic */ UsbAdbBridge i;
    public final /* synthetic */ Socket j;

    public /* synthetic */ UsbAdbRelayRunnable(UsbAdbBridge t61Var, Socket socket, int i) {
        this.h = i;
        this.i = t61Var;
        this.j = socket;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.h) {
            case 0:
                UsbAdbBridge t61Var = this.i;
                Socket socket = this.j;
                try {
                    DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
                    byte[] bArr = new byte[24];
                    while (!t61Var.n) {
                        dataInputStream.readFully(bArr);
                        int i = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt(12);
                        if (i < 0 || i > 16777216) {
                            throw new IOException("Pesan ADB rusak");
                        }
                        t61Var.b(24, bArr);
                        if (i > 0) {
                            byte[] bArr2 = new byte[i];
                            dataInputStream.readFully(bArr2);
                            t61Var.b(i, bArr2);
                        }
                    }
                } catch (IOException unused) {
                } finally {
                    t61Var.close();
                }
                return;
            default:
                UsbAdbBridge t61Var2 = this.i;
                Socket socket2 = this.j;
                try {
                    OutputStream outputStream = socket2.getOutputStream();
                    byte[] bArr3 = new byte[16384];
                    while (!t61Var2.n) {
                        int iBulkTransfer = t61Var2.h.bulkTransfer(t61Var2.j, bArr3, 16384, 0);
                        if (iBulkTransfer < 0) {
                            break;
                        }
                        if (iBulkTransfer > 0) {
                            outputStream.write(bArr3, 0, iBulkTransfer);
                            outputStream.flush();
                        }
                    }
                } catch (IOException unused2) {
                } finally {
                    t61Var2.close();
                }
                return;
        }
    }
}
