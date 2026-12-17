package com.example.ui.zayon;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.os.Build;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public final class UsbAdbBridge implements Closeable {
    public final UsbDeviceConnection h;
    public final UsbInterface i;
    public final UsbEndpoint j;
    public final UsbEndpoint k;
    public final ServerSocket l;
    public volatile Socket m;
    public volatile boolean n;

    public UsbAdbBridge(UsbManager usbManager, UsbDevice usbDevice) throws IOException {
        UsbInterface usbInterfaceA = a(usbDevice);
        this.i = usbInterfaceA;
        if (usbInterfaceA == null) {
            b.m("USB debugging HP Target belum aktif");
            throw null;
        }
        UsbEndpoint usbEndpoint = null;
        UsbEndpoint usbEndpoint2 = null;
        for (int i = 0; i < this.i.getEndpointCount(); i++) {
            UsbEndpoint endpoint = this.i.getEndpoint(i);
            if (endpoint.getType() == 2) {
                if (endpoint.getDirection() == 128) {
                    usbEndpoint = endpoint;
                } else {
                    usbEndpoint2 = endpoint;
                }
            }
        }
        if (usbEndpoint == null || usbEndpoint2 == null) {
            b.m("Endpoint ADB tidak lengkap");
            throw null;
        }
        this.j = usbEndpoint;
        this.k = usbEndpoint2;
        UsbDeviceConnection usbDeviceConnectionOpenDevice = usbManager.openDevice(usbDevice);
        this.h = usbDeviceConnectionOpenDevice;
        if (usbDeviceConnectionOpenDevice == null) {
            b.m("Tidak bisa membuka USB (izin ditolak?)");
            throw null;
        }
        if (!usbDeviceConnectionOpenDevice.claimInterface(this.i, true)) {
            usbDeviceConnectionOpenDevice.close();
            b.m("Interface ADB sedang dipakai aplikasi lain");
            throw null;
        }
        this.l = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"));
        Thread thread = new Thread(new ew0(12, this), "zayon-otg-accept");
        thread.setDaemon(true);
        thread.start();
    }

    public static UsbInterface a(UsbDevice usbDevice) {
        for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
            UsbInterface usbInterface = usbDevice.getInterface(i);
            if (usbInterface.getInterfaceClass() == 255 && usbInterface.getInterfaceSubclass() == 66 && usbInterface.getInterfaceProtocol() == 1 && usbInterface.getEndpointCount() >= 2) {
                return usbInterface;
            }
        }
        return null;
    }

    public final void b(int i, byte[] bArr) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int iBulkTransfer = this.h.bulkTransfer(this.k, bArr, i2, Build.VERSION.SDK_INT >= 28 ? i - i2 : Math.min(16384, i - i2), 5000);
            if (iBulkTransfer < 0) {
                b.m("Kirim USB gagal");
                return;
            }
            i2 += iBulkTransfer;
        }
        UsbEndpoint usbEndpoint = this.k;
        int maxPacketSize = usbEndpoint.getMaxPacketSize();
        if (maxPacketSize <= 0 || i % maxPacketSize != 0) {
            return;
        }
        this.h.bulkTransfer(usbEndpoint, new byte[0], 0, 5000);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.n) {
            return;
        }
        this.n = true;
        try {
            Socket socket = this.m;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException unused) {
        }
        try {
            this.l.close();
        } catch (IOException unused2) {
        }
        try {
            this.h.releaseInterface(this.i);
        } catch (Throwable unused3) {
        }
        this.h.close();
    }
}
