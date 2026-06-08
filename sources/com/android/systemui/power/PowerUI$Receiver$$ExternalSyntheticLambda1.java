package com.android.systemui.power;

import android.util.Slog;
import com.android.systemui.power.PowerUI;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerUI$Receiver$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ PowerUI.Receiver f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        PowerUI.Receiver receiver = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        PowerUI powerUI = PowerUI.this;
        powerUI.mEnhancedEstimates.getClass();
        boolean zIsPowerSaveMode = powerUI.mPowerManager.isPowerSaveMode();
        boolean z2 = PowerUI.DEBUG;
        if (z2) {
            Slog.d("PowerUI", "evaluating which notification to show");
        }
        if (z2) {
            Slog.d("PowerUI", "using standard");
        }
        int i2 = powerUI.mBatteryLevel;
        int i3 = powerUI.mBatteryStatus;
        int[] iArr = powerUI.mLowBatteryReminderLevels;
        int i4 = iArr[1];
        int i5 = iArr[0];
        BatteryStateSnapshot batteryStateSnapshot = new BatteryStateSnapshot();
        batteryStateSnapshot.batteryLevel = i2;
        batteryStateSnapshot.isPowerSaver = zIsPowerSaveMode;
        batteryStateSnapshot.plugged = z;
        batteryStateSnapshot.bucket = i;
        batteryStateSnapshot.batteryStatus = i3;
        batteryStateSnapshot.severeLevelThreshold = i4;
        batteryStateSnapshot.lowLevelThreshold = i5;
        VarHandle.storeStoreFence();
        powerUI.mCurrentBatteryStateSnapshot = batteryStateSnapshot;
        powerUI.mWarnings.mCurrentBatterySnapshot = batteryStateSnapshot;
        powerUI.maybeShowHybridWarning(batteryStateSnapshot, powerUI.mLastBatteryStateSnapshot);
    }
}
