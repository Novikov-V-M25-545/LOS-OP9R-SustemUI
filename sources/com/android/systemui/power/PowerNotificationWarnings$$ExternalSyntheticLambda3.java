package com.android.systemui.power;

import android.content.DialogInterface;
import com.android.systemui.volume.Events;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PowerNotificationWarnings$$ExternalSyntheticLambda3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PowerNotificationWarnings f$0;

    public /* synthetic */ PowerNotificationWarnings$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i = this.$r8$classId;
        PowerNotificationWarnings powerNotificationWarnings = this.f$0;
        switch (i) {
            case 0:
                powerNotificationWarnings.mUsbHighTempDialog = null;
                Events.writeEvent(20, 9, Boolean.valueOf(powerNotificationWarnings.mKeyguard.isKeyguardLocked()));
                break;
            case 1:
                powerNotificationWarnings.mSaverConfirmation = null;
                powerNotificationWarnings.logEvent(BatteryWarningEvents$LowBatteryWarningEvent.SAVER_CONFIRM_DISMISS);
                break;
            case 2:
                powerNotificationWarnings.mThermalShutdownDialog = null;
                break;
            default:
                powerNotificationWarnings.mHighTempDialog = null;
                break;
        }
    }
}
