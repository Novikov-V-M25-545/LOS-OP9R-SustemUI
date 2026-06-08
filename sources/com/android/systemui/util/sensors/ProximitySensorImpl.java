package com.android.systemui.util.sensors;

import android.os.Build;
import android.util.Log;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.sensors.ThresholdSensor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ProximitySensorImpl implements ProximitySensor {
    public static final boolean DEBUG;
    public ExecutorImpl.ExecutionToken mCancelSecondaryRunnable;
    public final DelayableExecutor mDelayableExecutor;
    public int mDevicePosture;
    public final ExecutionImpl mExecution;
    ThresholdSensorEvent mLastEvent;
    public ThresholdSensorEvent mLastPrimaryEvent;
    protected boolean mPaused;
    public final ProximitySensorImpl$$ExternalSyntheticLambda0 mPrimaryEventListener;
    public ThresholdSensor mPrimaryThresholdSensor;
    public boolean mRegistered;
    public final AnonymousClass1 mSecondaryEventListener;
    public ThresholdSensor mSecondaryThresholdSensor;
    public final Set mListeners = new CopyOnWriteArraySet();
    public String mTag = null;
    public final AtomicBoolean mAlerting = new AtomicBoolean();
    public boolean mInitializedListeners = false;
    public boolean mSecondarySafe = false;

    /* JADX INFO: renamed from: com.android.systemui.util.sensors.ProximitySensorImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ThresholdSensor.Listener {
        public /* synthetic */ ProximitySensorImpl this$0;

        @Override // com.android.systemui.util.sensors.ThresholdSensor.Listener
        public final void onThresholdCrossed(ThresholdSensorEvent thresholdSensorEvent) {
            ThresholdSensorEvent thresholdSensorEvent2;
            ProximitySensorImpl proximitySensorImpl = this.this$0;
            if (!proximitySensorImpl.mSecondarySafe && ((thresholdSensorEvent2 = proximitySensorImpl.mLastPrimaryEvent) == null || !thresholdSensorEvent2.mBelow || !thresholdSensorEvent.mBelow)) {
                proximitySensorImpl.chooseSensor();
                ThresholdSensorEvent thresholdSensorEvent3 = proximitySensorImpl.mLastPrimaryEvent;
                if (thresholdSensorEvent3 == null || !thresholdSensorEvent3.mBelow) {
                    ExecutorImpl.ExecutionToken executionToken = proximitySensorImpl.mCancelSecondaryRunnable;
                    if (executionToken != null) {
                        executionToken.run();
                        proximitySensorImpl.mCancelSecondaryRunnable = null;
                        return;
                    }
                    return;
                }
                DelayableExecutor delayableExecutor = proximitySensorImpl.mDelayableExecutor;
                ProximitySensorImpl$1$$ExternalSyntheticLambda0 proximitySensorImpl$1$$ExternalSyntheticLambda0 = new ProximitySensorImpl$1$$ExternalSyntheticLambda0();
                proximitySensorImpl$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                proximitySensorImpl.mCancelSecondaryRunnable = delayableExecutor.executeDelayed(proximitySensorImpl$1$$ExternalSyntheticLambda0, 5000L);
            }
            proximitySensorImpl.logDebug("Secondary sensor event: " + thresholdSensorEvent.mBelow + ".");
            if (proximitySensorImpl.mPaused) {
                return;
            }
            proximitySensorImpl.onSensorEvent(thresholdSensorEvent);
        }
    }

    static {
        DEBUG = Log.isLoggable("ProxSensor", 3) || Build.IS_DEBUGGABLE;
    }

    public ProximitySensorImpl(ThresholdSensor thresholdSensor, ThresholdSensor thresholdSensor2, DelayableExecutor delayableExecutor, ExecutionImpl executionImpl) {
        ProximitySensorImpl$$ExternalSyntheticLambda0 proximitySensorImpl$$ExternalSyntheticLambda0 = new ProximitySensorImpl$$ExternalSyntheticLambda0();
        proximitySensorImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPrimaryEventListener = proximitySensorImpl$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSecondaryEventListener = anonymousClass1;
        this.mPrimaryThresholdSensor = thresholdSensor;
        this.mSecondaryThresholdSensor = thresholdSensor2;
        this.mDelayableExecutor = delayableExecutor;
        this.mExecution = executionImpl;
    }

    public final void alertListeners() {
        this.mExecution.assertIsMainThread();
        if (this.mAlerting.getAndSet(true)) {
            return;
        }
        ThresholdSensorEvent thresholdSensorEvent = this.mLastEvent;
        if (thresholdSensorEvent != null) {
            Set set = this.mListeners;
            ProximitySensorImpl$$ExternalSyntheticLambda1 proximitySensorImpl$$ExternalSyntheticLambda1 = new ProximitySensorImpl$$ExternalSyntheticLambda1();
            proximitySensorImpl$$ExternalSyntheticLambda1.f$0 = thresholdSensorEvent;
            VarHandle.storeStoreFence();
            ((CopyOnWriteArraySet) set).forEach(proximitySensorImpl$$ExternalSyntheticLambda1);
        }
        this.mAlerting.set(false);
    }

    public final void chooseSensor() {
        this.mExecution.assertIsMainThread();
        if (!this.mRegistered || this.mPaused || this.mListeners.isEmpty()) {
            return;
        }
        if (this.mSecondarySafe) {
            this.mSecondaryThresholdSensor.resume();
            this.mPrimaryThresholdSensor.pause();
        } else {
            this.mPrimaryThresholdSensor.resume();
            this.mSecondaryThresholdSensor.pause();
        }
    }

    @Override // com.android.systemui.util.sensors.ProximitySensor
    public void destroy() {
        pause();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final boolean isLoaded() {
        return this.mPrimaryThresholdSensor.isLoaded();
    }

    public final Boolean isNear() {
        ThresholdSensorEvent thresholdSensorEvent;
        if (!this.mPrimaryThresholdSensor.isLoaded() || (thresholdSensorEvent = this.mLastEvent) == null) {
            return null;
        }
        return Boolean.valueOf(thresholdSensorEvent.mBelow);
    }

    public final void logDebug(String str) {
        if (DEBUG) {
            Log.d("ProxSensor", (this.mTag != null ? MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("["), this.mTag, "] ") : "").concat(str));
        }
    }

    public final void onSensorEvent(ThresholdSensorEvent thresholdSensorEvent) {
        this.mExecution.assertIsMainThread();
        ThresholdSensorEvent thresholdSensorEvent2 = this.mLastEvent;
        if (thresholdSensorEvent2 == null || thresholdSensorEvent.mBelow != thresholdSensorEvent2.mBelow) {
            if (!this.mSecondarySafe && !thresholdSensorEvent.mBelow) {
                chooseSensor();
            }
            this.mLastEvent = thresholdSensorEvent;
            alertListeners();
        }
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void pause() {
        this.mExecution.assertIsMainThread();
        this.mPaused = true;
        unregisterInternal();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public void register(ThresholdSensor.Listener listener) {
        this.mExecution.assertIsMainThread();
        if (this.mPrimaryThresholdSensor.isLoaded()) {
            if (this.mListeners.contains(listener)) {
                logDebug("ProxListener registered multiple times: " + listener);
            } else {
                this.mListeners.add(listener);
            }
            registerInternal();
        }
    }

    public final void registerInternal() {
        this.mExecution.assertIsMainThread();
        if (this.mRegistered || this.mPaused || this.mListeners.isEmpty()) {
            return;
        }
        if (!this.mInitializedListeners) {
            this.mPrimaryThresholdSensor.pause();
            this.mSecondaryThresholdSensor.pause();
            this.mPrimaryThresholdSensor.register(this.mPrimaryEventListener);
            this.mSecondaryThresholdSensor.register(this.mSecondaryEventListener);
            this.mInitializedListeners = true;
        }
        this.mRegistered = true;
        chooseSensor();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void resume() {
        this.mExecution.assertIsMainThread();
        this.mPaused = false;
        registerInternal();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void setDelay() {
        this.mExecution.assertIsMainThread();
        this.mPrimaryThresholdSensor.setDelay();
        this.mSecondaryThresholdSensor.setDelay();
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public final void setTag(String str) {
        this.mTag = str;
        this.mPrimaryThresholdSensor.setTag(str.concat(":primary"));
        this.mSecondaryThresholdSensor.setTag(str.concat(":secondary"));
    }

    public String toString() {
        return String.format("{registered=%s, paused=%s, near=%s, posture=%s, primarySensor=%s, secondarySensor=%s secondarySafe=%s}", Boolean.valueOf(this.mRegistered), Boolean.valueOf(this.mPaused), isNear(), Integer.valueOf(this.mDevicePosture), this.mPrimaryThresholdSensor, this.mSecondaryThresholdSensor, Boolean.valueOf(this.mSecondarySafe));
    }

    @Override // com.android.systemui.util.sensors.ThresholdSensor
    public void unregister(ThresholdSensor.Listener listener) {
        this.mExecution.assertIsMainThread();
        this.mListeners.remove(listener);
        if (this.mListeners.isEmpty()) {
            unregisterInternal();
        }
    }

    public final void unregisterInternal() {
        this.mExecution.assertIsMainThread();
        if (this.mRegistered) {
            logDebug("unregistering sensor listener");
            this.mPrimaryThresholdSensor.pause();
            this.mSecondaryThresholdSensor.pause();
            ExecutorImpl.ExecutionToken executionToken = this.mCancelSecondaryRunnable;
            if (executionToken != null) {
                executionToken.run();
                this.mCancelSecondaryRunnable = null;
            }
            this.mLastPrimaryEvent = null;
            this.mLastEvent = null;
            this.mRegistered = false;
        }
    }
}
