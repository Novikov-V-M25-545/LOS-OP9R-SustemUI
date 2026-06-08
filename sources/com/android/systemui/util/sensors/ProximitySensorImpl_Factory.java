package com.android.systemui.util.sensors;

import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutionImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ProximitySensorImpl_Factory implements Provider {
    public static ProximitySensorImpl newInstance(ThresholdSensorImpl thresholdSensorImpl, ThresholdSensorImpl thresholdSensorImpl2, DelayableExecutor delayableExecutor, ExecutionImpl executionImpl) {
        return new ProximitySensorImpl(thresholdSensorImpl, thresholdSensorImpl2, delayableExecutor, executionImpl);
    }
}
