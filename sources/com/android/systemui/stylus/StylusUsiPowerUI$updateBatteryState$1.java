package com.android.systemui.stylus;

import android.hardware.BatteryState;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StylusUsiPowerUI$updateBatteryState$1 implements Runnable {
    public /* synthetic */ BatteryState $batteryState;
    public /* synthetic */ int $deviceId;
    public /* synthetic */ StylusUsiPowerUI this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.inputDeviceId = Integer.valueOf(this.$deviceId);
        if (this.$batteryState.getCapacity() != this.this$0.batteryCapacity && this.$batteryState.getCapacity() > 0.0f) {
            this.this$0.batteryCapacity = this.$batteryState.getCapacity();
            StylusUsiPowerUI stylusUsiPowerUI = this.this$0;
            int i = this.$deviceId;
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(stylusUsiPowerUI.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                Log.println(3, simpleName, "Updating notification battery state to " + stylusUsiPowerUI.batteryCapacity + " for InputDevice " + i + ".");
            }
            StylusUsiPowerUI stylusUsiPowerUI2 = this.this$0;
            Handler handler = stylusUsiPowerUI2.handler;
            StylusUsiPowerUI$refresh$1 stylusUsiPowerUI$refresh$1 = new StylusUsiPowerUI$refresh$1();
            stylusUsiPowerUI$refresh$1.this$0 = stylusUsiPowerUI2;
            VarHandle.storeStoreFence();
            handler.post(stylusUsiPowerUI$refresh$1);
        }
    }
}
