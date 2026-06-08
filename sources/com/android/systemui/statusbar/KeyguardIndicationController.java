package com.android.systemui.statusbar;

import android.animation.Animator;
import android.app.AlarmManager;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.app.IBatteryStats;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.TrustGrantFlags;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticLambda2;
import com.android.settingslib.Utils;
import com.android.settingslib.fuelgauge.BatteryStatus;
import com.android.settingslib.fuelgauge.BatteryUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.FaceHelpMessageDeferral;
import com.android.systemui.biometrics.FaceHelpMessageDeferralFactory;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractorKt;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.domain.interactor.BiometricMessageInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricSettingsInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFingerprintAuthInteractor;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.dock.DockManager;
import com.android.systemui.keyguard.KeyguardIndication;
import com.android.systemui.keyguard.KeyguardIndicationRotateTextViewController;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.util.IndicationHelper;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardIndicationTextView;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.UserLogoutInteractor;
import com.android.systemui.util.AlarmTimeout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.wakelock.SettableWakeLock;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardIndicationController {
    public final AccessibilityManager mAccessibilityManager;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final AuthController mAuthController;
    public final DelayableExecutor mBackgroundExecutor;
    public boolean mBatteryDead;
    public boolean mBatteryDefender;
    public final IBatteryStats mBatteryInfo;
    public int mBatteryLevel = -1;
    public boolean mBatteryPresent = true;
    public Pair mBiometricErrorMessageToShowOnScreenOn;
    public CharSequence mBiometricMessage;
    public CharSequence mBiometricMessageFollowUp;
    public final BiometricMessageInteractor mBiometricMessageInteractor;
    public BiometricSourceType mBiometricMessageSource;
    public final BouncerMessageInteractor mBouncerMessageInteractor;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public AnonymousClass3 mBroadcastReceiver;
    public int mChargingSpeed;
    public int mChargingStatus;
    public long mChargingTimeRemaining;
    public int mChargingWattage;
    final Consumer mCoExAcquisitionMsgIdsToShowCallback;
    public Set mCoExFaceAcquisitionMsgIdsToShow;
    public final Context mContext;
    public final DeviceEntryBiometricSettingsInteractor mDeviceEntryBiometricSettingsInteractor;
    final Consumer mDeviceEntryBiometricSettingsInteractorCallback;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final DeviceEntryFingerprintAuthInteractor mDeviceEntryFingerprintAuthInteractor;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DockManager mDockManager;
    public boolean mDozing;
    public boolean mEnableBatteryDefender;
    public final DelayableExecutor mExecutor;
    public final FaceHelpMessageDeferral mFaceAcquiredMessageDeferral;
    public boolean mFaceLockedOutThisAuthSession;
    public final FalsingManager mFalsingManager;
    public boolean mForceIsDismissible;
    public final AnonymousClass2 mHandler;
    public final AlarmTimeout mHideBiometricMessageHandler;
    public final AlarmTimeout mHideTransientMessageHandler;
    public boolean mIncompatibleCharger;
    public ViewGroup mIndicationArea;
    public final IndicationHelper mIndicationHelper;
    public boolean mInited;
    public ColorStateList mInitialTextColorState;
    final Consumer mIsFingerprintEngagedCallback;
    final Consumer mIsLogoutEnabledCallback;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardLogger mKeyguardLogger;
    public final AnonymousClass5 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public KeyguardIndicationTextView mLockScreenIndicationView;
    public boolean mOrganizationOwnedDevice;
    public String mPersistentUnlockMessage;
    public boolean mPowerCharged;
    public boolean mPowerPluggedIn;
    public boolean mPowerPluggedInDock;
    public boolean mPowerPluggedInWired;
    public boolean mPowerPluggedInWireless;
    public KeyguardIndicationRotateTextViewController mRotateTextViewController;
    public final ScreenLifecycle mScreenLifecycle;
    public final AnonymousClass1 mScreenObserver;
    public final Lazy mSecureLockDeviceInteractor;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateListener;
    public KeyguardIndicationTextView mTopIndicationView;
    public CharSequence mTransientIndication;
    public CharSequence mTrustAgentErrorMessage;
    public CharSequence mTrustGrantedIndication;
    public KeyguardUpdateMonitorCallback mUpdateMonitorCallback;
    public final UserLogoutInteractor mUserLogoutInteractor;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public boolean mVisible;
    public final SettableWakeLock mWakeLock;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.KeyguardIndicationController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ScreenLifecycle.Observer {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            String string;
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mHandler.removeMessages(2);
            if (keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn != null) {
                if (keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                    string = keyguardIndicationController.mContext.getString(keyguardIndicationController.canUnlockWithFingerprint() ? R.string.keyguard_suggest_fingerprint : R.string.keyguard_unlock);
                } else {
                    string = null;
                }
                Pair pair = keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn;
                keyguardIndicationController.showBiometricMessage((CharSequence) pair.first, string, (BiometricSourceType) pair.second, false);
                keyguardIndicationController.mHideBiometricMessageHandler.schedule(2, 4100L);
                keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.KeyguardIndicationController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mDozing == z) {
                return;
            }
            keyguardIndicationController.mDozing = z;
            if (z) {
                keyguardIndicationController.hideBiometricMessage();
            }
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.KeyguardIndicationController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (((KeyguardStateControllerImpl) keyguardIndicationController.mKeyguardStateController).mShowing) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
                return;
            }
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            keyguardLogger.buffer.log("KeyguardIndication", LogLevel.DEBUG, "clear messages", null);
            KeyguardIndicationTextView keyguardIndicationTextView = keyguardIndicationController.mTopIndicationView;
            Animator animator = keyguardIndicationTextView.mLastAnimator;
            if (animator != null) {
                animator.cancel();
            }
            keyguardIndicationTextView.mMessage = "";
            keyguardIndicationTextView.setText("");
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = keyguardIndicationController.mRotateTextViewController;
            keyguardIndicationRotateTextViewController.mCurrIndicationType = -1;
            keyguardIndicationRotateTextViewController.mIndicationQueue.clear();
            keyguardIndicationRotateTextViewController.mIndicationMessages.clear();
            KeyguardIndicationTextView keyguardIndicationTextView2 = (KeyguardIndicationTextView) keyguardIndicationRotateTextViewController.mView;
            Animator animator2 = keyguardIndicationTextView2.mLastAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
            keyguardIndicationTextView2.mMessage = "";
            keyguardIndicationTextView2.setText("");
            keyguardIndicationController.mTrustAgentErrorMessage = null;
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mTrustAgentErrorMessage = null;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BaseKeyguardCallback extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardIndicationController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAcquired(BiometricSourceType biometricSourceType, int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (biometricSourceType == BiometricSourceType.FACE) {
                if (i == 20) {
                    keyguardIndicationController.hideBiometricMessage();
                    keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
                }
                keyguardIndicationController.mFaceAcquiredMessageDeferral.processFrame(i);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            if (biometricSourceType == BiometricSourceType.FACE) {
                this.this$0.mFaceAcquiredMessageDeferral.reset$1();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.hideBiometricMessage();
            if (biometricSourceType == BiometricSourceType.FACE) {
                keyguardIndicationController.mFaceAcquiredMessageDeferral.reset$1();
                if (keyguardIndicationController.mKeyguardBypassController.canBypass()) {
                    return;
                }
                keyguardIndicationController.showActionToUnlock();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricError(int i, String str, BiometricSourceType biometricSourceType) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            IndicationHelper indicationHelper = keyguardIndicationController.mIndicationHelper;
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            FaceHelpMessageDeferral faceHelpMessageDeferral = keyguardIndicationController.mFaceAcquiredMessageDeferral;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType != biometricSourceType2) {
                BiometricSourceType biometricSourceType3 = BiometricSourceType.FINGERPRINT;
                if (biometricSourceType == biometricSourceType3) {
                    if (indicationHelper.shouldSuppressErrorMsg(biometricSourceType3, i)) {
                        keyguardLogger.logBiometricMessage("KIC suppressingFingerprintError", Integer.valueOf(i), str);
                        return;
                    } else {
                        keyguardIndicationController.showErrorMessageNowOrLater(str, null, biometricSourceType3);
                        return;
                    }
                }
                return;
            }
            CharSequence deferredMessage = faceHelpMessageDeferral.getDeferredMessage();
            faceHelpMessageDeferral.reset$1();
            if (indicationHelper.shouldSuppressErrorMsg(biometricSourceType2, i)) {
                keyguardLogger.logBiometricMessage("KIC suppressingFaceError", Integer.valueOf(i), str);
                return;
            }
            int i2 = R.string.keyguard_unlock;
            if (i == 3) {
                keyguardLogger.logBiometricMessage("deferred message after face auth timeout", null, String.valueOf(deferredMessage));
                if (keyguardIndicationController.canUnlockWithFingerprint()) {
                    if (deferredMessage == null || keyguardIndicationController.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                        keyguardLogger.logBiometricMessage("skip showing FACE_ERROR_TIMEOUT due to co-ex logic", null, null);
                        return;
                    } else {
                        keyguardIndicationController.showBiometricMessage(deferredMessage, keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType2, false);
                        return;
                    }
                }
                if (deferredMessage == null) {
                    keyguardIndicationController.showActionToUnlock();
                    return;
                } else {
                    keyguardIndicationController.mBouncerMessageInteractor.setFaceAcquisitionMessage(deferredMessage.toString());
                    keyguardIndicationController.showBiometricMessage(deferredMessage, keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), biometricSourceType2, false);
                    return;
                }
            }
            if (i != 7 && i != 9) {
                keyguardIndicationController.showErrorMessageNowOrLater(str, null, biometricSourceType2);
                return;
            }
            if (keyguardIndicationController.canUnlockWithFingerprint()) {
                i2 = R.string.keyguard_suggest_fingerprint;
            }
            String string = keyguardIndicationController.mContext.getString(i2);
            if (!keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                keyguardIndicationController.mFaceLockedOutThisAuthSession = true;
                keyguardIndicationController.showErrorMessageNowOrLater(str, string, biometricSourceType2);
            } else {
                UdfpsController udfpsController = keyguardIndicationController.mAuthController.mUdfpsController;
                if (udfpsController != null ? udfpsController.mOnFingerDown : false) {
                    return;
                }
                keyguardIndicationController.showErrorMessageNowOrLater(keyguardIndicationController.mContext.getString(R.string.keyguard_face_unlock_unavailable), string, biometricSourceType2);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricHelp(int i, String str, BiometricSourceType biometricSourceType) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            AnonymousClass2 anonymousClass2 = keyguardIndicationController.mHandler;
            BouncerMessageInteractor bouncerMessageInteractor = keyguardIndicationController.mBouncerMessageInteractor;
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            FaceHelpMessageDeferral faceHelpMessageDeferral = keyguardIndicationController.mFaceAcquiredMessageDeferral;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardIndicationController.mKeyguardUpdateMonitor;
            BiometricSourceType biometricSourceType2 = BiometricSourceType.FACE;
            if (biometricSourceType == biometricSourceType2) {
                faceHelpMessageDeferral.updateMessage(i, str);
                if (faceHelpMessageDeferral.messagesToDefer.contains(Integer.valueOf(i))) {
                    return;
                }
            }
            boolean z = biometricSourceType == biometricSourceType2 && i == -3;
            if (keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(true) || z) {
                boolean z2 = (biometricSourceType != biometricSourceType2 || i == -2 || i == -3) ? false : true;
                boolean z3 = biometricSourceType == biometricSourceType2 && i == -2;
                if (z3 && keyguardIndicationController.mFaceLockedOutThisAuthSession) {
                    keyguardLogger.logBiometricMessage("skipped showing faceAuthFailed message due to lockout", Integer.valueOf(i), str);
                    return;
                }
                BiometricSourceType biometricSourceType3 = BiometricSourceType.FINGERPRINT;
                boolean z4 = biometricSourceType == biometricSourceType3 && i == -1;
                boolean zCanUnlockWithFingerprint = keyguardIndicationController.canUnlockWithFingerprint();
                boolean z5 = z2 && zCanUnlockWithFingerprint;
                if (z5 && !keyguardIndicationController.mCoExFaceAcquisitionMsgIdsToShow.contains(Integer.valueOf(i))) {
                    keyguardLogger.logBiometricMessage("skipped showing help message due to co-ex logic", Integer.valueOf(i), str);
                    return;
                }
                if (keyguardIndicationController.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                    if (biometricSourceType == biometricSourceType3 && !z4) {
                        bouncerMessageInteractor.setMessage(BouncerMessageInteractorKt.defaultMessage(bouncerMessageInteractor.getCurrentSecurityMode(), str, ((Boolean) bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), ((Boolean) bouncerMessageInteractor.isFaceAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue(), bouncerMessageInteractor.isSecureLockDeviceEnabled()), biometricSourceType3);
                    } else if (z2) {
                        bouncerMessageInteractor.setFaceAcquisitionMessage(str);
                    }
                    keyguardIndicationController.mStatusBarKeyguardViewManager.setKeyguardMessage(str, keyguardIndicationController.mInitialTextColorState);
                    return;
                }
                if (keyguardIndicationController.mScreenLifecycle.mScreenState != 2) {
                    if (z3) {
                        anonymousClass2.sendMessageDelayed(anonymousClass2.obtainMessage(1), 1300L);
                        return;
                    } else {
                        keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = new Pair(str, biometricSourceType);
                        anonymousClass2.sendMessageDelayed(anonymousClass2.obtainMessage(2), 1000L);
                        return;
                    }
                }
                if (z5 && i == 3) {
                    keyguardIndicationController.showBiometricMessage(str, keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType, false);
                    return;
                }
                if (z3 && zCanUnlockWithFingerprint) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.mContext.getString(R.string.keyguard_face_failed), keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint), biometricSourceType, false);
                    return;
                }
                if (z4 && keyguardUpdateMonitor.isCurrentUserUnlockedWithFace()) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.mContext.getString(R.string.keyguard_face_successful_unlock), keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), null, true);
                    return;
                }
                if (z4 && keyguardUpdateMonitor.getUserHasTrust(keyguardIndicationController.getCurrentUser())) {
                    keyguardIndicationController.showBiometricMessage(keyguardIndicationController.getTrustGrantedIndication(), keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), null, true);
                } else if (z) {
                    keyguardIndicationController.showBiometricMessage(str, zCanUnlockWithFingerprint ? keyguardIndicationController.mContext.getString(R.string.keyguard_suggest_fingerprint) : keyguardIndicationController.mContext.getString(R.string.keyguard_unlock), biometricSourceType, false);
                } else {
                    keyguardIndicationController.showBiometricMessage(str, null, biometricSourceType, false);
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            if (z || biometricSourceType != BiometricSourceType.FACE) {
                return;
            }
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.showTrustAgentErrorMessage(keyguardIndicationController.mTrustAgentErrorMessage);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onForceIsDismissibleChanged(boolean z) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mForceIsDismissible = z;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onLockedOutStateChanged(BiometricSourceType biometricSourceType) {
            SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor;
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardIndicationController.mKeyguardUpdateMonitor;
            if (biometricSourceType == BiometricSourceType.FACE && ((systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor) == null || !((Boolean) systemUIDeviceEntryFaceAuthInteractor.isLockedOut.getValue()).booleanValue())) {
                keyguardIndicationController.mFaceLockedOutThisAuthSession = false;
            } else if (biometricSourceType == BiometricSourceType.FINGERPRINT) {
                keyguardIndicationController.mPersistentUnlockMessage = keyguardUpdateMonitor.isFingerprintLockedOut() ? keyguardIndicationController.mContext.getString(R.string.keyguard_unlock) : "";
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshBatteryInfo(BatteryStatus batteryStatus) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            KeyguardLogger keyguardLogger = keyguardIndicationController.mKeyguardLogger;
            int i = batteryStatus.status;
            int i2 = batteryStatus.maxChargingWattage;
            int i3 = batteryStatus.level;
            int i4 = 2;
            boolean z = i == 2 || i == 5 || i3 >= 100;
            boolean z2 = keyguardIndicationController.mPowerPluggedIn;
            int i5 = batteryStatus.plugged;
            keyguardIndicationController.mPowerPluggedInWired = (i5 == 1 || i5 == 2) && z;
            keyguardIndicationController.mPowerPluggedInWireless = i5 == 4 && z;
            keyguardIndicationController.mPowerPluggedInDock = i5 == 8 && z;
            keyguardIndicationController.mPowerPluggedIn = batteryStatus.isPluggedIn() && z;
            keyguardIndicationController.mPowerCharged = batteryStatus.status == 5 || i3 >= 100;
            keyguardIndicationController.mChargingWattage = i2;
            Context context = keyguardIndicationController.mContext;
            int integer = context.getResources().getInteger(R.integer.config_chargingSlowlyThreshold);
            Resources resources = context.getResources();
            if (BatteryUtils.sChargingStringV2Enabled == null) {
                BatteryUtils.sChargingStringV2Enabled = Boolean.valueOf(SystemProperties.getBoolean("charging_string.apply_v2", false));
            }
            keyguardIndicationController.mChargingSpeed = i2 <= 0 ? -1 : i2 < integer ? 0 : i2 > resources.getInteger(BatteryUtils.sChargingStringV2Enabled.booleanValue() ? R.integer.config_chargingFastThreshold_v2 : R.integer.config_chargingFastThreshold) ? 2 : 1;
            int i6 = batteryStatus.chargingStatus;
            keyguardIndicationController.mChargingStatus = i6;
            keyguardIndicationController.mBatteryLevel = i3;
            keyguardIndicationController.mBatteryPresent = batteryStatus.present;
            boolean z3 = i6 == 4;
            keyguardIndicationController.mBatteryDefender = z3;
            keyguardIndicationController.mBatteryDead = batteryStatus.health == 4;
            keyguardIndicationController.mEnableBatteryDefender = z3 && batteryStatus.isPluggedIn();
            keyguardIndicationController.mIncompatibleCharger = ((Boolean) batteryStatus.incompatibleCharger.orElse(Boolean.FALSE)).booleanValue();
            try {
                keyguardIndicationController.mChargingTimeRemaining = keyguardIndicationController.mPowerPluggedIn ? keyguardIndicationController.mBatteryInfo.computeChargeTimeRemaining() : -1L;
            } catch (RemoteException e) {
                keyguardLogger.buffer.log("KeyguardIndication", LogLevel.ERROR, "Error calling IBatteryStats", e);
                keyguardIndicationController.mChargingTimeRemaining = -1L;
            }
            boolean z4 = keyguardIndicationController.mPowerPluggedIn;
            int i7 = keyguardIndicationController.mBatteryLevel;
            boolean z5 = keyguardIndicationController.mBatteryDefender;
            LogBuffer logBuffer = keyguardLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(i4), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = z;
            logMessageImpl.bool2 = z4;
            logMessageImpl.bool3 = z5;
            logMessageImpl.int1 = i7;
            logBuffer.commit(logMessageObtain);
            keyguardIndicationController.updateDeviceEntryIndication(!z2 && keyguardIndicationController.mPowerPluggedInWired);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRequireUnlockForNfc() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mTransientIndication = keyguardIndicationController.mContext.getString(R.string.require_unlock_for_nfc);
            AlarmTimeout alarmTimeout = keyguardIndicationController.mHideTransientMessageHandler;
            alarmTimeout.schedule(2, 4100L);
            keyguardIndicationController.updateTransient();
            alarmTimeout.schedule(2, 4100L);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustAgentErrorMessage(CharSequence charSequence) {
            this.this$0.showTrustAgentErrorMessage(charSequence);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustChanged(int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.getCurrentUser() == i) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            keyguardIndicationController.mTrustGrantedIndication = str;
            keyguardIndicationController.updateDeviceEntryIndication(false);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            KeyguardIndicationController keyguardIndicationController = this.this$0;
            if (keyguardIndicationController.mVisible) {
                keyguardIndicationController.updateDeviceEntryIndication(false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r7v24, types: [android.os.Handler, com.android.systemui.statusbar.KeyguardIndicationController$2] */
    public KeyguardIndicationController(Context context, Looper looper, WakeLock.Builder builder, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, DockManager dockManager, BroadcastDispatcher broadcastDispatcher, DevicePolicyManager devicePolicyManager, IBatteryStats iBatteryStats, UserManager userManager, DelayableExecutor delayableExecutor, DelayableExecutor delayableExecutor2, FalsingManager falsingManager, AuthController authController, LockPatternUtils lockPatternUtils, ScreenLifecycle screenLifecycle, KeyguardBypassController keyguardBypassController, AccessibilityManager accessibilityManager, FaceHelpMessageDeferralFactory faceHelpMessageDeferralFactory, KeyguardLogger keyguardLogger, AlternateBouncerInteractor alternateBouncerInteractor, AlarmManager alarmManager, UserTracker userTracker, BouncerMessageInteractor bouncerMessageInteractor, IndicationHelper indicationHelper, DeviceEntryBiometricSettingsInteractor deviceEntryBiometricSettingsInteractor, BiometricMessageInteractor biometricMessageInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, UserLogoutInteractor userLogoutInteractor, Lazy lazy) {
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda0 = new KeyguardIndicationController$$ExternalSyntheticLambda0(0);
        keyguardIndicationController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCoExAcquisitionMsgIdsToShowCallback = keyguardIndicationController$$ExternalSyntheticLambda0;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda02 = new KeyguardIndicationController$$ExternalSyntheticLambda0(1);
        keyguardIndicationController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsFingerprintEngagedCallback = keyguardIndicationController$$ExternalSyntheticLambda02;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda03 = new KeyguardIndicationController$$ExternalSyntheticLambda0(2);
        keyguardIndicationController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsLogoutEnabledCallback = keyguardIndicationController$$ExternalSyntheticLambda03;
        KeyguardIndicationController$$ExternalSyntheticLambda0 keyguardIndicationController$$ExternalSyntheticLambda04 = new KeyguardIndicationController$$ExternalSyntheticLambda0(3);
        keyguardIndicationController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDeviceEntryBiometricSettingsInteractorCallback = keyguardIndicationController$$ExternalSyntheticLambda04;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass1;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass5;
        this.mContext = context;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mKeyguardStateController = keyguardStateController;
        this.mStatusBarStateController = statusBarStateController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mDockManager = dockManager;
        builder.mTag = "Doze:KeyguardIndication";
        this.mWakeLock = new SettableWakeLock(builder.build(), "KeyguardIndication");
        this.mBatteryInfo = iBatteryStats;
        this.mUserManager = userManager;
        this.mExecutor = delayableExecutor;
        this.mBackgroundExecutor = delayableExecutor2;
        this.mLockPatternUtils = lockPatternUtils;
        this.mAuthController = authController;
        this.mFalsingManager = falsingManager;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mAccessibilityManager = accessibilityManager;
        this.mScreenLifecycle = screenLifecycle;
        this.mKeyguardLogger = keyguardLogger;
        screenLifecycle.mObservers.add(anonymousClass1);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mUserTracker = userTracker;
        this.mBouncerMessageInteractor = bouncerMessageInteractor;
        this.mIndicationHelper = indicationHelper;
        this.mDeviceEntryBiometricSettingsInteractor = deviceEntryBiometricSettingsInteractor;
        this.mBiometricMessageInteractor = biometricMessageInteractor;
        this.mDeviceEntryFingerprintAuthInteractor = deviceEntryFingerprintAuthInteractor;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mUserLogoutInteractor = userLogoutInteractor;
        this.mSecureLockDeviceInteractor = lazy;
        this.mFaceAcquiredMessageDeferral = faceHelpMessageDeferralFactory.create();
        ?? r7 = new Handler(looper) { // from class: com.android.systemui.statusbar.KeyguardIndicationController.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                KeyguardIndicationController keyguardIndicationController = KeyguardIndicationController.this;
                if (i == 1) {
                    keyguardIndicationController.showActionToUnlock();
                } else if (i == 2) {
                    keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn = null;
                }
            }
        };
        this.mHandler = r7;
        KeyguardIndicationController$$ExternalSyntheticLambda4 keyguardIndicationController$$ExternalSyntheticLambda4 = new KeyguardIndicationController$$ExternalSyntheticLambda4(0);
        keyguardIndicationController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideTransientMessageHandler = new AlarmTimeout(alarmManager, keyguardIndicationController$$ExternalSyntheticLambda4, "KeyguardIndication", r7);
        KeyguardIndicationController$$ExternalSyntheticLambda4 keyguardIndicationController$$ExternalSyntheticLambda42 = new KeyguardIndicationController$$ExternalSyntheticLambda4(1);
        keyguardIndicationController$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHideBiometricMessageHandler = new AlarmTimeout(alarmManager, keyguardIndicationController$$ExternalSyntheticLambda42, "KeyguardIndication", r7);
    }

    public final boolean canUnlockWithFingerprint() {
        int currentUser = getCurrentUser();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (!keyguardUpdateMonitor.isUnlockWithFingerprintPossible(currentUser)) {
            return false;
        }
        keyguardUpdateMonitor.getClass();
        return keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(BiometricSourceType.FINGERPRINT);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String computePowerChargingStringIndication() {
        /*
            r8 = this;
            boolean r0 = r8.mPowerCharged
            if (r0 == 0) goto L12
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            r0 = 2131953077(0x7f1305b5, float:1.9542615E38)
            java.lang.String r8 = r8.getString(r0)
            return r8
        L12:
            java.text.NumberFormat r0 = java.text.NumberFormat.getPercentInstance()
            int r1 = r8.mBatteryLevel
            float r1 = (float) r1
            r2 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r2
            double r1 = (double) r1
            java.lang.String r0 = r0.format(r1)
            boolean r1 = r8.mBatteryDead
            r2 = 2131953109(0x7f1305d5, float:1.954268E38)
            if (r1 == 0) goto L37
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        L37:
            long r3 = r8.mChargingTimeRemaining
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 <= 0) goto L41
            r1 = 1
            goto L42
        L41:
            r1 = 0
        L42:
            boolean r5 = r8.mPowerPluggedInWired
            r6 = 2131953099(0x7f1305cb, float:1.954266E38)
            if (r5 == 0) goto L68
            int r5 = r8.mChargingSpeed
            if (r5 == 0) goto L5e
            r7 = 2
            if (r5 == r7) goto L54
            if (r1 == 0) goto L87
        L52:
            r2 = r6
            goto L87
        L54:
            if (r1 == 0) goto L5a
            r2 = 2131953101(0x7f1305cd, float:1.9542663E38)
            goto L87
        L5a:
            r2 = 2131953110(0x7f1305d6, float:1.9542682E38)
            goto L87
        L5e:
            if (r1 == 0) goto L64
            r2 = 2131953102(0x7f1305ce, float:1.9542666E38)
            goto L87
        L64:
            r2 = 2131953112(0x7f1305d8, float:1.9542686E38)
            goto L87
        L68:
            boolean r5 = r8.mPowerPluggedInWireless
            if (r5 == 0) goto L76
            if (r1 == 0) goto L72
            r2 = 2131953103(0x7f1305cf, float:1.9542668E38)
            goto L87
        L72:
            r2 = 2131953115(0x7f1305db, float:1.9542692E38)
            goto L87
        L76:
            boolean r5 = r8.mPowerPluggedInDock
            if (r5 == 0) goto L84
            if (r1 == 0) goto L80
            r2 = 2131953100(0x7f1305cc, float:1.9542661E38)
            goto L87
        L80:
            r2 = 2131953113(0x7f1305d9, float:1.9542688E38)
            goto L87
        L84:
            if (r1 == 0) goto L87
            goto L52
        L87:
            if (r1 == 0) goto L9e
            android.content.Context r1 = r8.mContext
            java.lang.String r1 = android.text.format.Formatter.formatShortElapsedTimeRoundingUpToMinutes(r1, r3)
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        L9e:
            android.content.Context r8 = r8.mContext
            android.content.res.Resources r8 = r8.getResources()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r8 = r8.getString(r2, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.KeyguardIndicationController.computePowerChargingStringIndication():java.lang.String");
    }

    public final String computePowerIndication() {
        if (this.mBatteryDefender) {
            return this.mContext.getResources().getString(R.string.keyguard_plugged_in_charging_limited, NumberFormat.getPercentInstance().format(this.mBatteryLevel / 100.0f));
        }
        if (!this.mPowerPluggedIn || !this.mIncompatibleCharger) {
            return computePowerChargingStringIndication();
        }
        return this.mContext.getResources().getString(R.string.keyguard_plugged_in_incompatible_charger, NumberFormat.getPercentInstance().format(this.mBatteryLevel / 100.0f));
    }

    public final int getCurrentUser() {
        return ((UserTrackerImpl) this.mUserTracker).getUserId();
    }

    public String getTrustGrantedIndication() {
        CharSequence charSequence = this.mTrustGrantedIndication;
        return charSequence == null ? this.mContext.getString(R.string.keyguard_indication_trust_unlocked) : ((String) charSequence).toString();
    }

    public final void hideBiometricMessage() {
        if (this.mBiometricMessage == null && this.mBiometricMessageFollowUp == null) {
            return;
        }
        this.mBiometricMessage = null;
        this.mBiometricMessageFollowUp = null;
        this.mBiometricMessageSource = null;
        this.mHideBiometricMessageHandler.cancel();
        updateBiometricMessage();
    }

    public final void init() {
        if (this.mInited) {
            return;
        }
        this.mInited = true;
        this.mDockManager.getClass();
        if (this.mUpdateMonitorCallback == null) {
            BaseKeyguardCallback baseKeyguardCallback = new BaseKeyguardCallback();
            baseKeyguardCallback.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateMonitorCallback = baseKeyguardCallback;
        }
        this.mKeyguardUpdateMonitor.registerCallback(this.mUpdateMonitorCallback);
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        AnonymousClass4 anonymousClass4 = this.mStatusBarStateListener;
        statusBarStateController.addCallback(anonymousClass4);
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardStateCallback);
        anonymousClass4.onDozingChanged(statusBarStateController.isDozing());
    }

    /* JADX WARN: Type inference failed for: r4v17, types: [com.android.systemui.statusbar.KeyguardIndicationController$3] */
    public final void setIndicationArea(ViewGroup viewGroup) {
        this.mIndicationArea = viewGroup;
        this.mTopIndicationView = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text);
        this.mLockScreenIndicationView = (KeyguardIndicationTextView) viewGroup.findViewById(R.id.keyguard_indication_text_bottom);
        this.mInitialTextColorState = ColorStateList.valueOf(Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, this.mContext));
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
        if (keyguardIndicationRotateTextViewController != null) {
            keyguardIndicationRotateTextViewController.mView.removeOnAttachStateChangeListener(keyguardIndicationRotateTextViewController.mOnAttachStateListener);
            keyguardIndicationRotateTextViewController.onViewDetached();
        }
        KeyguardIndicationTextView keyguardIndicationTextView = this.mLockScreenIndicationView;
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController2 = new KeyguardIndicationRotateTextViewController(keyguardIndicationTextView);
        keyguardIndicationRotateTextViewController2.mIndicationMessages = new HashMap();
        keyguardIndicationRotateTextViewController2.mIndicationQueue = new ArrayList();
        keyguardIndicationRotateTextViewController2.mCurrIndicationType = -1;
        KeyguardIndicationRotateTextViewController.AnonymousClass1 anonymousClass1 = new KeyguardIndicationRotateTextViewController.AnonymousClass1();
        anonymousClass1.this$0 = keyguardIndicationRotateTextViewController2;
        VarHandle.storeStoreFence();
        keyguardIndicationRotateTextViewController2.mStatusBarStateListener = anonymousClass1;
        keyguardIndicationRotateTextViewController2.mMaxAlpha = keyguardIndicationTextView.getAlpha();
        keyguardIndicationRotateTextViewController2.mExecutor = this.mExecutor;
        keyguardIndicationRotateTextViewController2.mInitialTextColorState = keyguardIndicationTextView.getTextColors();
        keyguardIndicationRotateTextViewController2.mStatusBarStateController = this.mStatusBarStateController;
        keyguardIndicationRotateTextViewController2.mLogger = this.mKeyguardLogger;
        keyguardIndicationRotateTextViewController2.init();
        VarHandle.storeStoreFence();
        this.mRotateTextViewController = keyguardIndicationRotateTextViewController2;
        updateDeviceEntryIndication(false);
        KeyguardIndicationController$$ExternalSyntheticLambda6 keyguardIndicationController$$ExternalSyntheticLambda6 = new KeyguardIndicationController$$ExternalSyntheticLambda6(0);
        keyguardIndicationController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrganizationOwnedDevice = ((Boolean) DejankUtils.whitelistIpcs(keyguardIndicationController$$ExternalSyntheticLambda6)).booleanValue();
        updateDeviceEntryIndication(false);
        if (this.mBroadcastReceiver == null) {
            this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.KeyguardIndicationController.3
                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    KeyguardIndicationController keyguardIndicationController = KeyguardIndicationController.this;
                    KeyguardIndicationController$$ExternalSyntheticLambda6 keyguardIndicationController$$ExternalSyntheticLambda62 = new KeyguardIndicationController$$ExternalSyntheticLambda6(0);
                    keyguardIndicationController$$ExternalSyntheticLambda62.f$0 = keyguardIndicationController;
                    VarHandle.storeStoreFence();
                    keyguardIndicationController.mOrganizationOwnedDevice = ((Boolean) DejankUtils.whitelistIpcs(keyguardIndicationController$$ExternalSyntheticLambda62)).booleanValue();
                    keyguardIndicationController.updateDeviceEntryIndication(false);
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED");
            intentFilter.addAction("android.intent.action.USER_REMOVED");
            this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter);
        }
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mBiometricMessageInteractor.coExFaceAcquisitionMsgIdsToShow, this.mCoExAcquisitionMsgIdsToShowCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mDeviceEntryFingerprintAuthInteractor.isEngaged, this.mIsFingerprintEngagedCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mUserLogoutInteractor.isLogoutEnabled, this.mIsLogoutEnabledCallback);
        JavaAdapterKt.collectFlow(this.mIndicationArea, this.mDeviceEntryBiometricSettingsInteractor.authenticationFlags, this.mDeviceEntryBiometricSettingsInteractorCallback);
    }

    public void setPowerPluggedIn(boolean z) {
        this.mPowerPluggedIn = z;
    }

    public final void showActionToUnlock() {
        boolean z = this.mDozing;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (!z || keyguardUpdateMonitor.getUserCanSkipBouncer(getCurrentUser())) {
            if (this.mStatusBarKeyguardViewManager.isBouncerShowing()) {
                if (this.mAlternateBouncerInteractor.isVisibleState() || !keyguardUpdateMonitor.isFaceEnabledAndEnrolled() || keyguardUpdateMonitor.getIsFaceAuthenticated()) {
                    return;
                }
                this.mStatusBarKeyguardViewManager.setKeyguardMessage((this.mAccessibilityManager.isEnabled() || this.mAccessibilityManager.isTouchExplorationEnabled()) ? this.mContext.getString(R.string.accesssibility_keyguard_retry) : this.mContext.getString(R.string.keyguard_retry), this.mInitialTextColorState);
                return;
            }
            if (!keyguardUpdateMonitor.getUserCanSkipBouncer(getCurrentUser())) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_unlock), null, null, false);
                return;
            }
            boolean isFaceAuthenticated = keyguardUpdateMonitor.getIsFaceAuthenticated();
            boolean zIsUdfpsSupported = keyguardUpdateMonitor.mAuthController.isUdfpsSupported();
            boolean z2 = this.mAccessibilityManager.isEnabled() || this.mAccessibilityManager.isTouchExplorationEnabled();
            if (zIsUdfpsSupported && isFaceAuthenticated) {
                if (z2) {
                    showBiometricMessage(this.mContext.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock), BiometricSourceType.FACE, true);
                    return;
                } else {
                    showBiometricMessage(this.mContext.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock_press), BiometricSourceType.FACE, true);
                    return;
                }
            }
            if (isFaceAuthenticated) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_face_successful_unlock), this.mContext.getString(R.string.keyguard_unlock), BiometricSourceType.FACE, true);
                return;
            }
            if (!zIsUdfpsSupported) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_unlock), null, null, true);
            } else if (z2) {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_unlock), null, null, true);
            } else {
                showBiometricMessage(this.mContext.getString(R.string.keyguard_unlock_press), null, null, true);
            }
        }
    }

    public final void showBiometricMessage(CharSequence charSequence, CharSequence charSequence2, BiometricSourceType biometricSourceType, boolean z) {
        if (TextUtils.equals(charSequence, this.mBiometricMessage) && biometricSourceType == this.mBiometricMessageSource && TextUtils.equals(charSequence2, this.mBiometricMessageFollowUp)) {
            return;
        }
        if (!z && this.mBiometricMessageSource == BiometricSourceType.FINGERPRINT && biometricSourceType == BiometricSourceType.FACE) {
            LogBuffer logBuffer = this.mKeyguardLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("KeyguardIndication", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(3), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = charSequence.toString();
            logMessageImpl.str2 = charSequence2 != null ? charSequence2.toString() : null;
            logBuffer.commit(logMessageObtain);
            return;
        }
        if (this.mBiometricMessageSource == null || biometricSourceType != null) {
            this.mBiometricMessage = charSequence;
            this.mBiometricMessageFollowUp = charSequence2;
            this.mBiometricMessageSource = biometricSourceType;
        } else {
            this.mBiometricMessageFollowUp = charSequence;
        }
        removeMessages(1);
        this.mHideBiometricMessageHandler.schedule(2, (TextUtils.isEmpty(this.mBiometricMessage) || TextUtils.isEmpty(this.mBiometricMessageFollowUp)) ? 4100L : 5200L);
        updateBiometricMessage();
    }

    public final void showErrorMessageNowOrLater(String str, String str2, BiometricSourceType biometricSourceType) {
        if (this.mStatusBarKeyguardViewManager.isBouncerShowing()) {
            this.mStatusBarKeyguardViewManager.setKeyguardMessage(str, this.mInitialTextColorState);
        } else if (this.mScreenLifecycle.mScreenState == 2) {
            showBiometricMessage(str, str2, biometricSourceType, false);
        } else {
            this.mBiometricErrorMessageToShowOnScreenOn = new Pair(str, biometricSourceType);
        }
    }

    public final void showTransientIndication(int i) {
        this.mTransientIndication = this.mContext.getResources().getString(i);
        this.mHideTransientMessageHandler.schedule(2, 4100L);
        updateTransient();
    }

    public final void showTrustAgentErrorMessage(CharSequence charSequence) {
        if (charSequence == null) {
            this.mTrustAgentErrorMessage = null;
            return;
        }
        boolean zBooleanValue = ((Boolean) this.mDeviceEntryFingerprintAuthInteractor.isEngaged.$$delegate_0.getValue()).booleanValue();
        boolean zIsAuthRunning = this.mDeviceEntryFaceAuthInteractor.isAuthRunning();
        if (!zBooleanValue && !zIsAuthRunning) {
            this.mTrustAgentErrorMessage = null;
            showBiometricMessage(charSequence, null, null, false);
            return;
        }
        LogBuffer logBuffer = this.mKeyguardLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardLog", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = charSequence.toString();
        logMessageImpl.bool1 = zBooleanValue;
        logMessageImpl.bool2 = zIsAuthRunning;
        logBuffer.commit(logMessageObtain);
        this.mTrustAgentErrorMessage = charSequence;
    }

    public final void updateBiometricMessage() {
        if (this.mDozing) {
            updateDeviceEntryIndication(false);
            return;
        }
        if (TextUtils.isEmpty(this.mBiometricMessage)) {
            this.mRotateTextViewController.hideIndication(11);
        } else {
            KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
            CharSequence charSequence = this.mBiometricMessage;
            ColorStateList colorStateList = this.mInitialTextColorState;
            if (TextUtils.isEmpty(charSequence)) {
                throw new IllegalStateException("message or icon must be set");
            }
            if (colorStateList == null) {
                throw new IllegalStateException("text color must be set");
            }
            KeyguardIndication keyguardIndication = new KeyguardIndication();
            keyguardIndication.mMessage = charSequence;
            keyguardIndication.mTextColor = colorStateList;
            keyguardIndication.mOnClickListener = null;
            keyguardIndication.mBackground = null;
            keyguardIndication.mMinVisibilityMillis = 2600L;
            keyguardIndication.mForceAccessibilityLiveRegionAssertive = true;
            VarHandle.storeStoreFence();
            keyguardIndicationRotateTextViewController.updateIndication(11, keyguardIndication, true);
        }
        if (TextUtils.isEmpty(this.mBiometricMessageFollowUp)) {
            this.mRotateTextViewController.hideIndication(12);
            return;
        }
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController2 = this.mRotateTextViewController;
        CharSequence charSequence2 = this.mBiometricMessageFollowUp;
        ColorStateList colorStateList2 = this.mInitialTextColorState;
        if (TextUtils.isEmpty(charSequence2)) {
            throw new IllegalStateException("message or icon must be set");
        }
        if (colorStateList2 == null) {
            throw new IllegalStateException("text color must be set");
        }
        KeyguardIndication keyguardIndication2 = new KeyguardIndication();
        keyguardIndication2.mMessage = charSequence2;
        keyguardIndication2.mTextColor = colorStateList2;
        keyguardIndication2.mOnClickListener = null;
        keyguardIndication2.mBackground = null;
        keyguardIndication2.mMinVisibilityMillis = 2600L;
        keyguardIndication2.mForceAccessibilityLiveRegionAssertive = false;
        VarHandle.storeStoreFence();
        keyguardIndicationRotateTextViewController2.updateIndication(12, keyguardIndication2, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDeviceEntryIndication(boolean r18) {
        /*
            Method dump skipped, instruction units count: 1159
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.KeyguardIndicationController.updateDeviceEntryIndication(boolean):void");
    }

    public final void updateTransient() {
        if (this.mDozing) {
            updateDeviceEntryIndication(false);
            return;
        }
        if (TextUtils.isEmpty(this.mTransientIndication)) {
            this.mRotateTextViewController.hideIndication(5);
            return;
        }
        KeyguardIndicationRotateTextViewController keyguardIndicationRotateTextViewController = this.mRotateTextViewController;
        CharSequence charSequence = this.mTransientIndication;
        ColorStateList colorStateList = keyguardIndicationRotateTextViewController.mInitialTextColorState;
        if (TextUtils.isEmpty(charSequence)) {
            throw new IllegalStateException("message or icon must be set");
        }
        if (colorStateList == null) {
            throw new IllegalStateException("text color must be set");
        }
        KeyguardIndication keyguardIndication = new KeyguardIndication();
        keyguardIndication.mMessage = charSequence;
        keyguardIndication.mTextColor = colorStateList;
        keyguardIndication.mOnClickListener = null;
        keyguardIndication.mBackground = null;
        keyguardIndication.mMinVisibilityMillis = 2600L;
        keyguardIndication.mForceAccessibilityLiveRegionAssertive = false;
        VarHandle.storeStoreFence();
        keyguardIndicationRotateTextViewController.updateIndication(5, keyguardIndication, true);
    }
}
