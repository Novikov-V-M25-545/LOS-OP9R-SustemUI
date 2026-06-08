package com.android.keyguard;

import android.R;
import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.admin.DevicePolicyManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricSourceType;
import android.hardware.biometrics.IBiometricEnabledOnKeyguardCallback;
import android.hardware.biometrics.SensorPropertiesInternal;
import android.hardware.biometrics.common.AuthenticateReason;
import android.hardware.fingerprint.FingerprintAuthenticateOptions;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.KeyguardActiveUnlockModel;
import com.android.keyguard.KeyguardFingerprintListenModel;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1;
import com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3;
import com.android.keyguard.logging.SimLogger;
import com.android.keyguard.logging.SimLogger$$ExternalSyntheticLambda0;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.FingerprintInteractiveToAuthProvider;
import com.android.systemui.biometrics.FingerprintInteractiveToAuthProviderImpl;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfig;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.dreams.DreamOverlayCallbackController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.keyguard.shared.constants.TrustAgentUiEvent;
import com.android.systemui.keyguard.shared.model.DevicePosture;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.google.android.collect.Lists;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.TransformingSequence;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class KeyguardUpdateMonitor implements TrustManager.TrustListener, CoreStartable {
    public static final int BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED = -1;
    protected static final int BIOMETRIC_STATE_CANCELLING = 2;
    protected static final int BIOMETRIC_STATE_CANCELLING_RESTARTING = 3;
    protected static final int BIOMETRIC_STATE_STOPPED = 0;
    protected static final int HAL_POWER_PRESS_TIMEOUT = 50;
    public int mActiveMobileDataSubscription;
    public final ActiveUnlockConfig mActiveUnlockConfig;
    public final KeyguardActiveUnlockModel.Buffer mActiveUnlockTriggerBuffer;
    public final IActivityTaskManager mActivityTaskManager;
    public boolean mAllowFingerprintOnCurrentOccludingActivity;
    public final Set mAllowFingerprintOnOccludingActivitiesFromPackage;
    public boolean mAlternateBouncerShowing;
    public boolean mAssistantVisible;
    public final AuthController mAuthController;
    public boolean mAuthInterruptActive;
    public final Executor mBackgroundExecutor;
    BatteryStatus mBatteryStatus;
    public final AnonymousClass2 mBiometricEnabledCallback;
    public final SparseBooleanArray mBiometricEnabledForUser;
    public final BiometricManager mBiometricManager;
    public boolean mBiometricPromptShowing;
    protected final BroadcastReceiver mBroadcastAllReceiver;
    public final BroadcastDispatcher mBroadcastDispatcher;
    protected final BroadcastReceiver mBroadcastReceiver;
    public final ArrayList mCallbacks;
    public final Provider mCommunalSceneInteractor;
    public boolean mCommunalShowing;
    protected int mConfigFaceAuthSupportedPosture;
    public final Context mContext;
    public boolean mCredentialAttempted;
    public final int mDefaultCancelSignalTimeout;
    public boolean mDeviceInteractive;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DevicePostureController mDevicePostureController;
    public boolean mDeviceProvisioned;
    public AnonymousClass14 mDeviceProvisionedObserver;
    public final IDreamManager mDreamManager;
    public final AnonymousClass15 mDreamOverlayCallback;
    public SystemUIDeviceEntryFaceAuthInteractor mFaceAuthInteractor;
    public final AnonymousClass6 mFaceAuthenticationListener;
    public final FaceWakeUpTriggersConfig mFaceWakeUpTriggersConfig;
    final FingerprintManager.AuthenticationCallback mFingerprintAuthenticationCallback;
    CancellationSignal mFingerprintCancelSignal;
    public boolean mFingerprintDetectRunning;
    public final AnonymousClass11 mFingerprintDetectionCallback;
    public final FingerprintInteractiveToAuthProvider mFingerprintInteractiveToAuthProvider;
    public final KeyguardFingerprintListenModel.Buffer mFingerprintListenBuffer;
    public boolean mFingerprintLockedOut;
    public boolean mFingerprintLockedOutPermanent;
    public final AnonymousClass9 mFingerprintLockoutResetCallback;
    protected int mFingerprintRunningState;
    public List mFingerprintSensorProperties;
    public boolean mForceIsDismissible;
    protected final Runnable mFpCancelNotReceived;
    public final FingerprintManager mFpm;
    public boolean mGoingToSleep;
    public final AnonymousClass13 mHandler;
    public int mHardwareFingerprintUnavailableRetryCount;
    boolean mIncompatibleCharger;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public boolean mIsDreaming;
    public boolean mIsSecureLockDeviceEnabled;
    public final boolean mIsSystemUser;
    public final Provider mJavaAdapter;
    public KeyguardBypassController mKeyguardBypassController;
    public boolean mKeyguardGoingAway;
    public boolean mKeyguardOccluded;
    public boolean mKeyguardShowing;
    public final LatencyTracker mLatencyTracker;
    public final LockPatternUtils mLockPatternUtils;
    public final KeyguardUpdateMonitorLogger mLogger;
    public final Executor mMainExecutor;
    public boolean mNeedsSlowUnlockTransition;
    public boolean mOccludingAppRequestingFp;
    public final PackageManager mPackageManager;
    public TelephonyCallback.ActiveDataSubscriptionIdListener mPhoneStateListener;
    final DevicePostureController.Callback mPostureCallback;
    public boolean mPrimaryBouncerFullyShown;
    public boolean mPrimaryBouncerIsOrWillBeShowing;
    public final AnonymousClass5 mRetryFingerprintAuthenticationAfterHwUnavailable;
    public final Map mSecondaryLockscreenRequirement;
    public boolean mSecureCameraLaunched;
    public final Provider mSecureLockDeviceInteractor;
    public boolean mSecureLockDeviceListeningForBiometrics;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SensorPrivacyManager mSensorPrivacyManager;
    public final HashMap mServiceStates;
    public final Provider mSessionTrackerProvider;
    public final Object mSimDataLockObject;
    public final HashMap mSimDatasBySlotId;
    public final SimLogger mSimLogger;
    public int mStatusBarState;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass1 mStatusBarStateControllerListener;
    public StrongAuthTracker mStrongAuthTracker;
    public List mSubscriptionInfo;
    final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionListener;
    public final SubscriptionManager mSubscriptionManager;
    public boolean mSwitchingUser;
    public final TaskStackChangeListeners mTaskStackChangeListeners;
    public final AnonymousClass20 mTaskStackListener;
    protected boolean mTelephonyCapable;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final TelephonyManager mTelephonyManager;
    public final AnonymousClass14 mTimeFormatChangeObserver;
    public final TrustManager mTrustManager;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker.Callback mUserChangedCallback;
    SparseArray mUserFingerprintAuthenticated;
    public final SparseBooleanArray mUserHasTrust;
    public final SparseBooleanArray mUserIsUnlocked;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final SparseBooleanArray mUserTrustIsManaged;
    public final SparseBooleanArray mUserTrustIsUsuallyManaged;
    public static final ComponentName FALLBACK_HOME_COMPONENT = new ComponentName("com.android.settings", "com.android.settings.FallbackHome");
    public static final List ABSENT_SIM_STATE_LIST = Arrays.asList(1, 0, 6);

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onExpandedChanged(boolean z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            for (int i = 0; i < keyguardUpdateMonitor.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onShadeExpandedChanged(z);
                }
            }
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mStatusBarState = i;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements FingerprintManager.FingerprintDetectionCallback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        public final void onDetectionError(int i) {
            KeyguardUpdateMonitor.m867$$Nest$mhandleFingerprintError(this.this$0, i, "");
        }

        public final void onFingerprintDetected(int i, int i2, boolean z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
                this.this$0.mLogger.d("onFingerprintDetected() triggered while waiting for cancellation, removing watchdog");
                KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
                keyguardUpdateMonitor2.mHandler.removeCallbacks(keyguardUpdateMonitor2.mFpCancelNotReceived);
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.this$0;
            keyguardUpdateMonitor3.mFingerprintCancelSignal = null;
            keyguardUpdateMonitor3.setFingerprintRunningState(0);
            KeyguardUpdateMonitor.m866$$Nest$mhandleBiometricDetected(this.this$0, i2, BiometricSourceType.FINGERPRINT, z);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass12 implements DevicePostureController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            if (i == 3) {
                keyguardUpdateMonitor.mLogger.d("Posture changed to open - attempting to request active unlock and run face auth");
                SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor;
                if (systemUIDeviceEntryFaceAuthInteractor != null && systemUIDeviceEntryFaceAuthInteractor.facePropertyRepository.supportedPostures.contains(DevicePosture.OPENED)) {
                    systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_POSTURE_CHANGED, true);
                }
                keyguardUpdateMonitor.requestActiveUnlockFromWakeReason(12, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$14, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass14 extends ContentObserver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ KeyguardUpdateMonitor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass14(KeyguardUpdateMonitor keyguardUpdateMonitor, AnonymousClass13 anonymousClass13, int i) {
            super(anonymousClass13);
            this.$r8$classId = i;
            this.this$0 = keyguardUpdateMonitor;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
                    AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                    anonymousClass13.sendMessage(anonymousClass13.obtainMessage(344, Settings.System.getString(keyguardUpdateMonitor.mContext.getContentResolver(), "time_12_24")));
                    break;
                default:
                    super.onChange(z);
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
                    int i = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                    keyguardUpdateMonitor2.mDeviceProvisioned = Settings.Global.getInt(keyguardUpdateMonitor2.mContext.getContentResolver(), "device_provisioned", 0) != 0;
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.this$0;
                    if (keyguardUpdateMonitor3.mDeviceProvisioned) {
                        keyguardUpdateMonitor3.mHandler.sendEmptyMessage(308);
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.this$0;
                    KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = keyguardUpdateMonitor4.mLogger;
                    boolean z2 = keyguardUpdateMonitor4.mDeviceProvisioned;
                    LogBuffer logBuffer = keyguardUpdateMonitorLogger.logBuffer;
                    LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(15), null);
                    ((LogMessageImpl) logMessageObtain).bool1 = z2;
                    logBuffer.commit(logMessageObtain);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$17, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass17 implements AuthController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onAllAuthenticatorsRegistered(int i) {
            Executor executor = this.this$0.mMainExecutor;
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 keyguardUpdateMonitor$17$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(0);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$17$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptDismissed() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mBiometricPromptShowing = false;
            keyguardUpdateMonitor.updateFingerprintListeningState(0);
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onBiometricPromptShown() {
            this.this$0.mBiometricPromptShowing = true;
        }

        @Override // com.android.systemui.biometrics.AuthController.Callback
        public final void onEnrollmentsChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mHandler.obtainMessage(348, i, 0).sendToTarget();
            Executor executor = keyguardUpdateMonitor.mMainExecutor;
            KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0 keyguardUpdateMonitor$17$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$17$$ExternalSyntheticLambda0(1);
            keyguardUpdateMonitor$17$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$17$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$18, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass18 implements UserTracker.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            AnonymousClass13 anonymousClass13 = this.this$0.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(314, i, 0));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context, Runnable runnable) {
            AnonymousClass13 anonymousClass13 = this.this$0.mHandler;
            anonymousClass13.sendMessage(anonymousClass13.obtainMessage(310, i, 0, runnable));
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends IBiometricEnabledOnKeyguardCallback.Stub {
        public AnonymousClass2() {
        }

        public final void onChanged(boolean z, int i, int i2) {
            AnonymousClass13 anonymousClass13 = KeyguardUpdateMonitor.this.mHandler;
            KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0 keyguardUpdateMonitor$2$$ExternalSyntheticLambda0 = new KeyguardUpdateMonitor$2$$ExternalSyntheticLambda0();
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$0 = this;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$1 = i2;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$2 = i;
            keyguardUpdateMonitor$2$$ExternalSyntheticLambda0.f$3 = z;
            VarHandle.storeStoreFence();
            anonymousClass13.post(keyguardUpdateMonitor$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$20, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass20 implements TaskStackChangeListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onTaskStackChangedBackground() {
            ComponentName componentName;
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            try {
                boolean z = true;
                ActivityTaskManager.RootTaskInfo rootTaskInfo = keyguardUpdateMonitor.mActivityTaskManager.getRootTaskInfo(1, 1);
                boolean z2 = keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity;
                if (rootTaskInfo == null || (componentName = rootTaskInfo.topActivity) == null || TextUtils.isEmpty(componentName.getPackageName()) || !keyguardUpdateMonitor.mAllowFingerprintOnOccludingActivitiesFromPackage.contains(rootTaskInfo.topActivity.getPackageName()) || !rootTaskInfo.visible) {
                    z = false;
                }
                keyguardUpdateMonitor.mAllowFingerprintOnCurrentOccludingActivity = z;
                if (z != z2) {
                    LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                    LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(24), null);
                    ((LogMessageImpl) logMessageObtain).bool1 = z;
                    logBuffer.commit(logMessageObtain);
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                }
                ActivityTaskManager.RootTaskInfo rootTaskInfo2 = keyguardUpdateMonitor.mActivityTaskManager.getRootTaskInfo(0, 4);
                if (rootTaskInfo2 == null) {
                    return;
                }
                KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = keyguardUpdateMonitor.mLogger;
                boolean z3 = rootTaskInfo2.visible;
                LogBuffer logBuffer2 = keyguardUpdateMonitorLogger.logBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(18), null);
                ((LogMessageImpl) logMessageObtain2).bool1 = z3;
                logBuffer2.commit(logMessageObtain2);
                AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
                anonymousClass13.sendMessage(anonymousClass13.obtainMessage(335, Boolean.valueOf(rootTaskInfo2.visible)));
            } catch (RemoteException e) {
                keyguardUpdateMonitor.mLogger.logException(e, "unable to check task stack ");
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$21, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class AnonymousClass21 {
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
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TelephonyCallback.ActiveDataSubscriptionIdListener {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
        public final void onActiveDataSubscriptionIdChanged(int i) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            keyguardUpdateMonitor.mActiveMobileDataSubscription = i;
            keyguardUpdateMonitor.mHandler.sendEmptyMessage(328);
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Runnable {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0;
            KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = keyguardUpdateMonitor.mLogger;
            int i = keyguardUpdateMonitor.mHardwareFingerprintUnavailableRetryCount;
            LogBuffer logBuffer = keyguardUpdateMonitorLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.WARNING, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(22), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            if (!this.this$0.mFingerprintSensorProperties.isEmpty()) {
                this.this$0.updateFingerprintListeningState(2);
                return;
            }
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0;
            int i2 = keyguardUpdateMonitor2.mHardwareFingerprintUnavailableRetryCount;
            if (i2 < 20) {
                keyguardUpdateMonitor2.mHardwareFingerprintUnavailableRetryCount = i2 + 1;
                keyguardUpdateMonitor2.mHandler.postDelayed(keyguardUpdateMonitor2.mRetryFingerprintAuthenticationAfterHwUnavailable, 500L);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 {
        public /* synthetic */ KeyguardUpdateMonitor this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class BiometricAuthenticated {
        public boolean mAuthenticated;
        public boolean mIsStrongBiometric;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SimData {
        public int simState;
        public int slotId;
        public int subId;

        public SimData(int i, int i2, int i3) {
            this.simState = i;
            this.slotId = i2;
            this.subId = i3;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("SimData{state=");
            sb.append(this.simState);
            sb.append(",slotId=");
            sb.append(this.slotId);
            sb.append(",subId=");
            return FixedIntInsets$$ExternalSyntheticOutline0.m(sb, this.subId, "}");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StrongAuthTracker extends LockPatternUtils.StrongAuthTracker {
        public StrongAuthTracker(Context context) {
            super(context);
        }

        public final boolean hasUserAuthenticatedSinceBoot() {
            return (getStrongAuthForUser(KeyguardUpdateMonitor.this.mSelectedUserInteractor.getSelectedUserId()) & 1) == 0;
        }

        public final void onIsNonStrongBiometricAllowedChanged(int i) {
            KeyguardUpdateMonitor.this.notifyNonStrongBiometricAllowedChanged(i);
        }

        public final void onStrongAuthRequiredChanged(int i) {
            KeyguardUpdateMonitor.this.notifyStrongAuthAllowedChanged(i);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleBiometricDetected, reason: not valid java name */
    public static void m866$$Nest$mhandleBiometricDetected(KeyguardUpdateMonitor keyguardUpdateMonitor, int i, BiometricSourceType biometricSourceType, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#handlerBiometricDetected");
        Assert.isMainThread();
        Trace.beginSection("KeyGuardUpdateMonitor#onBiometricDetected");
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricDetected$1(biometricSourceType);
            }
        }
        Trace.endSection();
        if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
            LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(25), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.bool1 = z;
            logBuffer.commit(logMessageObtain);
        } else if (biometricSourceType == BiometricSourceType.FACE) {
            LogBuffer logBuffer2 = keyguardUpdateMonitor.mLogger.logBuffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(4), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.int1 = i;
            logMessageImpl2.bool1 = z;
            logBuffer2.commit(logMessageObtain2);
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleFingerprintError, reason: not valid java name */
    public static void m867$$Nest$mhandleFingerprintError(KeyguardUpdateMonitor keyguardUpdateMonitor, int i, String str) {
        boolean z;
        Assert.isMainThread();
        if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
            keyguardUpdateMonitor.mHandler.removeCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived);
        }
        keyguardUpdateMonitor.mFingerprintCancelSignal = null;
        if (i == 5 && keyguardUpdateMonitor.mFingerprintRunningState == 3) {
            keyguardUpdateMonitor.setFingerprintRunningState(0);
            keyguardUpdateMonitor.updateFingerprintListeningState(2);
        } else {
            keyguardUpdateMonitor.setFingerprintRunningState(0);
        }
        if (i == 1) {
            keyguardUpdateMonitor.mLogger.logRetryAfterFpErrorWithDelay(i, str, 500);
            keyguardUpdateMonitor.mHandler.postDelayed(keyguardUpdateMonitor.mRetryFingerprintAuthenticationAfterHwUnavailable, 500L);
        }
        if (i == 19) {
            keyguardUpdateMonitor.mLogger.logRetryAfterFpErrorWithDelay(i, str, HAL_POWER_PRESS_TIMEOUT);
            AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(4);
            keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = keyguardUpdateMonitor;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(keyguardUpdateMonitor$$ExternalSyntheticLambda7, 50L);
        }
        if (i == 9) {
            z = !keyguardUpdateMonitor.mFingerprintLockedOutPermanent;
            keyguardUpdateMonitor.mFingerprintLockedOutPermanent = true;
            keyguardUpdateMonitor.mLogger.d("Fingerprint permanently locked out - requiring stronger auth");
            keyguardUpdateMonitor.mLockPatternUtils.requireStrongAuth(8, keyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId());
        } else {
            z = false;
        }
        if (i == 7 || i == 9) {
            z |= !keyguardUpdateMonitor.mFingerprintLockedOut;
            keyguardUpdateMonitor.mFingerprintLockedOut = true;
            keyguardUpdateMonitor.mLogger.d("Fingerprint temporarily locked out - requiring stronger auth");
            if (keyguardUpdateMonitor.isUdfpsEnrolled()) {
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
            }
        }
        LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(12), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricError(i, str, BiometricSourceType.FINGERPRINT);
            }
        }
        if (z) {
            keyguardUpdateMonitor.notifyLockedOutStateChanged(BiometricSourceType.FINGERPRINT);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mnotifyAboutEnrollmentChange, reason: not valid java name */
    public static void m868$$Nest$mnotifyAboutEnrollmentChange(KeyguardUpdateMonitor keyguardUpdateMonitor, int i) {
        BiometricSourceType biometricSourceType;
        if (i == 2) {
            biometricSourceType = BiometricSourceType.FINGERPRINT;
        } else if (i != 8) {
            return;
        } else {
            biometricSourceType = BiometricSourceType.FACE;
        }
        LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(2), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(biometricSourceType);
        logBuffer.commit(logMessageObtain);
        Assert.isMainThread();
        for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricEnrollmentStateChanged(biometricSourceType);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v18, types: [com.android.keyguard.KeyguardUpdateMonitor$9] */
    /* JADX WARN: Type inference failed for: r9v17, types: [com.android.keyguard.KeyguardUpdateMonitor$13] */
    public KeyguardUpdateMonitor(Context context, UserTracker userTracker, Looper looper, BroadcastDispatcher broadcastDispatcher, DumpManager dumpManager, Executor executor, Executor executor2, StatusBarStateController statusBarStateController, LockPatternUtils lockPatternUtils, AuthController authController, TelephonyListenerManager telephonyListenerManager, InteractionJankMonitor interactionJankMonitor, LatencyTracker latencyTracker, ActiveUnlockConfig activeUnlockConfig, KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger, SimLogger simLogger, UiEventLogger uiEventLogger, Provider provider, TrustManager trustManager, SubscriptionManager subscriptionManager, UserManager userManager, IDreamManager iDreamManager, DreamOverlayCallbackController dreamOverlayCallbackController, DevicePolicyManager devicePolicyManager, SensorPrivacyManager sensorPrivacyManager, TelephonyManager telephonyManager, PackageManager packageManager, FingerprintManager fingerprintManager, BiometricManager biometricManager, FaceWakeUpTriggersConfig faceWakeUpTriggersConfig, DevicePostureController devicePostureController, Optional optional, TaskStackChangeListeners taskStackChangeListeners, SelectedUserInteractor selectedUserInteractor, IActivityTaskManager iActivityTaskManager, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateControllerListener = anonymousClass1;
        this.mSimDataLockObject = new Object();
        this.mSimDatasBySlotId = new HashMap();
        this.mServiceStates = new HashMap();
        this.mBatteryStatus = null;
        this.mCallbacks = Lists.newArrayList();
        final int i = 0;
        this.mFingerprintRunningState = 0;
        this.mActiveMobileDataSubscription = -1;
        this.mHardwareFingerprintUnavailableRetryCount = 0;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(i);
        keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFpCancelNotReceived = keyguardUpdateMonitor$$ExternalSyntheticLambda7;
        this.mBiometricEnabledCallback = new AnonymousClass2();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPhoneStateListener = anonymousClass3;
        this.mSubscriptionListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.keyguard.KeyguardUpdateMonitor.4
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public final void onSubscriptionsChanged() {
                sendEmptyMessage(328);
            }
        };
        this.mUserIsUnlocked = new SparseBooleanArray();
        this.mUserHasTrust = new SparseBooleanArray();
        this.mUserTrustIsManaged = new SparseBooleanArray();
        this.mUserTrustIsUsuallyManaged = new SparseBooleanArray();
        this.mBiometricEnabledForUser = new SparseBooleanArray();
        this.mSecondaryLockscreenRequirement = new HashMap();
        KeyguardFingerprintListenModel.Buffer buffer = new KeyguardFingerprintListenModel.Buffer();
        buffer.buffer = new RingBuffer(20, new KeyguardFingerprintListenModel$Buffer$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        this.mFingerprintListenBuffer = buffer;
        KeyguardActiveUnlockModel.Buffer buffer2 = new KeyguardActiveUnlockModel.Buffer();
        buffer2.buffer = new RingBuffer(20, new KeyguardActiveUnlockModel$Buffer$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        this.mActiveUnlockTriggerBuffer = buffer2;
        this.mUserFingerprintAuthenticated = new SparseArray();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRetryFingerprintAuthenticationAfterHwUnavailable = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFaceAuthenticationListener = anonymousClass6;
        this.mBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.keyguard.KeyguardUpdateMonitor.7
            public final /* synthetic */ KeyguardUpdateMonitor this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:79:0x01ec  */
            @Override // android.content.BroadcastReceiver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onReceive(android.content.Context r11, android.content.Intent r12) {
                /*
                    Method dump skipped, instruction units count: 764
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.AnonymousClass7.onReceive(android.content.Context, android.content.Intent):void");
            }
        };
        final boolean z = true ? 1 : 0;
        this.mBroadcastAllReceiver = new BroadcastReceiver(this) { // from class: com.android.keyguard.KeyguardUpdateMonitor.7
            public final /* synthetic */ KeyguardUpdateMonitor this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:79:0x01ec  */
            @Override // android.content.BroadcastReceiver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onReceive(android.content.Context r11, android.content.Intent r12) {
                /*
                    Method dump skipped, instruction units count: 764
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.AnonymousClass7.onReceive(android.content.Context, android.content.Intent):void");
            }
        };
        this.mFingerprintLockoutResetCallback = new FingerprintManager.LockoutResetCallback() { // from class: com.android.keyguard.KeyguardUpdateMonitor.9
            public final void onLockoutReset(int i2) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.handleFingerprintLockoutReset(0);
            }
        };
        this.mFingerprintAuthenticationCallback = new FingerprintManager.AuthenticationCallback() { // from class: com.android.keyguard.KeyguardUpdateMonitor.10
            public final void onAuthenticationAcquired(int i2) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationAcquired");
                LogBuffer logBuffer = KeyguardUpdateMonitor.this.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(29), null);
                ((LogMessageImpl) logMessageObtain).int1 = i2;
                logBuffer.commit(logMessageObtain);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                keyguardUpdateMonitor.getClass();
                Assert.isMainThread();
                for (int i3 = 0; i3 < keyguardUpdateMonitor.mCallbacks.size(); i3++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i3)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAcquired(BiometricSourceType.FINGERPRINT, i2);
                    }
                }
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationError(int i2, CharSequence charSequence) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationError");
                KeyguardUpdateMonitor.m867$$Nest$mhandleFingerprintError(KeyguardUpdateMonitor.this, i2, charSequence.toString());
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationFailed() {
                KeyguardUpdateMonitor.this.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.BIOMETRIC_FAIL, "fingerprintFailure".concat("-dismissKeyguard"), true);
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                Assert.isMainThread();
                if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
                    keyguardUpdateMonitor.mLogger.d("handleFingerprintAuthFailed() triggered while waiting for cancellation, removing watchdog");
                    keyguardUpdateMonitor.mHandler.removeCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived);
                }
                keyguardUpdateMonitor.mLogger.d("handleFingerprintAuthFailed");
                for (int i2 = 0; i2 < keyguardUpdateMonitor.mCallbacks.size(); i2++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i2)).get();
                    if (keyguardUpdateMonitorCallback != null) {
                        keyguardUpdateMonitorCallback.onBiometricAuthFailed(BiometricSourceType.FINGERPRINT);
                    }
                }
                if (keyguardUpdateMonitor.mAuthController.isUdfpsSupported()) {
                    keyguardUpdateMonitor.handleFingerprintHelp(-1, keyguardUpdateMonitor.mContext.getString(R.string.font_family_caption_material));
                } else {
                    keyguardUpdateMonitor.handleFingerprintHelp(-1, keyguardUpdateMonitor.mContext.getString(R.string.fingerprint_frr_notification_msg));
                }
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationHelp(int i2, CharSequence charSequence) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationHelp");
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                String string = charSequence.toString();
                int i3 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                keyguardUpdateMonitor.handleFingerprintHelp(i2, string);
                Trace.endSection();
            }

            @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
            public final void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
                Trace.beginSection("KeyguardUpdateMonitor#onAuthenticationSucceeded");
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                int userId = authenticationResult.getUserId();
                boolean zIsStrongBiometric = authenticationResult.isStrongBiometric();
                int i2 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                Trace.beginSection("KeyGuardUpdateMonitor#handlerFingerPrintAuthenticated");
                if (keyguardUpdateMonitor.mHandler.hasCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived)) {
                    keyguardUpdateMonitor.mLogger.d("handleFingerprintAuthenticated() triggered while waiting for cancellation, removing watchdog");
                    keyguardUpdateMonitor.mHandler.removeCallbacks(keyguardUpdateMonitor.mFpCancelNotReceived);
                }
                try {
                    int selectedUserId = keyguardUpdateMonitor.mSelectedUserInteractor.getSelectedUserId();
                    if (selectedUserId != userId) {
                        LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(20), null);
                        ((LogMessageImpl) logMessageObtain).int1 = userId;
                        logBuffer.commit(logMessageObtain);
                    } else {
                        if (!keyguardUpdateMonitor.isFingerprintDisabled(selectedUserId)) {
                            keyguardUpdateMonitor.onFingerprintAuthenticated(selectedUserId, zIsStrongBiometric);
                            keyguardUpdateMonitor.setFingerprintRunningState(0);
                            Trace.endSection();
                            Trace.endSection();
                        }
                        LogBuffer logBuffer2 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(5), null);
                        ((LogMessageImpl) logMessageObtain2).int1 = selectedUserId;
                        logBuffer2.commit(logMessageObtain2);
                    }
                    Trace.endSection();
                } finally {
                    keyguardUpdateMonitor.setFingerprintRunningState(0);
                }
            }

            public final void onUdfpsPointerDown(int i2) {
                LogBuffer logBuffer = KeyguardUpdateMonitor.this.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(6), null);
                ((LogMessageImpl) logMessageObtain).int1 = i2;
                logBuffer.commit(logMessageObtain);
            }

            public final void onUdfpsPointerUp(int i2) {
                LogBuffer logBuffer = KeyguardUpdateMonitor.this.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(27), null);
                ((LogMessageImpl) logMessageObtain).int1 = i2;
                logBuffer.commit(logMessageObtain);
            }
        };
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFingerprintDetectionCallback = anonymousClass11;
        AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mPostureCallback = anonymousClass12;
        this.mFingerprintSensorProperties = Collections.EMPTY_LIST;
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamOverlayCallback = anonymousClass15;
        AnonymousClass18 anonymousClass18 = new AnonymousClass18();
        anonymousClass18.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass18;
        AnonymousClass20 anonymousClass20 = new AnonymousClass20();
        anonymousClass20.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTaskStackListener = anonymousClass20;
        this.mContext = context;
        this.mSubscriptionManager = subscriptionManager;
        this.mUserTracker = userTracker;
        this.mTelephonyListenerManager = telephonyListenerManager;
        this.mDeviceProvisioned = Settings.Global.getInt(context.getContentResolver(), "device_provisioned", 0) != 0;
        this.mStrongAuthTracker = new StrongAuthTracker(context);
        this.mBackgroundExecutor = executor;
        this.mMainExecutor = executor2;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mLatencyTracker = latencyTracker;
        this.mStatusBarStateController = statusBarStateController;
        statusBarStateController.addCallback(anonymousClass1);
        this.mStatusBarState = statusBarStateController.getState();
        this.mLockPatternUtils = lockPatternUtils;
        this.mAuthController = authController;
        dumpManager.registerDumpable(this);
        this.mSensorPrivacyManager = sensorPrivacyManager;
        this.mActiveUnlockConfig = activeUnlockConfig;
        this.mLogger = keyguardUpdateMonitorLogger;
        this.mSimLogger = simLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mSessionTrackerProvider = provider;
        this.mTrustManager = trustManager;
        this.mUserManager = userManager;
        this.mDreamManager = iDreamManager;
        this.mTelephonyManager = telephonyManager;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mPackageManager = packageManager;
        this.mFpm = fingerprintManager;
        this.mBiometricManager = biometricManager;
        this.mConfigFaceAuthSupportedPosture = context.getResources().getInteger(com.android.wm.shell.R.integer.config_face_auth_supported_posture);
        this.mDefaultCancelSignalTimeout = 5000;
        this.mFaceWakeUpTriggersConfig = faceWakeUpTriggersConfig;
        this.mAllowFingerprintOnOccludingActivitiesFromPackage = (Set) Arrays.stream(context.getResources().getStringArray(com.android.wm.shell.R.array.config_fingerprint_listen_on_occluding_activity_packages)).collect(Collectors.toSet());
        this.mDevicePostureController = devicePostureController;
        this.mTaskStackChangeListeners = taskStackChangeListeners;
        this.mActivityTaskManager = iActivityTaskManager;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mFingerprintInteractiveToAuthProvider = (FingerprintInteractiveToAuthProvider) optional.orElse(null);
        this.mIsSystemUser = userManager.isSystemUser();
        this.mSecureLockDeviceInteractor = provider2;
        this.mJavaAdapter = provider4;
        this.mCommunalSceneInteractor = provider6;
        ?? r9 = new Handler(looper) { // from class: com.android.keyguard.KeyguardUpdateMonitor.13
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                int i3 = 17;
                int i4 = 0;
                KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                switch (i2) {
                    case 301:
                        int i5 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback != null) {
                                keyguardUpdateMonitorCallback.onTimeChanged();
                            }
                            i4++;
                        }
                        break;
                    case 302:
                        BatteryStatus batteryStatus = (BatteryStatus) message.obj;
                        int i6 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        keyguardUpdateMonitor.handleBatteryUpdate(batteryStatus);
                        break;
                    case 303:
                    case 305:
                    case 307:
                    case 311:
                    case 313:
                    case 315:
                    case 316:
                    case 317:
                    case 323:
                    case 324:
                    case 325:
                    case 326:
                    case 327:
                    case 331:
                    case 337:
                    case 343:
                    default:
                        super.handleMessage(message);
                        break;
                    case 304:
                        keyguardUpdateMonitor.handleSimStateChange(message.arg1, message.arg2, ((Integer) message.obj).intValue());
                        break;
                    case 306:
                        String str = (String) message.obj;
                        int i7 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        LogBuffer logBuffer = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(i3), null);
                        ((LogMessageImpl) logMessageObtain).str1 = str;
                        logBuffer.commit(logMessageObtain);
                        if (!TelephonyManager.EXTRA_STATE_IDLE.equals(str) && !TelephonyManager.EXTRA_STATE_OFFHOOK.equals(str)) {
                            TelephonyManager.EXTRA_STATE_RINGING.equals(str);
                        }
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback2 != null) {
                                keyguardUpdateMonitorCallback2.onPhoneStateChanged();
                            }
                            i4++;
                        }
                        break;
                    case 308:
                        int i8 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback3 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback3 != null) {
                                keyguardUpdateMonitorCallback3.onDeviceProvisioned();
                            }
                            i4++;
                        }
                        if (keyguardUpdateMonitor.mDeviceProvisionedObserver != null) {
                            keyguardUpdateMonitor.mContext.getContentResolver().unregisterContentObserver(keyguardUpdateMonitor.mDeviceProvisionedObserver);
                            keyguardUpdateMonitor.mDeviceProvisionedObserver = null;
                        }
                        break;
                    case 309:
                        int i9 = message.arg1;
                        int i10 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        keyguardUpdateMonitor.updateSecondaryLockscreenRequirement(i9);
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback4 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback4 != null) {
                                keyguardUpdateMonitorCallback4.onDevicePolicyManagerStateChanged();
                            }
                            i4++;
                        }
                        break;
                    case 310:
                        keyguardUpdateMonitor.handleUserSwitching(message.arg1, (Runnable) message.obj);
                        break;
                    case 312:
                        keyguardUpdateMonitor.handleKeyguardReset();
                        break;
                    case 314:
                        keyguardUpdateMonitor.handleUserSwitchComplete(message.arg1);
                        break;
                    case 318:
                        int i11 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        keyguardUpdateMonitor.handleReportEmergencyCallAction();
                        break;
                    case 319:
                        Trace.beginSection("KeyguardUpdateMonitor#handler MSG_STARTED_WAKING_UP");
                        int i12 = message.arg1;
                        Trace.beginSection("KeyguardUpdateMonitor#handleStartedWakingUp");
                        Assert.isMainThread();
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        keyguardUpdateMonitor.requestActiveUnlockFromWakeReason(i12, true);
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback5 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback5 != null) {
                                keyguardUpdateMonitorCallback5.onStartedWakingUp();
                            }
                            i4++;
                        }
                        Trace.endSection();
                        Trace.endSection();
                        break;
                    case 320:
                        int i13 = message.arg1;
                        Assert.isMainThread();
                        keyguardUpdateMonitor.mGoingToSleep = false;
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback6 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback6 != null) {
                                keyguardUpdateMonitorCallback6.onFinishedGoingToSleep(i13);
                            }
                            i4++;
                        }
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        break;
                    case 321:
                        Assert.isMainThread();
                        keyguardUpdateMonitor.setForceIsDismissibleKeyguard(false);
                        keyguardUpdateMonitor.clearFingerprintRecognized(-10000);
                        for (int i14 = 0; i14 < keyguardUpdateMonitor.mCallbacks.size(); i14++) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback7 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i14)).get();
                            if (keyguardUpdateMonitorCallback7 != null) {
                                keyguardUpdateMonitorCallback7.onStartedGoingToSleep$1();
                            }
                        }
                        keyguardUpdateMonitor.mGoingToSleep = true;
                        keyguardUpdateMonitor.mAssistantVisible = false;
                        keyguardUpdateMonitor.mLogger.d("Started going to sleep, mGoingToSleep=true, mAssistantVisible=false");
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        break;
                    case 322:
                        int i15 = message.arg1;
                        int i16 = message.arg2;
                        int i17 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        boolean z2 = keyguardUpdateMonitor.mPrimaryBouncerIsOrWillBeShowing;
                        boolean z3 = keyguardUpdateMonitor.mPrimaryBouncerFullyShown;
                        boolean z4 = i15 == 1;
                        keyguardUpdateMonitor.mPrimaryBouncerIsOrWillBeShowing = z4;
                        z = i16 == 1;
                        keyguardUpdateMonitor.mPrimaryBouncerFullyShown = z;
                        LogBuffer logBuffer2 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(i3), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
                        logMessageImpl.bool1 = z4;
                        logMessageImpl.bool2 = z;
                        logBuffer2.commit(logMessageObtain2);
                        if (keyguardUpdateMonitor.mPrimaryBouncerFullyShown) {
                            keyguardUpdateMonitor.mSecureCameraLaunched = false;
                        } else {
                            keyguardUpdateMonitor.mCredentialAttempted = false;
                        }
                        if (z2 != keyguardUpdateMonitor.mPrimaryBouncerIsOrWillBeShowing) {
                            for (int i18 = 0; i18 < keyguardUpdateMonitor.mCallbacks.size(); i18++) {
                                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback8 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i18)).get();
                                if (keyguardUpdateMonitorCallback8 != null) {
                                    keyguardUpdateMonitorCallback8.onKeyguardBouncerStateChanged(keyguardUpdateMonitor.mPrimaryBouncerIsOrWillBeShowing);
                                }
                            }
                            keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        }
                        boolean z5 = keyguardUpdateMonitor.mPrimaryBouncerFullyShown;
                        if (z3 != z5) {
                            if (z5) {
                                keyguardUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT, "bouncerFullyShown");
                            }
                            while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback9 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                                if (keyguardUpdateMonitorCallback9 != null) {
                                    keyguardUpdateMonitorCallback9.onKeyguardBouncerFullyShowingChanged(keyguardUpdateMonitor.mPrimaryBouncerFullyShown);
                                }
                                i4++;
                            }
                        }
                        break;
                    case 328:
                        SimLogger simLogger2 = keyguardUpdateMonitor.mSimLogger;
                        simLogger2.getClass();
                        simLogger2.logBuffer.log("SimLog", LogLevel.VERBOSE, "onSubscriptionInfoChanged()", null);
                        Executor executor3 = keyguardUpdateMonitor.mBackgroundExecutor;
                        KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda72 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(5);
                        keyguardUpdateMonitor$$ExternalSyntheticLambda72.f$0 = keyguardUpdateMonitor;
                        VarHandle.storeStoreFence();
                        executor3.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda72);
                        break;
                    case 329:
                        int i19 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        keyguardUpdateMonitor.callbacksRefreshCarrierInfo();
                        break;
                    case 330:
                        keyguardUpdateMonitor.handleServiceStateChange(message.arg1, (ServiceState) message.obj);
                        break;
                    case 332:
                        Trace.beginSection("KeyguardUpdateMonitor#handler MSG_SCREEN_TURNED_OFF");
                        int i20 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        keyguardUpdateMonitor.mHardwareFingerprintUnavailableRetryCount = 0;
                        Trace.endSection();
                        break;
                    case 333:
                        int i21 = message.arg1;
                        int i22 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        boolean z6 = i21 == 1;
                        keyguardUpdateMonitor.mIsDreaming = z6;
                        if (z6) {
                            keyguardUpdateMonitor.setForceIsDismissibleKeyguard(false);
                        }
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback10 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback10 != null) {
                                keyguardUpdateMonitorCallback10.onDreamingStateChanged(keyguardUpdateMonitor.mIsDreaming);
                            }
                            i4++;
                        }
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        break;
                    case 334:
                        int i23 = message.arg1;
                        int i24 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        LogBuffer logBuffer3 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain3 = logBuffer3.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(16), null);
                        ((LogMessageImpl) logMessageObtain3).int1 = i23;
                        logBuffer3.commit(logMessageObtain3);
                        keyguardUpdateMonitor.mUserIsUnlocked.put(i23, true);
                        keyguardUpdateMonitor.mNeedsSlowUnlockTransition = keyguardUpdateMonitor.resolveNeedsSlowUnlockTransition();
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback11 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback11 != null) {
                                keyguardUpdateMonitorCallback11.onUserUnlocked();
                            }
                            i4++;
                        }
                        break;
                    case 335:
                        keyguardUpdateMonitor.setAssistantVisible(((Boolean) message.obj).booleanValue());
                        break;
                    case 336:
                        int i25 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        keyguardUpdateMonitor.updateFingerprintListeningState(2);
                        break;
                    case 338:
                        keyguardUpdateMonitor.updateTelephonyCapable(((Boolean) message.obj).booleanValue());
                        break;
                    case 339:
                        String str2 = (String) message.obj;
                        int i26 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        keyguardUpdateMonitor.mLogger.d("handleTimeZoneUpdate");
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback12 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback12 != null) {
                                keyguardUpdateMonitorCallback12.onTimeZoneChanged(TimeZone.getTimeZone(str2));
                                keyguardUpdateMonitorCallback12.onTimeChanged();
                            }
                            i4++;
                        }
                        break;
                    case 340:
                        int i27 = message.arg1;
                        int i28 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        boolean zIsUserUnlocked = keyguardUpdateMonitor.mUserManager.isUserUnlocked(i27);
                        LogBuffer logBuffer4 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain4 = logBuffer4.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(z ? 1 : 0), null);
                        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain4;
                        logMessageImpl2.int1 = i27;
                        logMessageImpl2.bool1 = zIsUserUnlocked;
                        logBuffer4.commit(logMessageObtain4);
                        keyguardUpdateMonitor.mUserIsUnlocked.put(i27, zIsUserUnlocked);
                        break;
                    case 341:
                        keyguardUpdateMonitor.handleUserRemoved(message.arg1);
                        break;
                    case 342:
                        boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                        int i29 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        keyguardUpdateMonitor.setKeyguardGoingAway(zBooleanValue);
                        break;
                    case 344:
                        String str3 = (String) message.obj;
                        int i30 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        LogBuffer logBuffer5 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain5 = logBuffer5.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(19), null);
                        ((LogMessageImpl) logMessageObtain5).str1 = str3;
                        logBuffer5.commit(logMessageObtain5);
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback13 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback13 != null) {
                                keyguardUpdateMonitorCallback13.onTimeFormatChanged();
                            }
                            i4++;
                        }
                        break;
                    case 345:
                        int i31 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback14 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback14 != null) {
                                keyguardUpdateMonitorCallback14.onRequireUnlockForNfc();
                            }
                            i4++;
                        }
                        break;
                    case 346:
                        int i32 = KeyguardUpdateMonitor.BIOMETRIC_HELP_FINGERPRINT_NOT_RECOGNIZED;
                        Assert.isMainThread();
                        while (i4 < keyguardUpdateMonitor.mCallbacks.size()) {
                            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback15 = (KeyguardUpdateMonitorCallback) ((WeakReference) keyguardUpdateMonitor.mCallbacks.get(i4)).get();
                            if (keyguardUpdateMonitorCallback15 != null) {
                                keyguardUpdateMonitorCallback15.onKeyguardDismissAnimationFinished();
                            }
                            i4++;
                        }
                        break;
                    case 347:
                        Intent intent = (Intent) message.obj;
                        LogBuffer logBuffer6 = keyguardUpdateMonitor.mLogger.logBuffer;
                        LogMessage logMessageObtain6 = logBuffer6.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(28), null);
                        LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain6;
                        logMessageImpl3.int1 = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                        logMessageImpl3.str1 = intent.getStringExtra("android.telephony.extra.SPN");
                        logMessageImpl3.str2 = intent.getStringExtra("android.telephony.extra.PLMN");
                        logBuffer6.commit(logMessageObtain6);
                        keyguardUpdateMonitor.callbacksRefreshCarrierInfo();
                        break;
                    case 348:
                        KeyguardUpdateMonitor.m868$$Nest$mnotifyAboutEnrollmentChange(keyguardUpdateMonitor, message.arg1);
                        break;
                }
            }
        };
        this.mHandler = r9;
        this.mTimeFormatChangeObserver = new AnonymousClass14(this, r9, i);
    }

    public static boolean containsFlag(int i, int i2) {
        return (i & i2) != 0;
    }

    public final void callbacksRefreshCarrierInfo() {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onRefreshCarrierInfo();
            }
        }
    }

    public final void clearFingerprintRecognized(int i) {
        Assert.isMainThread();
        this.mUserFingerprintAuthenticated.clear();
        this.mTrustManager.clearAllBiometricRecognized(BiometricSourceType.FINGERPRINT, i);
        this.mLogger.d("clearFingerprintRecognized");
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onFingerprintsCleared();
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "KeyguardUpdateMonitor state:", "  mDefaultCancelSignalTimeout="), this.mDefaultCancelSignalTimeout, printWriter, "  forceIsDismissible="), this.mForceIsDismissible, printWriter, "  forceIsDismissibleIsKeepingDeviceUnlocked=");
        sbM.append(forceIsDismissibleIsKeepingDeviceUnlocked());
        printWriter.println(sbM.toString());
        printWriter.println("  getUserHasTrust()=" + getUserHasTrust(this.mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("  getUserUnlockedWithBiometric()=" + getUserUnlockedWithBiometric(this.mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("  SIM States:");
        Iterator it = this.mSimDatasBySlotId.values().iterator();
        while (it.hasNext()) {
            printWriter.println("    ".concat(((SimData) it.next()).toString()));
        }
        printWriter.println("  Subs:");
        if (this.mSubscriptionInfo != null) {
            for (int i = 0; i < this.mSubscriptionInfo.size(); i++) {
                printWriter.println("    " + this.mSubscriptionInfo.get(i));
            }
        }
        printWriter.println("  Current active data subId=" + this.mActiveMobileDataSubscription);
        printWriter.println("  Service states:");
        for (Integer num : this.mServiceStates.keySet()) {
            StringBuilder sbM2 = MutableObjectList$$ExternalSyntheticOutline0.m(num.intValue(), "    ", "=");
            sbM2.append(this.mServiceStates.get(num));
            printWriter.println(sbM2.toString());
        }
        if (isFingerprintSupported()) {
            int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
            int strongAuthForUser = this.mStrongAuthTracker.getStrongAuthForUser(selectedUserId);
            BiometricAuthenticated biometricAuthenticated = (BiometricAuthenticated) this.mUserFingerprintAuthenticated.get(selectedUserId);
            printWriter.println("  Fingerprint state (user=" + selectedUserId + ")");
            StringBuilder sb = new StringBuilder("    isFingerprintClass3=");
            sb.append(isFingerprintClass3());
            printWriter.println(sb.toString());
            StringBuilder sbM3 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    areAllFpAuthenticatorsRegistered="), this.mAuthController.mAllFingerprintAuthenticatorsRegistered, printWriter, "    allowed="), biometricAuthenticated != null && isUnlockingWithBiometricAllowed(biometricAuthenticated.mIsStrongBiometric), printWriter, "    auth'd="), biometricAuthenticated != null && biometricAuthenticated.mAuthenticated, printWriter, "    authSinceBoot=");
            sbM3.append(this.mStrongAuthTracker.hasUserAuthenticatedSinceBoot());
            printWriter.println(sbM3.toString());
            printWriter.println("    disabled(DPM)=" + isFingerprintDisabled(selectedUserId));
            printWriter.println("    possible=" + isUnlockWithFingerprintPossible(selectedUserId));
            printWriter.println("    listening: actual=" + this.mFingerprintRunningState + " expected=" + (shouldListenForFingerprint(isUdfpsEnrolled()) ? 1 : 0));
            StringBuilder sb2 = new StringBuilder("    strongAuthFlags=");
            sb2.append(Integer.toHexString(strongAuthForUser));
            printWriter.println(sb2.toString());
            printWriter.println("    trustManaged=" + getUserTrustIsManaged(selectedUserId));
            StringBuilder sbM4 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mFingerprintLockedOut="), this.mFingerprintLockedOut, printWriter, "    mFingerprintLockedOutPermanent="), this.mFingerprintLockedOutPermanent, printWriter, "    enabledByUser=");
            sbM4.append(this.mBiometricEnabledForUser.get(selectedUserId));
            printWriter.println(sbM4.toString());
            StringBuilder sbM5 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    mKeyguardOccluded="), this.mKeyguardOccluded, printWriter, "    mIsDreaming="), this.mIsDreaming, printWriter, "    mFingerprintListenOnOccludingActivitiesFromPackage=");
            sbM5.append(this.mAllowFingerprintOnOccludingActivitiesFromPackage);
            printWriter.println(sbM5.toString());
            if (this.mAuthController.isUdfpsSupported()) {
                printWriter.println("        udfpsEnrolled=" + isUdfpsEnrolled());
                printWriter.println("        shouldListenForUdfps=" + shouldListenForFingerprint(true));
                KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("        isPrimaryBouncerShowingOrWillBeShowing="), this.mPrimaryBouncerIsOrWillBeShowing, printWriter);
                printWriter.println("        mStatusBarState=".concat(StatusBarState.toString(this.mStatusBarState)));
                KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("        isAlternateBouncerShowing="), this.mAlternateBouncerShowing, printWriter);
            } else {
                List list = this.mAuthController.mSidefpsProps;
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb3 = new StringBuilder("        sfpsEnrolled=");
                    AuthController authController = this.mAuthController;
                    StringBuilder sbM6 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(sb3, authController.mSidefpsProps == null ? false : authController.mSfpsEnrolledForUser.get(this.mSelectedUserInteractor.getSelectedUserId()), printWriter, "        shouldListenForSfps=");
                    sbM6.append(shouldListenForFingerprint(false));
                    printWriter.println(sbM6.toString());
                }
            }
            new DumpsysTableLogger("KeyguardFingerprintListen", KeyguardFingerprintListenModel.TABLE_HEADERS, SequencesKt.toList(new TransformingSequence(CollectionsKt.asSequence(this.mFingerprintListenBuffer.buffer), new KeyguardFingerprintListenModel$Buffer$$ExternalSyntheticLambda1()))).printTableData(printWriter);
        } else if (this.mFpm != null && this.mFingerprintSensorProperties.isEmpty()) {
            printWriter.println("  Fingerprint state (user=" + this.mSelectedUserInteractor.getSelectedUserId() + ")");
            StringBuilder sb4 = new StringBuilder("    mFingerprintSensorProperties.isEmpty=");
            sb4.append(this.mFingerprintSensorProperties.isEmpty());
            printWriter.println(sb4.toString());
            printWriter.println("    mFpm.isHardwareDetected=" + this.mFpm.isHardwareDetected());
            new DumpsysTableLogger("KeyguardFingerprintListen", KeyguardFingerprintListenModel.TABLE_HEADERS, SequencesKt.toList(new TransformingSequence(CollectionsKt.asSequence(this.mFingerprintListenBuffer.buffer), new KeyguardFingerprintListenModel$Buffer$$ExternalSyntheticLambda1()))).printTableData(printWriter);
        }
        int selectedUserId2 = this.mSelectedUserInteractor.getSelectedUserId();
        int strongAuthForUser2 = this.mStrongAuthTracker.getStrongAuthForUser(selectedUserId2);
        printWriter.println("    authSinceBoot=" + this.mStrongAuthTracker.hasUserAuthenticatedSinceBoot());
        printWriter.println("    strongAuthFlags=" + Integer.toHexString(strongAuthForUser2));
        printWriter.println("ActiveUnlockRunning=" + this.mTrustManager.isActiveUnlockRunning(this.mSelectedUserInteractor.getSelectedUserId()));
        printWriter.println("userUnlockedCache[userid=" + selectedUserId2 + "]=" + this.mUserIsUnlocked.get(selectedUserId2));
        printWriter.println("actualUserUnlocked[userid=" + selectedUserId2 + "]=" + this.mUserManager.isUserUnlocked(selectedUserId2));
        new DumpsysTableLogger("KeyguardActiveUnlockTriggers", KeyguardActiveUnlockModel.TABLE_HEADERS, SequencesKt.toList(new TransformingSequence(CollectionsKt.asSequence(this.mActiveUnlockTriggerBuffer.buffer), new KeyguardActiveUnlockModel$Buffer$$ExternalSyntheticLambda1()))).printTableData(printWriter);
    }

    public final boolean forceIsDismissibleIsKeepingDeviceUnlocked() {
        return this.mForceIsDismissible && isUnlockingWithBiometricAllowed(false);
    }

    public final List getFilteredSubscriptionInfo() {
        List subscriptionInfo = getSubscriptionInfo(false);
        ArrayList arrayList = (ArrayList) subscriptionInfo;
        if (arrayList.size() == 2) {
            SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) arrayList.get(0);
            SubscriptionInfo subscriptionInfo3 = (SubscriptionInfo) arrayList.get(1);
            if (subscriptionInfo2.getGroupUuid() != null && subscriptionInfo2.getGroupUuid().equals(subscriptionInfo3.getGroupUuid()) && (subscriptionInfo2.isOpportunistic() || subscriptionInfo3.isOpportunistic())) {
                if (CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean")) {
                    if (!subscriptionInfo2.isOpportunistic()) {
                        subscriptionInfo2 = subscriptionInfo3;
                    }
                    subscriptionInfo.remove(subscriptionInfo2);
                    return subscriptionInfo;
                }
                if (subscriptionInfo2.getSubscriptionId() == this.mActiveMobileDataSubscription) {
                    subscriptionInfo2 = subscriptionInfo3;
                }
                subscriptionInfo.remove(subscriptionInfo2);
            }
        }
        return subscriptionInfo;
    }

    public Handler getHandler() {
        return this.mHandler;
    }

    public final boolean getIsFaceAuthenticated() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        return systemUIDeviceEntryFaceAuthInteractor != null && ((Boolean) systemUIDeviceEntryFaceAuthInteractor.isAuthenticated.getValue()).booleanValue();
    }

    public final int getNextSubIdForState(int i) {
        int i2 = 0;
        List subscriptionInfo = getSubscriptionInfo(false);
        int i3 = -1;
        int i4 = Integer.MAX_VALUE;
        while (true) {
            ArrayList arrayList = (ArrayList) subscriptionInfo;
            if (i2 >= arrayList.size()) {
                return i3;
            }
            SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) arrayList.get(i2);
            int subscriptionId = subscriptionInfo2.getSubscriptionId();
            int simSlotIndex = subscriptionInfo2.getSimSlotIndex();
            if (i == getSimStateForSlotId(simSlotIndex) && i4 > simSlotIndex) {
                i4 = simSlotIndex;
                i3 = subscriptionId;
            }
            i2++;
        }
    }

    public final int getSimStateForSlotId(int i) {
        synchronized (this.mSimDataLockObject) {
            try {
                if (!this.mSimDatasBySlotId.containsKey(Integer.valueOf(i))) {
                    return 0;
                }
                return ((SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i))).simState;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List getSubscriptionInfo(boolean z) {
        if (this.mSubscriptionInfo == null || z) {
            this.mSubscriptionInfo = this.mSubscriptionManager.getCompleteActiveSubscriptionInfoList().stream().filter(new KeyguardUpdateMonitor$$ExternalSyntheticLambda9()).toList();
        }
        return new ArrayList(this.mSubscriptionInfo);
    }

    public final SubscriptionInfo getSubscriptionInfoForSubId(int i) {
        int i2 = 0;
        List subscriptionInfo = getSubscriptionInfo(false);
        while (true) {
            ArrayList arrayList = (ArrayList) subscriptionInfo;
            if (i2 >= arrayList.size()) {
                return null;
            }
            SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) arrayList.get(i2);
            if (i == subscriptionInfo2.getSubscriptionId()) {
                return subscriptionInfo2;
            }
            i2++;
        }
    }

    public final boolean getUserCanSkipBouncer(int i) {
        return getUserHasTrust(i) || getUserUnlockedWithBiometric(i) || forceIsDismissibleIsKeepingDeviceUnlocked();
    }

    public final boolean getUserHasTrust(int i) {
        return !isSimPinSecure() && this.mUserHasTrust.get(i) && isUnlockingWithBiometricAllowed(true);
    }

    public final boolean getUserTrustIsManaged(int i) {
        return this.mUserTrustIsManaged.get(i) && !isSimPinSecure();
    }

    public final boolean getUserUnlockedWithBiometric(int i) {
        BiometricAuthenticated biometricAuthenticated = (BiometricAuthenticated) this.mUserFingerprintAuthenticated.get(i);
        return (biometricAuthenticated != null && biometricAuthenticated.mAuthenticated && isUnlockingWithBiometricAllowed(biometricAuthenticated.mIsStrongBiometric)) || (isCurrentUserUnlockedWithFace() && isUnlockingWithBiometricAllowed(BiometricSourceType.FACE));
    }

    public final boolean getUserUnlockedWithBiometricAndIsBypassing(int i) {
        BiometricAuthenticated biometricAuthenticated = (BiometricAuthenticated) this.mUserFingerprintAuthenticated.get(i);
        if (biometricAuthenticated != null && biometricAuthenticated.mAuthenticated && isUnlockingWithBiometricAllowed(biometricAuthenticated.mIsStrongBiometric)) {
            return true;
        }
        return isCurrentUserUnlockedWithFace() && this.mKeyguardBypassController.canBypass();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleBatteryUpdate(com.android.settingslib.fuelgauge.BatteryStatus r8) {
        /*
            r7 = this;
            com.android.systemui.util.Assert.isMainThread()
            com.android.settingslib.fuelgauge.BatteryStatus r0 = r7.mBatteryStatus
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Lb
        L9:
            r0 = r2
            goto L4f
        Lb:
            boolean r3 = r8.isPluggedIn()
            boolean r4 = r0.isPluggedIn()
            if (r4 == 0) goto L1f
            if (r3 == 0) goto L1f
            int r5 = r0.status
            int r6 = r8.status
            if (r5 == r6) goto L1f
            r5 = r2
            goto L20
        L1f:
            r5 = r1
        L20:
            if (r4 != r3) goto L9
            if (r5 == 0) goto L25
            goto L9
        L25:
            int r4 = r0.level
            int r5 = r8.level
            if (r4 == r5) goto L2c
            goto L9
        L2c:
            if (r3 == 0) goto L35
            int r3 = r8.maxChargingWattage
            int r4 = r0.maxChargingWattage
            if (r3 == r4) goto L35
            goto L9
        L35:
            boolean r3 = r0.present
            boolean r4 = r8.present
            if (r3 == r4) goto L3c
            goto L9
        L3c:
            java.util.Optional r3 = r0.incompatibleCharger
            java.util.Optional r4 = r8.incompatibleCharger
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L47
            goto L9
        L47:
            int r3 = r8.chargingStatus
            int r0 = r0.chargingStatus
            if (r3 == r0) goto L4e
            goto L9
        L4e:
            r0 = r1
        L4f:
            r7.mBatteryStatus = r8
            if (r0 == 0) goto Lbd
            com.android.keyguard.logging.KeyguardUpdateMonitorLogger r0 = r7.mLogger
            com.android.systemui.log.LogBuffer r0 = r0.logBuffer
            com.android.systemui.log.core.LogLevel r3 = com.android.systemui.log.core.LogLevel.DEBUG
            com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3 r4 = new com.android.keyguard.logging.KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3
            r5 = 7
            r4.<init>(r5)
            r5 = 0
            java.lang.String r6 = "KeyguardUpdateMonitorLog"
            com.android.systemui.log.core.LogMessage r3 = r0.obtain(r6, r3, r4, r5)
            if (r8 == 0) goto L69
            goto L6a
        L69:
            r2 = r1
        L6a:
            r4 = r3
            com.android.systemui.log.LogMessageImpl r4 = (com.android.systemui.log.LogMessageImpl) r4
            r4.bool1 = r2
            r2 = -1
            if (r8 == 0) goto L75
            int r5 = r8.status
            goto L76
        L75:
            r5 = r2
        L76:
            r4.int1 = r5
            if (r8 == 0) goto L7d
            int r5 = r8.chargingStatus
            goto L7e
        L7d:
            r5 = r2
        L7e:
            r4.int2 = r5
            if (r8 == 0) goto L85
            int r5 = r8.level
            goto L86
        L85:
            r5 = r2
        L86:
            long r5 = (long) r5
            r4.long1 = r5
            if (r8 == 0) goto L8e
            int r5 = r8.maxChargingWattage
            goto L8f
        L8e:
            r5 = r2
        L8f:
            long r5 = (long) r5
            r4.long2 = r5
            if (r8 == 0) goto L96
            int r2 = r8.plugged
        L96:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r4.str1 = r2
            r0.commit(r3)
        L9f:
            java.util.ArrayList r0 = r7.mCallbacks
            int r0 = r0.size()
            if (r1 >= r0) goto Lbd
            java.util.ArrayList r0 = r7.mCallbacks
            java.lang.Object r0 = r0.get(r1)
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.android.keyguard.KeyguardUpdateMonitorCallback r0 = (com.android.keyguard.KeyguardUpdateMonitorCallback) r0
            if (r0 == 0) goto Lba
            r0.onRefreshBatteryInfo(r8)
        Lba:
            int r1 = r1 + 1
            goto L9f
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.handleBatteryUpdate(com.android.settingslib.fuelgauge.BatteryStatus):void");
    }

    public final void handleFaceHelp(int i, String str) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricHelp(i, str, BiometricSourceType.FACE);
            }
        }
    }

    public final void handleFingerprintHelp(int i, String str) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricHelp(i, str, BiometricSourceType.FINGERPRINT);
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void handleFingerprintLockoutReset(int i) {
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(10), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        boolean z = this.mFingerprintLockedOut;
        boolean z2 = this.mFingerprintLockedOutPermanent;
        boolean z3 = i == 1 || i == 2;
        this.mFingerprintLockedOut = z3;
        boolean z4 = i == 2;
        this.mFingerprintLockedOutPermanent = z4;
        boolean z5 = (z3 == z && z4 == z2) ? false : true;
        if (isUdfpsEnrolled()) {
            AnonymousClass13 anonymousClass13 = this.mHandler;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(7);
            keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            anonymousClass13.postDelayed(keyguardUpdateMonitor$$ExternalSyntheticLambda7, 600);
        } else {
            if (z && !this.mFingerprintLockedOut) {
                this.mLogger.d("temporaryLockoutReset - stopListeningForFingerprint() to stop detectFingerprint");
                stopListeningForFingerprint();
            }
            updateFingerprintListeningState(2);
        }
        if (z5) {
            notifyLockedOutStateChanged(BiometricSourceType.FINGERPRINT);
        }
    }

    public void handleKeyguardReset() {
        this.mLogger.d("handleKeyguardReset");
        updateFingerprintListeningState(2);
        this.mNeedsSlowUnlockTransition = resolveNeedsSlowUnlockTransition();
    }

    public final void handleReportEmergencyCallAction() {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onEmergencyCallAction();
            }
        }
    }

    public void handleServiceStateChange(int i, ServiceState serviceState) {
        LogBuffer logBuffer = this.mSimLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", LogLevel.DEBUG, new SimLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = String.valueOf(serviceState);
        logBuffer.commit(logMessageObtain);
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            updateTelephonyCapable(true);
            this.mServiceStates.put(Integer.valueOf(i), serviceState);
            callbacksRefreshCarrierInfo();
        } else {
            SimLogger simLogger = this.mSimLogger;
            simLogger.getClass();
            simLogger.logBuffer.log("SimLog", LogLevel.WARNING, "invalid subId in handleServiceStateChange()", null);
        }
    }

    public void handleSimStateChange(int i, int i2, int i3) {
        Assert.isMainThread();
        SimLogger simLogger = this.mSimLogger;
        String strSimStateToString = TelephonyManager.simStateToString(i3);
        LogBuffer logBuffer = simLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", LogLevel.DEBUG, new SimLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = i2;
        logMessageImpl.str1 = strSimStateToString;
        logBuffer.commit(logMessageObtain);
        boolean zContains = ABSENT_SIM_STATE_LIST.contains(Integer.valueOf(i3));
        boolean z = true;
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            SimLogger simLogger2 = this.mSimLogger;
            simLogger2.getClass();
            simLogger2.logBuffer.log("SimLog", LogLevel.WARNING, "invalid subId in handleSimStateChange()", null);
            if (i3 == 1 || i3 == 8) {
                updateTelephonyCapable(true);
            }
        }
        synchronized (this.mSimDataLockObject) {
            try {
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i2));
                if (simData == null) {
                    this.mSimDatasBySlotId.put(Integer.valueOf(i2), new SimData(i3, i2, i));
                } else {
                    if (simData.simState == i3 && simData.subId == i && simData.slotId == i2) {
                        z = false;
                    }
                    simData.simState = i3;
                    simData.subId = i;
                    simData.slotId = i2;
                }
                if (z || zContains) {
                    for (int i4 = 0; i4 < this.mCallbacks.size(); i4++) {
                        KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i4)).get();
                        if (keyguardUpdateMonitorCallback != null) {
                            keyguardUpdateMonitorCallback.onSimStateChanged(i, i2, i3);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void handleUserRemoved(int i) {
        Assert.isMainThread();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(0), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        this.mUserIsUnlocked.delete(i);
        this.mUserTrustIsUsuallyManaged.delete(i);
    }

    public void handleUserSwitchComplete(int i) {
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = "from UserTracker";
        logBuffer.commit(logMessageObtain);
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUserSwitchComplete(i);
            }
        }
        if (isFingerprintSupported()) {
            stopListeningForFingerprint();
            handleFingerprintLockoutReset(this.mFpm.getLockoutModeForUser(((FingerprintSensorPropertiesInternal) this.mFingerprintSensorProperties.get(0)).sensorId, i));
        }
        this.mInteractionJankMonitor.end(37);
        this.mLatencyTracker.onActionEnd(12);
    }

    public void handleUserSwitching(int i, Runnable runnable) {
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(21), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.str1 = "from UserTracker";
        logBuffer.commit(logMessageObtain);
        Assert.isMainThread();
        setForceIsDismissibleKeyguard(false);
        clearFingerprintRecognized(-10000);
        boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(i);
        this.mLogger.logTrustUsuallyManagedUpdated(i, "userSwitching", this.mUserTrustIsUsuallyManaged.get(i), zIsTrustUsuallyManaged);
        this.mUserTrustIsUsuallyManaged.put(i, zIsTrustUsuallyManaged);
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUserSwitching(i);
            }
        }
        runnable.run();
    }

    public final boolean isCurrentUserUnlockedWithFace() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        return systemUIDeviceEntryFaceAuthInteractor != null && ((Boolean) systemUIDeviceEntryFaceAuthInteractor.isAuthenticated.getValue()).booleanValue();
    }

    public final boolean isEncryptedOrLockdown(int i) {
        int strongAuthForUser = this.mStrongAuthTracker.getStrongAuthForUser(i);
        return containsFlag(strongAuthForUser, 1) || (containsFlag(strongAuthForUser, 2) || containsFlag(strongAuthForUser, 32));
    }

    public final boolean isFaceAuthOrDetectionRunning() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        if (systemUIDeviceEntryFaceAuthInteractor != null) {
            return systemUIDeviceEntryFaceAuthInteractor.isAuthRunning() || this.mFaceAuthInteractor.isDetectRunning();
        }
        return false;
    }

    public final boolean isFaceEnabledAndEnrolled() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        return systemUIDeviceEntryFaceAuthInteractor != null && systemUIDeviceEntryFaceAuthInteractor.isFaceAuthEnabledAndEnrolled();
    }

    public boolean isFingerprintClass3() {
        return isFingerprintSupported() && ((SensorPropertiesInternal) this.mFingerprintSensorProperties.get(0)).sensorStrength == 2;
    }

    public final boolean isFingerprintDetectionRunning() {
        return this.mFingerprintRunningState == 1;
    }

    public final boolean isFingerprintDisabled(int i) {
        return (this.mDevicePolicyManager.getKeyguardDisabledFeatures(null, i) & 32) != 0 || isSimPinSecure();
    }

    public final boolean isFingerprintLockedOut() {
        return this.mFingerprintLockedOut || this.mFingerprintLockedOutPermanent;
    }

    public final boolean isFingerprintSupported() {
        return (this.mFpm == null || this.mFingerprintSensorProperties.isEmpty()) ? false : true;
    }

    public final boolean isKeyguardVisible() {
        return this.mKeyguardShowing && !this.mKeyguardOccluded;
    }

    public final boolean isSimPinSecure() {
        boolean z;
        synchronized (this.mSimDataLockObject) {
            try {
                Iterator it = this.mSimDatasBySlotId.values().iterator();
                do {
                    z = false;
                    if (!it.hasNext()) {
                        return false;
                    }
                    int i = ((SimData) it.next()).simState;
                    if (i == 2 || i == 3 || i == 7) {
                        z = true;
                    }
                } while (!z);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isUdfpsEnrolled() {
        return this.mAuthController.isUdfpsEnrolled(this.mSelectedUserInteractor.getSelectedUserId());
    }

    @Deprecated
    public boolean isUnlockWithFacePossible() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
        return systemUIDeviceEntryFaceAuthInteractor != null && systemUIDeviceEntryFaceAuthInteractor.isFaceAuthEnabledAndEnrolled();
    }

    public final boolean isUnlockWithFingerprintPossible(int i) {
        if (!isFingerprintSupported() || isFingerprintDisabled(i)) {
            return false;
        }
        return ((Boolean) ((HashMap) this.mAuthController.mFpEnrolledForUser).getOrDefault(Integer.valueOf(i), Boolean.FALSE)).booleanValue();
    }

    public final boolean isUnlockingWithBiometricAllowed(boolean z) {
        StrongAuthTracker strongAuthTracker = this.mStrongAuthTracker;
        if (strongAuthTracker.isBiometricAllowedForUser(z, KeyguardUpdateMonitor.this.mSelectedUserInteractor.getSelectedUserId())) {
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
            boolean z2 = systemUIDeviceEntryFaceAuthInteractor != null && ((Boolean) systemUIDeviceEntryFaceAuthInteractor.isLockedOut.getValue()).booleanValue();
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor2 = this.mFaceAuthInteractor;
            boolean z3 = systemUIDeviceEntryFaceAuthInteractor2 != null && systemUIDeviceEntryFaceAuthInteractor2.isFaceAuthStrong();
            boolean zIsFingerprintLockedOut = isFingerprintLockedOut();
            if ((!isFingerprintClass3() || !zIsFingerprintLockedOut) && ((!z3 || !z2) && (!z2 || !zIsFingerprintLockedOut))) {
                return true;
            }
        }
        return false;
    }

    public final boolean isUserInLockdown(int i) {
        return containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), 32);
    }

    public final void logListenerModelData(KeyguardListenModel keyguardListenModel) {
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(7), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(keyguardListenModel);
        logBuffer.commit(logMessageObtain);
        if (!(keyguardListenModel instanceof KeyguardFingerprintListenModel)) {
            if (keyguardListenModel instanceof KeyguardActiveUnlockModel) {
                KeyguardActiveUnlockModel keyguardActiveUnlockModel = (KeyguardActiveUnlockModel) keyguardListenModel;
                KeyguardActiveUnlockModel keyguardActiveUnlockModel2 = (KeyguardActiveUnlockModel) this.mActiveUnlockTriggerBuffer.buffer.advance();
                keyguardActiveUnlockModel2.timeMillis = keyguardActiveUnlockModel.timeMillis;
                keyguardActiveUnlockModel2.userId = keyguardActiveUnlockModel.userId;
                keyguardActiveUnlockModel2.listening = keyguardActiveUnlockModel.listening;
                keyguardActiveUnlockModel2.awakeKeyguard = keyguardActiveUnlockModel.awakeKeyguard;
                keyguardActiveUnlockModel2.authInterruptActive = keyguardActiveUnlockModel.authInterruptActive;
                keyguardActiveUnlockModel2.fpLockedOut = keyguardActiveUnlockModel.fpLockedOut;
                keyguardActiveUnlockModel2.primaryAuthRequired = keyguardActiveUnlockModel.primaryAuthRequired;
                keyguardActiveUnlockModel2.switchingUser = keyguardActiveUnlockModel.switchingUser;
                keyguardActiveUnlockModel2.triggerActiveUnlockForAssistant = keyguardActiveUnlockModel.triggerActiveUnlockForAssistant;
                keyguardActiveUnlockModel2.userCanDismissLockScreen = keyguardActiveUnlockModel.userCanDismissLockScreen;
                return;
            }
            return;
        }
        KeyguardFingerprintListenModel keyguardFingerprintListenModel = (KeyguardFingerprintListenModel) keyguardListenModel;
        KeyguardFingerprintListenModel keyguardFingerprintListenModel2 = (KeyguardFingerprintListenModel) this.mFingerprintListenBuffer.buffer.advance();
        keyguardFingerprintListenModel2.timeMillis = keyguardFingerprintListenModel.timeMillis;
        keyguardFingerprintListenModel2.userId = keyguardFingerprintListenModel.userId;
        keyguardFingerprintListenModel2.listening = keyguardFingerprintListenModel.listening;
        keyguardFingerprintListenModel2.allowOnCurrentOccludingActivity = keyguardFingerprintListenModel.allowOnCurrentOccludingActivity;
        keyguardFingerprintListenModel2.alternateBouncerShowing = keyguardFingerprintListenModel.alternateBouncerShowing;
        keyguardFingerprintListenModel2.biometricEnabledForUser = keyguardFingerprintListenModel.biometricEnabledForUser;
        keyguardFingerprintListenModel2.biometricPromptShowing = keyguardFingerprintListenModel.biometricPromptShowing;
        keyguardFingerprintListenModel2.bouncerIsOrWillShow = keyguardFingerprintListenModel.bouncerIsOrWillShow;
        keyguardFingerprintListenModel2.canSkipBouncer = keyguardFingerprintListenModel.canSkipBouncer;
        keyguardFingerprintListenModel2.credentialAttempted = keyguardFingerprintListenModel.credentialAttempted;
        keyguardFingerprintListenModel2.deviceInteractive = keyguardFingerprintListenModel.deviceInteractive;
        keyguardFingerprintListenModel2.dreaming = keyguardFingerprintListenModel.dreaming;
        keyguardFingerprintListenModel2.fingerprintDisabled = keyguardFingerprintListenModel.fingerprintDisabled;
        keyguardFingerprintListenModel2.fingerprintLockedOut = keyguardFingerprintListenModel.fingerprintLockedOut;
        keyguardFingerprintListenModel2.goingToSleep = keyguardFingerprintListenModel.goingToSleep;
        keyguardFingerprintListenModel2.keyguardGoingAway = keyguardFingerprintListenModel.keyguardGoingAway;
        keyguardFingerprintListenModel2.keyguardIsVisible = keyguardFingerprintListenModel.keyguardIsVisible;
        keyguardFingerprintListenModel2.keyguardOccluded = keyguardFingerprintListenModel.keyguardOccluded;
        keyguardFingerprintListenModel2.occludingAppRequestingFp = keyguardFingerprintListenModel.occludingAppRequestingFp;
        keyguardFingerprintListenModel2.shouldListenForFingerprintAssistant = keyguardFingerprintListenModel.shouldListenForFingerprintAssistant;
        keyguardFingerprintListenModel2.strongerAuthRequired = keyguardFingerprintListenModel.strongerAuthRequired;
        keyguardFingerprintListenModel2.switchingUser = keyguardFingerprintListenModel.switchingUser;
        keyguardFingerprintListenModel2.systemUser = keyguardFingerprintListenModel.systemUser;
        keyguardFingerprintListenModel2.udfps = keyguardFingerprintListenModel.udfps;
        keyguardFingerprintListenModel2.userDoesNotHaveTrust = keyguardFingerprintListenModel.userDoesNotHaveTrust;
        keyguardFingerprintListenModel2.communalShowing = keyguardFingerprintListenModel.communalShowing;
    }

    public final void notifyLockedOutStateChanged(BiometricSourceType biometricSourceType) {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onLockedOutStateChanged(biometricSourceType);
            }
        }
    }

    public void notifyNonStrongBiometricAllowedChanged(int i) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
        }
        if (i == this.mSelectedUserInteractor.getSelectedUserId()) {
            updateFingerprintListeningState(1);
        }
    }

    public void notifyStrongAuthAllowedChanged(int i) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onStrongAuthStateChanged(i);
            }
        }
        if (i == this.mSelectedUserInteractor.getSelectedUserId()) {
            updateFingerprintListeningState(1);
        }
    }

    public void onAlternateBouncerVisibilityChange(boolean z) {
        this.mAlternateBouncerShowing = z;
        if (z) {
            requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT, "alternateBouncer");
        }
        updateFingerprintListeningState(2);
    }

    public void onBiometricAuthListeningStateForSecureLockDeviceUpdated(boolean z) {
        this.mSecureLockDeviceListeningForBiometrics = z;
        updateFingerprintListeningState(2);
    }

    public void onCommunalShowingChanged(boolean z) {
        this.mCommunalShowing = z;
        updateFingerprintListeningState(2);
    }

    public final void onEnabledTrustAgentsChanged(int i) {
        Assert.isMainThread();
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onEnabledTrustAgentsChanged(i);
            }
        }
    }

    public void onFaceAuthenticated(int i, boolean z) {
        Trace.beginSection("KeyGuardUpdateMonitor#onFaceAuthenticated");
        Assert.isMainThread();
        if (getUserCanSkipBouncer(i)) {
            this.mTrustManager.unlockedByBiometricForUser(i, BiometricSourceType.FACE);
        }
        updateFingerprintListeningState(2);
        this.mLogger.d("onFaceAuthenticated");
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onBiometricAuthenticated(i, BiometricSourceType.FACE, z);
            }
        }
        this.mAssistantVisible = false;
        if (containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), LineageHardwareManager.FEATURE_AUTO_CONTRAST)) {
            Log.d("KeyguardUpdateMonitor", "onFaceAuthenticated(): secure lock device is enabled - skipping unlock because face success requires user confirmation and is handled by SecureLockDeviceService.");
        } else {
            Executor executor = this.mBackgroundExecutor;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda6 keyguardUpdateMonitor$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda6();
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$0 = this;
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$1 = z;
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$2 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda6);
        }
        Trace.endSection();
    }

    public void onFingerprintAuthenticated(int i, boolean z) {
        try {
            Assert.isMainThread();
            Trace.beginSection("KeyguardUpdateMonitor#onFingerprintAuthenticated");
            SparseArray sparseArray = this.mUserFingerprintAuthenticated;
            BiometricAuthenticated biometricAuthenticated = new BiometricAuthenticated();
            biometricAuthenticated.mAuthenticated = true;
            biometricAuthenticated.mIsStrongBiometric = z;
            VarHandle.storeStoreFence();
            sparseArray.put(i, biometricAuthenticated);
            if (getUserCanSkipBouncer(i)) {
                this.mTrustManager.unlockedByBiometricForUser(i, BiometricSourceType.FINGERPRINT);
            }
            this.mFingerprintCancelSignal = null;
            LogBuffer logBuffer = this.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(13), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            updateFingerprintListeningState(2);
            for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onBiometricAuthenticated(i, BiometricSourceType.FINGERPRINT, z);
                }
            }
            AnonymousClass13 anonymousClass13 = this.mHandler;
            anonymousClass13.sendMessageDelayed(anonymousClass13.obtainMessage(336), 500L);
            this.mAssistantVisible = false;
            if (containsFlag(this.mStrongAuthTracker.getStrongAuthForUser(i), LineageHardwareManager.FEATURE_AUTO_CONTRAST)) {
                Log.d("KeyguardUpdateMonitor", "onFingerprintAuthenticated(): secure lock device is enabled - unlock is handled by SecureLockDeviceService.");
                return;
            }
            Executor executor = this.mBackgroundExecutor;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda6 keyguardUpdateMonitor$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda6();
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$0 = this;
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$1 = z;
            keyguardUpdateMonitor$$ExternalSyntheticLambda6.f$2 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda6);
        } finally {
            Trace.endSection();
        }
    }

    public void onSecureLockDeviceEnabledUpdated(boolean z) {
        this.mIsSecureLockDeviceEnabled = z;
        updateFingerprintListeningState(2);
    }

    public void onTransitionStateChanged(ObservableTransitionState observableTransitionState) {
        throw new IllegalStateException("New code path not supported when SceneContainerFlag is disabled.");
    }

    public final void onTrustChanged(boolean z, boolean z2, int i, int i2, List list) {
        String str;
        Assert.isMainThread();
        boolean z3 = this.mUserHasTrust.get(i, false);
        this.mUserHasTrust.put(i, z);
        if (z3 == z || z) {
            updateFingerprintListeningState(1);
        } else {
            updateFingerprintListeningState(0);
        }
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z3;
        logMessageImpl.bool2 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        for (int i3 = 0; i3 < this.mCallbacks.size(); i3++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i3)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustChanged(i);
            }
        }
        if (z) {
            if (this.mSelectedUserInteractor.getSelectedUserId() == i && list != null) {
                Iterator it = list.iterator();
                str = null;
                while (it.hasNext()) {
                    str = (String) it.next();
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
            } else {
                str = null;
            }
            LogBuffer logBuffer2 = this.mLogger.logBuffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(8), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.int1 = i2;
            logMessageImpl2.bool1 = z2;
            logMessageImpl2.int2 = i;
            logMessageImpl2.str1 = str;
            logBuffer2.commit(logMessageObtain2);
            if (i == this.mSelectedUserInteractor.getSelectedUserId()) {
                if (z2) {
                    this.mUiEventLogger.log(TrustAgentUiEvent.TRUST_AGENT_NEWLY_UNLOCKED, ((SessionTracker) this.mSessionTrackerProvider.get()).getSessionId(1));
                }
                TrustGrantFlags trustGrantFlags = new TrustGrantFlags(i2);
                for (int i4 = 0; i4 < this.mCallbacks.size(); i4++) {
                    KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback2 = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i4)).get();
                    if (keyguardUpdateMonitorCallback2 != null) {
                        boolean z4 = this.mPrimaryBouncerIsOrWillBeShowing || this.mAlternateBouncerShowing;
                        int i5 = trustGrantFlags.mFlags;
                        keyguardUpdateMonitorCallback2.onTrustGrantedForCurrentUser(((i5 & 1) != 0 || trustGrantFlags.dismissKeyguardRequested()) && (this.mDeviceInteractive || (i5 & 4) != 0) && (z4 || trustGrantFlags.dismissKeyguardRequested()), trustGrantFlags, str);
                    }
                }
            }
        }
    }

    public final void onTrustError(CharSequence charSequence) {
        Assert.isMainThread();
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustAgentErrorMessage(charSequence);
            }
        }
    }

    public final void onTrustManagedChanged(boolean z, int i) {
        Assert.isMainThread();
        this.mUserTrustIsManaged.put(i, z);
        boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(i);
        this.mLogger.logTrustUsuallyManagedUpdated(i, "onTrustManagedChanged", this.mUserTrustIsUsuallyManaged.get(i), zIsTrustUsuallyManaged);
        this.mUserTrustIsUsuallyManaged.put(i, zIsTrustUsuallyManaged);
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTrustManagedChanged();
            }
        }
    }

    public final boolean refreshSimState(int i, int i2) {
        boolean z;
        int simState = this.mTelephonyManager.getSimState(i2);
        synchronized (this.mSimDataLockObject) {
            try {
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(i2));
                z = true;
                if (simData == null) {
                    this.mSimDatasBySlotId.put(Integer.valueOf(i2), new SimData(simState, i2, i));
                } else {
                    if (simData.simState == simState) {
                        z = false;
                    }
                    simData.simState = simState;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void registerCallback(KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback) {
        Assert.isMainThread();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(4), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(keyguardUpdateMonitorCallback);
        logBuffer.commit(logMessageObtain);
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            if (((WeakReference) this.mCallbacks.get(i)).get() == keyguardUpdateMonitorCallback) {
                this.mLogger.logException(new Exception("Called by"), "Object tried to add another callback");
                return;
            }
        }
        this.mCallbacks.add(new WeakReference(keyguardUpdateMonitorCallback));
        removeCallback(null);
        BatteryStatus batteryStatus = this.mBatteryStatus;
        if (batteryStatus != null) {
            keyguardUpdateMonitorCallback.onRefreshBatteryInfo(batteryStatus);
        }
        keyguardUpdateMonitorCallback.onTimeChanged();
        keyguardUpdateMonitorCallback.onPhoneStateChanged();
        keyguardUpdateMonitorCallback.onRefreshCarrierInfo();
        keyguardUpdateMonitorCallback.onKeyguardVisibilityChanged(isKeyguardVisible());
        keyguardUpdateMonitorCallback.onTelephonyCapable(this.mTelephonyCapable);
        synchronized (this.mSimDataLockObject) {
            try {
                Iterator it = this.mSimDatasBySlotId.entrySet().iterator();
                while (it.hasNext()) {
                    SimData simData = (SimData) ((Map.Entry) it.next()).getValue();
                    keyguardUpdateMonitorCallback.onSimStateChanged(simData.subId, simData.slotId, simData.simState);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeCallback(KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback) {
        Assert.isMainThread();
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(12), null);
        ((LogMessageImpl) logMessageObtain).str1 = String.valueOf(keyguardUpdateMonitorCallback);
        logBuffer.commit(logMessageObtain);
        ArrayList arrayList = this.mCallbacks;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda5 keyguardUpdateMonitor$$ExternalSyntheticLambda5 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda5();
        keyguardUpdateMonitor$$ExternalSyntheticLambda5.f$0 = keyguardUpdateMonitorCallback;
        VarHandle.storeStoreFence();
        arrayList.removeIf(keyguardUpdateMonitor$$ExternalSyntheticLambda5);
    }

    public final void reportSimUnlocked(int i) {
        int i2;
        LogBuffer logBuffer = this.mSimLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SimLog", LogLevel.VERBOSE, new SimLogger$$ExternalSyntheticLambda0(4), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        synchronized (this.mSimDataLockObject) {
            try {
                int slotIndex = SubscriptionManager.getSlotIndex(i);
                if (!this.mSimDatasBySlotId.containsKey(Integer.valueOf(slotIndex))) {
                    refreshSimState(i, slotIndex);
                }
                SimData simData = (SimData) this.mSimDatasBySlotId.get(Integer.valueOf(slotIndex));
                i2 = simData != null ? simData.slotId : -1;
            } catch (Throwable th) {
                throw th;
            }
        }
        handleSimStateChange(i, i2, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig.ActiveUnlockRequestOrigin r8, java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig$ActiveUnlockRequestOrigin, java.lang.String, boolean):void");
    }

    public final void requestActiveUnlockFromWakeReason(int i, boolean z) {
        if (!((FaceWakeUpTriggersConfigImpl) this.mFaceWakeUpTriggersConfig).triggerFaceAuthOnWakeUpFrom.contains(Integer.valueOf(i))) {
            LogBuffer logBuffer = this.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("ActiveUnlock", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(26), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            return;
        }
        ActiveUnlockConfig.ActiveUnlockRequestOrigin activeUnlockRequestOrigin = this.mActiveUnlockConfig.wakeupsConsideredUnlockIntents.contains(Integer.valueOf(i)) ? ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT : ActiveUnlockConfig.ActiveUnlockRequestOrigin.WAKE;
        String str = "wakingUp - " + PowerManager.wakeReasonToString(i) + " powerManagerWakeup=" + z;
        if (this.mActiveUnlockConfig.wakeupsToForceDismissKeyguard.contains(Integer.valueOf(i))) {
            requestActiveUnlock(activeUnlockRequestOrigin, str.concat("-dismissKeyguard"), true);
        } else {
            requestActiveUnlock(activeUnlockRequestOrigin, str);
        }
    }

    public void resetBiometricListeningState() {
        this.mFingerprintRunningState = 0;
        this.mFingerprintDetectRunning = false;
    }

    public final boolean resolveNeedsSlowUnlockTransition() {
        if (this.mUserManager.isUserUnlocked(this.mSelectedUserInteractor.getSelectedUserId())) {
            return false;
        }
        ResolveInfo resolveInfoResolveActivityAsUser = this.mPackageManager.resolveActivityAsUser(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 0, this.mSelectedUserInteractor.getSelectedUserId());
        if (resolveInfoResolveActivityAsUser != null) {
            return FALLBACK_HOME_COMPONENT.equals(resolveInfoResolveActivityAsUser.getComponentInfo().getComponentName());
        }
        KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
        keyguardUpdateMonitorLogger.getClass();
        keyguardUpdateMonitorLogger.logBuffer.log("KeyguardUpdateMonitorLog", LogLevel.WARNING, "resolveNeedsSlowUnlockTransition: returning false since activity could not be resolved.", null);
        return false;
    }

    public void setAssistantVisible(boolean z) {
        this.mAssistantVisible = z;
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(19), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        updateFingerprintListeningState(2);
        if (this.mAssistantVisible) {
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor;
            if (systemUIDeviceEntryFaceAuthInteractor != null) {
                systemUIDeviceEntryFaceAuthInteractor.runFaceAuth(FaceAuthUiEvent.FACE_AUTH_UPDATED_ASSISTANT_VISIBILITY_CHANGED, true);
            }
            requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.ASSISTANT, "assistant", true);
        }
    }

    public final void setFingerprintRunningState(int i) {
        boolean z = this.mFingerprintRunningState == 1;
        boolean z2 = i == 1;
        this.mFingerprintRunningState = i;
        if (i == 0) {
            this.mFingerprintDetectRunning = false;
        }
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardFingerprintLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(9), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        logBuffer.commit(logMessageObtain);
        if (z != z2) {
            Assert.isMainThread();
            for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onBiometricRunningStateChanged(BiometricSourceType.FINGERPRINT, isFingerprintDetectionRunning());
                }
            }
        }
    }

    public final void setForceIsDismissibleKeyguard(boolean z) {
        Assert.isMainThread();
        if (this.mKeyguardShowing && z) {
            this.mLogger.d("Skip setting forceIsDismissibleKeyguard to true. Keyguard already showing.");
            return;
        }
        if (this.mForceIsDismissible != z) {
            this.mForceIsDismissible = z;
            LogBuffer logBuffer = this.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(6), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onForceIsDismissibleChanged(forceIsDismissibleIsKeepingDeviceUnlocked());
                }
            }
        }
    }

    public final void setKeyguardGoingAway(boolean z) {
        this.mKeyguardGoingAway = z;
        if (z) {
            for (int i = 0; i < this.mCallbacks.size(); i++) {
                KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
                if (keyguardUpdateMonitorCallback != null) {
                    keyguardUpdateMonitorCallback.onKeyguardGoingAway();
                }
            }
        }
        updateFingerprintListeningState(2);
    }

    public void setStrongAuthTracker(StrongAuthTracker strongAuthTracker) {
        StrongAuthTracker strongAuthTracker2 = this.mStrongAuthTracker;
        if (strongAuthTracker2 != null) {
            this.mLockPatternUtils.unregisterStrongAuthTracker(strongAuthTracker2);
        }
        this.mStrongAuthTracker = strongAuthTracker;
        this.mLockPatternUtils.registerStrongAuthTracker(strongAuthTracker);
    }

    public boolean shouldListenForFingerprint(boolean z) {
        FingerprintInteractiveToAuthProvider fingerprintInteractiveToAuthProvider;
        boolean z2;
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        boolean userHasTrust = getUserHasTrust(selectedUserId);
        boolean z3 = !userHasTrust;
        BiometricAuthenticated biometricAuthenticated = (BiometricAuthenticated) this.mUserFingerprintAuthenticated.get(this.mSelectedUserInteractor.getSelectedUserId());
        boolean z4 = false;
        boolean z5 = this.mAssistantVisible && this.mKeyguardOccluded && (biometricAuthenticated == null || !biometricAuthenticated.mAuthenticated) && !this.mUserHasTrust.get(this.mSelectedUserInteractor.getSelectedUserId(), false);
        boolean z6 = isKeyguardVisible() || !this.mDeviceInteractive || (this.mPrimaryBouncerIsOrWillBeShowing && !this.mKeyguardGoingAway) || this.mGoingToSleep || z5 || (((z2 = this.mKeyguardOccluded) && this.mIsDreaming) || (z2 && !userHasTrust && this.mKeyguardShowing && (this.mOccludingAppRequestingFp || z || this.mAlternateBouncerShowing || this.mAllowFingerprintOnCurrentOccludingActivity)));
        boolean z7 = this.mBiometricEnabledForUser.get(selectedUserId);
        boolean userCanSkipBouncer = getUserCanSkipBouncer(selectedUserId);
        boolean zIsFingerprintDisabled = isFingerprintDisabled(selectedUserId);
        boolean z8 = (this.mSwitchingUser || zIsFingerprintDisabled || (this.mKeyguardGoingAway && this.mDeviceInteractive) || !this.mIsSystemUser || !z7 || isUserInLockdown(selectedUserId)) ? false : true;
        boolean zIsUnlockingWithBiometricAllowed = isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
        boolean z9 = !zIsUnlockingWithBiometricAllowed;
        boolean z10 = zIsUnlockingWithBiometricAllowed || !this.mPrimaryBouncerIsOrWillBeShowing;
        boolean z11 = !z || (!userCanSkipBouncer && zIsUnlockingWithBiometricAllowed && !userHasTrust && (!this.mCommunalShowing || this.mAlternateBouncerShowing));
        boolean z12 = !this.mIsSecureLockDeviceEnabled || this.mSecureLockDeviceListeningForBiometrics;
        boolean z13 = z || (fingerprintInteractiveToAuthProvider = this.mFingerprintInteractiveToAuthProvider) == null || !((FingerprintInteractiveToAuthProviderImpl) fingerprintInteractiveToAuthProvider).isEnabled(selectedUserId) || (this.mDeviceInteractive && !this.mGoingToSleep);
        if (z6 && z8 && z10 && z11 && !this.mBiometricPromptShowing && z12 && z13) {
            z4 = true;
        }
        logListenerModelData(new KeyguardFingerprintListenModel(System.currentTimeMillis(), selectedUserId, z4, this.mAllowFingerprintOnCurrentOccludingActivity, this.mAlternateBouncerShowing, z7, this.mBiometricPromptShowing, this.mPrimaryBouncerIsOrWillBeShowing, userCanSkipBouncer, this.mCredentialAttempted, this.mDeviceInteractive, this.mIsDreaming, zIsFingerprintDisabled, this.mFingerprintLockedOut, this.mGoingToSleep, this.mKeyguardGoingAway, isKeyguardVisible(), this.mKeyguardOccluded, this.mOccludingAppRequestingFp, z5, z9, this.mSwitchingUser, this.mIsSystemUser, z, z3, this.mCommunalShowing));
        return z4;
    }

    public final boolean shouldTriggerActiveUnlock(boolean z) {
        boolean z2 = this.mAssistantVisible && this.mKeyguardOccluded && !this.mUserHasTrust.get(this.mSelectedUserInteractor.getSelectedUserId(), false);
        boolean z3 = this.mPrimaryBouncerFullyShown || this.mAlternateBouncerShowing || !(!isKeyguardVisible() || this.mGoingToSleep || this.mStatusBarState == 2);
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        boolean z4 = getUserCanSkipBouncer(selectedUserId) || !this.mLockPatternUtils.isSecure(selectedUserId);
        boolean zIsFingerprintLockedOut = isFingerprintLockedOut();
        boolean zIsUnlockingWithBiometricAllowed = isUnlockingWithBiometricAllowed(true);
        boolean z5 = !zIsUnlockingWithBiometricAllowed;
        boolean z6 = ((!this.mAuthInterruptActive && !z2 && !z3) || this.mSwitchingUser || z4 || zIsFingerprintLockedOut || !zIsUnlockingWithBiometricAllowed || this.mKeyguardGoingAway || this.mSecureCameraLaunched) ? false : true;
        if (z) {
            logListenerModelData(new KeyguardActiveUnlockModel(System.currentTimeMillis(), selectedUserId, z6, z3, this.mAuthInterruptActive, zIsFingerprintLockedOut, z5, this.mSwitchingUser, z2, z4));
        }
        return z6;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        int i = 1;
        if (!this.mDeviceProvisioned) {
            this.mDeviceProvisionedObserver = new AnonymousClass14(this, this.mHandler, i);
            this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("device_provisioned"), false, this.mDeviceProvisionedObserver);
            boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), "device_provisioned", 0) != 0;
            if (z != this.mDeviceProvisioned) {
                this.mDeviceProvisioned = z;
                if (z) {
                    sendEmptyMessage(308);
                }
            }
        }
        Executor executor = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(i);
        keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda7);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.SERVICE_STATE");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.intent.action.PHONE_STATE");
        intentFilter.addAction("android.telephony.action.SERVICE_PROVIDERS_UPDATED");
        intentFilter.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
        intentFilter.addAction("android.hardware.usb.action.USB_PORT_COMPLIANCE_CHANGED");
        this.mBroadcastDispatcher.registerReceiverWithHandler(this.mBroadcastReceiver, intentFilter, this.mHandler);
        Executor executor2 = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda72 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(2);
        keyguardUpdateMonitor$$ExternalSyntheticLambda72.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda72);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.app.action.NEXT_ALARM_CLOCK_CHANGED");
        intentFilter2.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
        intentFilter2.addAction("android.intent.action.USER_UNLOCKED");
        intentFilter2.addAction("android.intent.action.USER_STOPPED");
        intentFilter2.addAction("android.intent.action.USER_REMOVED");
        intentFilter2.addAction("android.nfc.action.REQUIRE_UNLOCK_FOR_NFC");
        BroadcastDispatcher broadcastDispatcher = this.mBroadcastDispatcher;
        BroadcastReceiver broadcastReceiver = this.mBroadcastAllReceiver;
        AnonymousClass13 anonymousClass13 = this.mHandler;
        UserHandle userHandle = UserHandle.ALL;
        broadcastDispatcher.getClass();
        BroadcastDispatcher.registerReceiverWithHandler$default(broadcastDispatcher, broadcastReceiver, intentFilter2, anonymousClass13, userHandle, 48);
        this.mSubscriptionManager.addOnSubscriptionsChangedListener(this.mSubscriptionListener);
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserChangedCallback, this.mMainExecutor);
        this.mTrustManager.registerTrustListener(this);
        setStrongAuthTracker(this.mStrongAuthTracker);
        FingerprintManager fingerprintManager = this.mFpm;
        if (fingerprintManager != null) {
            fingerprintManager.addAuthenticatorsRegisteredCallback(new IFingerprintAuthenticatorsRegisteredCallback.Stub() { // from class: com.android.keyguard.KeyguardUpdateMonitor.16
                public final void onAllAuthenticatorsRegistered(List list) {
                    KeyguardUpdateMonitor keyguardUpdateMonitor = KeyguardUpdateMonitor.this;
                    keyguardUpdateMonitor.mFingerprintSensorProperties = list;
                    keyguardUpdateMonitor.updateFingerprintListeningState(2);
                    KeyguardUpdateMonitor.this.mLogger.d("FingerprintManager onAllAuthenticatorsRegistered");
                }
            });
            this.mFpm.addLockoutResetCallback(this.mFingerprintLockoutResetCallback);
        }
        BiometricManager biometricManager = this.mBiometricManager;
        if (biometricManager != null) {
            biometricManager.registerEnabledOnKeyguardCallback(this.mBiometricEnabledCallback);
        }
        AuthController authController = this.mAuthController;
        AnonymousClass17 anonymousClass17 = new AnonymousClass17();
        anonymousClass17.this$0 = this;
        VarHandle.storeStoreFence();
        authController.addCallback(anonymousClass17);
        ((DevicePostureControllerImpl) this.mDevicePostureController).addCallback(this.mPostureCallback);
        updateFingerprintListeningState(2);
        this.mTaskStackChangeListeners.registerTaskStackListener(this.mTaskStackListener);
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        boolean zIsUserUnlocked = this.mUserManager.isUserUnlocked(selectedUserId);
        LogBuffer logBuffer = this.mLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(14), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = selectedUserId;
        logMessageImpl.bool1 = zIsUserUnlocked;
        logBuffer.commit(logMessageObtain);
        this.mUserIsUnlocked.put(selectedUserId, zIsUserUnlocked);
        updateSecondaryLockscreenRequirement(selectedUserId);
        for (UserInfo userInfo : this.mUserManager.getUsers()) {
            boolean zIsTrustUsuallyManaged = this.mTrustManager.isTrustUsuallyManaged(userInfo.id);
            KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
            int i2 = userInfo.id;
            keyguardUpdateMonitorLogger.logTrustUsuallyManagedUpdated(i2, "init from constructor", this.mUserTrustIsUsuallyManaged.get(i2), zIsTrustUsuallyManaged);
            this.mUserTrustIsUsuallyManaged.put(userInfo.id, zIsTrustUsuallyManaged);
        }
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "airplane_mode_on", 0) != 0 && !hasMessages(329)) {
            sendEmptyMessage(329);
        }
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(this.mPhoneStateListener);
        telephonyListenerManager.updateListening();
        for (int i3 = 0; i3 < this.mTelephonyManager.getActiveModemCount(); i3++) {
            int simState = this.mTelephonyManager.getSimState(i3);
            int[] subscriptionIds = this.mSubscriptionManager.getSubscriptionIds(i3);
            if (subscriptionIds != null) {
                for (int i4 : subscriptionIds) {
                    obtainMessage(304, i4, i3, Integer.valueOf(simState)).sendToTarget();
                }
            }
        }
        this.mContext.getContentResolver().registerContentObserver(Settings.System.getUriFor("time_12_24"), false, this.mTimeFormatChangeObserver, -1);
        JavaAdapter javaAdapter = (JavaAdapter) this.mJavaAdapter.get();
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).shouldListenForBiometricAuth;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda12 keyguardUpdateMonitor$$ExternalSyntheticLambda12 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda12(0);
        keyguardUpdateMonitor$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, keyguardUpdateMonitor$$ExternalSyntheticLambda12);
        JavaAdapter javaAdapter2 = (JavaAdapter) this.mJavaAdapter.get();
        ReadonlyStateFlow readonlyStateFlow = ((SecureLockDeviceInteractor) this.mSecureLockDeviceInteractor.get()).isSecureLockDeviceEnabled;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda12 keyguardUpdateMonitor$$ExternalSyntheticLambda122 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda12(1);
        keyguardUpdateMonitor$$ExternalSyntheticLambda122.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(readonlyStateFlow, keyguardUpdateMonitor$$ExternalSyntheticLambda122);
        JavaAdapter javaAdapter3 = (JavaAdapter) this.mJavaAdapter.get();
        ReadonlyStateFlow readonlyStateFlow2 = ((CommunalSceneInteractor) this.mCommunalSceneInteractor.get()).isCommunalVisible;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda12 keyguardUpdateMonitor$$ExternalSyntheticLambda123 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda12(2);
        keyguardUpdateMonitor$$ExternalSyntheticLambda123.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter3.alwaysCollectFlow(readonlyStateFlow2, keyguardUpdateMonitor$$ExternalSyntheticLambda123);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.mUserTracker;
        if (userTrackerImpl.isUserSwitching) {
            handleUserSwitching(userTrackerImpl.getUserId(), new KeyguardUpdateMonitor$$ExternalSyntheticLambda15());
        }
        Executor executor3 = this.mBackgroundExecutor;
        KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda73 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(3);
        keyguardUpdateMonitor$$ExternalSyntheticLambda73.f$0 = this;
        VarHandle.storeStoreFence();
        executor3.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda73);
    }

    public final void startListeningForFingerprint(boolean z) {
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        boolean zIsUnlockWithFingerprintPossible = isUnlockWithFingerprintPossible(selectedUserId);
        if (this.mFingerprintCancelSignal != null) {
            KeyguardUpdateMonitorLogger keyguardUpdateMonitorLogger = this.mLogger;
            int i = this.mFingerprintRunningState;
            LogBuffer logBuffer = keyguardUpdateMonitorLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.ERROR, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(20), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.bool1 = zIsUnlockWithFingerprintPossible;
            logBuffer.commit(logMessageObtain);
        }
        int i2 = this.mFingerprintRunningState;
        if (i2 == 2) {
            setFingerprintRunningState(3);
            return;
        }
        if (i2 != 3 && zIsUnlockWithFingerprintPossible) {
            this.mFingerprintCancelSignal = new CancellationSignal();
            FingerprintAuthenticateOptions fingerprintAuthenticateOptionsBuild = new FingerprintAuthenticateOptions.Builder().setUserId(selectedUserId).build();
            if (this.mFingerprintInteractiveToAuthProvider != null) {
                fingerprintAuthenticateOptionsBuild.setVendorReason((AuthenticateReason.Vendor) null);
            }
            if (z) {
                this.mLogger.v("startListeningForFingerprint - detect");
                this.mFpm.detectFingerprint(this.mFingerprintCancelSignal, this.mFingerprintDetectionCallback, fingerprintAuthenticateOptionsBuild);
                this.mFingerprintDetectRunning = true;
            } else {
                this.mLogger.v("startListeningForFingerprint");
                this.mFpm.authenticate((FingerprintManager.CryptoObject) null, this.mFingerprintCancelSignal, this.mFingerprintAuthenticationCallback, (Handler) null, fingerprintAuthenticateOptionsBuild);
                this.mFingerprintDetectRunning = false;
            }
            setFingerprintRunningState(1);
        }
    }

    public final void stopListeningForFingerprint() {
        this.mLogger.v("stopListeningForFingerprint()");
        if (this.mFingerprintRunningState == 1) {
            CancellationSignal cancellationSignal = this.mFingerprintCancelSignal;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
                this.mFingerprintCancelSignal = null;
                removeCallbacks(this.mFpCancelNotReceived);
                postDelayed(this.mFpCancelNotReceived, this.mDefaultCancelSignalTimeout);
            }
            setFingerprintRunningState(2);
        }
        if (this.mFingerprintRunningState == 3) {
            setFingerprintRunningState(2);
        }
    }

    public final void updateFingerprintListeningState(int i) {
        if (hasMessages(336)) {
            LogBuffer logBuffer = this.mLogger.logBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(3), null);
            ((LogMessageImpl) logMessageObtain).int1 = i;
            logBuffer.commit(logMessageObtain);
            return;
        }
        AuthController authController = this.mAuthController;
        if (!authController.mAllFingerprintAuthenticatorsRegistered) {
            this.mLogger.d("All FP authenticators not registered, skipping FP listening state update");
            return;
        }
        boolean zShouldListenForFingerprint = shouldListenForFingerprint(authController.isUdfpsSupported());
        int i2 = this.mFingerprintRunningState;
        boolean z = i2 == 1;
        boolean z2 = z || i2 == 3;
        boolean zIsUnlockingWithBiometricAllowed = isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
        boolean z3 = !zIsUnlockingWithBiometricAllowed;
        if (z2 && !zShouldListenForFingerprint) {
            if (i == 0) {
                this.mLogger.v("Ignoring stopListeningForFingerprint()");
                return;
            } else {
                stopListeningForFingerprint();
                return;
            }
        }
        if (!z2 && zShouldListenForFingerprint) {
            if (i == 1) {
                this.mLogger.v("Ignoring startListeningForFingerprint()");
                return;
            } else {
                startListeningForFingerprint(z3);
                return;
            }
        }
        if (!z || z3 == this.mFingerprintDetectRunning) {
            return;
        }
        if (i == 1) {
            if (zIsUnlockingWithBiometricAllowed) {
                this.mLogger.v("Ignoring startListeningForFingerprint() switch detect -> auth");
                return;
            }
            this.mLogger.v("Allowing startListeningForFingerprint(detect) despite BIOMETRIC_ACTION_STOP since auth was running before.");
        }
        startListeningForFingerprint(z3);
    }

    public final void updateSecondaryLockscreenRequirement(int i) {
        Intent intent = (Intent) this.mSecondaryLockscreenRequirement.get(Integer.valueOf(i));
        boolean zIsSecondaryLockscreenEnabled = this.mDevicePolicyManager.isSecondaryLockscreenEnabled(UserHandle.of(i));
        if (zIsSecondaryLockscreenEnabled && intent == null) {
            ComponentName profileOwnerOrDeviceOwnerSupervisionComponent = this.mDevicePolicyManager.getProfileOwnerOrDeviceOwnerSupervisionComponent(UserHandle.of(i));
            if (profileOwnerOrDeviceOwnerSupervisionComponent == null) {
                LogBuffer logBuffer = this.mLogger.logBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.ERROR, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(23), null);
                ((LogMessageImpl) logMessageObtain).int1 = i;
                logBuffer.commit(logMessageObtain);
                return;
            }
            ResolveInfo resolveInfoResolveService = this.mPackageManager.resolveService(new Intent("android.app.action.BIND_SECONDARY_LOCKSCREEN_SERVICE").setPackage(profileOwnerOrDeviceOwnerSupervisionComponent.getPackageName()), 0);
            if (resolveInfoResolveService == null || resolveInfoResolveService.serviceInfo == null) {
                return;
            }
            this.mSecondaryLockscreenRequirement.put(Integer.valueOf(i), new Intent().setComponent(resolveInfoResolveService.serviceInfo.getComponentName()));
        } else if (zIsSecondaryLockscreenEnabled || intent == null) {
            return;
        } else {
            this.mSecondaryLockscreenRequirement.put(Integer.valueOf(i), null);
        }
        for (int i2 = 0; i2 < this.mCallbacks.size(); i2++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i2)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onSecondaryLockscreenRequirementChanged(i);
            }
        }
    }

    public void updateTelephonyCapable(boolean z) {
        Assert.isMainThread();
        if (z == this.mTelephonyCapable) {
            return;
        }
        this.mTelephonyCapable = z;
        for (int i = 0; i < this.mCallbacks.size(); i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = (KeyguardUpdateMonitorCallback) ((WeakReference) this.mCallbacks.get(i)).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onTelephonyCapable(this.mTelephonyCapable);
            }
        }
    }

    public final boolean isUnlockingWithBiometricAllowed(BiometricSourceType biometricSourceType) {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor;
        int i = AnonymousClass21.$SwitchMap$android$hardware$biometrics$BiometricSourceType[biometricSourceType.ordinal()];
        if (i != 1) {
            return i == 2 && (systemUIDeviceEntryFaceAuthInteractor = this.mFaceAuthInteractor) != null && isUnlockingWithBiometricAllowed(systemUIDeviceEntryFaceAuthInteractor.isFaceAuthStrong());
        }
        return isUnlockingWithBiometricAllowed(isFingerprintClass3());
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardUpdateMonitor$15, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass15 implements DreamOverlayCallbackController.Callback {
        public /* synthetic */ KeyguardUpdateMonitor this$0;

        @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
        public final void onStartDream() {
        }

        @Override // com.android.systemui.dreams.DreamOverlayCallbackController.Callback
        public final void onWakeUp() {
        }
    }

    public final void onIsActiveUnlockRunningChanged(boolean z, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig.ActiveUnlockRequestOrigin r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = r2.isFaceEnabledAndEnrolled()
            if (r0 == 0) goto L11
            com.android.systemui.statusbar.phone.KeyguardBypassController r0 = r2.mKeyguardBypassController
            if (r0 == 0) goto L11
            boolean r0 = r0.canBypass()
            if (r0 == 0) goto L11
            goto L26
        L11:
            boolean r0 = r2.mAlternateBouncerShowing
            if (r0 != 0) goto L26
            boolean r0 = r2.mPrimaryBouncerFullyShown
            if (r0 != 0) goto L26
            com.android.systemui.biometrics.AuthController r0 = r2.mAuthController
            com.android.systemui.biometrics.UdfpsController r0 = r0.mUdfpsController
            r1 = 0
            if (r0 != 0) goto L22
            r0 = r1
            goto L24
        L22:
            boolean r0 = r0.mOnFingerDown
        L24:
            if (r0 == 0) goto L27
        L26:
            r1 = 1
        L27:
            r2.requestActiveUnlock(r3, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardUpdateMonitor.requestActiveUnlock(com.android.keyguard.ActiveUnlockConfig$ActiveUnlockRequestOrigin, java.lang.String):void");
    }
}
