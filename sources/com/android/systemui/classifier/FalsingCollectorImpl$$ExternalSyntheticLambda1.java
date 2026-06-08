package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingCollectorImpl;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.util.sensors.ThresholdSensor;
import com.android.systemui.util.sensors.ThresholdSensorEvent;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda1 implements ThresholdSensor.Listener {
    public /* synthetic */ FalsingCollectorImpl f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        FalsingManager falsingManager = this.f$0.mFalsingManager;
        FalsingCollectorImpl.ProximityEventImpl proximityEventImpl = new FalsingCollectorImpl.ProximityEventImpl();
        proximityEventImpl.mThresholdSensorEvent = thresholdSensorEvent;
        VarHandle.storeStoreFence();
        falsingManager.onProximityEvent(proximityEventImpl);
    }
}
