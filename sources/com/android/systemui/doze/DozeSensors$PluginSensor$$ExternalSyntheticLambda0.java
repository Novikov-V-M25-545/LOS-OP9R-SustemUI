package com.android.systemui.doze;

import android.os.SystemClock;
import com.android.systemui.doze.DozeSensors;
import com.android.systemui.plugins.SensorManagerPlugin;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeSensors$PluginSensor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DozeSensors.PluginSensor f$0;
    public /* synthetic */ SensorManagerPlugin.SensorEvent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        DozeSensors.PluginSensor pluginSensor = this.f$0;
        SensorManagerPlugin.SensorEvent sensorEvent = this.f$1;
        int i = DozeSensors.PluginSensor.$r8$clinit;
        long jUptimeMillis = SystemClock.uptimeMillis();
        DozeSensors dozeSensors = DozeSensors.this;
        if (jUptimeMillis < dozeSensors.mDebounceFrom + pluginSensor.mDebounce) {
            dozeSensors.mDozeLog.traceSensorEventDropped(pluginSensor.mPulseReason, "debounce");
            return;
        }
        DozeTriggers$$ExternalSyntheticLambda2 dozeTriggers$$ExternalSyntheticLambda2 = dozeSensors.mSensorCallback;
        dozeTriggers$$ExternalSyntheticLambda2.f$0.onSensor(pluginSensor.mPulseReason, true, -1.0f, -1.0f, sensorEvent.getValues());
    }
}
