package com.android.keyguard;

import android.content.res.ColorStateList;
import android.os.AsyncTask;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.util.Log;
import android.util.PluralsMessageFormatter;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternChecker;
import com.android.internal.widget.LockPatternUtils;
import com.android.internal.widget.LockscreenCredential;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardAbsKeyInputViewController extends KeyguardInputViewController {
    public CountDownTimer mCountdownTimer;
    public boolean mDismissing;
    public final AnonymousClass1 mEmergencyButtonCallback;
    public final EmergencyButtonController mEmergencyButtonController;
    public final FalsingCollector mFalsingCollector;
    public final KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda0 mKeyDownListener;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LatencyTracker mLatencyTracker;
    public final LockPatternCheckerWrapper mLockPatternChecker;
    public final LockPatternUtils mLockPatternUtils;
    public boolean mLockedOut;
    public AsyncTask mPendingLockCheck;
    public boolean mResumed;
    public final UserActivityNotifier mUserActivityNotifier;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardAbsKeyInputViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements EmergencyButtonController.EmergencyButtonCallback {
        public /* synthetic */ KeyguardAbsKeyInputViewController this$0;

        @Override // com.android.keyguard.EmergencyButtonController.EmergencyButtonCallback
        public final void onEmergencyButtonClickedWhenInCall() {
            this.this$0.getKeyguardSecurityCallback().reset();
        }
    }

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardAbsKeyInputViewController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements LockPatternChecker.OnCheckCallback {
        public /* synthetic */ KeyguardAbsKeyInputViewController this$0;
        public /* synthetic */ LockscreenCredential val$password;
        public /* synthetic */ int val$userId;

        public final void onCancelled() {
            this.this$0.mLatencyTracker.onActionEnd(4);
            this.val$password.zeroize();
        }

        public final void onChecked(boolean z, int i) {
            this.this$0.mLatencyTracker.onActionEnd(4);
            ((KeyguardAbsKeyInputView) this.this$0.mView).setPasswordEntryInputEnabled(true);
            KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = this.this$0;
            keyguardAbsKeyInputViewController.mPendingLockCheck = null;
            if (!z) {
                keyguardAbsKeyInputViewController.onPasswordChecked(this.val$userId, i, false, true);
            }
            this.val$password.zeroize();
        }

        public final void onEarlyMatched() {
            this.this$0.mLatencyTracker.onActionEnd(3);
            this.this$0.onPasswordChecked(this.val$userId, 0, true, true);
            this.val$password.zeroize();
        }
    }

    public KeyguardAbsKeyInputViewController(KeyguardAbsKeyInputView keyguardAbsKeyInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardMessageAreaController.Factory factory, LatencyTracker latencyTracker, FalsingCollector falsingCollector, EmergencyButtonController emergencyButtonController, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer, UserActivityNotifier userActivityNotifier, LockPatternCheckerWrapper lockPatternCheckerWrapper) {
        super(keyguardAbsKeyInputView, securityMode, keyguardSecurityCallback, emergencyButtonController, factory, selectedUserInteractor, bouncerHapticPlayer);
        KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda0 keyguardAbsKeyInputViewController$$ExternalSyntheticLambda0 = new KeyguardAbsKeyInputViewController$$ExternalSyntheticLambda0();
        keyguardAbsKeyInputViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyDownListener = keyguardAbsKeyInputViewController$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEmergencyButtonCallback = anonymousClass1;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mLockPatternUtils = lockPatternUtils;
        this.mLatencyTracker = latencyTracker;
        this.mFalsingCollector = falsingCollector;
        this.mEmergencyButtonController = emergencyButtonController;
        this.mUserActivityNotifier = userActivityNotifier;
        this.mLockPatternChecker = lockPatternCheckerWrapper;
    }

    public void handleAttemptLockout(long j) {
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryEnabled(false);
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(false);
        this.mLockedOut = true;
        long jCeil = (long) Math.ceil((j - SystemClock.elapsedRealtime()) / 1000.0d);
        getKeyguardSecurityCallback().onAttemptLockoutStart(jCeil);
        this.mCountdownTimer = new CountDownTimer(jCeil * 1000) { // from class: com.android.keyguard.KeyguardAbsKeyInputViewController.2
            @Override // android.os.CountDownTimer
            public final void onFinish() {
                KeyguardAbsKeyInputViewController.this.mMessageAreaController.setMessage("", true);
                KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = KeyguardAbsKeyInputViewController.this;
                keyguardAbsKeyInputViewController.mLockedOut = false;
                keyguardAbsKeyInputViewController.resetState();
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j2) {
                int iRound = (int) Math.round(j2 / 1000.0d);
                HashMap map = new HashMap();
                map.put("count", Integer.valueOf(iRound));
                KeyguardAbsKeyInputViewController keyguardAbsKeyInputViewController = KeyguardAbsKeyInputViewController.this;
                keyguardAbsKeyInputViewController.mMessageAreaController.setMessage(PluralsMessageFormatter.format(((KeyguardAbsKeyInputView) keyguardAbsKeyInputViewController.mView).getResources(), map, R.string.kg_too_many_failed_attempts_countdown), false);
            }
        }.start();
    }

    @Override // com.android.keyguard.KeyguardSecurityView
    public boolean needsInput() {
        return this instanceof KeyguardPasswordViewController;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        super.mEmergencyButtonController.init();
    }

    public final void onPasswordChecked(int i, int i2, boolean z, boolean z2) {
        boolean z3 = this.mSelectedUserInteractor.getSelectedUserId() == i;
        BouncerHapticPlayer bouncerHapticPlayer = this.mBouncerHapticPlayer;
        if (!z) {
            bouncerHapticPlayer.playAuthenticationFeedback(false);
            ((KeyguardAbsKeyInputView) this.mView).resetPasswordText(true, false);
            if (z2) {
                getKeyguardSecurityCallback().reportUnlockAttempt(i, i2, false);
                if (i2 > 0) {
                    handleAttemptLockout(this.mLockPatternUtils.setLockoutAttemptDeadline(i, i2));
                }
            }
            if (i2 == 0) {
                this.mMessageAreaController.setMessage(((KeyguardAbsKeyInputView) this.mView).getWrongPasswordStringId());
            }
            startErrorAnimation();
            return;
        }
        bouncerHapticPlayer.playAuthenticationFeedback(true);
        getKeyguardSecurityCallback().reportUnlockAttempt(i, 0, true);
        if (z3) {
            this.mDismissing = true;
            this.mLatencyTracker.onActionStart(11);
            Log.i("KeyguardAbsKeyInputViewController", "StartUnlock. User: " + i + " TS: " + SystemClock.uptimeMillis());
            getKeyguardSecurityCallback().dismiss(i, this.mSecurityMode);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onPause() {
        this.mResumed = false;
        CountDownTimer countDownTimer = this.mCountdownTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.mCountdownTimer = null;
        }
        AsyncTask asyncTask = this.mPendingLockCheck;
        if (asyncTask != null) {
            asyncTask.cancel(false);
            this.mPendingLockCheck = null;
        }
        reset$1();
    }

    public void onUserInput() {
        this.mFalsingCollector.updateFalseConfidence(FalsingClassifier.Result.passed(0.6d));
        getKeyguardSecurityCallback().userActivity();
        getKeyguardSecurityCallback().onUserInput();
        this.mMessageAreaController.setMessage("", true);
        UserActivityNotifier userActivityNotifier = this.mUserActivityNotifier;
        userActivityNotifier.getClass();
        UserActivityNotifier.notifyUserActivity$default(userActivityNotifier, 0L, 7);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        super.onViewAttached();
        ((KeyguardAbsKeyInputView) this.mView).mKeyDownListener = this.mKeyDownListener;
        this.mEmergencyButtonController.mEmergencyButtonCallback = this.mEmergencyButtonCallback;
        long lockoutAttemptDeadline = this.mLockPatternUtils.getLockoutAttemptDeadline(this.mSelectedUserInteractor.getSelectedUserId());
        if (shouldLockout(lockoutAttemptDeadline)) {
            handleAttemptLockout(lockoutAttemptDeadline);
        }
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void reset$1() {
        super.reset$1();
        this.mDismissing = false;
        ((KeyguardAbsKeyInputView) this.mView).resetPasswordText(false, false);
        resetState();
    }

    public abstract void resetState();

    public boolean shouldLockout(long j) {
        return j != 0;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z) {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        if (colorStateList != null) {
            ((KeyguardMessageArea) keyguardMessageAreaController.mView).setNextMessageColor(colorStateList);
        }
        keyguardMessageAreaController.setMessage(charSequence, z);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void showPromptReason(int i) {
        int promptReasonStringRes;
        if (i == 0 || (promptReasonStringRes = ((KeyguardAbsKeyInputView) this.mView).getPromptReasonStringRes(i)) == 0) {
            return;
        }
        this.mMessageAreaController.setMessage(((KeyguardAbsKeyInputView) this.mView).getResources().getString(promptReasonStringRes), false);
    }

    public void verifyPasswordAndUnlock() {
        if (this.mDismissing || this.mLockedOut) {
            return;
        }
        LockscreenCredential enteredCredential = ((KeyguardAbsKeyInputView) this.mView).getEnteredCredential();
        ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(false);
        AsyncTask asyncTask = this.mPendingLockCheck;
        if (asyncTask != null) {
            asyncTask.cancel(false);
        }
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (enteredCredential.size() <= 3) {
            ((KeyguardAbsKeyInputView) this.mView).setPasswordEntryInputEnabled(true);
            onPasswordChecked(selectedUserId, 0, false, false);
            enteredCredential.zeroize();
            return;
        }
        this.mLatencyTracker.onActionStart(3);
        this.mLatencyTracker.onActionStart(4);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        keyguardUpdateMonitor.mCredentialAttempted = true;
        keyguardUpdateMonitor.updateFingerprintListeningState(2);
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$userId = selectedUserId;
        anonymousClass3.val$password = enteredCredential;
        VarHandle.storeStoreFence();
        this.mLockPatternChecker.getClass();
        this.mPendingLockCheck = LockPatternChecker.checkCredential(lockPatternUtils, enteredCredential, selectedUserId, anonymousClass3);
    }

    public void startErrorAnimation() {
    }
}
