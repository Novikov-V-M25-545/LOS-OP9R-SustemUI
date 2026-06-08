package com.android.systemui.util.sensors;

import com.android.systemui.plugins.SensorManagerPlugin;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AsyncSensorManager$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AsyncSensorManager f$0;
    public /* synthetic */ SensorManagerPlugin.Sensor f$1;
    public /* synthetic */ SensorManagerPlugin.SensorEventListener f$2;

    public /* synthetic */ AsyncSensorManager$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                AsyncSensorManager asyncSensorManager = this.f$0;
                SensorManagerPlugin.Sensor sensor = this.f$1;
                SensorManagerPlugin.SensorEventListener sensorEventListener = this.f$2;
                for (int i = 0; i < ((ArrayList) asyncSensorManager.mPlugins).size(); i++) {
                    ((SensorManagerPlugin) ((ArrayList) asyncSensorManager.mPlugins).get(i)).unregisterListener(sensor, sensorEventListener);
                }
                break;
            default:
                AsyncSensorManager asyncSensorManager2 = this.f$0;
                SensorManagerPlugin.Sensor sensor2 = this.f$1;
                SensorManagerPlugin.SensorEventListener sensorEventListener2 = this.f$2;
                for (int i2 = 0; i2 < ((ArrayList) asyncSensorManager2.mPlugins).size(); i2++) {
                    ((SensorManagerPlugin) ((ArrayList) asyncSensorManager2.mPlugins).get(i2)).registerListener(sensor2, sensorEventListener2);
                }
                break;
        }
    }
}
