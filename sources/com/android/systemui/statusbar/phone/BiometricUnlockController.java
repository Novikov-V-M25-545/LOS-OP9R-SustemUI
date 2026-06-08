package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.metrics.LogMaker;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Trace;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.BiometricUnlockLogger;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticLambda4;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.BiometricUnlockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricUnlockController extends KeyguardUpdateMonitorCallback implements Dumpable {
    public static final UiEventLogger UI_EVENT_LOGGER = new UiEventLoggerImpl();
    public final AuthController mAuthController;
    public BiometricSourceType mBiometricType;
    public final BiometricUnlockInteractor mBiometricUnlockInteractor;
    public final int mConsecutiveFpFailureThreshold;
    public final DozeScrimController mDozeScrimController;
    public boolean mFadedAwayAfterWakeAndUnlock;
    public final Handler mHandler;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public StatusBarKeyguardViewManager mKeyguardViewController;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public long mLastFpFailureUptimeMillis;
    public final LatencyTracker mLatencyTracker;
    public final BiometricUnlockLogger mLogger;
    public final MetricsLogger mMetricsLogger;
    public int mMode;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public int mNumConsecutiveFpFailures;
    public final boolean mOrderUnlockAndWake;
    public final PowerManager mPowerManager;
    public final AnonymousClass1 mReleaseBiometricWakeLockRunnable;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final Lazy mSecureLockDeviceInteractor;
    public final Lazy mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final StatusBarStateController mStatusBarStateController;
    public final SystemClock mSystemClock;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final VibratorHelper mVibratorHelper;
    public PowerManager.WakeLock mWakeLock;
    final WakefulnessLifecycle.Observer mWakefulnessObserver;
    public PendingAuthenticated mPendingAuthenticated = null;
    public final Set mBiometricUnlockEventsListeners = new HashSet();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.BiometricUnlockController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BiometricUnlockController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    BiometricUnlockLogger biometricUnlockLogger = this.this$0.mLogger;
                    biometricUnlockLogger.getClass();
                    biometricUnlockLogger.logBuffer.log("BiometricUnlockLogger", LogLevel.INFO, "biometric wakelock: TIMEOUT!!", null);
                    this.this$0.releaseBiometricWakeLock();
                    break;
                default:
                    NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.this$0.mNotificationShadeWindowController;
                    NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                    if (notificationShadeWindowState.forceDozeBrightness) {
                        notificationShadeWindowState.forceDozeBrightness = false;
                        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.BiometricUnlockController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ BiometricUnlockController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            Trace.beginSection("BiometricUnlockController#onFinishedGoingToSleep");
            BiometricUnlockController biometricUnlockController = this.this$0;
            if (biometricUnlockController.mPendingAuthenticated != null) {
                biometricUnlockController.mLogger.logBuffer.log("BiometricUnlockLogger", LogLevel.DEBUG, "onFinishedGoingToSleep with pendingAuthenticated != null", null);
                PendingAuthenticated pendingAuthenticated = biometricUnlockController.mPendingAuthenticated;
                Handler handler = biometricUnlockController.mHandler;
                BiometricUnlockController$3$$ExternalSyntheticLambda0 biometricUnlockController$3$$ExternalSyntheticLambda0 = new BiometricUnlockController$3$$ExternalSyntheticLambda0();
                biometricUnlockController$3$$ExternalSyntheticLambda0.f$0 = this;
                biometricUnlockController$3$$ExternalSyntheticLambda0.f$1 = pendingAuthenticated;
                VarHandle.storeStoreFence();
                handler.post(biometricUnlockController$3$$ExternalSyntheticLambda0);
                biometricUnlockController.mPendingAuthenticated = null;
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            BiometricUnlockController biometricUnlockController = this.this$0;
            biometricUnlockController.resetMode();
            biometricUnlockController.mFadedAwayAfterWakeAndUnlock = false;
            biometricUnlockController.mPendingAuthenticated = null;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.BiometricUnlockController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class AnonymousClass4 {
        public static final /* synthetic */ int[] $SwitchMap$android$hardware$biometrics$BiometricSourceType;

        static {
            int[] iArr = new int[BiometricSourceType.values().length];
            $SwitchMap$android$hardware$biometrics$BiometricSourceType = iArr;
            try {
                iArr[BiometricSourceType.FINGERPRINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$hardware$biometrics$BiometricSourceType[BiometricSourceType.FACE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$hardware$biometrics$BiometricSourceType[BiometricSourceType.IRIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent, still in use, count: 1, list:
  (r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent) from 0x0097: INVOKE 
  (r4v4 android.hardware.biometrics.BiometricSourceType)
  (r0v0 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
  (r6v4 android.hardware.biometrics.BiometricSourceType)
  (r3v3 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
  (r9v5 android.hardware.biometrics.BiometricSourceType)
  (r6v3 com.android.systemui.statusbar.phone.BiometricUnlockController$BiometricUiEvent)
 STATIC call: java.util.Map.of(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.util.Map A[MD:<K, V>:(K, V, K, V, K, V):java.util.Map<K, V> (c), WRAPPED] (LINE:152)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BiometricUiEvent implements UiEventLogger.UiEventEnum {
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_SUCCESS(396),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_FAILURE(397),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FINGERPRINT_ERROR(398),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_SUCCESS(399),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_FAILURE(400),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_FACE_ERROR(401),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_SUCCESS(402),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_FAILURE(403),
        /* JADX INFO: Fake field, exist only in values array */
        BIOMETRIC_IRIS_ERROR(404),
        BIOMETRIC_BOUNCER_SHOWN(916),
        STARTED_WAKING_UP(1378);

        public static final Map ERROR_EVENT_BY_SOURCE_TYPE;
        public static final Map FAILURE_EVENT_BY_SOURCE_TYPE;
        public static final Map SUCCESS_EVENT_BY_SOURCE_TYPE;
        private final int mId;

        static {
            BiometricSourceType biometricSourceType = BiometricSourceType.FINGERPRINT;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            BiometricSourceType biometricSourceType3 = BiometricSourceType.IRIS;
            ERROR_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
            SUCCESS_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
            FAILURE_EVENT_BY_SOURCE_TYPE = Map.of(biometricSourceType, biometricUiEvent, biometricSourceType2, biometricUiEvent, biometricSourceType3, biometricUiEvent);
        }

        public BiometricUiEvent(int i) {
            this.mId = i;
        }

        public static BiometricUiEvent valueOf(String str) {
            return (BiometricUiEvent) Enum.valueOf(BiometricUiEvent.class, str);
        }

        public static BiometricUiEvent[] values() {
            return (BiometricUiEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PendingAuthenticated {
        public BiometricSourceType biometricSourceType;
        public boolean isStrongBiometric;
        public int userId;
    }

    public BiometricUnlockController(DozeScrimController dozeScrimController, KeyguardViewMediator keyguardViewMediator, NotificationShadeWindowController notificationShadeWindowController, KeyguardStateController keyguardStateController, Handler handler, KeyguardUpdateMonitor keyguardUpdateMonitor, Resources resources, KeyguardBypassController keyguardBypassController, MetricsLogger metricsLogger, DumpManager dumpManager, PowerManager powerManager, BiometricUnlockLogger biometricUnlockLogger, WakefulnessLifecycle wakefulnessLifecycle, AuthController authController, StatusBarStateController statusBarStateController, SessionTracker sessionTracker, LatencyTracker latencyTracker, ScreenOffAnimationController screenOffAnimationController, VibratorHelper vibratorHelper, SystemClock systemClock, Lazy lazy, BiometricUnlockInteractor biometricUnlockInteractor, JavaAdapter javaAdapter, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mReleaseBiometricWakeLockRunnable = anonymousClass1;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass3;
        this.mPowerManager = powerManager;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        keyguardUpdateMonitor.registerCallback(this);
        this.mLatencyTracker = latencyTracker;
        wakefulnessLifecycle.mObservers.add(anonymousClass3);
        this.mBiometricUnlockInteractor = biometricUnlockInteractor;
        this.mSecureLockDeviceInteractor = lazy2;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mDozeScrimController = dozeScrimController;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mKeyguardStateController = keyguardStateController;
        this.mHandler = handler;
        this.mConsecutiveFpFailureThreshold = resources.getInteger(R.integer.fp_consecutive_failure_time_ms);
        this.mKeyguardBypassController = keyguardBypassController;
        keyguardBypassController.unlockController = this;
        this.mMetricsLogger = metricsLogger;
        this.mAuthController = authController;
        this.mStatusBarStateController = statusBarStateController;
        this.mSessionTracker = sessionTracker;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mVibratorHelper = vibratorHelper;
        this.mLogger = biometricUnlockLogger;
        this.mSystemClock = systemClock;
        this.mOrderUnlockAndWake = resources.getBoolean(android.R.bool.config_remoteInsetsControllerSystemBarsCanBeShownByUserAction);
        this.mSelectedUserInteractor = lazy;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        SceneKey sceneKey = Scenes.Gone;
        Edge.Companion companion = Edge.Companion;
        Edge.Companion.create((ContentKey) sceneKey, (KeyguardState) null);
        Edge.StateToState stateToState = new Edge.StateToState(KeyguardState.GONE, null);
        keyguardTransitionInteractor.getClass();
        Flow flowTransition = keyguardTransitionInteractor.transition(stateToState);
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(1);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowTransition, biometricUnlockController$$ExternalSyntheticLambda0);
        dumpManager.registerDumpable(this);
    }

    public static int toSubtype(BiometricSourceType biometricSourceType) {
        int i = AnonymousClass4.$SwitchMap$android$hardware$biometrics$BiometricSourceType[biometricSourceType.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 3 : 2;
        }
        return 1;
    }

    public void consumeFromGoneTransitions(TransitionStep transitionStep) {
        if (transitionStep.transitionState == TransitionState.STARTED) {
            this.mBiometricUnlockInteractor.setBiometricUnlockState(0, null);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(" BiometricUnlockController:");
        printWriter.print("   mMode=");
        printWriter.println(this.mMode);
        printWriter.print("   mWakeLock=");
        printWriter.println(this.mWakeLock);
        if (this.mUpdateMonitor.mAuthController.isUdfpsSupported()) {
            printWriter.print("   mNumConsecutiveFpFailures=");
            printWriter.println(this.mNumConsecutiveFpFailures);
            printWriter.print("   time since last failure=");
            ((SystemClockImpl) this.mSystemClock).getClass();
            printWriter.println(android.os.SystemClock.uptimeMillis() - this.mLastFpFailureUptimeMillis);
        }
    }

    public final boolean hasPendingAuthentication() {
        PendingAuthenticated pendingAuthenticated = this.mPendingAuthenticated;
        return pendingAuthenticated != null && this.mUpdateMonitor.isUnlockingWithBiometricAllowed(pendingAuthenticated.isStrongBiometric) && this.mPendingAuthenticated.userId == ((SelectedUserInteractor) this.mSelectedUserInteractor.get()).getSelectedUserId();
    }

    public final boolean isWakeAndUnlock() {
        int i = this.mMode;
        return i == 1 || i == 2 || i == 6;
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
        if (BiometricSourceType.FINGERPRINT != biometricSourceType || i == 0) {
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType2 != biometricSourceType || i == 0) {
                Trace.beginSection("BiometricUnlockController#onBiometricAcquired");
                releaseBiometricWakeLock();
                if (this.mStatusBarStateController.isDozing()) {
                    if (this.mLatencyTracker.isEnabled()) {
                        this.mLatencyTracker.onActionStart(biometricSourceType == biometricSourceType2 ? 7 : 2);
                    }
                    this.mWakeLock = this.mPowerManager.newWakeLock(1, "wake-and-unlock:wakelock");
                    Trace.beginSection("acquire wake-and-unlock");
                    this.mWakeLock.acquire();
                    Trace.endSection();
                    BiometricUnlockLogger biometricUnlockLogger = this.mLogger;
                    biometricUnlockLogger.getClass();
                    biometricUnlockLogger.logBuffer.log("BiometricUnlockLogger", LogLevel.INFO, "biometric acquired, grabbing biometric wakelock", null);
                    this.mHandler.postDelayed(this.mReleaseBiometricWakeLockRunnable, 15000L);
                }
                Trace.endSection();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
        AuthController authController;
        List list;
        this.mMetricsLogger.write(new LogMaker(1697).setType(11).setSubtype(toSubtype(biometricSourceType)));
        Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.FAILURE_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(2);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
        if (this.mLatencyTracker.isEnabled()) {
            this.mLatencyTracker.onActionCancel(biometricSourceType == BiometricSourceType.FACE ? 7 : 2);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        boolean z = keyguardUpdateMonitor.mDeviceInteractive;
        boolean zHasVibrator = this.mVibratorHelper.hasVibrator();
        BiometricUnlockLogger biometricUnlockLogger = this.mLogger;
        if (!zHasVibrator && !z) {
            biometricUnlockLogger.d("wakeup device on authentication failure (device doesn't have a vibrator)");
            BiometricUnlockSource.Companion.getClass();
            startWakeAndUnlock(4, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
        } else if (biometricSourceType == BiometricSourceType.FINGERPRINT && (list = (authController = keyguardUpdateMonitor.mAuthController).mUdfpsProps) != null && !list.isEmpty() && ((FingerprintSensorPropertiesInternal) authController.mUdfpsProps.get(0)).isOpticalUdfps()) {
            ((SystemClockImpl) this.mSystemClock).getClass();
            long jUptimeMillis = android.os.SystemClock.uptimeMillis();
            if (jUptimeMillis - this.mLastFpFailureUptimeMillis < this.mConsecutiveFpFailureThreshold) {
                this.mNumConsecutiveFpFailures++;
            } else {
                this.mNumConsecutiveFpFailures = 1;
            }
            this.mLastFpFailureUptimeMillis = jUptimeMillis;
            int i = this.mNumConsecutiveFpFailures;
            if (i >= 3) {
                LogBuffer logBuffer = biometricUnlockLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", LogLevel.DEBUG, new BiometricUnlockLogger$$ExternalSyntheticLambda4(1), null);
                ((LogMessageImpl) logMessageObtain).int1 = i;
                logBuffer.commit(logMessageObtain);
                BiometricUnlockSource.Companion.getClass();
                startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
                UI_EVENT_LOGGER.log(BiometricUiEvent.BIOMETRIC_BOUNCER_SHOWN, this.mSessionTracker.getSessionId(1));
                this.mNumConsecutiveFpFailures = 0;
            }
        }
        releaseBiometricWakeLock();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
        Trace.beginSection("BiometricUnlockController#onBiometricAuthenticated");
        try {
            boolean z2 = this.mUpdateMonitor.mGoingToSleep;
            BiometricUnlockLogger biometricUnlockLogger = this.mLogger;
            if (z2) {
                boolean z3 = this.mPendingAuthenticated != null;
                LogBuffer logBuffer = biometricUnlockLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("BiometricUnlockLogger", LogLevel.DEBUG, new BiometricUnlockLogger$$ExternalSyntheticLambda4(6), null);
                ((LogMessageImpl) logMessageObtain).int1 = i;
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = biometricSourceType.name();
                logMessageImpl.bool2 = z3;
                logBuffer.commit(logMessageObtain);
                PendingAuthenticated pendingAuthenticated = new PendingAuthenticated();
                pendingAuthenticated.userId = i;
                pendingAuthenticated.biometricSourceType = biometricSourceType;
                pendingAuthenticated.isStrongBiometric = z;
                VarHandle.storeStoreFence();
                this.mPendingAuthenticated = pendingAuthenticated;
                return;
            }
            this.mBiometricType = biometricSourceType;
            this.mMetricsLogger.write(new LogMaker(1697).setType(10).setSubtype(toSubtype(biometricSourceType)));
            Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.SUCCESS_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
            BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(i);
            biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
            i = (((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded || this.mKeyguardBypassController.onBiometricAuthenticated(biometricSourceType, z)) ? 1 : 0;
            if (((Boolean) ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue() && biometricSourceType == BiometricSourceType.FACE) {
                biometricUnlockLogger.d("Delaying face authenticated signal until user confirmation on the Secure Lock Device UI.");
                return;
            }
            if (i != 0) {
                this.mKeyguardViewMediator.userActivity();
                startWakeAndUnlock(biometricSourceType, z);
            } else {
                biometricUnlockLogger.d("onBiometricUnlocked aborted by bypass controller");
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricDetected$1(BiometricSourceType biometricSourceType) {
        Trace.beginSection("BiometricUnlockController#onBiometricDetected");
        if (!this.mUpdateMonitor.mGoingToSleep) {
            BiometricUnlockSource.Companion.getClass();
            startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
        }
        Trace.endSection();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
        this.mMetricsLogger.write(new LogMaker(1697).setType(15).setSubtype(toSubtype(biometricSourceType)).addTaggedData(1741, Integer.valueOf(i)));
        Optional optionalOfNullable = Optional.ofNullable((BiometricUiEvent) BiometricUiEvent.ERROR_EVENT_BY_SOURCE_TYPE.get(biometricSourceType));
        BiometricUnlockController$$ExternalSyntheticLambda0 biometricUnlockController$$ExternalSyntheticLambda0 = new BiometricUnlockController$$ExternalSyntheticLambda0(3);
        biometricUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optionalOfNullable.ifPresent(biometricUnlockController$$ExternalSyntheticLambda0);
        if (biometricSourceType == BiometricSourceType.FINGERPRINT && (i == 7 || i == 9)) {
            this.mLogger.d("fingerprint locked out");
            BiometricUnlockSource.Companion.getClass();
            startWakeAndUnlock(3, BiometricUnlockSource.Companion.fromBiometricSourceType(biometricSourceType));
            UI_EVENT_LOGGER.log(BiometricUiEvent.BIOMETRIC_BOUNCER_SHOWN, this.mSessionTracker.getSessionId(1));
        }
        releaseBiometricWakeLock();
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardBouncerStateChanged(boolean z) {
        if (z) {
            return;
        }
        resetMode();
    }

    public final void releaseBiometricWakeLock() {
        if (this.mWakeLock != null) {
            Trace.beginSection("release wake-and-unlock");
            this.mHandler.removeCallbacks(this.mReleaseBiometricWakeLockRunnable);
            BiometricUnlockLogger biometricUnlockLogger = this.mLogger;
            biometricUnlockLogger.getClass();
            biometricUnlockLogger.logBuffer.log("BiometricUnlockLogger", LogLevel.INFO, "releasing biometric wakelock", null);
            this.mWakeLock.release();
            this.mWakeLock = null;
            Trace.endSection();
        }
    }

    public final void resetMode() {
        this.mMode = 0;
        this.mBiometricType = null;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
        if (notificationShadeWindowState.forceDozeBrightness) {
            notificationShadeWindowState.forceDozeBrightness = false;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }
        for (CentralSurfacesImpl.AnonymousClass6 anonymousClass6 : (HashSet) this.mBiometricUnlockEventsListeners) {
            anonymousClass6.setWakeAndUnlocking(false);
            anonymousClass6.this$0.notifyBiometricAuthModeChanged();
        }
        this.mNumConsecutiveFpFailures = 0;
        this.mLastFpFailureUptimeMillis = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startWakeAndUnlock(int r13, com.android.systemui.keyguard.shared.model.BiometricUnlockSource r14) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.BiometricUnlockController.startWakeAndUnlock(int, com.android.systemui.keyguard.shared.model.BiometricUnlockSource):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void startWakeAndUnlock(android.hardware.biometrics.BiometricSourceType r19, boolean r20) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.BiometricUnlockController.startWakeAndUnlock(android.hardware.biometrics.BiometricSourceType, boolean):void");
    }
}
