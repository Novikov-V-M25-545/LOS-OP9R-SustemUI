package com.android.systemui.util.sensors;

import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.ThresholdSensor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProximitySensorImpl$$ExternalSyntheticLambda0 implements ThresholdSensor.Listener {
    public /* synthetic */ ProximitySensorImpl f$0;

    @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
    public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
        ProximitySensorImpl proximitySensorImpl = this.f$0;
        proximitySensorImpl.mExecution.assertIsMainThread();
        ThresholdSensorEvent thresholdSensorEvent2 = proximitySensorImpl.mLastPrimaryEvent;
        if (thresholdSensorEvent2 == null || thresholdSensorEvent.mBelow != thresholdSensorEvent2.mBelow) {
            proximitySensorImpl.mLastPrimaryEvent = thresholdSensorEvent;
            if (proximitySensorImpl.mSecondarySafe && proximitySensorImpl.mSecondaryThresholdSensor.isLoaded()) {
                StringBuilder sb = new StringBuilder("Primary sensor reported ");
                sb.append(thresholdSensorEvent.mBelow ? "near" : "far");
                sb.append(". Checking secondary.");
                proximitySensorImpl.logDebug(sb.toString());
                if (proximitySensorImpl.mCancelSecondaryRunnable == null) {
                    proximitySensorImpl.mSecondaryThresholdSensor.resume();
                    return;
                }
                return;
            }
            if (!proximitySensorImpl.mSecondaryThresholdSensor.isLoaded()) {
                proximitySensorImpl.logDebug("Primary sensor event: " + thresholdSensorEvent.mBelow + ". No secondary.");
                proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
                return;
            }
            if (!thresholdSensorEvent.mBelow) {
                proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
                return;
            }
            proximitySensorImpl.logDebug("Primary sensor event: " + thresholdSensorEvent.mBelow + ". Checking secondary.");
            ExecutorImpl.ExecutionToken executionToken = proximitySensorImpl.mCancelSecondaryRunnable;
            if (executionToken != null) {
                executionToken.run();
            }
            proximitySensorImpl.mSecondaryThresholdSensor.resume();
        }
    }
}
