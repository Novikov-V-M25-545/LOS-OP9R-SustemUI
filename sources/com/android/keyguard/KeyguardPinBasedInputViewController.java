package com.android.keyguard;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.hardware.input.InputManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardPinBasedInputViewController extends KeyguardAbsKeyInputViewController implements InputManager.InputDeviceListener {
    public final KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 mActionButtonTouchListener;
    public final FalsingCollector mFalsingCollector;
    public final KeyguardKeyboardInteractor mKeyguardKeyboardInteractor;
    public final KeyguardPinBasedInputViewController$$ExternalSyntheticLambda7 mOnKeyListener;
    public PasswordTextView mPasswordEntry;

    public KeyguardPinBasedInputViewController(KeyguardPinBasedInputView keyguardPinBasedInputView, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardSecurityModel.SecurityMode securityMode, LockPatternUtils lockPatternUtils, KeyguardSecurityCallback keyguardSecurityCallback, KeyguardMessageAreaController.Factory factory, LatencyTracker latencyTracker, EmergencyButtonController emergencyButtonController, FalsingCollector falsingCollector, SelectedUserInteractor selectedUserInteractor, KeyguardKeyboardInteractor keyguardKeyboardInteractor, BouncerHapticPlayer bouncerHapticPlayer, UserActivityNotifier userActivityNotifier, InputManager inputManager, LockPatternCheckerWrapper lockPatternCheckerWrapper) {
        super(keyguardPinBasedInputView, keyguardUpdateMonitor, securityMode, lockPatternUtils, keyguardSecurityCallback, factory, latencyTracker, falsingCollector, emergencyButtonController, selectedUserInteractor, bouncerHapticPlayer, userActivityNotifier, lockPatternCheckerWrapper);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda7 keyguardPinBasedInputViewController$$ExternalSyntheticLambda7 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda7();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnKeyListener = keyguardPinBasedInputViewController$$ExternalSyntheticLambda7;
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 keyguardPinBasedInputViewController$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(2);
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mActionButtonTouchListener = keyguardPinBasedInputViewController$$ExternalSyntheticLambda0;
        this.mFalsingCollector = falsingCollector;
        this.mKeyguardKeyboardInteractor = keyguardKeyboardInteractor;
        this.mPasswordEntry = (PasswordTextView) keyguardPinBasedInputView.findViewById(keyguardPinBasedInputView.getPasswordTextViewId());
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public final int getInitialMessageResId() {
        return R.string.keyguard_enter_your_pin;
    }

    @Override // com.android.keyguard.KeyguardInputViewController
    public void onResume(int i) {
        this.mResumed = true;
        this.mPasswordEntry.clearFocus();
        this.mPasswordEntry.requestFocus();
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController, com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewAttached() {
        BouncerHapticPlayer bouncerHapticPlayer;
        super.onViewAttached();
        int i = 1;
        boolean z = !this.mLockPatternUtils.isPinEnhancedPrivacyEnabled(this.mSelectedUserInteractor.getSelectedUserId());
        this.mPasswordEntry.mShowPassword = z;
        NumPadKey[] numPadKeyArr = ((KeyguardPinBasedInputView) this.mView).mButtons;
        int length = numPadKeyArr.length;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            bouncerHapticPlayer = this.mBouncerHapticPlayer;
            if (i3 >= length) {
                break;
            }
            NumPadKey numPadKey = numPadKeyArr[i3];
            KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 keyguardPinBasedInputViewController$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(i2);
            keyguardPinBasedInputViewController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            numPadKey.setOnTouchListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda0);
            numPadKey.mAnimationsEnabled = z;
            numPadKey.mBouncerHapticPlayer = bouncerHapticPlayer;
            i3++;
        }
        this.mPasswordEntry.setOnKeyListener(this.mOnKeyListener);
        PasswordTextView passwordTextView = this.mPasswordEntry;
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda1 keyguardPinBasedInputViewController$$ExternalSyntheticLambda1 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda1();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        passwordTextView.mUserActivityListener = keyguardPinBasedInputViewController$$ExternalSyntheticLambda1;
        View viewFindViewById = ((KeyguardPinBasedInputView) this.mView).findViewById(R.id.delete_button);
        bouncerHapticPlayer.getClass();
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0 keyguardPinBasedInputViewController$$ExternalSyntheticLambda02 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda0(i);
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnTouchListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda02);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3 keyguardPinBasedInputViewController$$ExternalSyntheticLambda3 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3(i2);
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda3);
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda4 keyguardPinBasedInputViewController$$ExternalSyntheticLambda4 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda4();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnLongClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda4);
        View viewFindViewById2 = ((KeyguardPinBasedInputView) this.mView).findViewById(R.id.key_enter);
        if (viewFindViewById2 != null) {
            KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3 keyguardPinBasedInputViewController$$ExternalSyntheticLambda32 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda3(i);
            keyguardPinBasedInputViewController$$ExternalSyntheticLambda32.f$0 = this;
            VarHandle.storeStoreFence();
            viewFindViewById2.setOnClickListener(keyguardPinBasedInputViewController$$ExternalSyntheticLambda32);
        }
        PasswordTextView passwordTextView2 = this.mPasswordEntry;
        Flow flow = this.mKeyguardKeyboardInteractor.isAnyKeyboardConnected;
        KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6 keyguardPinBasedInputViewController$$ExternalSyntheticLambda6 = new KeyguardPinBasedInputViewController$$ExternalSyntheticLambda6();
        keyguardPinBasedInputViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(passwordTextView2, flow, keyguardPinBasedInputViewController$$ExternalSyntheticLambda6);
        ViewGroup.LayoutParams layoutParams = this.mPasswordEntry.getLayoutParams();
        layoutParams.width = (int) this.mView.getResources().getDimension(R.dimen.keyguard_pin_field_width);
        layoutParams.height = (int) this.mView.getResources().getDimension(R.dimen.keyguard_pin_field_height);
        this.mPasswordEntry.sendAccessibilityEvent(8);
    }

    @Override // com.android.keyguard.KeyguardInputViewController, com.android.systemui.util.ViewController
    public void onViewDetached() {
        for (NumPadKey numPadKey : ((KeyguardPinBasedInputView) this.mView).mButtons) {
            numPadKey.setOnTouchListener(null);
            numPadKey.mBouncerHapticPlayer = null;
        }
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public void resetState() {
        this.mMessageAreaController.setMessage(R.string.keyguard_enter_your_pin);
        ((KeyguardPinBasedInputView) this.mView).setPasswordEntryEnabled(true);
    }

    @Override // com.android.keyguard.KeyguardAbsKeyInputViewController
    public final void startErrorAnimation() {
        KeyguardPinBasedInputView keyguardPinBasedInputView = (KeyguardPinBasedInputView) this.mView;
        keyguardPinBasedInputView.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 1; i <= 9; i++) {
            arrayList2.add(keyguardPinBasedInputView.mButtons[i]);
        }
        arrayList2.add(keyguardPinBasedInputView.mDeleteButton);
        arrayList2.add(keyguardPinBasedInputView.mButtons[0]);
        arrayList2.add(keyguardPinBasedInputView.mOkButton);
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            View view = (View) arrayList2.get(i3);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setStartDelay(i2);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.8f);
            Interpolator interpolator = Interpolators.STANDARD;
            valueAnimatorOfFloat.setInterpolator(interpolator);
            KeyguardPinBasedInputView$$ExternalSyntheticLambda0 keyguardPinBasedInputView$$ExternalSyntheticLambda0 = new KeyguardPinBasedInputView$$ExternalSyntheticLambda0(0);
            keyguardPinBasedInputView$$ExternalSyntheticLambda0.f$0 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(keyguardPinBasedInputView$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.setDuration(50L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat2.setInterpolator(interpolator);
            KeyguardPinBasedInputView$$ExternalSyntheticLambda0 keyguardPinBasedInputView$$ExternalSyntheticLambda02 = new KeyguardPinBasedInputView$$ExternalSyntheticLambda0(1);
            keyguardPinBasedInputView$$ExternalSyntheticLambda02.f$0 = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(keyguardPinBasedInputView$$ExternalSyntheticLambda02);
            valueAnimatorOfFloat2.setDuration(617L);
            animatorSet2.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
            arrayList.add(animatorSet2);
            i2 += 33;
        }
        animatorSet.playTogether(arrayList);
        animatorSet.start();
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceAdded(int i) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceChanged(int i) {
    }

    @Override // android.hardware.input.InputManager.InputDeviceListener
    public final void onInputDeviceRemoved(int i) {
    }
}
