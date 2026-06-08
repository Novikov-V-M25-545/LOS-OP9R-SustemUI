package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PulseBatterySaverSuppressor extends VisualInterruptionCondition {
    public BatteryController batteryController;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionCondition
    public final boolean shouldSuppress() {
        return ((BatteryControllerImpl) this.batteryController).mAodPowerSave;
    }
}
