package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThresholdSensorImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z = this.f$0;
        long j = this.f$1;
        ThresholdSensorEvent thresholdSensorEvent = new ThresholdSensorEvent();
        thresholdSensorEvent.mBelow = z;
        thresholdSensorEvent.mTimestampNs = j;
        VarHandle.storeStoreFence();
        ((ThresholdSensor.Listener) obj).onThresholdCrossed(thresholdSensorEvent);
    }
}
