package com.android.systemui.util.sensors;

import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ThresholdSensorImpl implements ThresholdSensor {
    public static final boolean DEBUG = Log.isLoggable("ThresholdSensor", 3);
    public ExecutionImpl mExecution;
    public Boolean mLastBelow;
    public List mListeners;
    public boolean mPaused;
    public boolean mRegistered;
    public Sensor mSensor;
    public int mSensorDelay;
    public AnonymousClass1 mSensorEventListener;
    public AsyncSensorManager mSensorManager;
    public String mTag;
    public float mThreshold;
    public float mThresholdLatch;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public final ExecutionImpl mExecution;
        public final Resources mResources;
        public Sensor mSensor;
        public final AsyncSensorManager mSensorManager;
        public boolean mSensorSet;
        public float mThresholdLatchValue;
        public boolean mThresholdLatchValueSet;
        public boolean mThresholdSet;
        public float mThresholdValue;

        public Builder(Resources resources, AsyncSensorManager asyncSensorManager, ExecutionImpl executionImpl) {
            this.mResources = resources;
            this.mSensorManager = asyncSensorManager;
            this.mExecution = executionImpl;
        }

        public final ThresholdSensorImpl build() {
            if (!this.mSensorSet) {
                throw new IllegalStateException("A sensor was not successfully set.");
            }
            if (!this.mThresholdSet) {
                throw new IllegalStateException("A threshold was not successfully set.");
            }
            if (this.mThresholdValue > this.mThresholdLatchValue) {
                throw new IllegalStateException("Threshold must be less than or equal to Threshold Latch");
            }
            Sensor sensor = this.mSensor;
            float f = this.mThresholdValue;
            float f2 = this.mThresholdLatchValue;
            ThresholdSensorImpl thresholdSensorImpl = new ThresholdSensorImpl();
            thresholdSensorImpl.mListeners = new ArrayList();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = thresholdSensorImpl;
            VarHandle.storeStoreFence();
            thresholdSensorImpl.mSensorEventListener = anonymousClass1;
            thresholdSensorImpl.mSensorManager = this.mSensorManager;
            thresholdSensorImpl.mExecution = this.mExecution;
            thresholdSensorImpl.mSensor = sensor;
            thresholdSensorImpl.mThreshold = f;
            thresholdSensorImpl.mThresholdLatch = f2;
            thresholdSensorImpl.mSensorDelay = 3;
            VarHandle.storeStoreFence();
            return thresholdSensorImpl;
        }

        public Sensor findSensorByType(String str, boolean z) {
            Sensor sensor = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            for (Sensor sensor2 : this.mSensorManager.getSensorList(-1)) {
                if (str.equals(sensor2.getStringType())) {
                    if (!z || sensor2.isWakeUpSensor()) {
                        return sensor2;
                    }
                    sensor = sensor2;
                }
            }
            return sensor;
        }

        public final void setThresholdValue(float f) {
            this.mThresholdValue = f;
            this.mThresholdSet = true;
            if (this.mThresholdLatchValueSet) {
                return;
            }
            this.mThresholdLatchValue = f;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BuilderFactory {
        public ExecutionImpl mExecution;
        public Resources mResources;
        public AsyncSensorManager mSensorManager;
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final boolean isLoaded() {
        return this.mSensor != null;
    }

    public boolean isRegistered() {
        return this.mRegistered;
    }

    public final void logDebug$1(String str) {
        if (DEBUG) {
            Log.d("ThresholdSensor", (this.mTag != null ? MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("["), this.mTag, "] ") : "").concat(str));
        }
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void pause() {
        this.mExecution.assertIsMainThread();
        this.mPaused = true;
        unregisterInternal$1();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void register(ThresholdSensor.Listener listener) {
        this.mExecution.assertIsMainThread();
        if (!this.mListeners.contains(listener)) {
            this.mListeners.add(listener);
        }
        registerInternal$1();
    }

    public final void registerInternal$1() {
        this.mExecution.assertIsMainThread();
        if (this.mRegistered || this.mPaused || this.mListeners.isEmpty()) {
            return;
        }
        logDebug$1("Registering sensor listener");
        this.mSensorManager.registerListener(this.mSensorEventListener, this.mSensor, this.mSensorDelay);
        this.mRegistered = true;
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void resume() {
        this.mExecution.assertIsMainThread();
        this.mPaused = false;
        registerInternal$1();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void setDelay() {
        if (1 == this.mSensorDelay) {
            return;
        }
        this.mSensorDelay = 1;
        if (isLoaded()) {
            unregisterInternal$1();
            registerInternal$1();
        }
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void setTag(String str) {
        this.mTag = str;
    }

    public final String toString() {
        boolean zIsLoaded = isLoaded();
        boolean z = this.mRegistered;
        boolean z2 = this.mPaused;
        float f = this.mThreshold;
        Sensor sensor = this.mSensor;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("{isLoaded=", ", registered=", ", paused=", zIsLoaded, z);
        sbM.append(z2);
        sbM.append(", threshold=");
        sbM.append(f);
        sbM.append(", sensor=");
        sbM.append(sensor);
        sbM.append("}");
        return sbM.toString();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void unregister(ThresholdSensor.Listener listener) {
        this.mExecution.assertIsMainThread();
        this.mListeners.remove(listener);
        unregisterInternal$1();
    }

    public final void unregisterInternal$1() {
        this.mExecution.assertIsMainThread();
        if (this.mRegistered) {
            logDebug$1("Unregister sensor listener");
            this.mSensorManager.unregisterListener(this.mSensorEventListener);
            this.mRegistered = false;
            this.mLastBelow = null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.util.sensors.ThresholdSensorImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SensorEventListener {
        public /* synthetic */ ThresholdSensorImpl this$0;

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float f = sensorEvent.values[0];
            ThresholdSensorImpl thresholdSensorImpl = this.this$0;
            boolean z = f < thresholdSensorImpl.mThreshold;
            boolean z2 = f >= thresholdSensorImpl.mThresholdLatch;
            thresholdSensorImpl.logDebug$1("Sensor value: " + sensorEvent.values[0]);
            ThresholdSensorImpl thresholdSensorImpl2 = this.this$0;
            long j = sensorEvent.timestamp;
            thresholdSensorImpl2.mExecution.assertIsMainThread();
            if (thresholdSensorImpl2.mRegistered) {
                Boolean bool = thresholdSensorImpl2.mLastBelow;
                if (bool != null) {
                    if (bool.booleanValue() && !z2) {
                        return;
                    }
                    if (!thresholdSensorImpl2.mLastBelow.booleanValue() && !z) {
                        return;
                    }
                }
                thresholdSensorImpl2.mLastBelow = Boolean.valueOf(z);
                thresholdSensorImpl2.logDebug$1("Alerting below: " + z);
                ArrayList arrayList = new ArrayList(thresholdSensorImpl2.mListeners);
                ThresholdSensorImpl$$ExternalSyntheticLambda0 thresholdSensorImpl$$ExternalSyntheticLambda0 = new ThresholdSensorImpl$$ExternalSyntheticLambda0();
                thresholdSensorImpl$$ExternalSyntheticLambda0.f$0 = z;
                thresholdSensorImpl$$ExternalSyntheticLambda0.f$1 = j;
                VarHandle.storeStoreFence();
                arrayList.forEach(thresholdSensorImpl$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }
    }
}
