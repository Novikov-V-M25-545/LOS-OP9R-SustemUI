package com.android.systemui.util.sensors;

import android.util.Log;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.util.sensors.ThresholdSensor;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PostureDependentProximitySensor extends ProximitySensorImpl {
    public PostureDependentProximitySensor$$ExternalSyntheticLambda0 mDevicePostureCallback;
    public DevicePostureController mDevicePostureController;
    public HashSet mListenersRegisteredWhenProxUnavailable;
    public ThresholdSensor[] mPostureToPrimaryProxSensorMap;
    public ThresholdSensor[] mPostureToSecondaryProxSensorMap;

    public final void chooseSensors() {
        int i = this.mDevicePosture;
        ThresholdSensor[] thresholdSensorArr = this.mPostureToPrimaryProxSensorMap;
        if (i < thresholdSensorArr.length) {
            ThresholdSensor[] thresholdSensorArr2 = this.mPostureToSecondaryProxSensorMap;
            if (i < thresholdSensorArr2.length) {
                ThresholdSensor thresholdSensor = thresholdSensorArr[i];
                ThresholdSensor thresholdSensor2 = thresholdSensorArr2[i];
                if (thresholdSensor == this.mPrimaryThresholdSensor && thresholdSensor2 == this.mSecondaryThresholdSensor) {
                    return;
                }
                logDebug("Register new proximity sensors newPosture=".concat(DevicePostureController.devicePostureToString(i)));
                unregisterInternal();
                ThresholdSensor thresholdSensor3 = this.mPrimaryThresholdSensor;
                if (thresholdSensor3 != null) {
                    thresholdSensor3.unregister(this.mPrimaryEventListener);
                }
                ThresholdSensor thresholdSensor4 = this.mSecondaryThresholdSensor;
                if (thresholdSensor4 != null) {
                    thresholdSensor4.unregister(this.mSecondaryEventListener);
                }
                this.mPrimaryThresholdSensor = thresholdSensor;
                this.mSecondaryThresholdSensor = thresholdSensor2;
                this.mInitializedListeners = false;
                registerInternal();
                ThresholdSensor.Listener[] listenerArr = (ThresholdSensor.Listener[]) this.mListenersRegisteredWhenProxUnavailable.toArray(new ThresholdSensor.Listener[0]);
                this.mListenersRegisteredWhenProxUnavailable.clear();
                for (ThresholdSensor.Listener listener : listenerArr) {
                    logDebug("Re-register listener " + listener);
                    register(listener);
                }
                return;
            }
        }
        Log.e("PostureDependProxSensor", "unsupported devicePosture=" + this.mDevicePosture);
    }

    @Override // com.android.systemui.util.sensors.ProximitySensorImpl, com.android.systemui.util.sensors.ProximitySensor
    public final void destroy() {
        pause();
        ((DevicePostureControllerImpl) this.mDevicePostureController).removeCallback(this.mDevicePostureCallback);
    }

    @Override // com.android.systemui.util.sensors.ProximitySensorImpl, com.android.systemui.util.sensors.ThresholdSensor
    public final void register(ThresholdSensor.Listener listener) {
        if (!this.mPrimaryThresholdSensor.isLoaded()) {
            logDebug("No prox sensor when registering listener=" + listener);
            this.mListenersRegisteredWhenProxUnavailable.add(listener);
        }
        super.register(listener);
    }

    @Override // com.android.systemui.util.sensors.ProximitySensorImpl
    public final String toString() {
        return MotionLayout$$ExternalSyntheticOutline0.m("{posture=", DevicePostureController.devicePostureToString(this.mDevicePosture), ", proximitySensor=", super.toString(), "}");
    }

    @Override // com.android.systemui.util.sensors.ProximitySensorImpl, com.android.systemui.util.sensors.ThresholdSensor
    public final void unregister(ThresholdSensor.Listener listener) {
        if (this.mListenersRegisteredWhenProxUnavailable.remove(listener)) {
            logDebug("Removing listener from mListenersRegisteredWhenProxUnavailable " + listener);
        }
        super.unregister(listener);
    }
}
