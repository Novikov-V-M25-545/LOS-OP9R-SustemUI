package com.android.systemui.util.sensors;

import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutionImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PostureDependentProximitySensor_Factory implements Provider {
    public static PostureDependentProximitySensor newInstance(ThresholdSensor[] thresholdSensorArr, ThresholdSensor[] thresholdSensorArr2, DelayableExecutor delayableExecutor, ExecutionImpl executionImpl, DevicePostureController devicePostureController) {
        PostureDependentProximitySensor postureDependentProximitySensor = new PostureDependentProximitySensor(thresholdSensorArr[0], thresholdSensorArr2[0], delayableExecutor, executionImpl);
        postureDependentProximitySensor.mListenersRegisteredWhenProxUnavailable = new HashSet();
        PostureDependentProximitySensor$$ExternalSyntheticLambda0 postureDependentProximitySensor$$ExternalSyntheticLambda0 = new PostureDependentProximitySensor$$ExternalSyntheticLambda0();
        postureDependentProximitySensor$$ExternalSyntheticLambda0.f$0 = postureDependentProximitySensor;
        VarHandle.storeStoreFence();
        postureDependentProximitySensor.mDevicePostureCallback = postureDependentProximitySensor$$ExternalSyntheticLambda0;
        postureDependentProximitySensor.mPostureToPrimaryProxSensorMap = thresholdSensorArr;
        postureDependentProximitySensor.mPostureToSecondaryProxSensorMap = thresholdSensorArr2;
        postureDependentProximitySensor.mDevicePostureController = devicePostureController;
        DevicePostureControllerImpl devicePostureControllerImpl = (DevicePostureControllerImpl) devicePostureController;
        postureDependentProximitySensor.mDevicePosture = devicePostureControllerImpl.getDevicePosture();
        devicePostureControllerImpl.addCallback(postureDependentProximitySensor$$ExternalSyntheticLambda0);
        postureDependentProximitySensor.chooseSensors();
        VarHandle.storeStoreFence();
        return postureDependentProximitySensor;
    }
}
