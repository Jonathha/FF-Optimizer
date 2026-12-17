package com.example.ui.zayon;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import androidx.core.app.NotificationCompat;

public final class SimpleNotificationBuilder {
    public final Context a;
    public final String r;
    public final Notification u = new Notification();
    public CharSequence e;
    public CharSequence f;
    public int actionIcon;
    public PendingIntent actionIntent;
    public CharSequence actionTitle;
    public boolean v;

    public SimpleNotificationBuilder(Context context, String str) {
        this.a = context;
        this.r = str;
    }

    public static CharSequence c(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public final void a(int i, PendingIntent pendingIntent, CharSequence charSequence) {
        this.actionIcon = i;
        this.actionIntent = pendingIntent;
        this.actionTitle = charSequence;
    }

    public final void d(int i, boolean z) {
        if (z) {
            this.u.flags |= i;
        } else {
            this.u.flags &= ~i;
        }
    }

    public final Notification b() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this.a, this.r);
        if (this.u.icon != 0) {
            builder.setSmallIcon(this.u.icon);
        }
        if (this.e != null) {
            builder.setContentTitle(this.e);
        }
        if (this.f != null) {
            builder.setContentText(this.f);
        }
        if (this.actionTitle != null && this.actionIntent != null) {
            builder.addAction(this.actionIcon, this.actionTitle, this.actionIntent);
        }
        builder.setOngoing((this.u.flags & 2) != 0);
        builder.setLocalOnly(this.v);
        return builder.build();
    }
}
