package com.android.systemui.doze;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.IndentingPrintWriter;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeScreenBrightness extends BroadcastReceiver implements DozeMachine.Part, SensorEventListener {
    public int mDebugBrightnessBucket;
    public float mDefaultDozeBrightness;
    public int mDevicePosture;
    public AnonymousClass1 mDevicePostureCallback;
    public DevicePostureController mDevicePostureController;
    public DisplayManager mDisplayManager;
    public DozeServiceHost mDozeHost;
    public DozeLog mDozeLog;
    public DozeParameters mDozeParameters;
    public DozeMachine.Service mDozeService;
    public Handler mHandler;
    public int mLastSensorValue;
    public Optional[] mLightSensorOptional;
    public boolean mPaused;
    public boolean mRegistered;
    public CoroutineScope mScope;
    public float mScreenBrightnessDim;
    public float mScreenBrightnessMinimumDimAmount;
    public boolean mScreenOff;
    public AsyncSensorManager mSensorManager;
    public float[] mSensorToBrightness;
    public int[] mSensorToScrimOpacity;
    public int[] mSensorToWallpaperScrimOpacity;
    public DozeMachine.State mState;
    public SystemSettingsImpl mSystemSettings;
    public WakefulnessLifecycle mWakefulnessLifecycle;
    public WallpaperInteractor mWallpaperInteractor;
    public boolean mWallpaperSupportsAmbientMode;
    public Job mWallpaperSupportsAmbientModeJob;

    /* JADX INFO: renamed from: com.android.systemui.doze.DozeScreenBrightness$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DevicePostureController.Callback {
        public /* synthetic */ DozeScreenBrightness this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            DozeScreenBrightness dozeScreenBrightness = this.this$0;
            int i2 = dozeScreenBrightness.mDevicePosture;
            if (i2 != i) {
                Optional[] optionalArr = dozeScreenBrightness.mLightSensorOptional;
                if (optionalArr.length < 2 || i >= optionalArr.length) {
                    return;
                }
                Sensor sensor = (Sensor) optionalArr[i2].orElse(null);
                Sensor sensor2 = (Sensor) dozeScreenBrightness.mLightSensorOptional[i].orElse(null);
                if (Objects.equals(sensor, sensor2)) {
                    dozeScreenBrightness.mDevicePosture = i;
                    return;
                }
                if (dozeScreenBrightness.mRegistered) {
                    dozeScreenBrightness.setLightSensorEnabled(false);
                    dozeScreenBrightness.mDevicePosture = i;
                    dozeScreenBrightness.setLightSensorEnabled(true);
                } else {
                    dozeScreenBrightness.mDevicePosture = i;
                }
                DozeLog dozeLog = dozeScreenBrightness.mDozeLog;
                int i3 = dozeScreenBrightness.mDevicePosture;
                String str = "DozeScreenBrightness swap {" + sensor + "} => {" + sensor2 + "}, mRegistered=" + dozeScreenBrightness.mRegistered;
                LogBuffer logBuffer = dozeLog.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(27), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = i3;
                logMessageImpl.str1 = str;
                logBuffer.commit(logMessageObtain);
            }
        }
    }

    static {
        SystemProperties.getBoolean("debug.aod_brightness", false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d A[EDGE_INSN: B:23:0x002d->B:15:0x002d BREAK  A[LOOP:0: B:8:0x0013->B:24:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float clampToDimBrightnessForScreenOff(float r3) {
        /*
            r2 = this;
            com.android.systemui.statusbar.phone.DozeParameters r0 = r2.mDozeParameters
            com.android.systemui.statusbar.phone.ScreenOffAnimationController r0 = r0.mScreenOffAnimationController
            java.util.List r0 = r0.animations
            if (r0 == 0) goto Lf
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lf
            goto L26
        Lf:
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L26
            java.lang.Object r1 = r0.next()
            com.android.systemui.statusbar.phone.ScreenOffAnimation r1 = (com.android.systemui.statusbar.phone.ScreenOffAnimation) r1
            boolean r1 = r1.shouldPlayAnimation()
            if (r1 == 0) goto L13
            goto L2d
        L26:
            com.android.systemui.keyguard.WakefulnessLifecycle r0 = r2.mWakefulnessLifecycle
            int r0 = r0.mWakefulness
            r1 = 3
            if (r0 != r1) goto L49
        L2d:
            com.android.systemui.doze.DozeMachine$State r0 = r2.mState
            com.android.systemui.doze.DozeMachine$State r1 = com.android.systemui.doze.DozeMachine.State.INITIALIZED
            if (r0 != r1) goto L49
            com.android.systemui.keyguard.WakefulnessLifecycle r0 = r2.mWakefulnessLifecycle
            int r0 = r0.mLastSleepReason
            r1 = 2
            if (r0 != r1) goto L49
            float r0 = r2.mScreenBrightnessMinimumDimAmount
            float r3 = r3 - r0
            float r2 = r2.mScreenBrightnessDim
            float r2 = java.lang.Math.min(r3, r2)
            r3 = 0
            float r2 = java.lang.Math.max(r3, r2)
            return r2
        L49:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenBrightness.clampToDimBrightnessForScreenOff(float):float");
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        printWriter.println("DozeScreenBrightness:");
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("registered=" + this.mRegistered);
        indentingPrintWriter.println("posture=".concat(DevicePostureController.devicePostureToString(this.mDevicePosture)));
        indentingPrintWriter.println("sensorToBrightness=" + Arrays.toString(this.mSensorToBrightness));
        indentingPrintWriter.println("sensorToScrimOpacity=" + Arrays.toString(this.mSensorToScrimOpacity));
        indentingPrintWriter.println("sensorToWallpaperScrimOpacity=" + Arrays.toString(this.mSensorToWallpaperScrimOpacity));
        indentingPrintWriter.println("screenBrightnessDim=" + this.mScreenBrightnessDim);
        indentingPrintWriter.println("mDefaultDozeBrightness=" + this.mDefaultDozeBrightness);
        indentingPrintWriter.println("mLastSensorValue=" + this.mLastSensorValue);
    }

    public final boolean isLightSensorPresent() {
        int i;
        Optional[] optionalArr = this.mLightSensorOptional;
        return (optionalArr == null || (i = this.mDevicePosture) >= optionalArr.length) ? optionalArr != null && optionalArr[0].isPresent() : optionalArr[i].isPresent();
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.mDebugBrightnessBucket = intent.getIntExtra("brightness_bucket", -1);
        updateBrightnessAndReady(false);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        DozeScreenBrightness$$ExternalSyntheticLambda0 dozeScreenBrightness$$ExternalSyntheticLambda0 = new DozeScreenBrightness$$ExternalSyntheticLambda0();
        dozeScreenBrightness$$ExternalSyntheticLambda0.f$0 = sensorEvent;
        VarHandle.storeStoreFence();
        DozeScreenBrightness$$ExternalSyntheticLambda1 dozeScreenBrightness$$ExternalSyntheticLambda1 = new DozeScreenBrightness$$ExternalSyntheticLambda1();
        dozeScreenBrightness$$ExternalSyntheticLambda1.f$0 = this;
        dozeScreenBrightness$$ExternalSyntheticLambda1.f$1 = sensorEvent;
        VarHandle.storeStoreFence();
        String str = Trace.isTagEnabled(4096L) ? (String) dozeScreenBrightness$$ExternalSyntheticLambda0.invoke() : null;
        boolean z = str != null;
        if (z) {
            str.getClass();
            Trace.traceBegin(4096L, str);
        }
        try {
            dozeScreenBrightness$$ExternalSyntheticLambda1.invoke();
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void resetBrightnessToDefault() {
        this.mDozeService.setDozeScreenBrightness(clampToDimBrightnessForScreenOff(Math.min(this.mDefaultDozeBrightness, this.mDisplayManager.getBrightness(0))));
        this.mDozeHost.setAodDimmingScrim(0.0f);
        this.mDozeHost.getClass();
    }

    public final void setLightSensorEnabled(boolean z) {
        int i;
        if (z && !this.mRegistered && isLightSensorPresent()) {
            AsyncSensorManager asyncSensorManager = this.mSensorManager;
            Optional[] optionalArr = this.mLightSensorOptional;
            this.mRegistered = asyncSensorManager.registerListener(this, (optionalArr == null || (i = this.mDevicePosture) >= optionalArr.length) ? null : (Sensor) optionalArr[i].get(), 3, this.mHandler);
            this.mLastSensorValue = -1;
            return;
        }
        if (z || !this.mRegistered) {
            return;
        }
        this.mSensorManager.unregisterListener(this);
        this.mRegistered = false;
        this.mLastSensorValue = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    @Override // com.android.systemui.doze.DozeMachine.Part
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void transitionTo(com.android.systemui.doze.DozeMachine.State r6, com.android.systemui.doze.DozeMachine.State r7) {
        /*
            r5 = this;
            r5.mState = r7
            int r6 = r7.ordinal()
            r0 = 0
            r1 = 1
            if (r6 == r1) goto L55
            r2 = 2
            if (r6 == r2) goto L4e
            r2 = 3
            if (r6 == r2) goto L4e
            r2 = 4
            if (r6 == r2) goto L4a
            r2 = 5
            if (r6 == r2) goto L4a
            r2 = 11
            if (r6 == r2) goto L2b
            r2 = 12
            if (r6 == r2) goto L27
            r2 = 14
            if (r6 == r2) goto L4a
            r2 = 15
            if (r6 == r2) goto L4a
            goto L77
        L27:
            r5.setLightSensorEnabled(r0)
            goto L77
        L2b:
            kotlinx.coroutines.Job r6 = r5.mWallpaperSupportsAmbientModeJob
            if (r6 != 0) goto L30
            goto L3d
        L30:
            java.util.concurrent.CancellationException r2 = new java.util.concurrent.CancellationException
            java.lang.String r3 = "Stop monitoring"
            r2.<init>(r3)
            r6.cancel(r2)
            r6 = 0
            r5.mWallpaperSupportsAmbientModeJob = r6
        L3d:
            r5.setLightSensorEnabled(r0)
            com.android.systemui.statusbar.policy.DevicePostureController r6 = r5.mDevicePostureController
            com.android.systemui.doze.DozeScreenBrightness$1 r2 = r5.mDevicePostureCallback
            com.android.systemui.statusbar.policy.DevicePostureControllerImpl r6 = (com.android.systemui.statusbar.policy.DevicePostureControllerImpl) r6
            r6.removeCallback(r2)
            goto L77
        L4a:
            r5.setLightSensorEnabled(r1)
            goto L77
        L4e:
            r5.setLightSensorEnabled(r0)
            r5.resetBrightnessToDefault()
            goto L77
        L55:
            kotlinx.coroutines.Job r6 = r5.mWallpaperSupportsAmbientModeJob
            if (r6 == 0) goto L5a
            goto L74
        L5a:
            kotlinx.coroutines.CoroutineScope r6 = r5.mScope
            kotlin.coroutines.CoroutineContext r2 = r6.getCoroutineContext()
            com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor r3 = r5.mWallpaperInteractor
            kotlinx.coroutines.flow.Flow r3 = r3.wallpaperSupportsAmbientMode
            com.android.systemui.doze.DozeScreenBrightness$$ExternalSyntheticLambda2 r4 = new com.android.systemui.doze.DozeScreenBrightness$$ExternalSyntheticLambda2
            r4.<init>()
            r4.f$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.Job r6 = com.android.systemui.util.kotlin.JavaAdapterKt.collectFlow(r6, r2, r3, r4)
            r5.mWallpaperSupportsAmbientModeJob = r6
        L74:
            r5.resetBrightnessToDefault()
        L77:
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.FINISH
            if (r7 == r6) goto L9a
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.DOZE
            if (r7 != r6) goto L81
            r6 = r1
            goto L82
        L81:
            r6 = r0
        L82:
            boolean r2 = r5.mScreenOff
            if (r2 == r6) goto L8b
            r5.mScreenOff = r6
            r5.updateBrightnessAndReady(r1)
        L8b:
            com.android.systemui.doze.DozeMachine$State r6 = com.android.systemui.doze.DozeMachine.State.DOZE_AOD_PAUSED
            if (r7 != r6) goto L90
            goto L91
        L90:
            r1 = r0
        L91:
            boolean r6 = r5.mPaused
            if (r6 == r1) goto L9a
            r5.mPaused = r1
            r5.updateBrightnessAndReady(r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenBrightness.transitionTo(com.android.systemui.doze.DozeMachine$State, com.android.systemui.doze.DozeMachine$State):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateBrightnessAndReady(boolean r10) {
        /*
            r9 = this;
            r0 = -1
            if (r10 != 0) goto Lb
            boolean r10 = r9.mRegistered
            if (r10 != 0) goto Lb
            int r10 = r9.mDebugBrightnessBucket
            if (r10 == r0) goto L87
        Lb:
            int r10 = r9.mDebugBrightnessBucket
            if (r10 != r0) goto L11
            int r10 = r9.mLastSensorValue
        L11:
            if (r10 < 0) goto L1c
            float[] r1 = r9.mSensorToBrightness
            int r2 = r1.length
            if (r10 < r2) goto L19
            goto L1c
        L19:
            r1 = r1[r10]
            goto L1e
        L1c:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L1e:
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r2 < 0) goto L27
            r2 = r3
            goto L28
        L27:
            r2 = r4
        L28:
            if (r2 == 0) goto L4a
            com.android.systemui.doze.DozeMachine$Service r5 = r9.mDozeService
            com.android.systemui.util.settings.SystemSettingsImpl r6 = r9.mSystemSettings
            java.lang.String r7 = "screen_brightness_mode"
            r8 = -2
            int r6 = r6.getIntForUser(r4, r7, r8)
            if (r6 != r3) goto L39
            goto L43
        L39:
            android.hardware.display.DisplayManager r3 = r9.mDisplayManager
            float r3 = r3.getBrightness(r4)
            float r1 = java.lang.Math.min(r1, r3)
        L43:
            float r1 = r9.clampToDimBrightnessForScreenOff(r1)
            r5.setDozeScreenBrightness(r1)
        L4a:
            boolean r1 = r9.isLightSensorPresent()
            if (r1 != 0) goto L52
            r0 = r4
            goto L75
        L52:
            if (r2 == 0) goto L74
            if (r10 < 0) goto L70
            int[] r1 = r9.mSensorToScrimOpacity
            int r2 = r1.length
            if (r10 < r2) goto L5c
            goto L70
        L5c:
            boolean r2 = r9.mWallpaperSupportsAmbientMode
            if (r2 == 0) goto L68
            int[] r2 = r9.mSensorToWallpaperScrimOpacity
            int r3 = r2.length
            if (r10 >= r3) goto L68
            r2 = r2[r10]
            goto L69
        L68:
            r2 = r0
        L69:
            r10 = r1[r10]
            int r10 = java.lang.Integer.max(r2, r10)
            goto L71
        L70:
            r10 = r0
        L71:
            r4 = r0
            r0 = r10
            goto L75
        L74:
            r4 = r0
        L75:
            if (r0 < 0) goto L80
            com.android.systemui.statusbar.phone.DozeServiceHost r10 = r9.mDozeHost
            float r0 = (float) r0
            r1 = 1132396544(0x437f0000, float:255.0)
            float r0 = r0 / r1
            r10.setAodDimmingScrim(r0)
        L80:
            if (r4 < 0) goto L87
            com.android.systemui.statusbar.phone.DozeServiceHost r9 = r9.mDozeHost
            r9.getClass()
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.doze.DozeScreenBrightness.updateBrightnessAndReady(boolean):void");
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
