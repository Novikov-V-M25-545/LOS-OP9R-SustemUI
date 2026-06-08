package com.android.systemui.doze;

import com.android.systemui.util.sensors.ThresholdSensor;
import com.android.systemui.util.sensors.ThresholdSensorEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DozeSensors$$ExternalSyntheticLambda1 implements ThresholdSensor.Listener {
    public /* synthetic */ DozeSensors f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        DozeSensors dozeSensors = this.f$0;
        if (thresholdSensorEvent != null) {
            dozeSensors.mProxCallback.accept(Boolean.valueOf(!thresholdSensorEvent.mBelow));
        }
    }
}
