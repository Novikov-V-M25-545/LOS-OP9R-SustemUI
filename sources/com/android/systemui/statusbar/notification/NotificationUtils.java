package com.android.systemui.statusbar.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationUtils {
    public static final int[] sLocationBase = new int[2];
    public static final int[] sLocationOffset = new int[2];

    public static int getFontScaledHeight(int i, Context context) {
        return (int) (context.getResources().getDimensionPixelSize(i) * Math.max(1.0f, context.getResources().getDisplayMetrics().scaledDensity / context.getResources().getDisplayMetrics().density));
    }

    public static float interpolate(float f, float f2, float f3) {
        return (f2 * f3) + ((1.0f - f3) * f);
    }

    public static int interpolateColors(int i, float f, int i2) {
        return Color.argb((int) interpolate(Color.alpha(i), Color.alpha(i2), f), (int) interpolate(Color.red(i), Color.red(i2), f), (int) interpolate(Color.green(i), Color.green(i2), f), (int) interpolate(Color.blue(i), Color.blue(i2), f));
    }

    public static String logKey(PipelineEntry pipelineEntry) {
        return pipelineEntry == null ? "null" : logKey(pipelineEntry.key);
    }

    public static void overrideNotificationAppName(Context context, Notification.Builder builder, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", z ? context.getString(R.string.notification_channel_device_admin) : context.getString(R.string.notification_channel_developer_important));
        builder.addExtras(bundle);
    }

    public static String logKey(String str) {
        if (str == null) {
            return "null";
        }
        return str.replace("\n", "");
    }
}
