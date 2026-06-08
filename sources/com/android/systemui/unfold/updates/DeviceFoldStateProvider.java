package com.android.systemui.unfold.updates;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Trace;
import android.util.Log;
import androidx.core.util.Consumer;
import com.android.systemui.keyguard.LifecycleScreenStatusProvider;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.unfold.system.ActivityManagerActivityTypeProvider;
import com.android.systemui.unfold.updates.FoldProvider;
import com.android.systemui.unfold.updates.FoldStateProvider;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.unfold.updates.hinge.HingeAngleProvider;
import com.android.systemui.unfold.util.UnfoldKeyguardVisibilityManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceFoldStateProvider implements FoldStateProvider {
    public ActivityManagerActivityTypeProvider activityTypeProvider;
    public Context context;
    public FoldProvider foldProvider;
    public FoldStateListener foldStateListener;
    public int halfOpenedTimeoutMillis;
    public HingeAngleListener hingeAngleListener;
    public HingeAngleProvider hingeAngleProvider;
    public boolean isFolded;
    public boolean isScreenOn;
    public boolean isStarted;
    public boolean isUnfoldHandled;
    public Integer lastFoldUpdate;
    public float lastHingeAngle;
    public float lastHingeAngleBeforeTransition;
    public CopyOnWriteArrayList outputListeners;
    public DeviceFoldStateProvider$progressExecutor$1 progressExecutor;
    public Handler progressHandler;
    public RotationChangeProvider rotationChangeProvider;
    public FoldRotationListener rotationListener;
    public ScreenStatusListener screenListener;
    public LifecycleScreenStatusProvider screenStatusProvider;
    public DeviceFoldStateProvider$timeoutRunnable$1 timeoutRunnable;
    public UnfoldKeyguardVisibilityManagerImpl unfoldKeyguardVisibilityProvider;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldRotationListener implements RotationChangeProvider.RotationListener {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // com.android.systemui.unfold.updates.RotationChangeProvider.RotationListener
        public final void onRotationChanged(int i) {
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            deviceFoldStateProvider.assertInProgressThread$2();
            if (deviceFoldStateProvider.isTransitionInProgress()) {
                deviceFoldStateProvider.notifyFoldUpdate(deviceFoldStateProvider.lastHingeAngle, 2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FoldStateListener implements FoldProvider.FoldCallback {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
        public final void onFoldUpdated(boolean z) {
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            DeviceFoldStateProvider$timeoutRunnable$1 deviceFoldStateProvider$timeoutRunnable$1 = deviceFoldStateProvider.timeoutRunnable;
            Handler handler = deviceFoldStateProvider.progressHandler;
            HingeAngleProvider hingeAngleProvider = deviceFoldStateProvider.hingeAngleProvider;
            deviceFoldStateProvider.assertInProgressThread$2();
            deviceFoldStateProvider.isFolded = z;
            deviceFoldStateProvider.lastHingeAngle = 0.0f;
            if (z) {
                hingeAngleProvider.stop();
                deviceFoldStateProvider.notifyFoldUpdate(deviceFoldStateProvider.lastHingeAngle, 4);
                handler.removeCallbacks(deviceFoldStateProvider$timeoutRunnable$1);
                deviceFoldStateProvider.isUnfoldHandled = false;
                return;
            }
            deviceFoldStateProvider.notifyFoldUpdate(0.0f, 0);
            if (deviceFoldStateProvider.isTransitionInProgress()) {
                handler.removeCallbacks(deviceFoldStateProvider$timeoutRunnable$1);
            }
            handler.postDelayed(deviceFoldStateProvider$timeoutRunnable$1, deviceFoldStateProvider.halfOpenedTimeoutMillis);
            hingeAngleProvider.start();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class HingeAngleListener implements Consumer {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            Integer num;
            float fFloatValue = ((Number) obj).floatValue();
            this.this$0.assertInProgressThread$2();
            DeviceFoldStateProvider deviceFoldStateProvider = this.this$0;
            deviceFoldStateProvider.assertInProgressThread$2();
            boolean z = DeviceFoldStateProviderKt.DEBUG;
            if (z) {
                Log.d("DeviceFoldProvider", "Hinge angle: " + fFloatValue + ", lastHingeAngle: " + deviceFoldStateProvider.lastHingeAngle + ", lastHingeAngleBeforeTransition: " + deviceFoldStateProvider.lastHingeAngleBeforeTransition);
            }
            boolean z2 = deviceFoldStateProvider.isTransitionInProgress() && ((num = deviceFoldStateProvider.lastFoldUpdate) == null || ((fFloatValue > deviceFoldStateProvider.lastHingeAngle ? 1 : (fFloatValue == deviceFoldStateProvider.lastHingeAngle ? 0 : -1)) < 0 ? 1 : 0) != num.intValue());
            boolean z3 = fFloatValue - deviceFoldStateProvider.lastHingeAngleBeforeTransition > 7.5f;
            if (z2 || z3) {
                deviceFoldStateProvider.lastHingeAngleBeforeTransition = deviceFoldStateProvider.lastHingeAngle;
            }
            float f = deviceFoldStateProvider.lastHingeAngleBeforeTransition;
            int i = fFloatValue < f ? 1 : 0;
            boolean z4 = Math.abs(fFloatValue - f) > 7.5f;
            boolean z5 = 180.0f - fFloatValue < 15.0f;
            Integer num2 = deviceFoldStateProvider.lastFoldUpdate;
            boolean z6 = num2 == null || num2.intValue() != i;
            boolean z7 = deviceFoldStateProvider.isUnfoldHandled;
            boolean z8 = deviceFoldStateProvider.context.getApplicationContext().getResources().getConfiguration().smallestScreenWidthDp > 600;
            if (z4 && z6 && !z5 && z7) {
                Boolean bool = deviceFoldStateProvider.activityTypeProvider._isHomeActivity;
                Integer num3 = null;
                if (bool != null) {
                    boolean zBooleanValue = bool.booleanValue();
                    deviceFoldStateProvider.unfoldKeyguardVisibilityProvider.getClass();
                    if (z) {
                        Log.d("DeviceFoldProvider", "isHomeActivity=" + zBooleanValue + ", isOnKeyguard=false");
                    }
                    if (!zBooleanValue) {
                        num3 = 60;
                    }
                }
                if ((num3 == null || fFloatValue < num3.intValue()) && z8) {
                    deviceFoldStateProvider.notifyFoldUpdate(fFloatValue, i);
                }
            }
            if (deviceFoldStateProvider.isTransitionInProgress()) {
                if (z5) {
                    deviceFoldStateProvider.notifyFoldUpdate(fFloatValue, 3);
                    deviceFoldStateProvider.progressHandler.removeCallbacks(deviceFoldStateProvider.timeoutRunnable);
                } else {
                    DeviceFoldStateProvider$timeoutRunnable$1 deviceFoldStateProvider$timeoutRunnable$1 = deviceFoldStateProvider.timeoutRunnable;
                    Handler handler = deviceFoldStateProvider.progressHandler;
                    if (deviceFoldStateProvider.isTransitionInProgress()) {
                        handler.removeCallbacks(deviceFoldStateProvider$timeoutRunnable$1);
                    }
                    handler.postDelayed(deviceFoldStateProvider$timeoutRunnable$1, deviceFoldStateProvider.halfOpenedTimeoutMillis);
                }
            }
            deviceFoldStateProvider.lastHingeAngle = fFloatValue;
            Iterator it = deviceFoldStateProvider.outputListeners.iterator();
            while (it.hasNext()) {
                ((FoldStateProvider.FoldUpdatesListener) it.next()).onHingeAngleUpdate(fFloatValue);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScreenStatusListener {
        public /* synthetic */ DeviceFoldStateProvider this$0;

        public final void executeInProgressThread(Function0 function0) {
            Handler handler = this.this$0.progressHandler;
            DeviceFoldStateProvider$timeoutRunnable$1 deviceFoldStateProvider$timeoutRunnable$1 = new DeviceFoldStateProvider$timeoutRunnable$1(1);
            deviceFoldStateProvider$timeoutRunnable$1.this$0 = function0;
            VarHandle.storeStoreFence();
            handler.post(deviceFoldStateProvider$timeoutRunnable$1);
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void addCallback(Object obj) {
        this.outputListeners.add((FoldStateProvider.FoldUpdatesListener) obj);
    }

    public final void assertInProgressThread$2() {
        Handler handler = this.progressHandler;
        if (handler.getLooper().isCurrentThread()) {
            return;
        }
        Thread thread = handler.getLooper().getThread();
        Thread threadCurrentThread = Thread.currentThread();
        throw new IllegalStateException(StringsKt__IndentKt.trimMargin$default("should be called from the progress thread.\n                progressThread=" + thread + " tid=" + thread.getId() + "\n                Thread.currentThread()=" + threadCurrentThread + " tid=" + threadCurrentThread.getId()).toString());
    }

    public final boolean isTransitionInProgress() {
        Integer num;
        Integer num2 = this.lastFoldUpdate;
        return (num2 != null && num2.intValue() == 0) || ((num = this.lastFoldUpdate) != null && num.intValue() == 1);
    }

    public final void notifyFoldUpdate(float f, int i) {
        if (DeviceFoldStateProviderKt.DEBUG) {
            Log.d("DeviceFoldProvider", DeviceFoldStateProviderKt.name(i));
        }
        boolean zIsTransitionInProgress = isTransitionInProgress();
        Iterator it = this.outputListeners.iterator();
        while (it.hasNext()) {
            ((FoldStateProvider.FoldUpdatesListener) it.next()).onFoldUpdate(i);
        }
        this.lastFoldUpdate = Integer.valueOf(i);
        if (zIsTransitionInProgress != isTransitionInProgress()) {
            this.lastHingeAngleBeforeTransition = f;
        }
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final void removeCallback(Object obj) {
        this.outputListeners.remove((FoldStateProvider.FoldUpdatesListener) obj);
    }

    public final void start() {
        Boolean boolValueOf;
        ActivityManager.RunningTaskInfo runningTaskInfo;
        if (this.isStarted) {
            return;
        }
        this.foldProvider.registerCallback(this.foldStateListener, this.progressExecutor);
        this.screenStatusProvider.addCallback(this.screenListener);
        this.hingeAngleProvider.addCallback(this.hingeAngleListener);
        this.rotationChangeProvider.addCallback((RotationChangeProvider.RotationListener) this.rotationListener);
        ActivityManagerActivityTypeProvider activityManagerActivityTypeProvider = this.activityTypeProvider;
        ActivityManager activityManager = activityManagerActivityTypeProvider.activityManager;
        try {
            Trace.beginSection("isOnHomeActivity");
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            if (runningTasks == null || (runningTaskInfo = (ActivityManager.RunningTaskInfo) CollectionsKt.firstOrNull((List) runningTasks)) == null) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(runningTaskInfo.topActivityType == 2);
            }
            Trace.endSection();
            activityManagerActivityTypeProvider._isHomeActivity = boolValueOf;
            TaskStackChangeListeners.INSTANCE.registerTaskStackListener(activityManagerActivityTypeProvider.taskStackChangeListener);
            this.isStarted = true;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
