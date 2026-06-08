package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProximityCheck$$ExternalSyntheticLambda1 implements ThresholdSensor.Listener {
    public /* synthetic */ ProximityCheck f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        ProximityCheck proximityCheck = this.f$0;
        List list = proximityCheck.mCallbacks;
        proximityCheck.mCallbacks = new ArrayList();
        proximityCheck.mSensor.unregister(proximityCheck.mListener);
        proximityCheck.mRegistered.set(false);
        ProximityCheck$$ExternalSyntheticLambda0 proximityCheck$$ExternalSyntheticLambda0 = new ProximityCheck$$ExternalSyntheticLambda0();
        proximityCheck$$ExternalSyntheticLambda0.f$0 = thresholdSensorEvent;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(proximityCheck$$ExternalSyntheticLambda0);
    }
}
