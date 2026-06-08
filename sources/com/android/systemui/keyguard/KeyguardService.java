package com.android.systemui.keyguard;

import android.app.ActivityManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Bundle;
import android.os.Debug;
import android.os.IBinder;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Slog;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.WindowManagerPolicyConstants;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardDrawnCallback;
import com.android.internal.policy.IKeyguardExitCallback;
import com.android.internal.policy.IKeyguardService;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticLambda7;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1;
import com.android.keyguard.mediator.ScreenOnCoordinator;
import com.android.keyguard.mediator.ScreenOnCoordinator$onScreenTurningOn$2;
import com.android.systemui.application.impl.SystemUIApplicationImpl;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardEnabledInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardServiceShowLockscreenInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardStateCallbackInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardWakeDirectlyToGoneInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardSurfaceBehindViewModel;
import com.android.systemui.keyguard.ui.viewmodel.WindowManagerLockscreenVisibilityViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.ScreenOffAnimation;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.unfold.FoldAodAnimationController$onScreenTurnedOn$1;
import com.android.systemui.unfold.FoldAodAnimationController$onScreenTurningOn$1;
import com.android.systemui.unfold.FullscreenLightRevealAnimation;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.PendingTasksContainer;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.shared.CounterRotator;
import com.android.wm.shell.shared.ShellTransitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardService extends Service {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActivityManager mActivityManager;
    public final AnonymousClass2 mBinder = new IKeyguardService.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.2

        /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardService$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public boolean mInvoked;
            public /* synthetic */ IKeyguardDrawnCallback val$callback;
            public /* synthetic */ int val$traceCookie;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.val$callback == null) {
                    return;
                }
                if (this.mInvoked) {
                    Log.w("KeyguardService", "KeyguardDrawnCallback#onDrawn() invoked > 1 times");
                    return;
                }
                this.mInvoked = true;
                try {
                    Trace.endAsyncSection("Waiting for KeyguardDrawnCallback#onDrawn", this.val$traceCookie);
                    this.val$callback.onDrawn();
                } catch (RemoteException e) {
                    Log.w("KeyguardService", "Exception calling onDrawn():", e);
                }
            }
        }

        public static void trace(String str) {
            Trace.asyncTraceForTrackEnd(4096L, "IKeyguardService", 0);
            Trace.asyncTraceForTrackBegin(4096L, "IKeyguardService", str, 0);
        }

        public final void addStateMonitorCallback(IKeyguardStateCallback iKeyguardStateCallback) {
            trace("addStateMonitorCallback");
            KeyguardService.this.checkPermission();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            synchronized (keyguardViewMediator) {
                keyguardViewMediator.mKeyguardStateCallbacks.add(iKeyguardStateCallback);
                try {
                    iKeyguardStateCallback.onSimSecureStateChanged(keyguardViewMediator.mUpdateMonitor.isSimPinSecure());
                    iKeyguardStateCallback.onShowingStateChanged(keyguardViewMediator.mShowing, keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                    iKeyguardStateCallback.onInputRestrictedStateChanged(keyguardViewMediator.mInputRestricted);
                    iKeyguardStateCallback.onTrustedChanged(keyguardViewMediator.mUpdateMonitor.getUserHasTrust(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId()));
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call to IKeyguardStateCallback", e);
                }
            }
        }

        public final void dismiss(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) {
            trace("dismiss message=" + ((Object) charSequence));
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.dismiss(iKeyguardDismissCallback, charSequence);
        }

        public final void dismissKeyguardToLaunch(Intent intent) {
            trace("dismissKeyguardToLaunch");
            KeyguardService.this.checkPermission();
            Slog.d("KeyguardService", "Ignoring dismissKeyguardToLaunch " + intent);
        }

        public final void doKeyguardTimeout(Bundle bundle) {
            trace("doKeyguardTimeout");
            KeyguardService.this.checkPermission();
            if (bundle != null && bundle.getBoolean("screen_lock_by_watch")) {
                KeyguardService.this.mKeyguardInteractor.lockPatternUtils.requireStrongAuth(LineageHardwareManager.FEATURE_VIBRATOR, 0);
            }
            KeyguardViewMediator.AnonymousClass14 anonymousClass14 = KeyguardService.this.mKeyguardViewMediator.mHandler;
            anonymousClass14.removeMessages(10);
            anonymousClass14.sendMessageAtFrontOfQueue(anonymousClass14.obtainMessage(10, bundle));
        }

        public final void onBootCompleted() {
            trace("onBootCompleted");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.onBootCompleted();
        }

        public final void onDreamingStarted() {
            trace("onDreamingStarted");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardWakeDirectlyToGoneInteractor.getClass();
            StateFlowImpl stateFlowImpl = KeyguardService.this.mKeyguardInteractor.repository.isDreaming;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(333, 1, 0));
            synchronized (keyguardViewMediator) {
                if (keyguardViewMediator.mDeviceInteractive) {
                    long lockTimeout = keyguardViewMediator.getLockTimeout(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                    if (lockTimeout == 0) {
                        keyguardViewMediator.doKeyguardLocked(null, true);
                    } else {
                        keyguardViewMediator.doKeyguardLaterLocked(lockTimeout);
                    }
                }
            }
        }

        public final void onDreamingStopped() {
            trace("onDreamingStopped");
            KeyguardService.this.checkPermission();
            KeyguardService keyguardService = KeyguardService.this;
            KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor = keyguardService.mKeyguardWakeDirectlyToGoneInteractor;
            if (keyguardWakeDirectlyToGoneInteractor.isAwake) {
                keyguardWakeDirectlyToGoneInteractor.timeoutCounter++;
            }
            StateFlowImpl stateFlowImpl = keyguardService.mKeyguardInteractor.repository.isDreaming;
            Boolean bool = Boolean.FALSE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(333, 0, 0));
            synchronized (keyguardViewMediator) {
                if (keyguardViewMediator.mDeviceInteractive) {
                    keyguardViewMediator.mDelayedShowingSequence++;
                }
            }
        }

        public final void onFinishedGoingToSleep(int i, boolean z) {
            boolean z2;
            trace("onFinishedGoingToSleep pmSleepReason=" + i + " powerButtonLaunchTriggered=" + z);
            KeyguardService.this.checkPermission();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            int iTranslateSleepReasonToOffReason = WindowManagerPolicyConstants.translateSleepReasonToOffReason(i);
            if (KeyguardViewMediator.DEBUG) {
                keyguardViewMediator.getClass();
                Log.d("KeyguardViewMediator", "onFinishedGoingToSleep(" + iTranslateSleepReasonToOffReason + ")");
            }
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = false;
                    keyguardViewMediator.mGoingToSleep = false;
                    keyguardViewMediator.mWakeAndUnlocking = false;
                    DozeParameters dozeParameters = keyguardViewMediator.mDozeParameters;
                    List list = dozeParameters.mScreenOffAnimationController.animations;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (!((ScreenOffAnimation) it.next()).shouldAnimateDozingChange()) {
                                dozeParameters.isMinModeActive();
                                z2 = false;
                                break;
                            }
                        }
                    }
                    z2 = true;
                    keyguardViewMediator.mAnimatingScreenOff = z2;
                    keyguardViewMediator.resetKeyguardDonePendingLocked();
                    keyguardViewMediator.mHideAnimationRun = false;
                    boolean z3 = KeyguardViewMediator.DEBUG;
                    if (z3) {
                        Log.d("KeyguardViewMediator", "notifyFinishedGoingToSleep");
                    }
                    keyguardViewMediator.mHandler.sendEmptyMessage(5);
                    if (z) {
                        PowerManager powerManager = (PowerManager) keyguardViewMediator.mContext.getSystemService(PowerManager.class);
                        ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
                        powerManager.wakeUp(SystemClock.uptimeMillis(), 5, "com.android.systemui:CAMERA_GESTURE_PREVENT_LOCK");
                        keyguardViewMediator.setPendingLock(false);
                        keyguardViewMediator.mPendingReset = false;
                        keyguardViewMediator.mPowerGestureIntercepted = true;
                        if (z3) {
                            Log.d("KeyguardViewMediator", "cameraGestureTriggered=" + z + ",mPowerGestureIntercepted=" + keyguardViewMediator.mPowerGestureIntercepted);
                        }
                    }
                    if (keyguardViewMediator.mPendingReset) {
                        keyguardViewMediator.resetStateLocked(true);
                        keyguardViewMediator.mPendingReset = false;
                    }
                    keyguardViewMediator.maybeHandlePendingLock();
                    if (!keyguardViewMediator.mLockLater && !z) {
                        keyguardViewMediator.doKeyguardForChildProfilesLocked();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            synchronized (keyguardUpdateMonitor) {
                keyguardUpdateMonitor.mDeviceInteractive = false;
            }
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(320, iTranslateSleepReasonToOffReason, 0));
            PowerInteractor powerInteractor = KeyguardService.this.mPowerInteractor;
            PowerRepositoryImpl.updateWakefulness$default(powerInteractor.repository, WakefulnessState.ASLEEP, null, null, !powerInteractor.isPowerButtonGestureSuppressed() && (z || ((WakefulnessModel) powerInteractor.repository.wakefulness.$$delegate_0.getValue()).powerButtonLaunchGestureTriggered), 6);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(7).sendToTarget();
        }

        public final void onFinishedWakingUp() {
            trace("onFinishedWakingUp");
            Trace.beginSection("KeyguardService.mBinder#onFinishedWakingUp");
            KeyguardService.this.checkPermission();
            PowerRepositoryImpl.updateWakefulness$default(KeyguardService.this.mPowerInteractor.repository, WakefulnessState.AWAKE, null, null, false, 14);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(5).sendToTarget();
            Trace.endSection();
        }

        public final void onScreenTurnedOff() {
            trace("onScreenTurnedOff");
            KeyguardService.this.checkPermission();
            PowerInteractor powerInteractor = KeyguardService.this.mPowerInteractor;
            powerInteractor.repository._screenPowerState.setValue(ScreenPowerState.SCREEN_OFF);
            sendEmptyMessage(332);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(3).sendToTarget();
            PendingTasksContainer pendingTasksContainer = KeyguardService.this.mScreenOnCoordinator.pendingTasks;
            pendingTasksContainer.getClass();
            pendingTasksContainer.completionCallback = new AtomicReference();
            pendingTasksContainer.pendingTasksCount = new AtomicInteger(0);
        }

        public final void onScreenTurnedOn() {
            trace("onScreenTurnedOn");
            Trace.beginSection("KeyguardService.mBinder#onScreenTurnedOn");
            KeyguardService.this.checkPermission();
            PowerInteractor powerInteractor = KeyguardService.this.mPowerInteractor;
            powerInteractor.repository._screenPowerState.setValue(ScreenPowerState.SCREEN_ON);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(1).sendToTarget();
            sendEmptyMessage(301);
            FoldAodAnimationController foldAodAnimationController = KeyguardService.this.mScreenOnCoordinator.foldAodAnimationController;
            if (foldAodAnimationController != null) {
                DelayableExecutor delayableExecutor = foldAodAnimationController.mainExecutor;
                FoldAodAnimationController$onScreenTurnedOn$1 foldAodAnimationController$onScreenTurnedOn$1 = new FoldAodAnimationController$onScreenTurnedOn$1(0);
                foldAodAnimationController$onScreenTurnedOn$1.this$0 = foldAodAnimationController;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(foldAodAnimationController$onScreenTurnedOn$1);
            }
            Trace.endSection();
        }

        public final void onScreenTurningOff() {
            trace("onScreenTurningOff");
            KeyguardService.this.checkPermission();
            PowerInteractor powerInteractor = KeyguardService.this.mPowerInteractor;
            powerInteractor.repository._screenPowerState.setValue(ScreenPowerState.SCREEN_TURNING_OFF);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(2).sendToTarget();
        }

        public final void onScreenTurningOn(int i, IKeyguardDrawnCallback iKeyguardDrawnCallback) {
            Runnable runnable;
            trace("onScreenTurningOn");
            Trace.beginSection("KeyguardService.mBinder#onScreenTurningOn");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mPowerInteractor.repository._screenPowerState.setValue(ScreenPowerState.SCREEN_TURNING_ON);
            KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(0, iKeyguardDrawnCallback).sendToTarget();
            sendEmptyMessage(301);
            int iIdentityHashCode = System.identityHashCode(iKeyguardDrawnCallback);
            Trace.beginAsyncSection("Waiting for KeyguardDrawnCallback#onDrawn", iIdentityHashCode);
            ScreenOnCoordinator screenOnCoordinator = KeyguardService.this.mScreenOnCoordinator;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.val$callback = iKeyguardDrawnCallback;
            anonymousClass1.val$traceCookie = iIdentityHashCode;
            VarHandle.storeStoreFence();
            screenOnCoordinator.getClass();
            Trace.beginSection("ScreenOnCoordinator#onScreenTurningOn");
            PendingTasksContainer pendingTasksContainer = screenOnCoordinator.pendingTasks;
            pendingTasksContainer.getClass();
            pendingTasksContainer.completionCallback = new AtomicReference();
            pendingTasksContainer.pendingTasksCount = new AtomicInteger(0);
            FoldAodAnimationController foldAodAnimationController = screenOnCoordinator.foldAodAnimationController;
            if (foldAodAnimationController != null) {
                PendingTasksContainer.AnonymousClass1 anonymousClass1RegisterTask = screenOnCoordinator.pendingTasks.registerTask("fold-to-aod");
                DelayableExecutor delayableExecutor = foldAodAnimationController.mainExecutor;
                FoldAodAnimationController$onScreenTurningOn$1 foldAodAnimationController$onScreenTurningOn$1 = new FoldAodAnimationController$onScreenTurningOn$1();
                foldAodAnimationController$onScreenTurningOn$1.this$0 = foldAodAnimationController;
                foldAodAnimationController$onScreenTurningOn$1.$onReady = anonymousClass1RegisterTask;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(foldAodAnimationController$onScreenTurningOn$1);
            }
            Set<FullscreenLightRevealAnimation> set = screenOnCoordinator.fullScreenLightRevealAnimations;
            if (set != null) {
                for (FullscreenLightRevealAnimation fullscreenLightRevealAnimation : set) {
                    fullscreenLightRevealAnimation.onScreenTurningOn(screenOnCoordinator.pendingTasks.registerTask(fullscreenLightRevealAnimation.getClass().getSimpleName()));
                }
            }
            PendingTasksContainer pendingTasksContainer2 = screenOnCoordinator.pendingTasks;
            ScreenOnCoordinator$onScreenTurningOn$2 screenOnCoordinator$onScreenTurningOn$2 = new ScreenOnCoordinator$onScreenTurningOn$2();
            screenOnCoordinator$onScreenTurningOn$2.$onDrawn = anonymousClass1;
            VarHandle.storeStoreFence();
            pendingTasksContainer2.completionCallback.set(screenOnCoordinator$onScreenTurningOn$2);
            if (pendingTasksContainer2.pendingTasksCount.get() == 0 && (runnable = (Runnable) pendingTasksContainer2.completionCallback.getAndSet(null)) != null) {
                runnable.run();
            }
            Trace.endSection();
            Trace.endSection();
        }

        public final void onShortPowerPressedGoHome() {
            trace("onShortPowerPressedGoHome");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.getClass();
        }

        public final void onStartedGoingToSleep(int i) {
            trace("onStartedGoingToSleep pmSleepReason=" + i);
            KeyguardService.this.checkPermission();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            int iTranslateSleepReasonToOffReason = WindowManagerPolicyConstants.translateSleepReasonToOffReason(i);
            boolean z = KeyguardViewMediator.DEBUG;
            if (z) {
                keyguardViewMediator.getClass();
                Log.d("KeyguardViewMediator", "onStartedGoingToSleep(" + iTranslateSleepReasonToOffReason + ")");
            }
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = false;
                    keyguardViewMediator.mPowerGestureIntercepted = false;
                    keyguardViewMediator.mGoingToSleep = true;
                    int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
                    boolean z2 = keyguardViewMediator.mLockPatternUtils.getPowerButtonInstantlyLocks(selectedUserId) || !keyguardViewMediator.mLockPatternUtils.isSecure(selectedUserId);
                    long lockTimeout = keyguardViewMediator.getLockTimeout(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                    keyguardViewMediator.mLockLater = false;
                    if (keyguardViewMediator.mShowing && !((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mKeyguardGoingAway) {
                        keyguardViewMediator.mPendingReset = true;
                    } else if ((iTranslateSleepReasonToOffReason == 3 && lockTimeout > 0) || (iTranslateSleepReasonToOffReason == 2 && !z2)) {
                        keyguardViewMediator.doKeyguardLaterLocked(lockTimeout);
                        keyguardViewMediator.mLockLater = true;
                    } else if (!keyguardViewMediator.mLockPatternUtils.isLockScreenDisabled(selectedUserId)) {
                        keyguardViewMediator.setPendingLock(true);
                    }
                    if (keyguardViewMediator.mPendingLock) {
                        keyguardViewMediator.playSound(keyguardViewMediator.mLockSoundId);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(321, iTranslateSleepReasonToOffReason, 0));
            ((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).notifyKeyguardGoingAway(false);
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass132 = keyguardViewMediator.mUpdateMonitor.mHandler;
            anonymousClass132.sendMessage(anonymousClass132.obtainMessage(342, Boolean.FALSE));
            if (z) {
                Log.d("KeyguardViewMediator", "notifyStartedGoingToSleep");
            }
            keyguardViewMediator.mHandler.sendEmptyMessage(17);
            PowerRepositoryImpl powerRepositoryImpl = KeyguardService.this.mPowerInteractor.repository;
            WakefulnessState wakefulnessState = WakefulnessState.STARTING_TO_SLEEP;
            WakeSleepReason.Companion.getClass();
            PowerRepositoryImpl.updateWakefulness$default(powerRepositoryImpl, wakefulnessState, null, i != 2 ? i != 4 ? i != 6 ? i != 13 ? WakeSleepReason.OTHER : WakeSleepReason.FOLD : WakeSleepReason.SLEEP_BUTTON : WakeSleepReason.POWER_BUTTON : WakeSleepReason.TIMEOUT, false, 2);
            Message messageObtainMessage = KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(6);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
        }

        public final void onStartedWakingUp(int i, boolean z) {
            trace("onStartedWakingUp pmWakeReason=" + i + " powerButtonLaunchGestureTriggered=" + z);
            Trace.beginSection("KeyguardService.mBinder#onStartedWakingUp");
            KeyguardService.this.checkPermission();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            Trace.beginSection("KeyguardViewMediator#onStartedWakingUp");
            synchronized (keyguardViewMediator) {
                try {
                    keyguardViewMediator.mDeviceInteractive = true;
                    if (keyguardViewMediator.mPendingLock && !z && !keyguardViewMediator.mWakeAndUnlocking) {
                        keyguardViewMediator.doKeyguardLocked(null, true);
                    }
                    keyguardViewMediator.mAnimatingScreenOff = false;
                    keyguardViewMediator.mDelayedShowingSequence++;
                    keyguardViewMediator.mDelayedProfileShowingSequence++;
                    if (z) {
                        keyguardViewMediator.mPowerGestureIntercepted = true;
                    }
                    boolean z2 = KeyguardViewMediator.DEBUG;
                    if (z2) {
                        Log.d("KeyguardViewMediator", "onStartedWakingUp, seq = " + keyguardViewMediator.mDelayedShowingSequence + ", mPowerGestureIntercepted = " + keyguardViewMediator.mPowerGestureIntercepted);
                    }
                    if (z2) {
                        Log.d("KeyguardViewMediator", "notifyStartedWakingUp");
                    }
                    keyguardViewMediator.mHandler.sendEmptyMessage(14);
                } catch (Throwable th) {
                    throw th;
                }
            }
            keyguardViewMediator.mUiEventLogger.logWithInstanceIdAndPosition(BiometricUnlockController.BiometricUiEvent.STARTED_WAKING_UP, 0, (String) null, keyguardViewMediator.mSessionTracker.getSessionId(1), i);
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            synchronized (keyguardUpdateMonitor) {
                keyguardUpdateMonitor.mDeviceInteractive = true;
            }
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(319, i, 0));
            keyguardViewMediator.maybeSendUserPresentBroadcast();
            Trace.endSection();
            PowerInteractor powerInteractor = KeyguardService.this.mPowerInteractor;
            boolean z3 = !powerInteractor.isPowerButtonGestureSuppressed() && (z || ((WakefulnessModel) powerInteractor.repository.wakefulness.$$delegate_0.getValue()).powerButtonLaunchGestureTriggered);
            PowerRepositoryImpl powerRepositoryImpl = powerInteractor.repository;
            WakefulnessState wakefulnessState = WakefulnessState.STARTING_TO_WAKE;
            WakeSleepReason.Companion.getClass();
            PowerRepositoryImpl.updateWakefulness$default(powerRepositoryImpl, wakefulnessState, WakeSleepReason.Companion.fromPowerManagerWakeReason(i), null, z3, 4);
            Message messageObtainMessage = KeyguardService.this.mKeyguardLifecyclesDispatcher.mHandler.obtainMessage(4);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.sendToTarget();
            Trace.endSection();
        }

        public final void onSystemKeyPressed(int i) {
            trace("onSystemKeyPressed keycode=" + i);
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.getClass();
        }

        public final void onSystemReady() {
            trace("onSystemReady");
            Trace.beginSection("KeyguardService.mBinder#onSystemReady");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.mHandler.obtainMessage(18).sendToTarget();
            Trace.endSection();
        }

        public final void setCurrentUser(int i) {
            trace("Deprecated/NOT USED: setCurrentUser userId=" + i);
            KeyguardService.this.checkPermission();
        }

        public final void setKeyguardEnabled(boolean z) {
            trace("setKeyguardEnabled enabled" + z);
            KeyguardService.this.checkPermission();
            if (((Boolean) ((SecureLockDeviceInteractor) KeyguardService.this.mSecureLockDeviceInteractor.get()).isAuthenticatedButPendingDismissal.$$delegate_0.getValue()).booleanValue()) {
                return;
            }
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, KeyguardService.this.mKeyguardEnabledInteractor.repository._isKeyguardEnabled, null);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            synchronized (keyguardViewMediator) {
                try {
                    boolean z2 = KeyguardViewMediator.DEBUG;
                    if (z2) {
                        Log.d("KeyguardViewMediator", "setKeyguardEnabled(" + z + ")");
                    }
                    keyguardViewMediator.mExternallyEnabled = z;
                    if (z || !keyguardViewMediator.mShowing) {
                        if (z && keyguardViewMediator.mNeedToReshowWhenReenabled) {
                            if (z2) {
                                Log.d("KeyguardViewMediator", "previously hidden, reshowing, reenabling status bar expansion");
                            }
                            keyguardViewMediator.mNeedToReshowWhenReenabled = false;
                            keyguardViewMediator.updateInputRestrictedLocked();
                            keyguardViewMediator.mHandler.removeMessages(2);
                            keyguardViewMediator.mHandler.removeMessages(12);
                            keyguardViewMediator.showKeyguard(null);
                            keyguardViewMediator.mWaitingUntilKeyguardVisible = true;
                            keyguardViewMediator.mHandler.sendEmptyMessageDelayed(8, 2000L);
                            if (z2) {
                                Log.d("KeyguardViewMediator", "waiting until mWaitingUntilKeyguardVisible is false");
                            }
                            while (keyguardViewMediator.mWaitingUntilKeyguardVisible) {
                                try {
                                    keyguardViewMediator.wait();
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                            if (KeyguardViewMediator.DEBUG) {
                                Log.d("KeyguardViewMediator", "done waiting for mWaitingUntilKeyguardVisible");
                            }
                        }
                    } else {
                        if (keyguardViewMediator.mUpdateMonitor.isUserInLockdown(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId())) {
                            Log.d("KeyguardViewMediator", "keyguardEnabled(false) overridden by user lockdown");
                            return;
                        }
                        if (z2) {
                            Log.d("KeyguardViewMediator", "remembering to reshow, hiding keyguard, disabling status bar expansion");
                        }
                        keyguardViewMediator.mNeedToReshowWhenReenabled = true;
                        keyguardViewMediator.updateInputRestrictedLocked();
                        keyguardViewMediator.hideLocked();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void setOccluded(boolean z, boolean z2) {
            trace("setOccluded isOccluded=" + z + " animate=" + z2);
            StringBuilder sb = new StringBuilder("setOccluded(");
            sb.append(z);
            sb.append(")");
            Log.d("KeyguardService", sb.toString());
            Trace.beginSection("KeyguardService.mBinder#setOccluded");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.setOccluded(z, z2);
            Trace.endSection();
        }

        public final void setSwitchingUser(boolean z) {
            trace("setSwitchingUser switching=" + z);
            KeyguardService.this.checkPermission();
            KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardService.this.mKeyguardViewMediator.mUpdateMonitor;
            if (z) {
                KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = keyguardUpdateMonitor.mLogger;
                int selectedUserId = keyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId();
                LogBuffer logBuffer = keyguardUpdateMonitorLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(21), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = selectedUserId;
                logMessageImpl.str1 = "from setSwitchingUser";
                logBuffer.commit(logMessageObtain);
            } else {
                KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger2 = keyguardUpdateMonitor.mLogger;
                int selectedUserId2 = keyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId();
                LogBuffer logBuffer2 = keyguardUpdateMonitorLogger2.logBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(2), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.int1 = selectedUserId2;
                logMessageImpl2.str1 = "from setSwitchingUser";
                logBuffer2.commit(logMessageObtain2);
            }
            keyguardUpdateMonitor.mSwitchingUser = z;
            KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(8);
            keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = keyguardUpdateMonitor;
            VarHandle.storeStoreFence();
            anonymousClass13.post(keyguardUpdateMonitor$$ExternalSyntheticLambda7);
        }

        public final void showDismissibleKeyguard() {
            trace("showDismissibleKeyguard");
            KeyguardService.this.checkPermission();
            if (KeyguardService.this.mActivityManager.getLockTaskModeState() != 0) {
                return;
            }
            KeyguardRepositoryImpl keyguardRepositoryImpl = KeyguardService.this.mKeyguardInteractor.repository;
            StateFlowImpl stateFlowImpl = keyguardRepositoryImpl.showDismissibleKeyguard;
            ((SystemClockImpl) keyguardRepositoryImpl.systemClock).getClass();
            Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, lValueOf);
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            if (!keyguardViewMediator.mUpdateMonitor.mDeviceProvisioned) {
                Log.d("KeyguardViewMediator", "Device not provisioned, so ignore request to show keyguard.");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean("show_dismissible", true);
            keyguardViewMediator.showKeyguard(bundle);
        }

        public final void startKeyguardExitAnimation(long j, long j2) {
            trace("startKeyguardExitAnimation startTime=" + j + " fadeoutDuration=" + j2);
            Trace.beginSection("KeyguardService.mBinder#startKeyguardExitAnimation");
            KeyguardService.this.checkPermission();
            KeyguardService.this.mKeyguardViewMediator.startKeyguardExitAnimation(j, j2, null, null, null, null);
            Trace.endSection();
        }

        public final void verifyUnlock(IKeyguardExitCallback iKeyguardExitCallback) {
            trace("verifyUnlock");
            Trace.beginSection("KeyguardService.mBinder#verifyUnlock");
            KeyguardService.this.checkPermission();
            KeyguardViewMediator keyguardViewMediator = KeyguardService.this.mKeyguardViewMediator;
            keyguardViewMediator.getClass();
            Trace.beginSection("KeyguardViewMediator#verifyUnlock");
            synchronized (keyguardViewMediator) {
                try {
                    boolean z = KeyguardViewMediator.DEBUG;
                    if (z) {
                        Log.d("KeyguardViewMediator", "verifyUnlock");
                    }
                    if (keyguardViewMediator.shouldWaitForProvisioning()) {
                        if (z) {
                            Log.d("KeyguardViewMediator", "ignoring because device isn't provisioned");
                        }
                        try {
                            iKeyguardExitCallback.onKeyguardExitResult(false);
                        } catch (RemoteException e) {
                            Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e);
                        }
                    } else if (keyguardViewMediator.mExternallyEnabled) {
                        Log.w("KeyguardViewMediator", "verifyUnlock called when not externally disabled");
                        try {
                            iKeyguardExitCallback.onKeyguardExitResult(false);
                        } catch (RemoteException e2) {
                            Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e2);
                        }
                    } else if (keyguardViewMediator.isSecure()) {
                        try {
                            iKeyguardExitCallback.onKeyguardExitResult(false);
                        } catch (RemoteException e3) {
                            Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(false)", e3);
                        }
                    } else {
                        keyguardViewMediator.mExternallyEnabled = true;
                        keyguardViewMediator.mNeedToReshowWhenReenabled = false;
                        synchronized (keyguardViewMediator) {
                            keyguardViewMediator.updateInputRestrictedLocked();
                            try {
                                iKeyguardExitCallback.onKeyguardExitResult(true);
                            } catch (RemoteException e4) {
                                Slog.w("KeyguardViewMediator", "Failed to call onKeyguardExitResult(true)", e4);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.endSection();
            Trace.endSection();
        }
    };
    public final KeyguardEnabledInteractor mKeyguardEnabledInteractor;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardLifecyclesDispatcher mKeyguardLifecyclesDispatcher;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public final KeyguardWakeDirectlyToGoneInteractor mKeyguardWakeDirectlyToGoneInteractor;
    public final PowerInteractor mPowerInteractor;
    public final ScreenOnCoordinator mScreenOnCoordinator;
    public final Lazy mSecureLockDeviceInteractor;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardService$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends RemoteTransitionStub {
        public final /* synthetic */ KeyguardViewMediator val$keyguardViewMediator;
        public final /* synthetic */ KeyguardViewMediator.AnonymousClass9 val$runner;
        public final ArrayMap mLeashMap = new ArrayMap();
        public final CounterRotator mCounterRotator = new CounterRotator();
        public final Map mFinishCallbacks = new WeakHashMap();

        public AnonymousClass1(KeyguardViewMediator.AnonymousClass9 anonymousClass9, KeyguardViewMediator keyguardViewMediator) {
            this.val$runner = anonymousClass9;
            this.val$keyguardViewMediator = keyguardViewMediator;
        }

        public final void finish(IBinder iBinder) {
            SurfaceControl.Transaction transaction;
            IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback;
            synchronized (this.mLeashMap) {
                try {
                    SurfaceControl surfaceControl = this.mCounterRotator.mSurface;
                    if (surfaceControl == null || !surfaceControl.isValid()) {
                        transaction = null;
                    } else {
                        transaction = new SurfaceControl.Transaction();
                        this.mCounterRotator.cleanUp(transaction);
                    }
                    this.mLeashMap.clear();
                    iRemoteTransitionFinishedCallback = (IRemoteTransitionFinishedCallback) this.mFinishCallbacks.remove(iBinder);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iRemoteTransitionFinishedCallback != null) {
                iRemoteTransitionFinishedCallback.onTransitionFinished((WindowContainerTransaction) null, transaction);
            } else if (transaction != null) {
                transaction.apply();
            }
        }

        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_TOUCH_HOVERING) == 0) {
                try {
                    this.val$runner.onAnimationCancelled();
                    finish(iBinder2);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            Log.i("KeyguardService", "Transition merged with keyguard appearing, setPendingLock(true)  and call cancelKeyguardExitAnimation()");
            this.val$keyguardViewMediator.setPendingLock(true);
            KeyguardViewMediator keyguardViewMediator = this.val$keyguardViewMediator;
            Trace.beginSection("KeyguardViewMediator#cancelKeyguardExitAnimation");
            KeyguardViewMediator.AnonymousClass14 anonymousClass14 = keyguardViewMediator.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(19));
            Trace.endSection();
        }

        public final void startAnimation(final IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            RemoteAnimationTarget[] remoteAnimationTargetArrM2311$$Nest$smwrap;
            RemoteAnimationTarget[] remoteAnimationTargetArrM2311$$Nest$smwrap2;
            ActivityManager.RunningTaskInfo runningTaskInfo;
            Slog.d("KeyguardService", "Starts IRemoteAnimationRunner: info=" + transitionInfo);
            int i = 0;
            RemoteAnimationTarget[] remoteAnimationTargetArr = new RemoteAnimationTarget[0];
            synchronized (this.mLeashMap) {
                remoteAnimationTargetArrM2311$$Nest$smwrap = KeyguardService.m2311$$Nest$smwrap(transitionInfo, false, transaction, this.mLeashMap, this.mCounterRotator);
                remoteAnimationTargetArrM2311$$Nest$smwrap2 = KeyguardService.m2311$$Nest$smwrap(transitionInfo, true, transaction, this.mLeashMap, this.mCounterRotator);
                this.mFinishCallbacks.put(iBinder, iRemoteTransitionFinishedCallback);
            }
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if (TransitionInfo.isIndependent(change, transitionInfo)) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
            }
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArrM2311$$Nest$smwrap) {
                if (remoteAnimationTarget.mode == 0) {
                    transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                }
            }
            for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArrM2311$$Nest$smwrap2) {
                if (remoteAnimationTarget2.mode == 0) {
                    transaction.setAlpha(remoteAnimationTarget2.leash, 0.0f);
                }
            }
            if ((transitionInfo.getFlags() & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
                int length = remoteAnimationTargetArrM2311$$Nest$smwrap.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    RemoteAnimationTarget remoteAnimationTarget3 = remoteAnimationTargetArrM2311$$Nest$smwrap[i2];
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = remoteAnimationTarget3.taskInfo;
                    if (runningTaskInfo2 != null && runningTaskInfo2.getActivityType() == 5 && remoteAnimationTarget3.mode == 1) {
                        transaction.hide(remoteAnimationTarget3.leash);
                        break;
                    }
                    i2++;
                }
            }
            transaction.apply();
            KeyguardViewMediator.AnonymousClass9 anonymousClass9 = this.val$runner;
            int type = transitionInfo.getType();
            int flags = transitionInfo.getFlags();
            if (type == 7 || (flags & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
                i = remoteAnimationTargetArrM2311$$Nest$smwrap.length == 0 ? 21 : 20;
            } else if (type == 8) {
                i = (remoteAnimationTargetArrM2311$$Nest$smwrap.length <= 0 || (runningTaskInfo = remoteAnimationTargetArrM2311$$Nest$smwrap[0].taskInfo) == null || runningTaskInfo.topActivityType != 5) ? 22 : 33;
            } else if (type == 9) {
                i = 23;
            } else {
                Slog.d("KeyguardService", "Unexpected transit type: " + type);
            }
            anonymousClass9.onAnimationStart(i, remoteAnimationTargetArrM2311$$Nest$smwrap, remoteAnimationTargetArrM2311$$Nest$smwrap2, remoteAnimationTargetArr, new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.KeyguardService.1.1
                public final void onAnimationFinished() {
                    Slog.d("KeyguardService", "Finish IRemoteAnimationRunner.");
                    AnonymousClass1.this.finish(iBinder);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX INFO: renamed from: -$$Nest$smwrap, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.view.RemoteAnimationTarget[] m2311$$Nest$smwrap(android.window.TransitionInfo r13, boolean r14, android.view.SurfaceControl.Transaction r15, android.util.ArrayMap r16, com.android.wm.shell.shared.CounterRotator r17) {
        /*
            Method dump skipped, instruction units count: 249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardService.m2311$$Nest$smwrap(android.window.TransitionInfo, boolean, android.view.SurfaceControl$Transaction, android.util.ArrayMap, com.android.wm.shell.shared.CounterRotator):android.view.RemoteAnimationTarget[]");
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.systemui.keyguard.KeyguardService$2] */
    public KeyguardService(KeyguardViewMediator keyguardViewMediator, KeyguardLifecyclesDispatcher keyguardLifecyclesDispatcher, ScreenOnCoordinator screenOnCoordinator, ShellTransitions shellTransitions, DisplayTracker displayTracker, WindowManagerLockscreenVisibilityViewModel windowManagerLockscreenVisibilityViewModel, WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager, KeyguardSurfaceBehindViewModel keyguardSurfaceBehindViewModel, KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier, CoroutineScope coroutineScope, FeatureFlags featureFlags, PowerInteractor powerInteractor, WindowManagerOcclusionManager windowManagerOcclusionManager, Lazy lazy, Executor executor, KeyguardInteractor keyguardInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, Lazy lazy2, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, KeyguardDismissInteractor keyguardDismissInteractor, Lazy lazy3, KeyguardStateCallbackInteractor keyguardStateCallbackInteractor, KeyguardServiceShowLockscreenInteractor keyguardServiceShowLockscreenInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor, ActivityManager activityManager, Lazy lazy4) {
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardLifecyclesDispatcher = keyguardLifecyclesDispatcher;
        this.mScreenOnCoordinator = screenOnCoordinator;
        this.mPowerInteractor = powerInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mKeyguardEnabledInteractor = keyguardEnabledInteractor;
        this.mKeyguardWakeDirectlyToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mActivityManager = activityManager;
        this.mSecureLockDeviceInteractor = lazy4;
    }

    public final void checkPermission() {
        if (Binder.getCallingUid() == 1000 || getBaseContext().checkCallingOrSelfPermission("android.permission.CONTROL_KEYGUARD") == 0) {
            return;
        }
        Log.w("KeyguardService", "Caller needs permission 'android.permission.CONTROL_KEYGUARD' to call " + Debug.getCaller());
        throw new SecurityException("Access denied to process: " + Binder.getCallingPid() + ", must have permission android.permission.CONTROL_KEYGUARD");
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.mBinder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        ((SystemUIApplicationImpl) getApplication()).startSystemUserServicesIfNeeded();
    }
}
