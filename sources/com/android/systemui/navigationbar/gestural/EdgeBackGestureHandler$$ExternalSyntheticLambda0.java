package com.android.systemui.navigationbar.gestural;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.os.Looper;
import android.os.RemoteException;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.util.ArraySet;
import android.util.Log;
import android.view.Choreographer;
import android.view.Display;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.InputChannelCompat$InputEventReceiver;
import com.android.systemui.shared.system.InputMonitorCompat;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.systemui.util.kotlin.JavaAdapter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        HashMap map = null;
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        switch (i) {
            case 0:
                edgeBackGestureHandler.getClass();
                try {
                    WindowManagerGlobal.getWindowManagerService().setNavBarVirtualKeyHapticFeedbackEnabled(false);
                    return;
                } catch (RemoteException e) {
                    Log.w("EdgeBackGestureHandler", "Failed to disable navigation bar button haptics: ", e);
                    return;
                }
            case 1:
                BackGestureTfClassifierProvider backGestureTfClassifierProvider = (BackGestureTfClassifierProvider) edgeBackGestureHandler.mBackGestureTfClassifierProviderProvider.get();
                float f = DeviceConfig.getFloat("systemui", "back_gesture_ml_model_threshold", 0.9f);
                if (backGestureTfClassifierProvider != null) {
                    Log.w("EdgeBackGestureHandler", "Cannot load model because it isn't active");
                    backGestureTfClassifierProvider = null;
                }
                if (backGestureTfClassifierProvider != null) {
                    Trace.beginSection("EdgeBackGestureHandler#loadVocab");
                    edgeBackGestureHandler.mContext.getAssets();
                    map = new HashMap();
                }
                Executor executor = edgeBackGestureHandler.mUiThreadContext.executor;
                EdgeBackGestureHandler$$ExternalSyntheticLambda25 edgeBackGestureHandler$$ExternalSyntheticLambda25 = new EdgeBackGestureHandler$$ExternalSyntheticLambda25();
                edgeBackGestureHandler$$ExternalSyntheticLambda25.f$0 = edgeBackGestureHandler;
                edgeBackGestureHandler$$ExternalSyntheticLambda25.f$1 = backGestureTfClassifierProvider;
                edgeBackGestureHandler$$ExternalSyntheticLambda25.f$2 = map;
                edgeBackGestureHandler$$ExternalSyntheticLambda25.f$3 = f;
                VarHandle.storeStoreFence();
                executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda25);
                return;
            case 2:
                EdgeBackGestureHandler.AnonymousClass1 anonymousClass1 = edgeBackGestureHandler.mGestureExclusionListener;
                EdgeBackGestureHandler.AnonymousClass4 anonymousClass4 = edgeBackGestureHandler.mOnPropertiesChangedListener;
                UiThreadContext uiThreadContext = edgeBackGestureHandler.mUiThreadContext;
                EdgeBackGestureHandler.AnonymousClass3 anonymousClass3 = edgeBackGestureHandler.mTaskStackListener;
                int i2 = edgeBackGestureHandler.mMainDisplayId;
                try {
                    Trace.beginSection("EdgeBackGestureHandler#updateIsEnabled");
                    int i3 = 1;
                    boolean z = edgeBackGestureHandler.mInGestureNavMode || (edgeBackGestureHandler.mUsingThreeButtonNav && !((ArraySet) edgeBackGestureHandler.mTrackpadsConnected).isEmpty());
                    edgeBackGestureHandler.mIsGestureHandlingEnabled = z;
                    boolean z2 = edgeBackGestureHandler.mIsAttached && z;
                    if (z2 != edgeBackGestureHandler.mIsEnabled) {
                        edgeBackGestureHandler.mIsEnabled = z2;
                        if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
                            Iterator it = edgeBackGestureHandler.mDisplayBackGestureHandlers.values().iterator();
                            while (it.hasNext()) {
                                ((DisplayBackGestureHandlerImpl) it.next()).dispose();
                            }
                            edgeBackGestureHandler.mDisplayBackGestureHandlers.clear();
                        } else {
                            InputChannelCompat$InputEventReceiver inputChannelCompat$InputEventReceiver = edgeBackGestureHandler.mInputEventReceiver;
                            if (inputChannelCompat$InputEventReceiver != null) {
                                inputChannelCompat$InputEventReceiver.dispose();
                                edgeBackGestureHandler.mInputEventReceiver = null;
                            }
                            InputMonitorCompat inputMonitorCompat = edgeBackGestureHandler.mInputMonitor;
                            if (inputMonitorCompat != null) {
                                inputMonitorCompat.dispose();
                                edgeBackGestureHandler.mInputMonitor = null;
                            }
                            BackPanelController backPanelController = edgeBackGestureHandler.mEdgeBackPlugin;
                            if (backPanelController != null) {
                                backPanelController.onDestroy();
                                edgeBackGestureHandler.mEdgeBackPlugin = null;
                            }
                        }
                        if (edgeBackGestureHandler.mIsEnabled) {
                            Executor executor2 = edgeBackGestureHandler.mBackgroundExecutor;
                            GestureNavigationSettingsObserver gestureNavigationSettingsObserver = edgeBackGestureHandler.mGestureNavigationSettingsObserver;
                            Objects.requireNonNull(gestureNavigationSettingsObserver);
                            EdgeBackGestureHandler$$ExternalSyntheticLambda6 edgeBackGestureHandler$$ExternalSyntheticLambda6 = new EdgeBackGestureHandler$$ExternalSyntheticLambda6(1);
                            edgeBackGestureHandler$$ExternalSyntheticLambda6.f$0 = gestureNavigationSettingsObserver;
                            VarHandle.storeStoreFence();
                            executor2.execute(edgeBackGestureHandler$$ExternalSyntheticLambda6);
                            edgeBackGestureHandler.updateDisplaySize();
                            TaskStackChangeListeners.INSTANCE.registerTaskStackListener(anonymousClass3);
                            Executor executor3 = uiThreadContext.executor;
                            Objects.requireNonNull(executor3);
                            EdgeBackGestureHandler$$ExternalSyntheticLambda9 edgeBackGestureHandler$$ExternalSyntheticLambda9 = new EdgeBackGestureHandler$$ExternalSyntheticLambda9();
                            edgeBackGestureHandler$$ExternalSyntheticLambda9.f$0 = executor3;
                            VarHandle.storeStoreFence();
                            DeviceConfig.addOnPropertiesChangedListener("systemui", edgeBackGestureHandler$$ExternalSyntheticLambda9, anonymousClass4);
                            Optional optional = edgeBackGestureHandler.mPipOptional;
                            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(i3);
                            edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = edgeBackGestureHandler;
                            VarHandle.storeStoreFence();
                            optional.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda2);
                            Optional optional2 = edgeBackGestureHandler.mDesktopModeOptional;
                            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda22 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(2);
                            edgeBackGestureHandler$$ExternalSyntheticLambda22.f$0 = edgeBackGestureHandler;
                            VarHandle.storeStoreFence();
                            optional2.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda22);
                            try {
                                edgeBackGestureHandler.mWindowManagerService.registerSystemGestureExclusionListener(anonymousClass1, i2);
                            } catch (RemoteException | IllegalArgumentException e2) {
                                Log.e("EdgeBackGestureHandler", "Failed to register window manager callbacks", e2);
                            }
                            if (DesktopExperienceFlags.ENABLE_MULTIDISPLAY_TRACKPAD_BACK_GESTURE.isTrue()) {
                                for (Display display : edgeBackGestureHandler.mDisplayManager.getDisplays()) {
                                    edgeBackGestureHandler.mDisplayBackGestureHandlers.put(Integer.valueOf(display.getDisplayId()), edgeBackGestureHandler.createDisplayBackGestureHandler(display));
                                }
                            } else {
                                InputMonitorCompat inputMonitorCompat2 = new InputMonitorCompat("edge-swipe", i2);
                                edgeBackGestureHandler.mInputMonitor = inputMonitorCompat2;
                                Looper looper = uiThreadContext.looper;
                                Choreographer choreographer = uiThreadContext.choreographer;
                                EdgeBackGestureHandler$$ExternalSyntheticLambda12 edgeBackGestureHandler$$ExternalSyntheticLambda12 = new EdgeBackGestureHandler$$ExternalSyntheticLambda12();
                                edgeBackGestureHandler$$ExternalSyntheticLambda12.f$0 = edgeBackGestureHandler;
                                VarHandle.storeStoreFence();
                                edgeBackGestureHandler.mInputEventReceiver = inputMonitorCompat2.getInputReceiver(looper, choreographer, edgeBackGestureHandler$$ExternalSyntheticLambda12);
                                edgeBackGestureHandler.resetEdgeBackPlugin();
                                edgeBackGestureHandler.updateLongSwipeWidth();
                            }
                            JavaAdapter javaAdapter = edgeBackGestureHandler.mJavaAdapter;
                            FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = edgeBackGestureHandler.mGestureInteractor.topActivityBlocked;
                            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda23 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(3);
                            edgeBackGestureHandler$$ExternalSyntheticLambda23.f$0 = edgeBackGestureHandler;
                            VarHandle.storeStoreFence();
                            edgeBackGestureHandler.mBlockedActivitiesJob = JavaAdapter.alwaysCollectFlow(javaAdapter.applicationScope, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, edgeBackGestureHandler$$ExternalSyntheticLambda23);
                        } else {
                            Executor executor4 = edgeBackGestureHandler.mBackgroundExecutor;
                            GestureNavigationSettingsObserver gestureNavigationSettingsObserver2 = edgeBackGestureHandler.mGestureNavigationSettingsObserver;
                            Objects.requireNonNull(gestureNavigationSettingsObserver2);
                            EdgeBackGestureHandler$$ExternalSyntheticLambda6 edgeBackGestureHandler$$ExternalSyntheticLambda62 = new EdgeBackGestureHandler$$ExternalSyntheticLambda6(0);
                            edgeBackGestureHandler$$ExternalSyntheticLambda62.f$0 = gestureNavigationSettingsObserver2;
                            VarHandle.storeStoreFence();
                            executor4.execute(edgeBackGestureHandler$$ExternalSyntheticLambda62);
                            TaskStackChangeListeners.INSTANCE.unregisterTaskStackListener(anonymousClass3);
                            DeviceConfig.removeOnPropertiesChangedListener(anonymousClass4);
                            Optional optional3 = edgeBackGestureHandler.mPipOptional;
                            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda24 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(5);
                            edgeBackGestureHandler$$ExternalSyntheticLambda24.f$0 = edgeBackGestureHandler;
                            VarHandle.storeStoreFence();
                            optional3.ifPresent(edgeBackGestureHandler$$ExternalSyntheticLambda24);
                            try {
                                edgeBackGestureHandler.mWindowManagerService.unregisterSystemGestureExclusionListener(anonymousClass1, i2);
                            } catch (RemoteException | IllegalArgumentException e3) {
                                Log.e("EdgeBackGestureHandler", "Failed to unregister window manager callbacks", e3);
                            }
                            Job job = edgeBackGestureHandler.mBlockedActivitiesJob;
                            if (job != null) {
                                job.cancel(new CancellationException());
                                edgeBackGestureHandler.mBlockedActivitiesJob = null;
                            }
                            edgeBackGestureHandler.mBlockedActivities.clear();
                        }
                        edgeBackGestureHandler.updateMLModelState();
                        break;
                    }
                    return;
                } finally {
                    Trace.endSection();
                }
            case 3:
                edgeBackGestureHandler.pilferPointers(edgeBackGestureHandler.mLastDownEventDisplayId);
                return;
            case 4:
                ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.sInstance.getRunningTask();
                ComponentName componentName = runningTask != null ? runningTask.topActivity : null;
                if (componentName != null) {
                    edgeBackGestureHandler.mPackageName = componentName.getPackageName();
                    return;
                } else {
                    edgeBackGestureHandler.mPackageName = "_UNKNOWN";
                    return;
                }
            default:
                boolean zIsHandlingGestures = edgeBackGestureHandler.isHandlingGestures();
                edgeBackGestureHandler.updateCurrentUserResources();
                if (edgeBackGestureHandler.mStateChangeCallback == null || zIsHandlingGestures == edgeBackGestureHandler.isHandlingGestures()) {
                    return;
                }
                edgeBackGestureHandler.mStateChangeCallback.run();
                return;
        }
    }
}
