package com.android.systemui.util.sensors;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AsyncSensorManager asyncSensorManager = this.f$0;
                Sensor sensor = (Sensor) this.f$1;
                SensorEventListener sensorEventListener = (SensorEventListener) this.f$2;
                if (sensor != null) {
                    asyncSensorManager.mInner.unregisterListener(sensorEventListener, sensor);
                } else {
                    asyncSensorManager.mInner.unregisterListener(sensorEventListener);
                }
                break;
            default:
                AsyncSensorManager asyncSensorManager2 = this.f$0;
                asyncSensorManager2.mInner.registerDynamicSensorCallback((SensorManager.DynamicSensorCallback) this.f$1, (Handler) this.f$2);
                break;
        }
    }
}
