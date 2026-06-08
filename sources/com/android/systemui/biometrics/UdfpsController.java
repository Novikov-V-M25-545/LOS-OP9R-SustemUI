package com.android.systemui.biometrics;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.hardware.biometrics.BiometricFingerprintConstants;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IUdfpsOverlayController;
import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.hardware.input.InputManager;
import android.os.Build;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.Trace;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.internal.util.LatencyTracker;
import com.android.internal.util.Preconditions;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.UserActivityNotifier;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.BiometricDisplayListener;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.udfps.SinglePointerTouchProcessor;
import com.android.systemui.biometrics.ui.binder.UdfpsTouchOverlayBinder;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay$configureDisplay$1;
import com.android.systemui.biometrics.ui.viewmodel.UdfpsTouchOverlayViewModel;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.doze.DozeReceiver;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsController implements DozeReceiver, Dumpable {
    public final AccessibilityManager mAccessibilityManager;
    public UdfpsController$$ExternalSyntheticLambda1 mAodInterruptRunnable;
    public boolean mAttemptedToDismissKeyguard;
    public AuthController$$ExternalSyntheticLambda3 mAuthControllerUpdateUdfpsLocation;
    public final BrightnessMirrorShowingInteractor mBrightnessMirrorShowingInteractor;
    public final AnonymousClass4 mBroadcastReceiver;
    public ExecutorImpl.ExecutionToken mCancelAodFingerUpAction;
    public final Context mContext;
    public final Lazy mDefaultUdfpsTouchOverlayViewModel;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final Lazy mDeviceEntryUdfpsTouchOverlayViewModel;
    public final ExecutionImpl mExecution;
    public final FalsingManager mFalsingManager;
    public final DelayableExecutor mFgExecutor;
    public final FingerprintManager mFingerprintManager;
    public final boolean mIgnoreRefreshRate;
    public final LayoutInflater mInflater;
    public final InputManager mInputManager;
    public boolean mIsAodInterruptActive;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final StatusBarKeyguardViewManager mKeyguardViewManager;
    public long mLastTouchInteractionTime;
    public final LatencyTracker mLatencyTracker;
    public final MSDLPlayer mMsdlPlayer;
    public boolean mOnFingerDown;
    final BiometricDisplayListener mOrientationListener;
    public UdfpsControllerOverlay mOverlay;
    public final AnonymousClass3 mOverlayAttachStateListener;
    public final PowerInteractor mPowerInteractor;
    public final Lazy mPromptUdfpsTouchOverlayViewModel;
    public final CoroutineScope mScope;
    public final AnonymousClass1 mScreenObserver;
    public boolean mScreenOn;
    FingerprintSensorPropertiesInternal mSensorProps;
    public final SessionTracker mSessionTracker;
    public final ShadeInteractor mShadeInteractor;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public final SinglePointerTouchProcessor mTouchProcessor;
    public UdfpsDisplayMode mUdfpsDisplayMode;
    public final UdfpsOverlayInteractor mUdfpsOverlayInteractor;
    public final UserActivityNotifier mUserActivityNotifier;
    public final VibratorHelper mVibrator;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass2 mWakefulnessLifecycleObserver;
    public final WindowManager mWindowManager;
    public static final VibrationAttributes UDFPS_VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(65).build();
    public static final VibrationAttributes LOCK_ICON_VIBRATION_ATTRIBUTES = new VibrationAttributes.Builder().setUsage(18).build();
    UdfpsOverlayParams mOverlayParams = new UdfpsOverlayParams();
    public int mActivePointerId = -1;
    public boolean mPointerPilfered = false;
    public final Set mCallbacks = new HashSet();

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ScreenLifecycle.Observer {
        public /* synthetic */ UdfpsController this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            this.this$0.mScreenOn = false;
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            UdfpsController udfpsController = this.this$0;
            udfpsController.mScreenOn = true;
            UdfpsController$$ExternalSyntheticLambda1 udfpsController$$ExternalSyntheticLambda1 = udfpsController.mAodInterruptRunnable;
            if (udfpsController$$ExternalSyntheticLambda1 != null) {
                udfpsController$$ExternalSyntheticLambda1.run();
                udfpsController.mAodInterruptRunnable = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ UdfpsController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            UdfpsController udfpsController = this.this$0;
            udfpsController.mLatencyTracker.onActionCancel(35);
            udfpsController.mLatencyTracker.onActionStart(35);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onFingerDown();

        void onFingerUp();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0443  */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r23v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v5 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX INFO: renamed from: -$$Nest$monTouch, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m937$$Nest$monTouch(com.android.systemui.biometrics.UdfpsController r29, long r30, android.view.MotionEvent r32) {
        /*
            Method dump skipped, instruction units count: 1124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.UdfpsController.m937$$Nest$monTouch(com.android.systemui.biometrics.UdfpsController, long, android.view.MotionEvent):boolean");
    }

    static {
        VibrationEffect.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.content.BroadcastReceiver, com.android.systemui.biometrics.UdfpsController$4] */
    public UdfpsController(Context context, ExecutionImpl executionImpl, LayoutInflater layoutInflater, FingerprintManager fingerprintManager, WindowManager windowManager, StatusBarStateController statusBarStateController, DelayableExecutor delayableExecutor, StatusBarKeyguardViewManager statusBarKeyguardViewManager, DumpManager dumpManager, KeyguardUpdateMonitor keyguardUpdateMonitor, FalsingManager falsingManager, PowerManager powerManager, AccessibilityManager accessibilityManager, ScreenLifecycle screenLifecycle, VibratorHelper vibratorHelper, UdfpsHapticsSimulator udfpsHapticsSimulator, UdfpsShell udfpsShell, KeyguardStateController keyguardStateController, DisplayManager displayManager, Handler handler, SystemClock systemClock, LatencyTracker latencyTracker, ShadeInteractor shadeInteractor, SinglePointerTouchProcessor singlePointerTouchProcessor, SessionTracker sessionTracker, InputManager inputManager, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, Lazy lazy2, Lazy lazy3, UdfpsOverlayInteractor udfpsOverlayInteractor, PowerInteractor powerInteractor, BrightnessMirrorShowingInteractor brightnessMirrorShowingInteractor, CoroutineScope coroutineScope, UserActivityNotifier userActivityNotifier, Lazy lazy4, MSDLPlayer mSDLPlayer) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessLifecycleObserver = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOverlayAttachStateListener = anonymousClass3;
        ?? r4 = new BroadcastReceiver() { // from class: com.android.systemui.biometrics.UdfpsController.4
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                UdfpsControllerOverlay udfpsControllerOverlay = UdfpsController.this.mOverlay;
                if (udfpsControllerOverlay == null || udfpsControllerOverlay.requestReason == 4 || !"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    return;
                }
                String stringExtra = intent.getStringExtra("reason");
                if (stringExtra == null) {
                    stringExtra = "unknown";
                }
                BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("ACTION_CLOSE_SYSTEM_DIALOGS received, reason: ", stringExtra, ", mRequestReason: "), UdfpsController.this.mOverlay.requestReason, "UdfpsController");
                UdfpsControllerOverlay udfpsControllerOverlay2 = UdfpsController.this.mOverlay;
                udfpsControllerOverlay2.getClass();
                try {
                    udfpsControllerOverlay2.controllerCallback.onUserCanceled();
                } catch (RemoteException e) {
                    Log.e("UdfpsControllerOverlay", "Remote exception", e);
                }
                UdfpsController.this.hideUdfpsOverlay();
            }
        };
        this.mBroadcastReceiver = r4;
        this.mContext = context;
        this.mExecution = executionImpl;
        this.mVibrator = vibratorHelper;
        this.mInflater = layoutInflater;
        this.mUserActivityNotifier = userActivityNotifier;
        this.mIgnoreRefreshRate = context.getResources().getBoolean(R.bool.config_is_powerbutton_fps);
        FingerprintManager fingerprintManager2 = (FingerprintManager) Preconditions.checkNotNull(fingerprintManager);
        this.mFingerprintManager = fingerprintManager2;
        this.mWindowManager = windowManager;
        this.mFgExecutor = delayableExecutor;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardViewManager = statusBarKeyguardViewManager;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mFalsingManager = falsingManager;
        this.mAccessibilityManager = accessibilityManager;
        screenLifecycle.mObservers.add(anonymousClass1);
        this.mScreenOn = screenLifecycle.mScreenState == 2;
        this.mSystemClock = systemClock;
        this.mLatencyTracker = latencyTracker;
        this.mSensorProps = new FingerprintSensorPropertiesInternal(-1, 0, 0, new ArrayList(), 0, false);
        this.mShadeInteractor = shadeInteractor;
        this.mUdfpsOverlayInteractor = udfpsOverlayInteractor;
        this.mPowerInteractor = powerInteractor;
        this.mBrightnessMirrorShowingInteractor = brightnessMirrorShowingInteractor;
        this.mScope = coroutineScope;
        this.mInputManager = inputManager;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mTouchProcessor = singlePointerTouchProcessor;
        this.mSessionTracker = sessionTracker;
        this.mDeviceEntryUdfpsTouchOverlayViewModel = lazy;
        this.mDefaultUdfpsTouchOverlayViewModel = lazy2;
        this.mPromptUdfpsTouchOverlayViewModel = lazy3;
        this.mMsdlPlayer = mSDLPlayer;
        dumpManager.registerDumpable("UdfpsController", this);
        UdfpsController$$ExternalSyntheticLambda0 udfpsController$$ExternalSyntheticLambda0 = new UdfpsController$$ExternalSyntheticLambda0();
        udfpsController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationListener = new BiometricDisplayListener(context, displayManager, handler, BiometricDisplayListener.SensorType.UnderDisplayFingerprint.INSTANCE, udfpsController$$ExternalSyntheticLambda0);
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        UdfpsOverlayController udfpsOverlayController = new UdfpsOverlayController();
        fingerprintManager2.setUdfpsOverlayController(udfpsOverlayController);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        context.registerReceiver(r4, intentFilter, 2);
        udfpsHapticsSimulator.udfpsController = this;
        udfpsShell.udfpsOverlayController = udfpsOverlayController;
        WakefulnessLifecycle wakefulnessLifecycle = (WakefulnessLifecycle) lazy4.get();
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        if (wakefulnessLifecycle != null) {
            wakefulnessLifecycle.mObservers.add(anonymousClass2);
        }
    }

    public void cancelAodSendFingerUpAction() {
        this.mIsAodInterruptActive = false;
        ExecutorImpl.ExecutionToken executionToken = this.mCancelAodFingerUpAction;
        if (executionToken != null) {
            executionToken.run();
            this.mCancelAodFingerUpAction = null;
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        int integer = this.mContext.getResources().getInteger(R.integer.config_toastDefaultGravity);
        printWriter.println("mSensorProps=(" + this.mSensorProps + ")");
        StringBuilder sb = new StringBuilder("touchConfigId: ");
        sb.append(integer);
        printWriter.println(sb.toString());
    }

    public final void hideUdfpsOverlay() {
        this.mExecution.assertIsMainThread();
        UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
        if (udfpsControllerOverlay != null) {
            UdfpsTouchOverlay udfpsTouchOverlay = udfpsControllerOverlay.overlayTouchView;
            if (udfpsTouchOverlay != null) {
                onFingerUp(udfpsControllerOverlay.requestId, udfpsTouchOverlay, -1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, false);
            }
            UdfpsControllerOverlay udfpsControllerOverlay2 = this.mOverlay;
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("hideUdfpsControllerOverlay wasShowing=", "UdfpsControllerOverlay", udfpsControllerOverlay2.overlayTouchView != null);
            UdfpsTouchOverlay udfpsTouchOverlay2 = udfpsControllerOverlay2.overlayTouchView;
            if (udfpsTouchOverlay2 != null && udfpsTouchOverlay2.isDisplayConfigured) {
                udfpsTouchOverlay2.isDisplayConfigured = false;
                UdfpsSurfaceView udfpsSurfaceView = udfpsTouchOverlay2.ghbmView;
                if (udfpsSurfaceView != null) {
                    udfpsSurfaceView.mGhbmIlluminationListener = null;
                    udfpsSurfaceView.setVisibility(4);
                }
                UdfpsDisplayMode udfpsDisplayMode = udfpsTouchOverlay2.udfpsDisplayMode;
                if (udfpsDisplayMode != null) {
                    udfpsDisplayMode.disable();
                }
            }
            UdfpsOverlayInteractor udfpsOverlayInteractor = udfpsControllerOverlay2.udfpsOverlayInteractor;
            Job job = udfpsOverlayInteractor.isUpdatingSetHandleTouchesForKeyguard;
            if (job != null) {
                job.cancel(null);
            }
            udfpsOverlayInteractor.isUpdatingSetHandleTouchesForKeyguard = null;
            udfpsControllerOverlay2.udfpsDisplayModeProvider.disable();
            UdfpsHelper udfpsHelper = udfpsControllerOverlay2.udfpsHelper;
            if (udfpsHelper != null) {
                udfpsHelper.windowManager.removeView(udfpsHelper.view);
                udfpsHelper.displayManager.unregisterDisplayListener(udfpsHelper.displayListener);
            }
            UdfpsTouchOverlay udfpsTouchOverlay3 = udfpsControllerOverlay2.overlayTouchView;
            if (udfpsTouchOverlay3 != null) {
                if (udfpsTouchOverlay3.getParent() != null) {
                    if (Build.IS_DEBUGGABLE) {
                        Log.d("UdfpsControllerOverlay", "removing view=" + udfpsTouchOverlay3);
                    }
                    udfpsControllerOverlay2.windowManager.removeView(udfpsTouchOverlay3);
                }
                Trace.setCounter("UdfpsAddView", 0L);
                udfpsTouchOverlay3.setOnTouchListener(null);
                udfpsTouchOverlay3.setOnHoverListener(null);
                AnonymousClass3 anonymousClass3 = udfpsControllerOverlay2.overlayAttachStateListener;
                if (anonymousClass3 != null) {
                    udfpsTouchOverlay3.removeOnAttachStateChangeListener(anonymousClass3);
                }
                UdfpsControllerOverlay$show$2$1 udfpsControllerOverlay$show$2$1 = udfpsControllerOverlay2.overlayTouchListener;
                if (udfpsControllerOverlay$show$2$1 != null) {
                    udfpsControllerOverlay2.accessibilityManager.removeTouchExplorationStateChangeListener(udfpsControllerOverlay$show$2$1);
                }
            }
            udfpsControllerOverlay2.overlayTouchView = null;
            udfpsControllerOverlay2.overlayTouchListener = null;
            Job job2 = udfpsControllerOverlay2.listenForCurrentKeyguardState;
            if (job2 != null) {
                job2.cancel(null);
            }
            this.mKeyguardViewManager.hideAlternateBouncer(true);
        }
        this.mOverlay = null;
        BiometricDisplayListener biometricDisplayListener = this.mOrientationListener;
        biometricDisplayListener.displayManager.unregisterDisplayListener(biometricDisplayListener);
    }

    public final boolean isOptical() {
        return this.mSensorProps.sensorType == 3;
    }

    public final void onFingerDown(long j, int i, float f, float f2, float f3, float f4, float f5, long j2, long j3, boolean z) {
        this.mExecution.assertIsMainThread();
        UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
        if (udfpsControllerOverlay == null) {
            Log.w("UdfpsController", "Null request in onFingerDown");
            return;
        }
        long j4 = udfpsControllerOverlay.requestId;
        if (j4 != -1 && j4 != j) {
            Log.w("UdfpsController", "Mismatched fingerDown: " + j + " current: " + this.mOverlay.requestId);
            return;
        }
        if (isOptical()) {
            this.mLatencyTracker.onActionStart(14);
        }
        ((SystemClockImpl) this.mSystemClock).getClass();
        long jUptimeMillis = android.os.SystemClock.uptimeMillis();
        UserActivityNotifier userActivityNotifier = this.mUserActivityNotifier;
        userActivityNotifier.getClass();
        UserActivityNotifier.notifyUserActivity$default(userActivityNotifier, jUptimeMillis, 4);
        if (!this.mOnFingerDown) {
            playStartHaptic();
            this.mDeviceEntryFaceAuthInteractor.onUdfpsSensorTouched();
        }
        this.mOnFingerDown = true;
        this.mFingerprintManager.onPointerDown(j, this.mSensorProps.sensorId, i, f, f2, f3, f4, f5, j2, j3, z);
        Trace.endAsyncSection("UdfpsController.e2e.onPointerDown", 0);
        UdfpsTouchOverlay udfpsTouchOverlay = this.mOverlay.overlayTouchView;
        if (isOptical() && udfpsTouchOverlay != null) {
            if (this.mIgnoreRefreshRate) {
                this.mFingerprintManager.onUdfpsUiEvent(2, j, this.mSensorProps.sensorId);
                this.mLatencyTracker.onActionEnd(14);
            } else {
                UdfpsController$$ExternalSyntheticLambda2 udfpsController$$ExternalSyntheticLambda2 = new UdfpsController$$ExternalSyntheticLambda2();
                udfpsController$$ExternalSyntheticLambda2.f$0 = this;
                udfpsController$$ExternalSyntheticLambda2.f$1 = j;
                VarHandle.storeStoreFence();
                udfpsTouchOverlay.isDisplayConfigured = true;
                UdfpsSurfaceView udfpsSurfaceView = udfpsTouchOverlay.ghbmView;
                if (udfpsSurfaceView != null) {
                    UdfpsTouchOverlay$configureDisplay$1 udfpsTouchOverlay$configureDisplay$1 = new UdfpsTouchOverlay$configureDisplay$1();
                    udfpsTouchOverlay$configureDisplay$1.$tmp0 = udfpsTouchOverlay;
                    VarHandle.storeStoreFence();
                    udfpsSurfaceView.mGhbmIlluminationListener = udfpsTouchOverlay$configureDisplay$1;
                    udfpsSurfaceView.setVisibility(0);
                    UdfpsTouchOverlay$configureDisplay$1 udfpsTouchOverlay$configureDisplay$12 = udfpsSurfaceView.mGhbmIlluminationListener;
                    if (udfpsTouchOverlay$configureDisplay$12 == null) {
                        Log.e("UdfpsSurfaceView", "startIllumination | mGhbmIlluminationListener is null");
                    } else if (!udfpsSurfaceView.mHasValidSurface) {
                        udfpsSurfaceView.mAwaitingSurfaceToStartIllumination = true;
                        udfpsSurfaceView.mOnDisplayConfigured = udfpsController$$ExternalSyntheticLambda2;
                    } else if (udfpsTouchOverlay$configureDisplay$12 == null) {
                        Log.e("UdfpsSurfaceView", "doIlluminate | mGhbmIlluminationListener is null");
                    } else {
                        udfpsSurfaceView.mHolder.getSurface();
                        UdfpsTouchOverlay udfpsTouchOverlay2 = udfpsTouchOverlay$configureDisplay$12.$tmp0;
                        int i2 = UdfpsTouchOverlay.$r8$clinit;
                        udfpsTouchOverlay2.doIlluminate(udfpsController$$ExternalSyntheticLambda2);
                    }
                } else {
                    udfpsTouchOverlay.doIlluminate(udfpsController$$ExternalSyntheticLambda2);
                }
            }
        }
        if (isOptical()) {
            Iterator it = ((HashSet) this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onFingerDown();
            }
        }
    }

    public final void onFingerUp(long j, View view, int i, float f, float f2, float f3, float f4, float f5, long j2, long j3, boolean z) {
        this.mExecution.assertIsMainThread();
        this.mActivePointerId = -1;
        if (this.mOnFingerDown) {
            this.mFingerprintManager.onPointerUp(j, this.mSensorProps.sensorId, i, f, f2, f3, f4, f5, j2, j3, z);
            if (isOptical()) {
                Iterator it = ((HashSet) this.mCallbacks).iterator();
                while (it.hasNext()) {
                    ((Callback) it.next()).onFingerUp();
                }
            }
        }
        this.mOnFingerDown = false;
        if (isOptical() && (view instanceof UdfpsTouchOverlay)) {
            UdfpsTouchOverlay udfpsTouchOverlay = (UdfpsTouchOverlay) view;
            if (udfpsTouchOverlay.isDisplayConfigured) {
                udfpsTouchOverlay.isDisplayConfigured = false;
                UdfpsSurfaceView udfpsSurfaceView = udfpsTouchOverlay.ghbmView;
                if (udfpsSurfaceView != null) {
                    udfpsSurfaceView.mGhbmIlluminationListener = null;
                    udfpsSurfaceView.setVisibility(4);
                }
                UdfpsDisplayMode udfpsDisplayMode = udfpsTouchOverlay.udfpsDisplayMode;
                if (udfpsDisplayMode != null) {
                    udfpsDisplayMode.disable();
                }
            }
        }
        cancelAodSendFingerUpAction();
    }

    public void playStartHaptic() {
        UdfpsTouchOverlay udfpsTouchOverlay;
        if (this.mAccessibilityManager.isTouchExplorationEnabled()) {
            UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
            if (udfpsControllerOverlay == null || (udfpsTouchOverlay = udfpsControllerOverlay.overlayTouchView) == null) {
                Log.e("UdfpsController", "No haptics played. Could not obtain overlay view to performvibration. Either the controller overlay is null or has no view");
            } else {
                this.mVibrator.getClass();
                udfpsTouchOverlay.performHapticFeedback(6);
            }
        }
    }

    public final void showUdfpsOverlay(UdfpsControllerOverlay udfpsControllerOverlay) {
        this.mExecution.assertIsMainThread();
        if (this.mOverlay != null) {
            Log.d("UdfpsController", "showUdfpsOverlay | the overlay is already showing");
            return;
        }
        this.mOverlay = udfpsControllerOverlay;
        int i = udfpsControllerOverlay.requestReason;
        if (i == 4 && !this.mKeyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            Log.d("UdfpsController", "Attempting to showUdfpsOverlay when fingerprint detection isn't running on keyguard. Skip show.");
            return;
        }
        AnonymousClass3 anonymousClass3 = this.mWakefulnessLifecycle == null ? null : this.mOverlayAttachStateListener;
        UdfpsOverlayParams udfpsOverlayParams = this.mOverlayParams;
        int i2 = udfpsControllerOverlay.requestReason;
        UdfpsOverlayInteractor udfpsOverlayInteractor = udfpsControllerOverlay.udfpsOverlayInteractor;
        if (udfpsControllerOverlay.overlayTouchView != null) {
            Log.d("UdfpsControllerOverlay", "showUdfpsOverlay | the overlay is already showing");
            Log.d("UdfpsController", "showUdfpsOverlay | the overlay is already showing");
            return;
        }
        udfpsControllerOverlay.overlayParams = udfpsOverlayParams;
        udfpsControllerOverlay.overlayAttachStateListener = anonymousClass3;
        udfpsControllerOverlay.sensorBounds = new Rect(udfpsOverlayParams.sensorBounds);
        try {
            UdfpsTouchOverlay udfpsTouchOverlay = (UdfpsTouchOverlay) udfpsControllerOverlay.inflater.inflate(com.android.wm.shell.R.layout.udfps_touch_overlay, (ViewGroup) null, false);
            udfpsTouchOverlay.udfpsDisplayMode = udfpsControllerOverlay.udfpsDisplayModeProvider;
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                udfpsTouchOverlay.setImportantForAccessibility(2);
            }
            AnonymousClass3 anonymousClass32 = udfpsControllerOverlay.overlayAttachStateListener;
            if (anonymousClass32 != null) {
                udfpsTouchOverlay.addOnAttachStateChangeListener(anonymousClass32);
            }
            udfpsControllerOverlay.addViewNowOrLater(udfpsTouchOverlay);
            if (i2 == 3) {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) udfpsControllerOverlay.promptUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            } else if (i2 != 4) {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) udfpsControllerOverlay.defaultUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            } else {
                UdfpsTouchOverlayBinder.bind(udfpsTouchOverlay, (UdfpsTouchOverlayViewModel) udfpsControllerOverlay.deviceEntryUdfpsTouchOverlayViewModel.get(), udfpsOverlayInteractor);
            }
            udfpsTouchOverlay.sensorRect = udfpsControllerOverlay.sensorBounds;
            udfpsControllerOverlay.overlayTouchView = udfpsTouchOverlay;
            udfpsControllerOverlay.accessibilityManager.isTouchExplorationEnabled();
            UdfpsControllerOverlay$show$2$1 udfpsControllerOverlay$show$2$1 = new UdfpsControllerOverlay$show$2$1();
            udfpsControllerOverlay$show$2$1.this$0 = udfpsControllerOverlay;
            udfpsControllerOverlay$show$2$1.$this_apply = udfpsTouchOverlay;
            VarHandle.storeStoreFence();
            udfpsControllerOverlay.overlayTouchListener = udfpsControllerOverlay$show$2$1;
            udfpsControllerOverlay.accessibilityManager.addTouchExplorationStateChangeListener(udfpsControllerOverlay$show$2$1);
            UdfpsControllerOverlay$show$2$1 udfpsControllerOverlay$show$2$12 = udfpsControllerOverlay.overlayTouchListener;
            if (udfpsControllerOverlay$show$2$12 != null) {
                udfpsControllerOverlay$show$2$12.onTouchExplorationStateChanged(true);
            }
        } catch (RuntimeException e) {
            Log.e("UdfpsControllerOverlay", "showUdfpsOverlay | failed to add window", e);
        }
        ExifInterface$$ExternalSyntheticOutline0.m(i, "showUdfpsOverlay | adding window reason=", "UdfpsController");
        this.mOnFingerDown = false;
        this.mAttemptedToDismissKeyguard = false;
        BiometricDisplayListener biometricDisplayListener = this.mOrientationListener;
        Display display = biometricDisplayListener.context.getDisplay();
        if (display != null) {
            display.getDisplayInfo(biometricDisplayListener.cachedDisplayInfo);
        }
        biometricDisplayListener.displayManager.registerDisplayListener(biometricDisplayListener, biometricDisplayListener.handler, 4L);
        FingerprintManager fingerprintManager = this.mFingerprintManager;
        if (fingerprintManager != null) {
            fingerprintManager.onUdfpsUiEvent(1, udfpsControllerOverlay.requestId, this.mSensorProps.sensorId);
        }
    }

    public void tryAodSendFingerUp() {
        UdfpsTouchOverlay udfpsTouchOverlay;
        if (this.mIsAodInterruptActive) {
            cancelAodSendFingerUpAction();
            UdfpsControllerOverlay udfpsControllerOverlay = this.mOverlay;
            if (udfpsControllerOverlay == null || (udfpsTouchOverlay = udfpsControllerOverlay.overlayTouchView) == null) {
                return;
            }
            onFingerUp(udfpsControllerOverlay.requestId, udfpsTouchOverlay, -1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ UdfpsController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.this$0.mLatencyTracker.onActionEnd(35);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UdfpsOverlayController extends IUdfpsOverlayController.Stub {

        /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsController$UdfpsOverlayController$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 extends BiometricPrompt.AuthenticationCallback {
        }

        public UdfpsOverlayController() {
        }

        public final void hideUdfpsOverlay(int i) {
            DelayableExecutor delayableExecutor = UdfpsController.this.mFgExecutor;
            UdfpsController$$ExternalSyntheticLambda3 udfpsController$$ExternalSyntheticLambda3 = new UdfpsController$$ExternalSyntheticLambda3(1);
            udfpsController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$$ExternalSyntheticLambda3);
        }

        public final void onAcquired(int i, int i2) {
            UdfpsController udfpsController = UdfpsController.this;
            int i3 = 2;
            if (udfpsController.mSensorProps.sensorType == 2) {
                if (i2 == 7) {
                    DelayableExecutor delayableExecutor = udfpsController.mFgExecutor;
                    UdfpsController$$ExternalSyntheticLambda3 udfpsController$$ExternalSyntheticLambda3 = new UdfpsController$$ExternalSyntheticLambda3(i3);
                    udfpsController$$ExternalSyntheticLambda3.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor).execute(udfpsController$$ExternalSyntheticLambda3);
                } else {
                    DelayableExecutor delayableExecutor2 = udfpsController.mFgExecutor;
                    UdfpsController$$ExternalSyntheticLambda3 udfpsController$$ExternalSyntheticLambda32 = new UdfpsController$$ExternalSyntheticLambda3(3);
                    udfpsController$$ExternalSyntheticLambda32.f$0 = this;
                    VarHandle.storeStoreFence();
                    ((ExecutorImpl) delayableExecutor2).execute(udfpsController$$ExternalSyntheticLambda32);
                }
            }
            if (BiometricFingerprintConstants.shouldDisableUdfpsDisplayMode(i2)) {
                DelayableExecutor delayableExecutor3 = UdfpsController.this.mFgExecutor;
                UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4();
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4.f$0 = this;
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4.f$1 = i;
                udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4.f$2 = i2;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor3).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda4);
            }
        }

        public final void setDebugMessage(int i, String str) {
            DelayableExecutor delayableExecutor = UdfpsController.this.mFgExecutor;
            UdfpsController$$ExternalSyntheticLambda3 udfpsController$$ExternalSyntheticLambda3 = new UdfpsController$$ExternalSyntheticLambda3(4);
            udfpsController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$$ExternalSyntheticLambda3);
        }

        public final void showUdfpsOverlay(long j, int i, int i2, IUdfpsOverlayControllerCallback iUdfpsOverlayControllerCallback) {
            StateFlowImpl stateFlowImpl = UdfpsController.this.mUdfpsOverlayInteractor._requestId;
            Long lValueOf = Long.valueOf(j);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, lValueOf);
            DelayableExecutor delayableExecutor = UdfpsController.this.mFgExecutor;
            UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1 = new UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1();
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$0 = this;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$1 = j;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$2 = i2;
            udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1.f$3 = iUdfpsOverlayControllerCallback;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(udfpsController$UdfpsOverlayController$$ExternalSyntheticLambda1);
        }

        public final void onEnrollmentHelp(int i) {
        }

        public final void onEnrollmentProgress(int i, int i2) {
        }
    }

    @Override // com.android.systemui.doze.DozeReceiver
    public final void dozeTimeTick() {
    }
}
