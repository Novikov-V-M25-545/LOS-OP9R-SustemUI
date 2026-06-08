package com.android.systemui.charging;

import com.android.systemui.statusbar.policy.BatteryController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 implements BatteryController.BatteryStateChangeCallback {
    public /* synthetic */ WiredChargingRippleController this$0;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBatteryLevelChanged(int r11, boolean r12, boolean r13) {
        /*
            r10 = this;
            com.android.systemui.charging.WiredChargingRippleController r10 = r10.this$0
            com.android.systemui.statusbar.policy.BatteryController r11 = r10.batteryController
            r13 = r11
            com.android.systemui.statusbar.policy.BatteryControllerImpl r13 = (com.android.systemui.statusbar.policy.BatteryControllerImpl) r13
            int r13 = r13.mPluggedChargingSource
            r0 = 4
            if (r13 != r0) goto Ld
            return
        Ld:
            com.android.systemui.statusbar.policy.BatteryControllerImpl r11 = (com.android.systemui.statusbar.policy.BatteryControllerImpl) r11
            int r11 = r11.mPluggedChargingSource
            r13 = 8
            if (r11 != r13) goto L16
            return
        L16:
            boolean r11 = r10.pluggedIn
            if (r11 != 0) goto L5c
            if (r12 == 0) goto L5c
            com.android.systemui.util.time.SystemClock r11 = r10.systemClock
            com.android.systemui.util.time.impl.SystemClockImpl r11 = (com.android.systemui.util.time.impl.SystemClockImpl) r11
            r11.getClass()
            long r0 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r11 = r10.lastTriggerTime
            if (r11 == 0) goto L50
            long r2 = r11.longValue()
            long r2 = r0 - r2
            double r2 = (double) r2
            r11 = 2000(0x7d0, float:2.803E-42)
            double r4 = (double) r11
            int r11 = r10.debounceLevel
            double r6 = (double) r11
            r8 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r6 = java.lang.Math.pow(r8, r6)
            double r6 = r6 * r4
            int r11 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r11 <= 0) goto L44
            goto L50
        L44:
            int r11 = r10.debounceLevel
            int r11 = r11 + 1
            r13 = 3
            int r11 = java.lang.Math.min(r13, r11)
            r10.debounceLevel = r11
            goto L56
        L50:
            r10.startRipple()
            r11 = 0
            r10.debounceLevel = r11
        L56:
            java.lang.Long r11 = java.lang.Long.valueOf(r0)
            r10.lastTriggerTime = r11
        L5c:
            r10.pluggedIn = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.charging.WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1.onBatteryLevelChanged(int, boolean, boolean):void");
    }
}
