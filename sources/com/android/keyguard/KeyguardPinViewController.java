package com.android.keyguard;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Interpolator;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardInputView;
import com.android.settingslib.animation.AppearAnimationUtils;
import com.android.settingslib.animation.DisappearAnimationUtils;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardPinViewController extends KeyguardPinBasedInputViewController {
    public NumPadButton mBackspaceKey;
    public boolean mDisabledAutoConfirmation;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public LockPatternUtils mLockPatternUtils;
    public View mOkButton;
    public long mPinLength;
    public KeyguardPinViewController$$ExternalSyntheticLambda2 mPostureCallback;
    public DevicePostureController mPostureController;
    public UiEventLogger mUiEventLogger;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class PinBouncerUiEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ PinBouncerUiEvent[] $VALUES;
        public static final PinBouncerUiEvent ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE;
        private int mId;

        /* JADX INFO: Fake field, exist only in values array */
        PinBouncerUiEvent EF0;

        static {
            PinBouncerUiEvent pinBouncerUiEvent = new PinBouncerUiEvent("ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE", 0);
            pinBouncerUiEvent.mId = 1547;
            VarHandle.storeStoreFence();
            ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE = pinBouncerUiEvent;
            $VALUES = new PinBouncerUiEvent[]{pinBouncerUiEvent};
        }

        public static PinBouncerUiEvent valueOf(String str) {
            return (PinBouncerUiEvent) Enum.valueOf(PinBouncerUiEvent.class, str);
        }

        public static PinBouncerUiEvent[] values() {
            return (PinBouncerUiEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void handleAttemptLockout(long j) {
        super.handleAttemptLockout(j);
        updateAutoConfirmationState();
    }

    public final boolean isAutoPinConfirmEnabledInSettings() {
        return this.mLockPatternUtils.isAutoPinConfirmEnabled(this.mSelectedUserInteractor.getSelectedUserId()) && this.mPinLength != -1;
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void onUserInput() {
        super.onUserInput();
        if (isAutoPinConfirmEnabledInSettings()) {
            updateAutoConfirmationState();
            if (this.mPasswordEntry.mText.length() == this.mPinLength && this.mOkButton.getVisibility() == 4) {
                this.mUiEventLogger.log(PinBouncerUiEvent.ATTEMPT_UNLOCK_WITH_AUTO_CONFIRM_FEATURE);
                verifyPasswordAndUnlock();
            }
        }
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        View viewFindViewById = ((KeyguardPINView) this.mView).findViewById(R.id.cancel_button);
        if (viewFindViewById != null) {
            KeyguardPinViewController$$ExternalSyntheticLambda0 keyguardPinViewController$$ExternalSyntheticLambda0 = new KeyguardPinViewController$$ExternalSyntheticLambda0();
            keyguardPinViewController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById.setOnClickListener(keyguardPinViewController$$ExternalSyntheticLambda0);
        }
        PasswordTextView passwordTextView = this.mPasswordEntry;
        KeyguardPinViewController$$ExternalSyntheticLambda1 keyguardPinViewController$$ExternalSyntheticLambda1 = new KeyguardPinViewController$$ExternalSyntheticLambda1();
        keyguardPinViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        passwordTextView.mUserActivityListener = keyguardPinViewController$$ExternalSyntheticLambda1;
        ((KeyguardPINView) this.mView).onDevicePostureChanged(((DevicePostureControllerImpl) this.mPostureController).getDevicePosture());
        ((DevicePostureControllerImpl) this.mPostureController).addCallback(this.mPostureCallback);
        this.mPasswordEntry.mUsePinShapes = true;
        updateAutoConfirmationState();
        View view = this.mView;
        ((KeyguardPINView) view).updatePinScrambling(LineageSettings.System.getIntForUser(view.getContext().getContentResolver(), "lockscreen_scramble_pin_layout", 0, this.mSelectedUserInteractor.getSelectedUserId()) == 1);
    }

    @Override // com.android.keyguard.KeyguardPinBasedInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        super.onViewDetached();
        ((DevicePostureControllerImpl) this.mPostureController).removeCallback(this.mPostureCallback);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final void startAppearAnimation() {
        super.startAppearAnimation();
        View view = this.mView;
        ((KeyguardPINView) view).updatePinScrambling(LineageSettings.System.getIntForUser(view.getContext().getContentResolver(), "lockscreen_scramble_pin_layout", 0, this.mSelectedUserInteractor.getSelectedUserId()) == 1);
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final boolean startDisappearAnimation(Runnable runnable) {
        KeyguardPINView keyguardPINView = (KeyguardPINView) this.mView;
        boolean z = this.mKeyguardUpdateMonitor.mNeedsSlowUnlockTransition;
        if (keyguardPINView.mAppearAnimator.isRunning()) {
            keyguardPINView.mAppearAnimator.cancel();
        }
        keyguardPINView.setTranslationY(0.0f);
        DisappearAnimationUtils disappearAnimationUtils = z ? keyguardPINView.mDisappearAnimationUtilsLocked : keyguardPINView.mDisappearAnimationUtils;
        float f = keyguardPINView.mDisappearYTranslation;
        Interpolator interpolator = keyguardPINView.mDisappearAnimationUtils.mInterpolator;
        KeyguardPINView$$ExternalSyntheticLambda0 keyguardPINView$$ExternalSyntheticLambda0 = new KeyguardPINView$$ExternalSyntheticLambda0();
        keyguardPINView$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        KeyguardInputView.AnonymousClass1 anonymousClass1 = new KeyguardInputView.AnonymousClass1(22);
        disappearAnimationUtils.getClass();
        AppearAnimationUtils.createAnimation(keyguardPINView, 0L, 200L, f, false, interpolator, keyguardPINView$$ExternalSyntheticLambda0, anonymousClass1);
        return true;
    }

    public final void updateAutoConfirmationState() {
        this.mDisabledAutoConfirmation = this.mLockPatternUtils.getCurrentFailedPasswordAttempts(this.mSelectedUserInteractor.getSelectedUserId()) >= 5;
        if (!isAutoPinConfirmEnabledInSettings() || this.mDisabledAutoConfirmation) {
            this.mOkButton.setVisibility(0);
        } else {
            this.mOkButton.setVisibility(4);
        }
        boolean zIsAutoPinConfirmEnabledInSettings = isAutoPinConfirmEnabledInSettings();
        NumPadButton numPadButton = this.mBackspaceKey;
        boolean z = zIsAutoPinConfirmEnabledInSettings && !this.mDisabledAutoConfirmation;
        if (numPadButton.mIsTransparentMode != z) {
            numPadButton.mIsTransparentMode = z;
            if (z) {
                int i = numPadButton.mDrawableForTransparentMode;
                if (i != 0) {
                    numPadButton.setImageResource(i);
                }
                numPadButton.setBackgroundColor(numPadButton.getResources().getColor(android.R.color.transparent));
            } else {
                int i2 = numPadButton.mDefaultDrawable;
                if (i2 != 0) {
                    numPadButton.setImageResource(i2);
                }
                Drawable drawable = numPadButton.getContext().getDrawable(R.drawable.num_pad_key_background);
                if (drawable != null) {
                    drawable.setTint(numPadButton.getContext().getColor(R.color.pin_bouncer_action_button_bg));
                }
                numPadButton.setBackground(drawable);
            }
            numPadButton.setupAnimator();
            numPadButton.reloadColors();
            numPadButton.requestLayout();
        }
        if (zIsAutoPinConfirmEnabledInSettings) {
            if (this.mPasswordEntry.mText.length() > 0 || this.mDisabledAutoConfirmation) {
                this.mBackspaceKey.setVisibility(0);
            } else {
                this.mBackspaceKey.setVisibility(4);
            }
        }
        this.mPasswordEntry.setIsPinHinting(isAutoPinConfirmEnabledInSettings() && this.mPinLength == 6 && !this.mDisabledAutoConfirmation);
    }
}
