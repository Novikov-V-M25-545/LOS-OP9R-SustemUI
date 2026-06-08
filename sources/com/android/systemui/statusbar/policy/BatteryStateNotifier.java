package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BatteryStateNotifier implements BatteryController.BatteryStateChangeCallback {
    public Context context;
    public BatteryController controller;
    public DelayableExecutor delayableExecutor;
    public NotificationManager noMan;
    public boolean stateUnknown;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryUnknownStateChanged(boolean z) {
        this.stateUnknown = z;
        if (z) {
            NotificationChannel notificationChannel = new NotificationChannel("battery_status", "Battery status", 3);
            this.noMan.createNotificationChannel(notificationChannel);
            this.noMan.notify("BatteryStateNotifier", 666, new Notification.Builder(this.context, notificationChannel.getId()).setAutoCancel(false).setContentTitle(this.context.getString(R.string.battery_state_unknown_notification_title)).setContentText(this.context.getString(R.string.battery_state_unknown_notification_text)).setSmallIcon(android.R.drawable.stat_sys_battery_charge_anim3).setContentIntent(PendingIntent.getActivity(this.context, 0, new Intent("android.intent.action.VIEW", Uri.parse(this.context.getString(R.string.config_batteryStateUnknownUrl))), 67108864)).setAutoCancel(true).setOngoing(true).build());
            return;
        }
        BatteryStateNotifier$$ExternalSyntheticLambda0 batteryStateNotifier$$ExternalSyntheticLambda0 = new BatteryStateNotifier$$ExternalSyntheticLambda0();
        batteryStateNotifier$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DelayableExecutor delayableExecutor = this.delayableExecutor;
        BatteryStateNotifierKt$sam$java_lang_Runnable$0 batteryStateNotifierKt$sam$java_lang_Runnable$0 = new BatteryStateNotifierKt$sam$java_lang_Runnable$0();
        batteryStateNotifierKt$sam$java_lang_Runnable$0.function = batteryStateNotifier$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(batteryStateNotifierKt$sam$java_lang_Runnable$0, 14400000L);
    }
}
