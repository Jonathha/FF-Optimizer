package com.example.ui.zayon;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.example.R;
import java.util.Iterator;

public final class UsbOtgManager {
    public final Context a;
    public final UsbManager b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public int d = 1;
    public UsbDevice e;
    public Runnable f;
    public BroadcastReceiver g;
    public String h;
    public boolean i;

    public UsbOtgManager(Context context) {
        this.a = context;
        this.b = (UsbManager) context.getSystemService("usb");
    }

    public final void a() {
        UsbDevice next;
        int i = this.d;
        if (i != 2 && i != 4) {
            UsbManager usbManager = this.b;
            Context context = this.a;
            if (usbManager == null || !context.getPackageManager().hasSystemFeature("android.hardware.usb.host")) {
                b(1, context.getString(com.example.R.string.pr_otg_no_host), true);
                return;
            }
            Iterator<UsbDevice> it = usbManager.getDeviceList().values().iterator();
            UsbDevice usbDevice = null;
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (UsbAdbBridge.a(next) != null) {
                    break;
                }
                usbDevice = next;
            }
            if (next == null) {
                b(1, usbDevice != null ? context.getString(com.example.R.string.pr_otg_target_no_dbg) : context.getString(com.example.R.string.pr_otg_not_found), true);
                return;
            }
            this.e = next;
            if (usbManager.hasPermission(next)) {
                b(3, context.getString(com.example.R.string.pr_otg_found), false);
                return;
            }
            b(2, context.getString(com.example.R.string.pr_otg_approve_usb), false);
            BroadcastReceiver receiver = this.g;
            if (receiver != null) {
                try {
                    context.unregisterReceiver(receiver);
                } catch (IllegalArgumentException unused) {
                }
                this.g = null;
            }
            BroadcastReceiver permissionReceiver = new BroadcastReceiver() {
                @Override
                public void onReceive(Context ctx, Intent intent) {
                    BroadcastReceiver current = UsbOtgManager.this.g;
                    if (current != null) {
                        try {
                            UsbOtgManager.this.a.unregisterReceiver(current);
                        } catch (IllegalArgumentException unused) {
                        }
                        UsbOtgManager.this.g = null;
                    }
                    if (intent != null && intent.getBooleanExtra("permission", false)) {
                        UsbOtgManager.this.b(3, UsbOtgManager.this.a.getString(com.example.R.string.pr_otg_found), false);
                    } else {
                        UsbOtgManager.this.b(1, UsbOtgManager.this.a.getString(com.example.R.string.pr_otg_usb_denied), true);
                    }
                }
            };
            this.g = permissionReceiver;
            qv3.g(context, permissionReceiver, new IntentFilter("com.zayon.optimize.USB_PERMISSION"), null, 4);
            usbManager.requestPermission(next, PendingIntent.getBroadcast(context, 4501, new Intent("com.zayon.optimize.USB_PERMISSION").setPackage(context.getPackageName()), 134217728 | (Build.VERSION.SDK_INT >= 31 ? 33554432 : 0)));
        }
    }

    public final void b(int i, String str, boolean z) {
        this.d = i;
        this.h = str;
        this.i = z;
        Runnable runnable = this.f;
        if (runnable != null) {
            runnable.run();
        }
    }
}
