package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.content.Context;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationContentDescription {
    public static final CharSequence contentDescForNotification(Context context, Notification notification) {
        String strLoadHeaderAppName = notification.loadHeaderAppName(context);
        if (strLoadHeaderAppName == null) {
            strLoadHeaderAppName = "";
        }
        return context.getString(R.string.accessibility_desc_notification_icon, strLoadHeaderAppName, "");
    }
}
