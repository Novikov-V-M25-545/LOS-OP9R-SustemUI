package com.android.systemui.util.sensors;

import android.hardware.Sensor;
import android.hardware.TriggerEventListener;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ TriggerEventListener f$1;
    public /* synthetic */ Sensor f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AsyncSensorManager asyncSensorManager = this.f$0;
                TriggerEventListener triggerEventListener = this.f$1;
                Sensor sensor = this.f$2;
                if (!asyncSensorManager.mInner.cancelTriggerSensor(triggerEventListener, sensor)) {
                    Log.e("AsyncSensorManager", "Canceling " + triggerEventListener + " for " + sensor + " failed.");
                }
                break;
            default:
                AsyncSensorManager asyncSensorManager2 = this.f$0;
                TriggerEventListener triggerEventListener2 = this.f$1;
                Sensor sensor2 = this.f$2;
                if (!asyncSensorManager2.mInner.requestTriggerSensor(triggerEventListener2, sensor2)) {
                    Log.e("AsyncSensorManager", "Requesting " + triggerEventListener2 + " for " + sensor2 + " failed.");
                }
                break;
        }
    }
}
