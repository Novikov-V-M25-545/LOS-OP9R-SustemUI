package com.android.systemui.screenshot;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.UserHandle;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotNotificationsController {
    public final Context context;
    public final DevicePolicyManager devicePolicyManager;
    public final int displayId;
    public final NotificationManager notificationManager;
    public final Resources res;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        ScreenshotNotificationsController create(int i);
    }

    public ScreenshotNotificationsController(int i, Context context, NotificationManager notificationManager, DevicePolicyManager devicePolicyManager) {
        this.displayId = i;
        this.context = context;
        this.notificationManager = notificationManager;
        this.devicePolicyManager = devicePolicyManager;
        this.res = context.getResources();
    }

    public final void notifyScreenshotError(int i) {
        int i2 = this.displayId;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(this.res.getString(i), i2 != 0 ? ContentInViewNode$Request$$ExternalSyntheticOutline0.m(" (", this.res.getString(R.string.screenshot_failed_external_display_indication), ")") : "");
        Notification.Builder color = new Notification.Builder(this.context, "ALR").setTicker(this.res.getString(R.string.screenshot_failed_title)).setContentTitle(this.res.getString(R.string.screenshot_failed_title)).setContentText(strM).setSmallIcon(R.drawable.stat_notify_image_error).setWhen(System.currentTimeMillis()).setVisibility(1).setCategory("err").setAutoCancel(true).setColor(this.context.getColor(android.R.color.system_notification_accent_color));
        Intent intentCreateAdminSupportIntent = this.devicePolicyManager.createAdminSupportIntent("policy_disable_screen_capture");
        if (intentCreateAdminSupportIntent != null) {
            color.setContentIntent(PendingIntent.getActivityAsUser(this.context, 0, intentCreateAdminSupportIntent, 67108864, null, UserHandle.CURRENT));
        }
        NotificationUtils.overrideNotificationAppName(this.context, color, true);
        this.notificationManager.notify(i2 != 0 ? 1008 : 1, new Notification.BigTextStyle(color).bigText(strM).build());
    }
}
