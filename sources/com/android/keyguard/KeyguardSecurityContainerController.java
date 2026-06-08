package com.android.keyguard;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.metrics.LogMaker;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.Slog;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.AdminSecondaryLockScreenController;
import com.android.keyguard.AdminSecondaryLockScreenController.AnonymousClass2;
import com.android.keyguard.KeyguardSecurityContainer;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.DejankUtils;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.biometrics.FaceAuthAccessibilityDelegate;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractorKt;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.Message;
import com.android.systemui.classifier.FalsingA11yDelegate;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.KeyguardViewMediator.OnHideAnimationFinished;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.user.domain.interactor.UserSwitcherInteractor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSecurityContainerController extends ViewController implements KeyguardSecurityView {
    public static final boolean DEBUG = KeyguardConstants.DEBUG;
    public final AdminSecondaryLockScreenController mAdminSecondaryLockScreenController;
    public final AudioManager mAudioManager;
    public final Executor mBgExecutor;
    public Job mBlurEnabledCollectionJob;
    public final Lazy mBouncerInteractor;
    public final BouncerMessageInteractor mBouncerMessageInteractor;
    public Runnable mCancelAction;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass5 mConfigurationListener;
    public KeyguardSecurityModel.SecurityMode mCurrentSecurityMode;
    public int mCurrentUser;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final DevicePolicyManager mDevicePolicyManager;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public ActivityStarter.OnDismissAction mDismissAction;
    public final FalsingA11yDelegate mFalsingA11yDelegate;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final FeatureFlags mFeatureFlags;
    public final GlobalSettings mGlobalSettings;
    final Gefingerpoken mGlobalTouchListener;
    public final Provider mJavaAdapter;
    public final AnonymousClass3 mKeyguardSecurityCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public int mLastOrientation;
    public final LockPatternUtils mLockPatternUtils;
    public final MetricsLogger mMetricsLogger;
    public final KeyguardSecurityContainerController$$ExternalSyntheticLambda4 mOnKeyListener;
    public final Lazy mPrimaryBouncerInteractor;
    public final Lazy mRootViewBlurInteractor;
    public final Lazy mSecureLockDeviceInteractor;
    public final KeyguardSecurityModel mSecurityModel;
    public final KeyguardSecurityViewFlipperController mSecurityViewFlipperController;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final AnonymousClass3 mSwipeListener;
    public final TelephonyManager mTelephonyManager;
    public int mTranslationY;
    public final UiEventLogger mUiEventLogger;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public final AnonymousClass1 mUserSwitchCallback;
    public final UserSwitcherController mUserSwitcherController;
    public final KeyguardViewMediator.AnonymousClass5 mViewMediatorCallback;
    public boolean mWillRunDismissFromKeyguard;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements UserSwitcherController.UserSwitchCallback {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.statusbar.policy.UserSwitcherController.UserSwitchCallback
        public final void onUserSwitched() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            int i = keyguardSecurityContainerController.mCurrentUser;
            SelectedUserInteractor selectedUserInteractor = keyguardSecurityContainerController.mSelectedUserInteractor;
            if (i == selectedUserInteractor.getSelectedUserId()) {
                return;
            }
            keyguardSecurityContainerController.mCurrentUser = selectedUserInteractor.getSelectedUserId();
            keyguardSecurityContainerController.showPrimarySecurityScreen();
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Gefingerpoken {
        public MotionEvent mTouchDown;
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (motionEvent.getActionMasked() != 0) {
                if (this.mTouchDown == null) {
                    return false;
                }
                if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
                    return false;
                }
                this.mTouchDown.recycle();
                this.mTouchDown = null;
                return false;
            }
            KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode;
            if (viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) {
                KeyguardSecurityContainer.SidedSecurityMode sidedSecurityMode = (KeyguardSecurityContainer.SidedSecurityMode) viewMode;
                if (sidedSecurityMode.isTouchOnTheOtherSideOfSecurity(motionEvent, sidedSecurityMode.isLeftAligned())) {
                    keyguardSecurityContainerController.mFalsingCollector.avoidGesture();
                }
            }
            MotionEvent motionEvent2 = this.mTouchDown;
            if (motionEvent2 != null) {
                motionEvent2.recycle();
                this.mTouchDown = null;
            }
            this.mTouchDown = MotionEvent.obtain(motionEvent);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements KeyguardSecurityCallback {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void dismiss(int i, KeyguardSecurityModel.SecurityMode securityMode) {
            dismiss(true, i, false, securityMode);
        }

        public void finish(int i) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            boolean zOnDismiss = false;
            keyguardSecurityContainerController.mWillRunDismissFromKeyguard = false;
            ActivityStarter.OnDismissAction onDismissAction = keyguardSecurityContainerController.mDismissAction;
            if (onDismissAction != null) {
                zOnDismiss = onDismissAction.onDismiss();
                keyguardSecurityContainerController.mWillRunDismissFromKeyguard = keyguardSecurityContainerController.mDismissAction.willRunAnimationOnKeyguard();
                keyguardSecurityContainerController.mDismissAction = null;
                keyguardSecurityContainerController.mCancelAction = null;
            }
            KeyguardViewMediator.AnonymousClass5 anonymousClass5 = keyguardSecurityContainerController.mViewMediatorCallback;
            if (anonymousClass5 != null) {
                if (!zOnDismiss) {
                    KeyguardViewMediator keyguardViewMediator = anonymousClass5.this$0;
                    if (i != keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId()) {
                        return;
                    }
                    Log.d("KeyguardViewMediator", "keyguardDone: " + i);
                    KeyguardViewMediator.m2317$$Nest$mtryKeyguardDone(keyguardViewMediator, i);
                    return;
                }
                anonymousClass5.getClass();
                ExifInterface$$ExternalSyntheticOutline0.m(i, "keyguardDonePending: ", "KeyguardViewMediator");
                KeyguardViewMediator keyguardViewMediator2 = anonymousClass5.this$0;
                if (i != keyguardViewMediator2.mSelectedUserInteractor.getSelectedUserId()) {
                    return;
                }
                Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardDonePending");
                keyguardViewMediator2.mKeyguardDonePendingForUser = i;
                keyguardViewMediator2.mHideAnimationRun = true;
                keyguardViewMediator2.mHideAnimationRunning = true;
                ((StatusBarKeyguardViewManager) keyguardViewMediator2.mKeyguardViewControllerLazy.get()).startPreHideAnimation(keyguardViewMediator2.new OnHideAnimationFinished(i));
                keyguardViewMediator2.mHandler.sendEmptyMessageDelayed(13, 3000L);
                Trace.endSection();
            }
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onAttemptLockoutStart(long j) {
            BouncerMessageInteractor bouncerMessageInteractor = this.this$0.mBouncerMessageInteractor;
            bouncerMessageInteractor.getClass();
            final BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 = new BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1();
            bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1.this$0 = bouncerMessageInteractor;
            VarHandle.storeStoreFence();
            final long j2 = j * ((long) 1000);
            bouncerMessageInteractor.countDownTimerUtil.getClass();
            new CountDownTimer(j2) { // from class: com.android.systemui.bouncer.domain.interactor.CountDownTimerUtil$startNewTimer$1
                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    BouncerMessageInteractor bouncerMessageInteractor2 = bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1.this$0;
                    bouncerMessageInteractor2.setMessage(bouncerMessageInteractor2.getDefaultMessage(), null);
                }

                @Override // android.os.CountDownTimer
                public final void onTick(long j3) {
                    BouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1 bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$12 = bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$1;
                    int iRoundToInt = MathKt.roundToInt(j3 / 1000.0d);
                    BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
                    BouncerMessageInteractor bouncerMessageInteractor2 = bouncerMessageInteractor$onPrimaryAuthLockedOut$callback$12.this$0;
                    AuthenticationMethodModel authModel = BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor2.getCurrentSecurityMode());
                    Integer numValueOf = Integer.valueOf(R.string.kg_too_many_failed_attempts_countdown);
                    BouncerMessageModel message = BouncerMessageInteractorKt.toMessage(Intrinsics.areEqual(authModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_primary_auth_locked_out_pattern)) : Intrinsics.areEqual(authModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_primary_auth_locked_out_password)) : Intrinsics.areEqual(authModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_primary_auth_locked_out_pin)) : BouncerMessageStrings.EmptyMessage);
                    Message message2 = message.message;
                    if (message2 != null) {
                        message2.formatterArgs = MapsKt.mutableMapOf(new Pair("count", Integer.valueOf(iRoundToInt)));
                    }
                    bouncerMessageInteractor2.setMessage(message, null);
                }
            }.start();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onCancelClicked() {
            ((StatusBarKeyguardViewManager) this.this$0.mViewMediatorCallback.this$0.mKeyguardViewControllerLazy.get()).getClass();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void onUserInput() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            BouncerMessageInteractor bouncerMessageInteractor = keyguardSecurityContainerController.mBouncerMessageInteractor;
            bouncerMessageInteractor.setMessage(bouncerMessageInteractor.getDefaultMessage(), null);
            keyguardSecurityContainerController.mDeviceEntryFaceAuthInteractor.onPrimaryBouncerUserInput();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void reportUnlockAttempt(int i, int i2, boolean z) {
            int i3;
            Pair pair;
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (i2 == 0 && !z) {
                BouncerMessageInteractor bouncerMessageInteractor = keyguardSecurityContainerController.mBouncerMessageInteractor;
                bouncerMessageInteractor.getClass();
                BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
                AuthenticationMethodModel authModel = BouncerMessageInteractorKt.toAuthModel(bouncerMessageInteractor.getCurrentSecurityMode());
                boolean zBooleanValue = ((Boolean) bouncerMessageInteractor.isFingerprintAuthCurrentlyAllowedOnBouncer.$$delegate_0.getValue()).booleanValue();
                boolean zIsSecureLockDeviceEnabled = bouncerMessageInteractor.isSecureLockDeviceEnabled();
                int i4 = R.string.kg_wrong_pin_try_again;
                AuthenticationMethodModel.Pin pin = AuthenticationMethodModel.Pin.INSTANCE;
                AuthenticationMethodModel.Password password = AuthenticationMethodModel.Password.INSTANCE;
                AuthenticationMethodModel.Pattern pattern = AuthenticationMethodModel.Pattern.INSTANCE;
                if (zIsSecureLockDeviceEnabled) {
                    if (Intrinsics.areEqual(authModel, pattern)) {
                        i4 = R.string.kg_wrong_pattern_try_again;
                    } else if (Intrinsics.areEqual(authModel, password)) {
                        i4 = R.string.kg_wrong_password_try_again;
                    } else if (!Intrinsics.areEqual(authModel, pin)) {
                        i4 = 0;
                    }
                    pair = new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), Integer.valueOf(i4));
                } else {
                    int i5 = zBooleanValue ? R.string.kg_wrong_input_try_fp_suggestion : 0;
                    pair = Intrinsics.areEqual(authModel, pattern) ? new Pair(Integer.valueOf(R.string.kg_wrong_pattern_try_again), Integer.valueOf(i5)) : Intrinsics.areEqual(authModel, password) ? new Pair(Integer.valueOf(R.string.kg_wrong_password_try_again), Integer.valueOf(i5)) : Intrinsics.areEqual(authModel, pin) ? new Pair(Integer.valueOf(R.string.kg_wrong_pin_try_again), Integer.valueOf(i5)) : BouncerMessageStrings.EmptyMessage;
                }
                bouncerMessageInteractor.setMessage(BouncerMessageInteractorKt.toMessage(pair), null);
            }
            KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mViewMode;
            int i6 = viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode ? ((viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) && ((KeyguardSecurityContainer.SidedSecurityMode) viewMode).isLeftAligned()) ? 1 : 2 : 0;
            if (z) {
                SysUiStatsLog.write(64, 2, i6);
                keyguardSecurityContainerController.mLockPatternUtils.reportSuccessfulPasswordAttempt(i);
                ThreadUtils.postOnBackgroundThread(new KeyguardSecurityContainerController$3$$ExternalSyntheticLambda0());
            } else {
                SysUiStatsLog.write(64, 1, i6);
                int currentFailedPasswordAttempts = keyguardSecurityContainerController.mLockPatternUtils.getCurrentFailedPasswordAttempts(i) + 1;
                if (KeyguardSecurityContainerController.DEBUG) {
                    ExifInterface$$ExternalSyntheticOutline0.m(currentFailedPasswordAttempts, "reportFailedPatternAttempt: #", "KeyguardSecurityView");
                }
                int maximumFailedPasswordsForWipe = keyguardSecurityContainerController.mDevicePolicyManager.getMaximumFailedPasswordsForWipe(null, i);
                int i7 = maximumFailedPasswordsForWipe > 0 ? maximumFailedPasswordsForWipe - currentFailedPasswordAttempts : Integer.MAX_VALUE;
                if (i7 < 5) {
                    i3 = i;
                    keyguardSecurityContainerController.showMessageForFailedUnlockAttempt(i3, keyguardSecurityContainerController.mDevicePolicyManager.getProfileWithMinimumFailedPasswordsForWipe(i), Integer.valueOf(keyguardSecurityContainerController.mSelectedUserInteractor.repository.mainUserId), i7, currentFailedPasswordAttempts);
                } else {
                    i3 = i;
                }
                keyguardSecurityContainerController.mLockPatternUtils.reportFailedPasswordAttempt(i3);
                if (i2 > 0) {
                    keyguardSecurityContainerController.mLockPatternUtils.reportPasswordLockout(i2, i3);
                }
            }
            keyguardSecurityContainerController.mMetricsLogger.write(new LogMaker(197).setType(z ? 10 : 11));
            keyguardSecurityContainerController.mUiEventLogger.log(z ? KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_PASSWORD_SUCCESS : KeyguardSecurityContainer.BouncerUiEvent.BOUNCER_PASSWORD_FAILURE, keyguardSecurityContainerController.mSessionTracker.getSessionId(1));
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void reset() {
            this.this$0.mViewMediatorCallback.this$0.resetStateLocked(true);
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void showCurrentSecurityScreen() {
            this.this$0.showPrimarySecurityScreen();
        }

        @Override // com.android.keyguard.KeyguardSecurityCallback
        public void userActivity() {
            this.this$0.mViewMediatorCallback.this$0.userActivity();
        }

        /* JADX WARN: Removed duplicated region for block: B:52:0x00f2  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x01ab  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01c2  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x01d0  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean dismiss(boolean r17, int r18, boolean r19, com.android.keyguard.KeyguardSecurityModel.SecurityMode r20) {
            /*
                Method dump skipped, instruction units count: 470
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainerController.AnonymousClass3.dismiss(boolean, int, boolean, com.android.keyguard.KeyguardSecurityModel$SecurityMode):boolean");
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.configureMode();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            ((KeyguardSecurityContainer) this.this$0.mView).mViewMode.onDensityOrFontScaleChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onOrientationChanged(int i) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (((FeatureFlagsClassicDebug) keyguardSecurityContainerController.mFeatureFlags).isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE) && keyguardSecurityContainerController.mView.getResources().getBoolean(R.bool.update_bouncer_constraints)) {
                boolean z = i == 2;
                KeyguardInputView securityView = ((KeyguardSecurityViewFlipper) keyguardSecurityContainerController.mSecurityViewFlipperController.mView).getSecurityView();
                if (securityView != null) {
                    securityView.updateConstraints(z);
                }
            }
            if (i == 1) {
                View view = keyguardSecurityContainerController.mView;
                if (((KeyguardSecurityContainer) view).mIsAppearAnimationDelayed) {
                    ((KeyguardSecurityContainer) view).setAlpha(1.0f);
                    keyguardSecurityContainerController.appear();
                    ((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).mIsAppearAnimationDelayed = false;
                }
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.this$0.mView;
            keyguardSecurityContainer.mViewMode.reloadColors();
            keyguardSecurityContainer.reloadBackgroundColor();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.this$0.mView;
            keyguardSecurityContainer.mViewMode.reloadColors();
            keyguardSecurityContainer.reloadBackgroundColor();
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDevicePolicyManagerStateChanged() {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            Lazy lazy = keyguardSecurityContainerController.mSecureLockDeviceInteractor;
            if (((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isSecureLockDeviceEnabled.$$delegate_0.getValue()).booleanValue() || ((Boolean) ((SecureLockDeviceInteractor) lazy.get()).isAuthenticatedButPendingDismissal.$$delegate_0.getValue()).booleanValue()) {
                Log.d("KeyguardSecurityView", "Secure lock device is enabled or keyguard dismissal from secure lock device is pending, do not reshow security screen.");
            } else {
                keyguardSecurityContainerController.showPrimarySecurityScreen();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustGrantedForCurrentUser(boolean z, TrustGrantFlags trustGrantFlags, String str) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            if (z) {
                if (!((KeyguardSecurityContainer) keyguardSecurityContainerController.mView).isVisibleToUser()) {
                    Log.i("KeyguardSecurityView", "TrustAgent dismissed Keyguard.");
                }
                keyguardSecurityContainerController.mKeyguardSecurityCallback.dismiss(false, keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId(), false, KeyguardSecurityModel.SecurityMode.Invalid);
            } else {
                if ((trustGrantFlags.mFlags & 1) == 0 && !trustGrantFlags.dismissKeyguardRequested()) {
                    return;
                }
                KeyguardViewMediator keyguardViewMediator = keyguardSecurityContainerController.mViewMediatorCallback.this$0;
                keyguardViewMediator.playSound(keyguardViewMediator.mTrustedSoundId);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardSecurityContainerController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ KeyguardSecurityContainerController this$0;

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ((KeyguardSecurityContainer) this.this$0.mView).getViewTreeObserver().removeOnPreDrawListener(this);
            KeyguardSecurityContainerController keyguardSecurityContainerController = this.this$0;
            KeyguardSecurityModel.SecurityMode securityMode = keyguardSecurityContainerController.mCurrentSecurityMode;
            if (securityMode == KeyguardSecurityModel.SecurityMode.None) {
                return true;
            }
            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
            keyguardSecurityContainer.setTranslationY(0.0f);
            keyguardSecurityContainer.updateChildren(1.0f, 0);
            keyguardSecurityContainer.mViewMode.startAppearAnimation(securityMode);
            keyguardSecurityContainerController.getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(4));
            return true;
        }
    }

    public KeyguardSecurityContainerController(KeyguardSecurityContainer keyguardSecurityContainer, AdminSecondaryLockScreenController.Factory factory, LockPatternUtils lockPatternUtils, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel keyguardSecurityModel, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, KeyguardStateController keyguardStateController, KeyguardSecurityViewFlipperController keyguardSecurityViewFlipperController, ConfigurationController configurationController, FalsingCollector falsingCollector, FalsingManager falsingManager, UserSwitcherController userSwitcherController, FeatureFlags featureFlags, GlobalSettings globalSettings, SessionTracker sessionTracker, FalsingA11yDelegate falsingA11yDelegate, TelephonyManager telephonyManager, KeyguardViewMediator.AnonymousClass5 anonymousClass5, AudioManager audioManager, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, BouncerMessageInteractor bouncerMessageInteractor, Provider provider, SelectedUserInteractor selectedUserInteractor, DeviceProvisionedController deviceProvisionedController, FaceAuthAccessibilityDelegate faceAuthAccessibilityDelegate, DevicePolicyManager devicePolicyManager, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, Lazy lazy, Executor executor, Provider provider2, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        super(keyguardSecurityContainer);
        KeyguardSecurityContainerController$$ExternalSyntheticLambda4 keyguardSecurityContainerController$$ExternalSyntheticLambda4 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda4();
        keyguardSecurityContainerController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnKeyListener = keyguardSecurityContainerController$$ExternalSyntheticLambda4;
        this.mCurrentSecurityMode = KeyguardSecurityModel.SecurityMode.Invalid;
        this.mCurrentUser = -10000;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSwitchCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mGlobalTouchListener = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardSecurityCallback = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSwipeListener = anonymousClass32;
        AnonymousClass5 anonymousClass52 = new AnonymousClass5();
        anonymousClass52.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass52;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass6;
        this.mRootViewBlurInteractor = lazy2;
        keyguardSecurityContainer.setAccessibilityDelegate(faceAuthAccessibilityDelegate);
        this.mLockPatternUtils = lockPatternUtils;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mSecurityModel = keyguardSecurityModel;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mKeyguardStateController = keyguardStateController;
        this.mSecurityViewFlipperController = keyguardSecurityViewFlipperController;
        Context context = factory.mContext;
        KeyguardSecurityContainer keyguardSecurityContainer2 = factory.mParent;
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = factory.mUpdateMonitor;
        Handler handler = factory.mHandler;
        SelectedUserInteractor selectedUserInteractor2 = factory.mSelectedUserInteractor;
        AdminSecondaryLockScreenController adminSecondaryLockScreenController = new AdminSecondaryLockScreenController();
        AdminSecondaryLockScreenController.AnonymousClass1 anonymousClass12 = new AdminSecondaryLockScreenController.AnonymousClass1();
        anonymousClass12.this$0 = adminSecondaryLockScreenController;
        VarHandle.storeStoreFence();
        adminSecondaryLockScreenController.mConnection = anonymousClass12;
        AdminSecondaryLockScreenController$$ExternalSyntheticLambda0 adminSecondaryLockScreenController$$ExternalSyntheticLambda0 = new AdminSecondaryLockScreenController$$ExternalSyntheticLambda0();
        adminSecondaryLockScreenController$$ExternalSyntheticLambda0.f$0 = adminSecondaryLockScreenController;
        VarHandle.storeStoreFence();
        adminSecondaryLockScreenController.mKeyguardClientDeathRecipient = adminSecondaryLockScreenController$$ExternalSyntheticLambda0;
        adminSecondaryLockScreenController.mCallback = adminSecondaryLockScreenController.new AnonymousClass2();
        AdminSecondaryLockScreenController.AnonymousClass3 anonymousClass33 = new AdminSecondaryLockScreenController.AnonymousClass3();
        anonymousClass33.this$0 = adminSecondaryLockScreenController;
        VarHandle.storeStoreFence();
        adminSecondaryLockScreenController.mUpdateCallback = anonymousClass33;
        AdminSecondaryLockScreenController.AnonymousClass4 anonymousClass4 = new AdminSecondaryLockScreenController.AnonymousClass4();
        anonymousClass4.this$0 = adminSecondaryLockScreenController;
        VarHandle.storeStoreFence();
        adminSecondaryLockScreenController.mSurfaceHolderCallback = anonymousClass4;
        adminSecondaryLockScreenController.mContext = context;
        adminSecondaryLockScreenController.mHandler = handler;
        adminSecondaryLockScreenController.mParent = keyguardSecurityContainer2;
        adminSecondaryLockScreenController.mUpdateMonitor = keyguardUpdateMonitor2;
        adminSecondaryLockScreenController.mKeyguardCallback = anonymousClass3;
        SurfaceHolder.Callback callback = adminSecondaryLockScreenController.mSurfaceHolderCallback;
        AdminSecondaryLockScreenController.AdminSecurityView adminSecurityView = new AdminSecondaryLockScreenController.AdminSecurityView(context);
        adminSecurityView.mSurfaceHolderCallback = callback;
        adminSecurityView.setZOrderOnTop(true);
        adminSecondaryLockScreenController.mView = adminSecurityView;
        adminSecurityView.setId(View.generateViewId());
        adminSecondaryLockScreenController.mSelectedUserInteractor = selectedUserInteractor2;
        VarHandle.storeStoreFence();
        this.mAdminSecondaryLockScreenController = adminSecondaryLockScreenController;
        this.mSecureLockDeviceInteractor = lazy4;
        this.mConfigurationController = configurationController;
        this.mLastOrientation = keyguardSecurityContainer.getResources().getConfiguration().orientation;
        this.mFalsingCollector = falsingCollector;
        this.mFalsingManager = falsingManager;
        this.mUserSwitcherController = userSwitcherController;
        this.mFeatureFlags = featureFlags;
        this.mGlobalSettings = globalSettings;
        this.mSessionTracker = sessionTracker;
        this.mFalsingA11yDelegate = falsingA11yDelegate;
        this.mTelephonyManager = telephonyManager;
        this.mViewMediatorCallback = anonymousClass5;
        this.mAudioManager = audioManager;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mBouncerMessageInteractor = bouncerMessageInteractor;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mJavaAdapter = provider;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mPrimaryBouncerInteractor = lazy;
        this.mDevicePolicyManager = devicePolicyManager;
        this.mBgExecutor = executor;
        this.mBouncerInteractor = lazy3;
    }

    public final void appear() {
        ViewTreeObserver viewTreeObserver = ((KeyguardSecurityContainer) this.mView).getViewTreeObserver();
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        viewTreeObserver.addOnPreDrawListener(anonymousClass7);
        ((KeyguardSecurityContainer) this.mView).requestLayout();
    }

    public final void configureMode() {
        KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
        int i = 0;
        boolean z = securityMode == KeyguardSecurityModel.SecurityMode.SimPin || securityMode == KeyguardSecurityModel.SecurityMode.SimPuk;
        if (!this.mView.getContext().getResources().getBoolean(R.bool.config_enableBouncerUserSwitcher) || z) {
            int iOrdinal = this.mCurrentSecurityMode.ordinal();
            if ((iOrdinal == 2 || iOrdinal == 4 || iOrdinal == 5 || iOrdinal == 6) ? this.mView.getResources().getBoolean(R.bool.can_use_one_handed_bouncer) : false) {
                i = 1;
            }
        } else {
            i = 2;
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        KeyguardSecurityContainerController$$ExternalSyntheticLambda3 keyguardSecurityContainerController$$ExternalSyntheticLambda3 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda3();
        keyguardSecurityContainerController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        BouncerInteractor bouncerInteractor = (BouncerInteractor) this.mBouncerInteractor.get();
        if (keyguardSecurityContainer.mCurrentMode == i) {
            return;
        }
        Log.i("KeyguardSecurityView", "Switching mode from " + KeyguardSecurityContainer.modeToString(keyguardSecurityContainer.mCurrentMode) + " to " + KeyguardSecurityContainer.modeToString(i));
        keyguardSecurityContainer.mCurrentMode = i;
        keyguardSecurityContainer.mViewMode.onDestroy();
        if (i == 1) {
            keyguardSecurityContainer.mViewMode = new KeyguardSecurityContainer.OneHandedViewMode();
        } else if (i != 2) {
            keyguardSecurityContainer.mViewMode = new KeyguardSecurityContainer.DefaultViewMode();
        } else {
            Executor executor = keyguardSecurityContainer.mBgExecutor;
            KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = new KeyguardSecurityContainer.UserSwitcherViewMode();
            KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2 = new KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2();
            keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2.f$0 = userSwitcherViewMode;
            VarHandle.storeStoreFence();
            userSwitcherViewMode.mUserSwitchCallback = keyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda2;
            userSwitcherViewMode.mUserSwitcherCallback = keyguardSecurityContainerController$$ExternalSyntheticLambda3;
            userSwitcherViewMode.mBgExecutor = executor;
            keyguardSecurityContainer.mViewMode = userSwitcherViewMode;
        }
        GlobalSettings globalSettings = this.mGlobalSettings;
        keyguardSecurityContainer.mGlobalSettings = globalSettings;
        FalsingManager falsingManager = this.mFalsingManager;
        keyguardSecurityContainer.mFalsingManager = falsingManager;
        FalsingA11yDelegate falsingA11yDelegate = this.mFalsingA11yDelegate;
        keyguardSecurityContainer.mFalsingA11yDelegate = falsingA11yDelegate;
        UserSwitcherController userSwitcherController = this.mUserSwitcherController;
        keyguardSecurityContainer.mUserSwitcherController = userSwitcherController;
        keyguardSecurityContainer.mBouncerInteractor = bouncerInteractor;
        KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = keyguardSecurityContainer.mSecurityViewFlipper;
        if (keyguardSecurityViewFlipper == null || globalSettings == null || falsingManager == null || userSwitcherController == null) {
            return;
        }
        keyguardSecurityContainer.mViewMode.init(keyguardSecurityContainer, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, falsingA11yDelegate, bouncerInteractor);
    }

    public final void getCurrentSecurityController(KeyguardSecurityViewFlipperController.OnViewInflatedCallback onViewInflatedCallback) {
        this.mSecurityViewFlipperController.getSecurityView(this.mCurrentSecurityMode, this.mKeyguardSecurityCallback, onViewInflatedCallback);
    }

    public final boolean interceptMediaKey(KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() != 0) {
            if (keyEvent.getAction() != 1) {
                return false;
            }
            if (keyCode != 79 && keyCode != 130 && keyCode != 222 && keyCode != 126 && keyCode != 127) {
                switch (keyCode) {
                    case 85:
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                        break;
                    default:
                        return false;
                }
            }
            this.mAudioManager.dispatchMediaKeyEvent(keyEvent);
            return true;
        }
        if (keyCode != 79 && keyCode != 130 && keyCode != 222) {
            if (keyCode != 126 && keyCode != 127) {
                switch (keyCode) {
                    case 85:
                        break;
                    case 86:
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                        break;
                    default:
                        return false;
                }
            }
            TelephonyManager telephonyManager = this.mTelephonyManager;
            return (telephonyManager == null || telephonyManager.getCallState() == 0) ? false : true;
        }
        this.mAudioManager.dispatchMediaKeyEvent(keyEvent);
        return true;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final boolean needsInput() {
        throw null;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mSecurityViewFlipperController.init();
        ((KeyguardSecurityContainer) this.mView).mBgExecutor = this.mBgExecutor;
        updateResources();
        configureMode();
    }

    public final void onPause() {
        if (DEBUG) {
            Log.d("KeyguardSecurityView", "screen off, instance " + Integer.toHexString(hashCode()) + " at " + SystemClock.uptimeMillis());
        }
        showPrimarySecurityScreen();
        this.mAdminSecondaryLockScreenController.hide();
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(2));
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        AlertDialog alertDialog = keyguardSecurityContainer.mAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
            keyguardSecurityContainer.mAlertDialog = null;
        }
        keyguardSecurityContainer.mSecurityViewFlipper.setWindowInsetsAnimationCallback(null);
        keyguardSecurityContainer.mViewMode.reset();
        ((KeyguardSecurityContainer) this.mView).clearFocus();
    }

    public final void onResume(int i) {
        if (DEBUG) {
            Log.d("KeyguardSecurityView", "screen on, instance " + Integer.toHexString(hashCode()));
        }
        ((KeyguardSecurityContainer) this.mView).clearFocus();
        ((KeyguardSecurityContainer) this.mView).clearAccessibilityFocus();
        ((KeyguardSecurityContainer) this.mView).requestFocus();
        ((KeyguardSecurityContainer) this.mView).requestAccessibilityFocus();
        KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
        KeyguardSecurityModel.SecurityMode securityMode2 = KeyguardSecurityModel.SecurityMode.None;
        if (securityMode != securityMode2) {
            KeyguardSecurityContainer.ViewMode viewMode = ((KeyguardSecurityContainer) this.mView).mViewMode;
            int i2 = 3;
            SysUiStatsLog.write(63, viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode ? ((viewMode instanceof KeyguardSecurityContainer.SidedSecurityMode) && ((KeyguardSecurityContainer.SidedSecurityMode) viewMode).isLeftAligned()) ? 3 : 4 : 2);
            KeyguardSecurityContainerController$$ExternalSyntheticLambda1 keyguardSecurityContainerController$$ExternalSyntheticLambda1 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(i2);
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda1);
        }
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        KeyguardSecurityModel.SecurityMode securityMode3 = this.mSecurityModel.getSecurityMode(this.mSelectedUserInteractor.getSelectedUserId());
        boolean z = ((KeyguardStateControllerImpl) this.mKeyguardStateController).mFaceEnrolledAndEnabled;
        keyguardSecurityContainer.mSecurityViewFlipper.setWindowInsetsAnimationCallback(keyguardSecurityContainer.mWindowInsetsAnimationCallback);
        keyguardSecurityContainer.mSwipeUpToRetry = (!z || securityMode3 == KeyguardSecurityModel.SecurityMode.SimPin || securityMode3 == KeyguardSecurityModel.SecurityMode.SimPuk || securityMode3 == securityMode2) ? false : true;
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public final void onStartingToHide() {
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(1));
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mSwipeListener = this.mSwipeListener;
        keyguardSecurityContainer.mMotionEventListeners.add(this.mGlobalTouchListener);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mUserSwitcherController.addUserSwitchCallback(this.mUserSwitchCallback);
        KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) this.mView;
        KeyguardViewMediator.AnonymousClass5 anonymousClass5 = this.mViewMediatorCallback;
        keyguardSecurityContainer2.mViewMediatorCallback = anonymousClass5;
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((StatusBarKeyguardViewManager) anonymousClass5.this$0.mKeyguardViewControllerLazy.get()).mNotificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
        notificationShadeWindowState.keyguardNeedsInput = false;
        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        ((KeyguardSecurityContainer) this.mView).setOnKeyListener(this.mOnKeyListener);
        showPrimarySecurityScreen();
        JavaAdapter javaAdapter = (JavaAdapter) this.mJavaAdapter.get();
        StateFlow stateFlow = ((WindowRootViewBlurInteractor) this.mRootViewBlurInteractor.get()).isBlurCurrentlySupported;
        KeyguardSecurityContainerController$$ExternalSyntheticLambda0 keyguardSecurityContainerController$$ExternalSyntheticLambda0 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda0();
        keyguardSecurityContainerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mBlurEnabledCollectionJob = JavaAdapter.alwaysCollectFlow(javaAdapter.applicationScope, stateFlow, keyguardSecurityContainerController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mMotionEventListeners.remove(this.mGlobalTouchListener);
        AnonymousClass1 anonymousClass1 = this.mUserSwitchCallback;
        UserSwitcherController userSwitcherController = this.mUserSwitcherController;
        UserSwitcherInteractor.UserCallback userCallback = (UserSwitcherInteractor.UserCallback) userSwitcherController.callbackCompatMap.remove(anonymousClass1);
        if (userCallback != null) {
            userSwitcherController.getMUserSwitcherInteractor().removeCallback(userCallback);
        }
        Job job = this.mBlurEnabledCollectionJob;
        if (job != null) {
            job.cancel(null);
            this.mBlurEnabledCollectionJob = null;
        }
    }

    public final void prepareToShow() {
        View viewFindViewById = ((KeyguardSecurityContainer) this.mView).findViewById(R.id.keyguard_bouncer_user_switcher);
        if (viewFindViewById != null) {
            viewFindViewById.setAlpha(0.0f);
        }
        if (ActivityManager.isRunningInUserTestHarness() || ActivityManager.isRunningInTestHarness()) {
            if (SystemProperties.getBoolean("persist.sysui.disableBlur", false)) {
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
                keyguardSecurityContainer.mTransparentModeEnabled = false;
                keyguardSecurityContainer.reloadBackgroundColor();
            } else {
                KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) this.mView;
                keyguardSecurityContainer2.mTransparentModeEnabled = true;
                keyguardSecurityContainer2.reloadBackgroundColor();
            }
        }
    }

    public final void reset$1() {
        KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
        keyguardSecurityContainer.mViewMode.reset();
        keyguardSecurityContainer.mDisappearAnimRunning = false;
        keyguardSecurityContainer.mIsAppearAnimationDelayed = false;
        Iterator it = this.mSecurityViewFlipperController.mChildren.iterator();
        while (it.hasNext()) {
            ((KeyguardInputViewController) it.next()).reset$1();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f A[PHI: r0
  0x007f: PHI (r0v6 int) = (r0v3 int), (r0v3 int), (r0v2 int), (r0v2 int) binds: [B:65:0x00be, B:62:0x00b9, B:49:0x00a0, B:33:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setInitialMessage() {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.keyguard.KeyguardSecurityContainerController.setInitialMessage():void");
    }

    public final void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
        if (this.mCurrentSecurityMode != KeyguardSecurityModel.SecurityMode.None) {
            KeyguardSecurityContainerController$$ExternalSyntheticLambda8 keyguardSecurityContainerController$$ExternalSyntheticLambda8 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda8();
            keyguardSecurityContainerController$$ExternalSyntheticLambda8.f$0 = charSequence;
            keyguardSecurityContainerController$$ExternalSyntheticLambda8.f$1 = colorStateList;
            keyguardSecurityContainerController$$ExternalSyntheticLambda8.f$2 = z;
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda8);
        }
    }

    public void showMessageForFailedUnlockAttempt(int i, int i2, Integer num, int i3, int i4) {
        int i5 = 1;
        if (i2 == i) {
            if (i2 != (num != null ? num.intValue() : 0)) {
                i5 = 3;
            }
        } else if (i2 != -10000) {
            i5 = 2;
        }
        if (i3 > 0) {
            ((KeyguardSecurityContainer) this.mView).showAlmostAtWipeDialog(i4, i3, i5);
            return;
        }
        Slog.i("KeyguardSecurityView", "Too many unlock attempts; user " + i2 + " will be wiped!");
        ((KeyguardSecurityContainer) this.mView).showWipeDialog(i4, i5);
    }

    public final void showPrimarySecurityScreen() {
        if (DEBUG) {
            Log.d("KeyguardSecurityView", "show()");
        }
        KeyguardSecurityContainerController$$ExternalSyntheticLambda10 keyguardSecurityContainerController$$ExternalSyntheticLambda10 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda10();
        keyguardSecurityContainerController$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardSecurityModel.SecurityMode securityMode = (KeyguardSecurityModel.SecurityMode) DejankUtils.whitelistIpcs(keyguardSecurityContainerController$$ExternalSyntheticLambda10);
        ((PrimaryBouncerInteractor) this.mPrimaryBouncerInteractor.get()).repository._lastShownSecurityMode.setValue(securityMode);
        showSecurityScreen(securityMode);
    }

    public void showSecurityScreen(KeyguardSecurityModel.SecurityMode securityMode) {
        if (DEBUG) {
            Log.d("KeyguardSecurityView", "showSecurityScreen(" + securityMode + ")");
        }
        if (securityMode == KeyguardSecurityModel.SecurityMode.Invalid || securityMode == this.mCurrentSecurityMode) {
            return;
        }
        int i = 0;
        getCurrentSecurityController(new KeyguardSecurityContainerController$$ExternalSyntheticLambda1(i));
        this.mCurrentSecurityMode = securityMode;
        KeyguardSecurityContainerController$$ExternalSyntheticLambda2 keyguardSecurityContainerController$$ExternalSyntheticLambda2 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda2(i);
        keyguardSecurityContainerController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda2);
    }

    public final boolean startDisappearAnimation(Runnable runnable) {
        KeyguardSecurityModel.SecurityMode securityMode = this.mCurrentSecurityMode;
        int i = 1;
        if (securityMode != KeyguardSecurityModel.SecurityMode.None) {
            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) this.mView;
            keyguardSecurityContainer.mDisappearAnimRunning = true;
            if (securityMode == KeyguardSecurityModel.SecurityMode.Password && (keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView() instanceof KeyguardPasswordView)) {
                KeyguardPasswordView keyguardPasswordView = (KeyguardPasswordView) keyguardSecurityContainer.mSecurityViewFlipper.getSecurityView();
                KeyguardSecurityContainer$$ExternalSyntheticLambda4 keyguardSecurityContainer$$ExternalSyntheticLambda4 = new KeyguardSecurityContainer$$ExternalSyntheticLambda4();
                keyguardSecurityContainer$$ExternalSyntheticLambda4.f$0 = keyguardSecurityContainer;
                VarHandle.storeStoreFence();
                keyguardPasswordView.mDisappearAnimationListener = keyguardSecurityContainer$$ExternalSyntheticLambda4;
            } else {
                keyguardSecurityContainer.mViewMode.startDisappearAnimation(securityMode);
            }
            KeyguardSecurityContainerController$$ExternalSyntheticLambda2 keyguardSecurityContainerController$$ExternalSyntheticLambda2 = new KeyguardSecurityContainerController$$ExternalSyntheticLambda2(i);
            keyguardSecurityContainerController$$ExternalSyntheticLambda2.f$0 = runnable;
            VarHandle.storeStoreFence();
            getCurrentSecurityController(keyguardSecurityContainerController$$ExternalSyntheticLambda2);
        }
        return true;
    }

    public final void updateResources() {
        Resources resources = ((KeyguardSecurityContainer) this.mView).getResources();
        int integer = resources.getBoolean(R.bool.can_use_one_handed_bouncer) ? resources.getInteger(R.integer.keyguard_host_view_one_handed_gravity) : resources.getInteger(R.integer.keyguard_host_view_gravity);
        this.mTranslationY = resources.getDimensionPixelSize(R.dimen.keyguard_host_view_translation_y);
        if (((KeyguardSecurityContainer) this.mView).getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((KeyguardSecurityContainer) this.mView).getLayoutParams();
            if (layoutParams.gravity != integer) {
                layoutParams.gravity = integer;
                ((KeyguardSecurityContainer) this.mView).setLayoutParams(layoutParams);
            }
        }
        int i = this.mView.getResources().getConfiguration().orientation;
        if (i != this.mLastOrientation) {
            this.mLastOrientation = i;
            configureMode();
        }
    }
}
