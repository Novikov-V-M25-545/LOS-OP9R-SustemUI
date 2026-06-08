package com.android.systemui.stylus;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.InputDevice;
import androidx.core.app.NotificationCompat$Builder;
import androidx.core.app.NotificationManagerCompat;
import com.android.systemui.shared.hardware.InputManagerKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Iterator;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.FilteringSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusUsiPowerUI$refresh$1 implements Runnable {
    public /* synthetic */ StylusUsiPowerUI this$0;

    @Override // java.lang.Runnable
    public final void run() {
        StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
        boolean z = !Float.isNaN(stylusUsiPowerUI.batteryCapacity) && stylusUsiPowerUI.batteryCapacity <= 0.16f;
        StylusUsiPowerUI stylusUsiPowerUI2 = this.this$0;
        if (!stylusUsiPowerUI2.suppressed) {
            Iterator it = InputManagerKt.getInputDeviceSequence(stylusUsiPowerUI2.inputManager).iterator();
            while (true) {
                FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it;
                if (anonymousClass1.hasNext()) {
                    InputDevice inputDevice = (InputDevice) anonymousClass1.next();
                    if (inputDevice.supportsSource(16386) && inputDevice.getBluetoothAddress() != null) {
                        break;
                    }
                } else if (z) {
                    StylusUsiPowerUI stylusUsiPowerUI3 = this.this$0;
                    NotificationCompat$Builder notificationCompat$Builder = new NotificationCompat$Builder(stylusUsiPowerUI3.context, "BAT");
                    notificationCompat$Builder.mNotification.icon = R.drawable.ic_power_low;
                    notificationCompat$Builder.mNotification.deleteIntent = PendingIntent.getBroadcast(stylusUsiPowerUI3.context, 0, new Intent("StylusUsiPowerUI.dismiss").setPackage(stylusUsiPowerUI3.context.getPackageName()), 67108864);
                    notificationCompat$Builder.mContentIntent = PendingIntent.getBroadcast(stylusUsiPowerUI3.context, 0, new Intent("StylusUsiPowerUI.click").setPackage(stylusUsiPowerUI3.context.getPackageName()), 67108864);
                    notificationCompat$Builder.mContentTitle = NotificationCompat$Builder.limitCharSequenceLength(stylusUsiPowerUI3.context.getString(R.string.stylus_battery_low_percentage, NumberFormat.getPercentInstance().format(Float.valueOf(stylusUsiPowerUI3.batteryCapacity))));
                    notificationCompat$Builder.mContentText = NotificationCompat$Builder.limitCharSequenceLength(stylusUsiPowerUI3.context.getString(R.string.stylus_battery_low_subtitle));
                    notificationCompat$Builder.mLocalOnly = true;
                    notificationCompat$Builder.setFlag(8);
                    notificationCompat$Builder.setFlag(16);
                    Notification notificationBuild = notificationCompat$Builder.build();
                    boolean z2 = Build.IS_DEBUGGABLE;
                    String simpleName = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "";
                    }
                    if (z2) {
                        Log.println(3, simpleName, "Show or update USI low battery notification at " + stylusUsiPowerUI3.batteryCapacity + ".");
                    }
                    stylusUsiPowerUI3.logUiEvent(StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_SHOWN);
                    NotificationManagerCompat notificationManagerCompat = stylusUsiPowerUI3.notificationManager;
                    int i = StylusUsiPowerUI.USI_NOTIFICATION_ID;
                    notificationManagerCompat.getClass();
                    Bundle bundle = notificationBuild.extras;
                    if (bundle == null || !bundle.getBoolean("android.support.useSideChannel")) {
                        notificationManagerCompat.mNotificationManager.notify(null, i, notificationBuild);
                        return;
                    }
                    String packageName = notificationManagerCompat.mContext.getPackageName();
                    NotificationManagerCompat.NotifyTask notifyTask = new NotificationManagerCompat.NotifyTask();
                    notifyTask.packageName = packageName;
                    notifyTask.id = i;
                    notifyTask.notif = notificationBuild;
                    VarHandle.storeStoreFence();
                    synchronized (NotificationManagerCompat.sLock) {
                        try {
                            if (NotificationManagerCompat.sSideChannelManager == null) {
                                NotificationManagerCompat.sSideChannelManager = new NotificationManagerCompat.SideChannelManager(notificationManagerCompat.mContext.getApplicationContext());
                            }
                            NotificationManagerCompat.sSideChannelManager.mHandler.obtainMessage(0, notifyTask).sendToTarget();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    notificationManagerCompat.mNotificationManager.cancel(null, i);
                    return;
                }
            }
        }
        StylusUsiPowerUI stylusUsiPowerUI4 = this.this$0;
        if (stylusUsiPowerUI4.suppressed || !z) {
            boolean z3 = Build.IS_DEBUGGABLE;
            String simpleName2 = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
            if (simpleName2 == null) {
                simpleName2 = "";
            }
            if (z3) {
                Log.println(3, simpleName2, "Cancelling USI low battery notification.");
            }
            stylusUsiPowerUI4.instanceId = null;
            stylusUsiPowerUI4.notificationManager.mNotificationManager.cancel(null, StylusUsiPowerUI.USI_NOTIFICATION_ID);
        }
        if (z) {
            return;
        }
        this.this$0.suppressed = false;
    }
}
