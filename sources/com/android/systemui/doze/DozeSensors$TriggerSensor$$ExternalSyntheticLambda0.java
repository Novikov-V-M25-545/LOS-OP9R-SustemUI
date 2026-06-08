package com.android.systemui.doze;

import android.hardware.Sensor;
import android.hardware.TriggerEvent;
import com.android.systemui.doze.DozeSensors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeSensors$TriggerSensor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeSensors.TriggerSensor f$0;
    public /* synthetic */ Sensor f$1;
    public /* synthetic */ TriggerEvent f$2;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r8 = this;
            com.android.systemui.doze.DozeSensors$TriggerSensor r0 = r8.f$0
            android.hardware.Sensor r1 = r8.f$1
            android.hardware.TriggerEvent r8 = r8.f$2
            if (r1 == 0) goto L1b
            int r2 = com.android.systemui.doze.DozeSensors.TriggerSensor.$r8$clinit
            int r1 = r1.getType()
            r2 = 25
            if (r1 != r2) goto L1b
            com.android.internal.logging.UiEventLogger r1 = com.android.systemui.doze.DozeSensors.UI_EVENT_LOGGER
            com.android.systemui.doze.DozeSensors$DozeSensorsUiEvent r2 = com.android.systemui.doze.DozeSensors.DozeSensorsUiEvent.ACTION_AMBIENT_GESTURE_PICKUP
            com.android.internal.logging.UiEventLoggerImpl r1 = (com.android.internal.logging.UiEventLoggerImpl) r1
            r1.log(r2)
        L1b:
            r1 = 0
            r0.mRegistered = r1
            boolean r2 = r0.mReportsTouchCoordinates
            if (r2 == 0) goto L30
            float[] r2 = r8.values
            int r3 = r2.length
            r4 = 2
            if (r3 < r4) goto L30
            r1 = r2[r1]
            r3 = 1
            r2 = r2[r3]
            r5 = r1
            r6 = r2
            goto L34
        L30:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = r1
            r6 = r5
        L34:
            com.android.systemui.doze.DozeSensors r1 = com.android.systemui.doze.DozeSensors.this
            com.android.systemui.doze.DozeTriggers$$ExternalSyntheticLambda2 r1 = r1.mSensorCallback
            int r3 = r0.mPulseReason
            boolean r4 = r0.mPerformsProxCheck
            float[] r7 = r8.values
            com.android.systemui.doze.DozeTriggers r2 = r1.f$0
            r2.onSensor(r3, r4, r5, r6, r7)
            boolean r8 = r0.mRegistered
            if (r8 != 0) goto L4e
            boolean r8 = r0.mImmediatelyReRegister
            if (r8 == 0) goto L4e
            r0.updateListening()
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeSensors$TriggerSensor$$ExternalSyntheticLambda0.run():void");
    }
}
