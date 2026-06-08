package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.BatteryController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryControllerImpl$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BatteryControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        BatteryControllerImpl batteryControllerImpl = this.f$0;
        BatteryController.BatteryStateChangeCallback batteryStateChangeCallback = (BatteryController.BatteryStateChangeCallback) obj;
        switch (i) {
            case 0:
                batteryStateChangeCallback.onBatteryUnknownStateChanged(batteryControllerImpl.mStateUnknown);
                break;
            case 1:
                batteryStateChangeCallback.onPowerSaveChanged(batteryControllerImpl.mPowerSave);
                break;
            case 2:
                batteryStateChangeCallback.onWirelessChargingChanged(batteryControllerImpl.mWirelessCharging);
                break;
            case 3:
                batteryStateChangeCallback.onIsIncompatibleChargingChanged(batteryControllerImpl.mIsIncompatibleCharging);
                break;
            case 4:
                batteryStateChangeCallback.onBatteryLevelChanged(batteryControllerImpl.mLevel, batteryControllerImpl.mPluggedIn, batteryControllerImpl.mCharging);
                break;
            default:
                batteryStateChangeCallback.onIsBatteryDefenderChanged(batteryControllerImpl.mIsBatteryDefender);
                break;
        }
    }
}
