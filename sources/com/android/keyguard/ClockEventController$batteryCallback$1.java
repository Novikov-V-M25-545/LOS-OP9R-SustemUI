package com.android.keyguard;

import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.statusbar.policy.BatteryController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$batteryCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
        ClockController clockController;
        ClockEventController clockEventController = this.this$0;
        if (!clockEventController.isPreview && clockEventController.isKeyguardVisible && !clockEventController.isCharging && z2 && (clockController = clockEventController.clock) != null) {
            clockController.getSmallClock().getAnimations().charge();
            clockController.getLargeClock().getAnimations().charge();
        }
        clockEventController.isCharging = z2;
    }
}
