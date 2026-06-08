package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.hardware.display.AmbientDisplayConfiguration;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.view.View;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3;
import com.android.systemui.DejankUtils;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.doze.DozeHost$Callback;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda3;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.doze.DozeScreenState$$ExternalSyntheticLambda0;
import com.android.systemui.doze.DozeUi;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.AodDimInteractor;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController$RankedListener;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.CopyOnLoopListenerSet;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIterator;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DozeServiceHost {
    public boolean mAlwaysOnSuppressed;
    public View mAmbientIndicationContainer;
    public boolean mAnimateWakeup;
    public final Lazy mAssistManagerLazy;
    public final AuthController mAuthController;
    public final BatteryController mBatteryController;
    public final Lazy mBiometricUnlockControllerLazy;
    public final CopyOnLoopListenerSet mCallbacks;
    public CentralSurfacesImpl mCentralSurfaces;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DozeInteractor mDozeInteractor;
    public final DozeLog mDozeLog;
    public final DozeScrimController mDozeScrimController;
    public boolean mDozingRequested;
    public final DozeServiceHost$$ExternalSyntheticLambda0 mHasPendingScreenOffCallbackChangeListener;
    public final HeadsUpManager mHeadsUpManager;
    public boolean mIgnoreTouchWhilePulsing;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public NotificationShadeWindowViewController mNotificationShadeWindowViewController;
    public final NotificationWakeUpCoordinator mNotificationWakeUpCoordinator;
    public final AnonymousClass2 mOnHeadsUpChangedListener;
    public DozeScreenState$$ExternalSyntheticLambda0 mPendingScreenOffCallback;
    public final PowerManager mPowerManager;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public boolean mPulsePending;
    public boolean mPulsing;
    public final ScrimController mScrimController;
    public final ShadeLockscreenInteractor mShadeLockscreenInteractor;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    boolean mWakeLockScreenPerformsAuth;
    public final WakefulnessLifecycle mWakefulnessLifecycle;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeServiceHost$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ DozeServiceHost this$0;
        public /* synthetic */ DozeUi.AnonymousClass2 val$callback;
        public /* synthetic */ boolean val$passiveAuthInterrupt;

        public final void onPulseFinished() {
            DozeServiceHost dozeServiceHost = this.this$0;
            dozeServiceHost.mPulsing = false;
            this.val$callback.this$0.mMachine.requestState(DozeMachine.State.DOZE_PULSE_DONE);
            dozeServiceHost.mCentralSurfaces.updateNotificationPanelTouchState();
            ScrimController scrimController = dozeServiceHost.mScrimController;
            if (scrimController != null) {
                scrimController.setWakeLockScreenSensorActive(false);
            }
            setPulsing(false);
        }

        public final void setPulsing(boolean z) {
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.this$0.mStatusBarKeyguardViewManager;
            if (statusBarKeyguardViewManager.mPulsing != z) {
                statusBarKeyguardViewManager.mPulsing = z;
                statusBarKeyguardViewManager.updateStates();
            }
            this.this$0.mShadeLockscreenInteractor.setPulsing(z);
            StatusBarStateControllerImpl statusBarStateControllerImpl = this.this$0.mStatusBarStateController;
            if (statusBarStateControllerImpl.mPulsing != z) {
                statusBarStateControllerImpl.mPulsing = z;
                synchronized (statusBarStateControllerImpl.mListeners) {
                    try {
                        ArrayList arrayList = new ArrayList(statusBarStateControllerImpl.mListeners);
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj = arrayList.get(i);
                            i++;
                            ((SysuiStatusBarStateController$RankedListener) obj).mListener.onPulsingChanged(z);
                        }
                    } finally {
                    }
                }
            }
            DozeServiceHost dozeServiceHost = this.this$0;
            dozeServiceHost.mIgnoreTouchWhilePulsing = false;
            KeyguardUpdateMonitor keyguardUpdateMonitor = dozeServiceHost.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor != null && this.val$passiveAuthInterrupt) {
                LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(16), null);
                ((LogMessageImpl) logMessageObtain).bool1 = z;
                logBuffer.commit(logMessageObtain);
                if (keyguardUpdateMonitor.mAuthInterruptActive != z) {
                    keyguardUpdateMonitor.mAuthInterruptActive = z;
                    keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE, "onReach");
                }
            }
            this.this$0.mCentralSurfaces.updateScrimController();
            DozeServiceHost dozeServiceHost2 = this.this$0;
            dozeServiceHost2.mPulseExpansionHandler.mPulsing = z;
            NotificationWakeUpCoordinator notificationWakeUpCoordinator = dozeServiceHost2.mNotificationWakeUpCoordinator;
            notificationWakeUpCoordinator.pulsing = z;
            if (z) {
                notificationWakeUpCoordinator.updateNotificationVisibility(notificationWakeUpCoordinator.shouldAnimateVisibility(), false);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeServiceHost$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OnHeadsUpChangedListener {
        public /* synthetic */ DozeServiceHost this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
            DozeServiceHost dozeServiceHost = this.this$0;
            DozeScrimController dozeScrimController = dozeServiceHost.mDozeScrimController;
            if (dozeServiceHost.mStatusBarStateController.mIsDozing && z) {
                notificationEntry.getClass();
                DozeServiceHost$$ExternalSyntheticLambda2 dozeServiceHost$$ExternalSyntheticLambda2 = new DozeServiceHost$$ExternalSyntheticLambda2();
                dozeServiceHost$$ExternalSyntheticLambda2.f$0 = dozeServiceHost;
                dozeServiceHost$$ExternalSyntheticLambda2.f$1 = notificationEntry;
                VarHandle.storeStoreFence();
                Assert.isMainThread();
                Iterator it = dozeServiceHost.mCallbacks.iterator();
                while (true) {
                    ArrayIterator arrayIterator = (ArrayIterator) it;
                    if (!arrayIterator.hasNext()) {
                        break;
                    } else {
                        ((DozeHost$Callback) arrayIterator.next()).onNotificationAlerted(dozeServiceHost$$ExternalSyntheticLambda2);
                    }
                }
                if (dozeServiceHost.mPulsing) {
                    Handler handler = dozeScrimController.mHandler;
                    handler.removeCallbacks(dozeScrimController.mPulseOut);
                    handler.removeCallbacks(dozeScrimController.mPulseOutExtended);
                }
            }
            if (z || ((HeadsUpManagerImpl) dozeServiceHost.mHeadsUpManager).hasNotifications()) {
                return;
            }
            dozeServiceHost.mPulsePending = false;
            dozeScrimController.mPulseOut.run();
        }
    }

    public DozeServiceHost(DozeLog dozeLog, PowerManager powerManager, WakefulnessLifecycle wakefulnessLifecycle, StatusBarStateControllerImpl statusBarStateControllerImpl, DeviceProvisionedController deviceProvisionedController, HeadsUpManager headsUpManager, BatteryController batteryController, Lazy lazy, Lazy lazy2, Lazy lazy3, DozeScrimController dozeScrimController, KeyguardUpdateMonitor keyguardUpdateMonitor, PulseExpansionHandler pulseExpansionHandler, NotificationShadeWindowController notificationShadeWindowController, NotificationWakeUpCoordinator notificationWakeUpCoordinator, AuthController authController, ShadeLockscreenInteractor shadeLockscreenInteractor, DozeInteractor dozeInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, CoroutineScope coroutineScope, Context context, AmbientDisplayConfiguration ambientDisplayConfiguration, AodDimInteractor aodDimInteractor) {
        ArrayList arrayList = new ArrayList();
        CopyOnLoopListenerSet copyOnLoopListenerSet = new CopyOnLoopListenerSet();
        copyOnLoopListenerSet.listeners = arrayList;
        VarHandle.storeStoreFence();
        this.mCallbacks = copyOnLoopListenerSet;
        this.mHasPendingScreenOffCallbackChangeListener = new DozeServiceHost$$ExternalSyntheticLambda0();
        this.mWakeLockScreenPerformsAuth = SystemProperties.getBoolean("persist.sysui.wake_performs_auth", true);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnHeadsUpChangedListener = anonymousClass2;
        this.mDozeLog = dozeLog;
        this.mPowerManager = powerManager;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mHeadsUpManager = headsUpManager;
        this.mBatteryController = batteryController;
        this.mScrimController = (ScrimController) lazy.get();
        this.mBiometricUnlockControllerLazy = lazy2;
        this.mAssistManagerLazy = lazy3;
        this.mDozeScrimController = dozeScrimController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mNotificationWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mAuthController = authController;
        this.mShadeLockscreenInteractor = shadeLockscreenInteractor;
        ((HeadsUpManagerImpl) headsUpManager).addListener(anonymousClass2);
        this.mDozeInteractor = dozeInteractor;
    }

    public final void dozeTimeTick() {
        DozeServiceHost$$ExternalSyntheticLambda1 dozeServiceHost$$ExternalSyntheticLambda1 = new DozeServiceHost$$ExternalSyntheticLambda1();
        dozeServiceHost$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "DozeServiceHost#dozeTimeTick");
        }
        try {
            dozeServiceHost$$ExternalSyntheticLambda1.invoke();
        } finally {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public final void extendPulse(int i) {
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null && i == 8) {
            scrimController.setWakeLockScreenSensorActive(true);
        }
        DozeScrimController dozeScrimController = this.mDozeScrimController;
        if (dozeScrimController.mPulseCallback != null) {
            HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) this.mHeadsUpManager;
            if (headsUpManagerImpl.hasNotifications()) {
                HeadsUpManagerImpl.HeadsUpEntry topHeadsUpEntry = headsUpManagerImpl.getTopHeadsUpEntry();
                if (topHeadsUpEntry == null || topHeadsUpEntry.extended) {
                    return;
                }
                topHeadsUpEntry.extended = true;
                topHeadsUpEntry.updateEntry("extendPulse()", false);
                return;
            }
        }
        dozeScrimController.mHandler.removeCallbacks(dozeScrimController.mPulseOut);
    }

    public final void pulseWhileDozing(DozeUi.AnonymousClass2 anonymousClass2, int i) {
        if (i == 5) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:LONG_PRESS");
            ((AssistManager) this.mAssistManagerLazy.get()).startAssist(new Bundle());
            return;
        }
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null && i == 8) {
            scrimController.setWakeLockScreenSensorActive(true);
        }
        boolean z = i == 8 && this.mWakeLockScreenPerformsAuth;
        this.mPulsing = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$callback = anonymousClass2;
        anonymousClass1.val$passiveAuthInterrupt = z;
        VarHandle.storeStoreFence();
        DozeScrimController dozeScrimController = this.mDozeScrimController;
        DozeLog dozeLog = dozeScrimController.mDozeLog;
        if (dozeScrimController.mDozing && dozeScrimController.mPulseCallback == null) {
            dozeScrimController.mPulseCallback = anonymousClass1;
            dozeScrimController.mPulseReason = i;
        } else {
            anonymousClass1.onPulseFinished();
            if (dozeScrimController.mDozing) {
                dozeLog.tracePulseDropped("pulse - already has pulse callback mPulseCallback=" + dozeScrimController.mPulseCallback);
            } else {
                dozeLog.tracePulseDropped("pulse - device isn't dozing");
            }
        }
        this.mCentralSurfaces.updateScrimController();
    }

    public final void setAodDimmingScrim(float f) {
        LogBuffer logBuffer = this.mDozeLog.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda3(8), null);
        ((LogMessageImpl) logMessageObtain).double1 = f;
        logBuffer.commit(logMessageObtain);
        ScrimController scrimController = this.mScrimController;
        float f2 = scrimController.mInFrontAlpha;
        ScrimState scrimState = ScrimState.PULSING;
        ScrimState scrimState2 = ScrimState.AOD;
        if (f2 != f) {
            if (scrimController.mState == scrimState2) {
                if (!scrimController.mDozeParameters.getAlwaysOn()) {
                    scrimController.mDockManager.getClass();
                    if (scrimController.mState == scrimState) {
                    }
                }
                scrimController.mInFrontAlpha = f;
                scrimController.updateScrims();
            } else if (scrimController.mState == scrimState) {
                scrimController.mInFrontAlpha = f;
                scrimController.updateScrims();
            }
        }
        scrimState2.mAodFrontScrimAlpha = f;
        scrimState.mAodFrontScrimAlpha = f;
    }

    public final String toString() {
        return "PSB.DozeServiceHost[mCallbacks=" + this.mCallbacks.listeners.size() + "]";
    }

    public final void updateDozing() {
        Assert.isMainThread();
        int i = 0;
        boolean z = this.mDozingRequested && this.mStatusBarStateController.mState == 1;
        if (((BiometricUnlockController) this.mBiometricUnlockControllerLazy.get()).mMode == 1) {
            z = false;
        }
        Iterator it = this.mCallbacks.iterator();
        while (true) {
            ArrayIterator arrayIterator = (ArrayIterator) it;
            if (!arrayIterator.hasNext()) {
                break;
            } else {
                ((DozeHost$Callback) arrayIterator.next()).getClass();
            }
        }
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.mDozeInteractor.keyguardRepository._isDozing, null);
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        if (statusBarStateControllerImpl.mIsDozing == z) {
            return;
        }
        statusBarStateControllerImpl.mIsDozing = z;
        synchronized (statusBarStateControllerImpl.mListeners) {
            try {
                DejankUtils.startDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsDozing");
                ArrayList arrayList = new ArrayList(statusBarStateControllerImpl.mListeners);
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((SysuiStatusBarStateController$RankedListener) obj).mListener.onDozingChanged(z);
                }
                DejankUtils.stopDetectingBlockingIpcs("StatusBarStateControllerImpl#setIsDozing");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
