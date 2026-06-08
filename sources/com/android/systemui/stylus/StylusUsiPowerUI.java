package com.android.systemui.stylus;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusUsiPowerUI {
    public static final int USI_NOTIFICATION_ID;
    public final Context context;
    public final Handler handler;
    public Integer inputDeviceId;
    public final InputManager inputManager;
    public InstanceId instanceId;
    public final NotificationManagerCompat notificationManager;
    public boolean suppressed;
    public final UiEventLogger uiEventLogger;
    public float batteryCapacity = 1.0f;
    public final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(LineageHardwareManager.FEATURE_DISPLAY_MODES);
    public final StylusUsiPowerUI$receiver$1 receiver = new BroadcastReceiver() { // from class: com.android.systemui.stylus.StylusUsiPowerUI$receiver$1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String str;
            String action = intent.getAction();
            if (action != null) {
                int iHashCode = action.hashCode();
                if (iHashCode != -263791366) {
                    if (iHashCode == 710718844 && action.equals("StylusUsiPowerUI.dismiss")) {
                        boolean z = Build.IS_DEBUGGABLE;
                        String simpleName = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI$receiver$1.class).getSimpleName();
                        str = simpleName != null ? simpleName : "";
                        if (z) {
                            Log.println(3, str, "USI low battery notification dismissed.");
                        }
                        this.this$0.logUiEvent(StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_DISMISSED);
                        this.this$0.updateSuppression(true);
                        return;
                    }
                    return;
                }
                if (action.equals("StylusUsiPowerUI.click")) {
                    boolean z2 = Build.IS_DEBUGGABLE;
                    String simpleName2 = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI$receiver$1.class).getSimpleName();
                    str = simpleName2 != null ? simpleName2 : "";
                    if (z2) {
                        Log.println(3, str, "USI low battery notification clicked.");
                    }
                    this.this$0.logUiEvent(StylusUiEvent.STYLUS_LOW_BATTERY_NOTIFICATION_CLICKED);
                    this.this$0.updateSuppression(true);
                    if (this.this$0.inputDeviceId == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    Integer num = this.this$0.inputDeviceId;
                    num.getClass();
                    bundle.putInt("device_input_id", num.intValue());
                    try {
                        context.startActivity(new Intent("com.android.settings.STYLUS_USI_DETAILS_SETTINGS").putExtra(":settings:show_fragment_args", bundle).addFlags(67108864).addFlags(268435456));
                    } catch (ActivityNotFoundException unused) {
                        Log.e("StylusUsiPowerUI", "Cannot open USI details page.");
                    }
                }
            }
        }
    };

    /* JADX INFO: renamed from: com.android.systemui.stylus.StylusUsiPowerUI$updateSuppression$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $suppress;
        public /* synthetic */ StylusUsiPowerUI this$0;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z = this.this$0.suppressed;
            boolean z2 = this.$suppress;
            if (z == z2) {
                return;
            }
            boolean z3 = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z3) {
                Log.println(3, simpleName, "Updating notification suppression to " + z2 + ".");
            }
            StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
            stylusUsiPowerUI.suppressed = this.$suppress;
            Handler handler = stylusUsiPowerUI.handler;
            StylusUsiPowerUI$refresh$1 stylusUsiPowerUI$refresh$1 = new StylusUsiPowerUI$refresh$1();
            stylusUsiPowerUI$refresh$1.this$0 = stylusUsiPowerUI;
            VarHandle.storeStoreFence();
            handler.post(stylusUsiPowerUI$refresh$1);
        }
    }

    static {
        Reflection.getOrCreateKotlinClass(StylusUsiPowerUI.class).getSimpleName();
        USI_NOTIFICATION_ID = R.string.stylus_battery_low_percentage;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.android.systemui.stylus.StylusUsiPowerUI$receiver$1] */
    public StylusUsiPowerUI(Context context, NotificationManagerCompat notificationManagerCompat, InputManager inputManager, Handler handler, UiEventLogger uiEventLogger) {
        this.context = context;
        this.notificationManager = notificationManagerCompat;
        this.inputManager = inputManager;
        this.handler = handler;
        this.uiEventLogger = uiEventLogger;
    }

    public final InstanceId getInstanceId() {
        InstanceId instanceIdNewInstanceId = this.instanceId;
        if (instanceIdNewInstanceId == null) {
            if (instanceIdNewInstanceId == null) {
                instanceIdNewInstanceId = this.instanceIdSequence.newInstanceId();
            }
            this.instanceId = instanceIdNewInstanceId;
        }
        return this.instanceId;
    }

    public final void logUiEvent(StylusUiEvent stylusUiEvent) {
        this.uiEventLogger.logWithInstanceIdAndPosition(stylusUiEvent, ActivityManager.getCurrentUser(), this.context.getPackageName(), getInstanceId(), (int) (((double) this.batteryCapacity) * 100.0d));
    }

    public final void updateSuppression(boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$suppress = z;
        VarHandle.storeStoreFence();
        this.handler.post(anonymousClass1);
    }

    public static /* synthetic */ void getInputDeviceId$annotations() {
    }

    public static /* synthetic */ void getInstanceIdSequence$annotations() {
    }

    public static /* synthetic */ void getReceiver$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }
}
