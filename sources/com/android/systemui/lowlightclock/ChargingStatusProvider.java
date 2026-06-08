package com.android.systemui.lowlightclock;

import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.fuelgauge.BatteryStatus;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChargingStatusProvider {
    public BatteryState mBatteryState;
    public LowLightClockDreamService$$ExternalSyntheticLambda1 mCallback;
    public ChargingStatusCallback mChargingStatusCallback;
    public Lazy mKeyguardIndicationController;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BatteryState {
        public BatteryStatus mBatteryStatus;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ChargingStatusCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ ChargingStatusProvider this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
            ChargingStatusProvider chargingStatusProvider = this.this$0;
            chargingStatusProvider.mBatteryState.mBatteryStatus = batteryStatus;
            chargingStatusProvider.reportStatusToCallback();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void reportStatusToCallback() {
        /*
            r6 = this;
            com.android.systemui.lowlightclock.ChargingStatusProvider$BatteryState r0 = r6.mBatteryState
            com.android.systemui.lowlightclock.LowLightClockDreamService$$ExternalSyntheticLambda1 r1 = r6.mCallback
            if (r1 == 0) goto L57
            com.android.settingslib.fuelgauge.BatteryStatus r1 = r0.mBatteryStatus
            r2 = 4
            r3 = 0
            if (r1 == 0) goto L25
            boolean r1 = r1.isPluggedIn()
            if (r1 == 0) goto L25
            com.android.settingslib.fuelgauge.BatteryStatus r1 = r0.mBatteryStatus
            if (r1 == 0) goto L25
            int r4 = r1.status
            r5 = 2
            if (r4 == r5) goto L37
            int r1 = r1.level
            r5 = 5
            if (r4 == r5) goto L37
            r4 = 100
            if (r1 < r4) goto L25
            goto L37
        L25:
            com.android.settingslib.fuelgauge.BatteryStatus r1 = r0.mBatteryStatus
            if (r1 == 0) goto L39
            boolean r1 = r1.isPluggedIn()
            if (r1 == 0) goto L39
            com.android.settingslib.fuelgauge.BatteryStatus r0 = r0.mBatteryStatus
            if (r0 == 0) goto L39
            int r0 = r0.chargingStatus
            if (r0 != r2) goto L39
        L37:
            r0 = 1
            goto L3a
        L39:
            r0 = r3
        L3a:
            com.android.systemui.lowlightclock.LowLightClockDreamService$$ExternalSyntheticLambda1 r1 = r6.mCallback
            dagger.Lazy r6 = r6.mKeyguardIndicationController
            java.lang.Object r6 = r6.get()
            com.android.systemui.statusbar.KeyguardIndicationController r6 = (com.android.systemui.statusbar.KeyguardIndicationController) r6
            java.lang.String r6 = r6.computePowerChargingStringIndication()
            com.android.systemui.lowlightclock.LowLightClockDreamService r1 = r1.f$0
            android.widget.TextView r4 = r1.mChargingStatusTextView
            r4.setText(r6)
            android.widget.TextView r6 = r1.mChargingStatusTextView
            if (r0 == 0) goto L54
            r2 = r3
        L54:
            r6.setVisibility(r2)
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.lowlightclock.ChargingStatusProvider.reportStatusToCallback():void");
    }
}
