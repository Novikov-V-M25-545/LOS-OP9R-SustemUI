package com.android.systemui.doze;

import com.android.systemui.statusbar.policy.DevicePostureController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeSensors$$ExternalSyntheticLambda0 implements DevicePostureController.Callback {
    public /* synthetic */ DozeSensors f$0;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onPostureChanged(int r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            com.android.systemui.doze.DozeSensors r0 = r0.f$0
            int r2 = r0.mDevicePosture
            if (r2 != r1) goto Lc
            goto Lbc
        Lc:
            r0.mDevicePosture = r1
            com.android.systemui.doze.DozeSensors$TriggerSensor[] r1 = r0.mTriggerSensors
            int r2 = r1.length
            r4 = 0
        L12:
            if (r4 >= r2) goto Lbc
            r5 = r1[r4]
            int r6 = r0.mDevicePosture
            int r7 = r5.mPosture
            if (r7 == r6) goto L32
            android.hardware.Sensor[] r8 = r5.mSensors
            int r9 = r8.length
            r10 = 2
            if (r9 < r10) goto L32
            int r9 = r8.length
            if (r6 < r9) goto L26
            goto L32
        L26:
            r7 = r8[r7]
            r8 = r8[r6]
            boolean r9 = java.util.Objects.equals(r7, r8)
            if (r9 == 0) goto L35
            r5.mPosture = r6
        L32:
            r3 = 0
            goto Lb8
        L35:
            boolean r9 = r5.mRegistered
            r10 = 0
            java.lang.String r11 = "DozeLog"
            if (r9 == 0) goto L6f
            com.android.systemui.doze.DozeSensors r9 = com.android.systemui.doze.DozeSensors.this
            com.android.systemui.util.sensors.AsyncSensorManager r9 = r9.mSensorManager
            boolean r9 = r9.cancelTriggerSensor(r5, r7)
            com.android.systemui.doze.DozeSensors r12 = com.android.systemui.doze.DozeSensors.this
            com.android.systemui.doze.DozeLog r12 = r12.mDozeLog
            java.lang.String r13 = r7.toString()
            com.android.systemui.doze.DozeLogger r12 = r12.mLogger
            com.android.systemui.log.LogBuffer r12 = r12.buffer
            com.android.systemui.log.core.LogLevel r14 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda3 r15 = new com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda3
            r3 = 1
            r15.<init>(r3)
            com.android.systemui.log.core.LogMessage r3 = r12.obtain(r11, r14, r15, r10)
            r14 = r3
            com.android.systemui.log.LogMessageImpl r14 = (com.android.systemui.log.LogMessageImpl) r14
            r14.str1 = r13
            r14.bool1 = r9
            java.lang.String r9 = "posture changed"
            r14.str2 = r9
            r12.commit(r3)
            r3 = 0
            r5.mRegistered = r3
            goto L70
        L6f:
            r3 = 0
        L70:
            r5.mPosture = r6
            r5.updateListening()
            com.android.systemui.doze.DozeSensors r6 = com.android.systemui.doze.DozeSensors.this
            com.android.systemui.doze.DozeLog r6 = r6.mDozeLog
            int r9 = r5.mPosture
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "DozeSensors swap {"
            r12.<init>(r13)
            r12.append(r7)
            java.lang.String r7 = "} => {"
            r12.append(r7)
            r12.append(r8)
            java.lang.String r7 = "}, mRegistered="
            r12.append(r7)
            boolean r5 = r5.mRegistered
            r12.append(r5)
            java.lang.String r5 = r12.toString()
            com.android.systemui.doze.DozeLogger r6 = r6.mLogger
            com.android.systemui.log.LogBuffer r6 = r6.buffer
            com.android.systemui.log.core.LogLevel r7 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda0 r8 = new com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda0
            r12 = 27
            r8.<init>(r12)
            com.android.systemui.log.core.LogMessage r7 = r6.obtain(r11, r7, r8, r10)
            r8 = r7
            com.android.systemui.log.LogMessageImpl r8 = (com.android.systemui.log.LogMessageImpl) r8
            r8.int1 = r9
            r8.str1 = r5
            r6.commit(r7)
        Lb8:
            int r4 = r4 + 1
            goto L12
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeSensors$$ExternalSyntheticLambda0.onPostureChanged(int):void");
    }
}
