package com.android.systemui.classifier;

import android.hardware.biometrics.BiometricSourceType;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.sensors.ProximitySensor;
import com.android.systemui.util.sensors.ProximitySensorImpl;
import com.android.systemui.util.sensors.ThresholdSensorEvent;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FalsingCollectorImpl implements FalsingCollector {
    public static final boolean DEBUG = Log.isLoggable("FalsingCollector", 3);
    public Set mAcceptedKeycodes;
    public boolean mAvoidGesture;
    public BatteryController mBatteryController;
    public AnonymousClass4 mBatteryListener;
    public Lazy mCommunalInteractorLazy;
    public Lazy mCommunalSceneInteractorLazy;
    public AnonymousClass5 mDockEventListener;
    public DockManager mDockManager;
    public FalsingDataProvider mFalsingDataProvider;
    public FalsingManager mFalsingManager;
    public HistoryTracker mHistoryTracker;
    public JavaAdapter mJavaAdapter;
    public KeyguardStateController mKeyguardStateController;
    public AnonymousClass2 mKeyguardStateControllerCallback;
    public KeyguardUpdateMonitorCallback mKeyguardUpdateCallback;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public DelayableExecutor mMainExecutor;
    public MotionEvent mPendingDownEvent;
    public ProximitySensor mProximitySensor;
    public boolean mScreenOn;
    public FalsingCollectorImpl$$ExternalSyntheticLambda1 mSensorEventListener;
    public boolean mSessionStarted;
    public Lazy mShadeInteractorLazy;
    public boolean mShowingAod;
    public boolean mShowingCommunalHub;
    public int mState;
    public StatusBarStateController mStatusBarStateController;
    public AnonymousClass1 mStatusBarStateListener;
    public SystemClock mSystemClock;
    public Lazy mUserInteractor;

    /* JADX INFO: renamed from: com.android.systemui.classifier.FalsingCollectorImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            FalsingCollectorImpl.logDebug("StatusBarState=".concat(StatusBarState.toString(i)));
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            falsingCollectorImpl.mState = i;
            falsingCollectorImpl.updateSessionActive();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.classifier.FalsingCollectorImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            this.this$0.updateSensorRegistration();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.classifier.FalsingCollectorImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            if (i == ((SelectedUserInteractor) falsingCollectorImpl.mUserInteractor.get()).getSelectedUserId() && biometricSourceType == BiometricSourceType.FACE) {
                falsingCollectorImpl.mFalsingDataProvider.mJustUnlockedWithFace = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.classifier.FalsingCollectorImpl$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ FalsingCollectorImpl this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onWirelessChargingChanged(boolean z) {
            FalsingCollectorImpl falsingCollectorImpl = this.this$0;
            if (z) {
                ((ProximitySensorImpl) falsingCollectorImpl.mProximitySensor).pause();
            } else {
                falsingCollectorImpl.mDockManager.getClass();
                ((ProximitySensorImpl) falsingCollectorImpl.mProximitySensor).resume();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.classifier.FalsingCollectorImpl$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements DockManager.DockEventListener {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProximityEventImpl implements FalsingManager.ProximityEvent {
        public ThresholdSensorEvent mThresholdSensorEvent;

        @Override // com.android.systemui.plugins.FalsingManager.ProximityEvent
        public final boolean getCovered() {
            return this.mThresholdSensorEvent.mBelow;
        }

        @Override // com.android.systemui.plugins.FalsingManager.ProximityEvent
        public final long getTimestampNs() {
            return this.mThresholdSensorEvent.mTimestampNs;
        }
    }

    public static void logDebug(String str) {
        if (DEBUG) {
            Log.d("FalsingCollector", str);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void avoidGesture() {
        logDebug("REAL: avoidGesture");
        this.mAvoidGesture = true;
        MotionEvent motionEvent = this.mPendingDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mPendingDownEvent = null;
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void init() {
        ProximitySensorImpl proximitySensorImpl = (ProximitySensorImpl) this.mProximitySensor;
        proximitySensorImpl.setTag("FalsingCollector");
        proximitySensorImpl.setDelay();
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        statusBarStateController.addCallback(this.mStatusBarStateListener);
        this.mState = statusBarStateController.getState();
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardStateControllerCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateCallback);
        JavaAdapter javaAdapter = this.mJavaAdapter;
        StateFlow stateFlowIsQsExpanded = ((ShadeInteractorImpl) ((ShadeInteractor) this.mShadeInteractorLazy.get())).baseShadeInteractor.isQsExpanded();
        FalsingCollectorImpl$$ExternalSyntheticLambda2 falsingCollectorImpl$$ExternalSyntheticLambda2 = new FalsingCollectorImpl$$ExternalSyntheticLambda2(0);
        falsingCollectorImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(stateFlowIsQsExpanded, falsingCollectorImpl$$ExternalSyntheticLambda2);
        Flow flowAllOf = BooleanFlowOperators.allOf(((CommunalInteractor) this.mCommunalInteractorLazy.get()).isCommunalEnabled, ((CommunalSceneInteractor) this.mCommunalSceneInteractorLazy.get()).isIdleOnCommunal);
        FalsingCollectorImpl$$ExternalSyntheticLambda2 falsingCollectorImpl$$ExternalSyntheticLambda22 = new FalsingCollectorImpl$$ExternalSyntheticLambda2(1);
        falsingCollectorImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowAllOf, falsingCollectorImpl$$ExternalSyntheticLambda22);
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this.mBatteryListener);
        this.mDockManager.getClass();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onA11yAction() {
        logDebug("REAL: onA11yAction");
        MotionEvent motionEvent = this.mPendingDownEvent;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.mPendingDownEvent = null;
        }
        FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
        falsingDataProvider.completePriorGesture();
        falsingDataProvider.mA11YAction = true;
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onBouncerHidden() {
        logDebug("REAL: onBouncerHidden");
        if (this.mSessionStarted) {
            this.mProximitySensor.register(this.mSensorEventListener);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onBouncerShown() {
        logDebug("REAL: onBouncerShown");
        this.mProximitySensor.unregister(this.mSensorEventListener);
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onKeyEvent(KeyEvent keyEvent) {
        logDebug("REAL: onKeyEvent(" + KeyEvent.actionToString(keyEvent.getAction()) + ")");
        if (keyEvent.getAction() == 1 && this.mAcceptedKeycodes.contains(Integer.valueOf(keyEvent.getKeyCode()))) {
            TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = this.mFalsingDataProvider.mRecentKeyEvents;
            timeLimitedInputEventBuffer.mInputEvents.add(keyEvent);
            timeLimitedInputEventBuffer.ejectOldEvents();
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onMotionEventComplete() {
        logDebug("REAL: onMotionEventComplete");
        DelayableExecutor delayableExecutor = this.mMainExecutor;
        FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
        Objects.requireNonNull(falsingDataProvider);
        FalsingCollectorImpl$$ExternalSyntheticLambda0 falsingCollectorImpl$$ExternalSyntheticLambda0 = new FalsingCollectorImpl$$ExternalSyntheticLambda0();
        falsingCollectorImpl$$ExternalSyntheticLambda0.f$0 = falsingDataProvider;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(falsingCollectorImpl$$ExternalSyntheticLambda0, 100L);
    }

    public void onQsExpansionChanged(Boolean bool) {
        FalsingCollectorImpl$$ExternalSyntheticLambda1 falsingCollectorImpl$$ExternalSyntheticLambda1 = this.mSensorEventListener;
        ProximitySensor proximitySensor = this.mProximitySensor;
        logDebug("REAL: onQsExpansionChanged(" + bool + ")");
        if (bool.booleanValue()) {
            proximitySensor.unregister(falsingCollectorImpl$$ExternalSyntheticLambda1);
        } else if (this.mSessionStarted) {
            proximitySensor.register(falsingCollectorImpl$$ExternalSyntheticLambda1);
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenOff() {
        logDebug("REAL: onScreenOff");
        this.mScreenOn = false;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenOnFromTouch() {
        logDebug("REAL: onScreenOnFromTouch");
        onScreenTurningOn();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onScreenTurningOn() {
        logDebug("REAL: onScreenTurningOn");
        this.mScreenOn = true;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onSuccessfulUnlock() {
        logDebug("REAL: onSuccessfulUnlock");
        this.mFalsingManager.onSuccessfulUnlock();
        sessionEnd();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void onTouchEvent(MotionEvent motionEvent) {
        FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
        logDebug("REAL: onTouchEvent(" + MotionEvent.actionToString(motionEvent.getActionMasked()) + ")");
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            avoidGesture();
            return;
        }
        if (motionEvent.getActionMasked() == 4) {
            return;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.mPendingDownEvent = MotionEvent.obtain(motionEvent);
            this.mAvoidGesture = false;
        } else {
            if (this.mAvoidGesture) {
                return;
            }
            MotionEvent motionEvent2 = this.mPendingDownEvent;
            if (motionEvent2 != null) {
                falsingDataProvider.onMotionEvent(motionEvent2);
                this.mPendingDownEvent.recycle();
                this.mPendingDownEvent = null;
            }
            falsingDataProvider.onMotionEvent(motionEvent);
        }
    }

    public final void sessionEnd() {
        if (this.mSessionStarted) {
            logDebug("Ending Session");
            this.mSessionStarted = false;
            FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
            Iterator it = falsingDataProvider.mRecentMotionEvents.mInputEvents.iterator();
            while (it.hasNext()) {
                ((MotionEvent) it.next()).recycle();
            }
            falsingDataProvider.mRecentMotionEvents.clear();
            TimeLimitedInputEventBuffer timeLimitedInputEventBuffer = falsingDataProvider.mRecentKeyEvents;
            Iterator it2 = timeLimitedInputEventBuffer.mInputEvents.iterator();
            while (it2.hasNext()) {
                ((KeyEvent) it2.next()).recycle();
            }
            timeLimitedInputEventBuffer.clear();
            falsingDataProvider.mDirty = true;
            ((ArrayList) falsingDataProvider.mSessionListeners).forEach(new FalsingDataProvider$$ExternalSyntheticLambda0(1));
        }
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void setShowingAod(boolean z) {
        logDebug("REAL: setShowingAod(" + z + ")");
        this.mShowingAod = z;
        updateSessionActive();
    }

    @Override // com.android.systemui.classifier.FalsingCollector
    public final void updateFalseConfidence(FalsingClassifier.Result result) {
        logDebug("REAL: updateFalseConfidence(" + result.mFalsed + ")");
        HistoryTracker historyTracker = this.mHistoryTracker;
        Set setSingleton = Collections.singleton(result);
        ((SystemClockImpl) this.mSystemClock).getClass();
        historyTracker.addResults(setSingleton, android.os.SystemClock.uptimeMillis());
    }

    public final void updateSensorRegistration() {
        FalsingCollectorImpl$$ExternalSyntheticLambda1 falsingCollectorImpl$$ExternalSyntheticLambda1 = this.mSensorEventListener;
        ProximitySensor proximitySensor = this.mProximitySensor;
        int i = this.mState;
        boolean z = false;
        boolean z2 = i == 1;
        if (i == 0) {
            KeyguardStateController keyguardStateController = this.mKeyguardStateController;
            if (((KeyguardStateControllerImpl) keyguardStateController).mShowing && ((KeyguardStateControllerImpl) keyguardStateController).mOccluded) {
                z = true;
            }
        }
        if (this.mScreenOn && !this.mShowingAod && (z2 || z)) {
            proximitySensor.register(falsingCollectorImpl$$ExternalSyntheticLambda1);
        } else {
            proximitySensor.unregister(falsingCollectorImpl$$ExternalSyntheticLambda1);
        }
    }

    public final void updateSessionActive() {
        int i;
        boolean z;
        boolean z2;
        boolean z3 = this.mScreenOn;
        if (!z3 || (i = this.mState) != 1 || (z = this.mShowingAod) || (z2 = this.mShowingCommunalHub)) {
            sessionEnd();
        } else if (!this.mSessionStarted && z3 && i == 1 && !z && !z2) {
            logDebug("Starting Session");
            this.mSessionStarted = true;
            FalsingDataProvider falsingDataProvider = this.mFalsingDataProvider;
            falsingDataProvider.mJustUnlockedWithFace = false;
            ((ArrayList) falsingDataProvider.mSessionListeners).forEach(new FalsingDataProvider$$ExternalSyntheticLambda0(0));
        }
        updateSensorRegistration();
    }
}
