package com.android.keyguard;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.hardware.input.InputManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.InputMethodManager;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.EmergencyButtonController;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.domain.interactor.KeyguardKeyboardInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.wrapper.LockPatternCheckerWrapper;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardInputViewController extends ViewController implements KeyguardSecurityView {
    public final BouncerHapticPlayer mBouncerHapticPlayer;
    public final EmergencyButtonController mEmergencyButtonController;
    public final KeyguardSecurityCallback mKeyguardSecurityCallback;
    public final KeyguardMessageAreaController mMessageAreaController;
    public final AnonymousClass1 mNullCallback;
    public boolean mPaused;
    public final KeyguardSecurityModel.SecurityMode mSecurityMode;
    public final SelectedUserInteractor mSelectedUserInteractor;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardInputViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardSecurityCallback {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public BouncerHapticPlayer mBouncerHapticPlayer;
        public DevicePostureController mDevicePostureController;
        public EmergencyButtonController.Factory mEmergencyButtonControllerFactory;
        public FalsingCollector mFalsingCollector;
        public FeatureFlags mFeatureFlags;
        public InputManager mInputManager;
        public InputMethodManager mInputMethodManager;
        public KeyguardKeyboardInteractor mKeyguardKeyboardInteractor;
        public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public StatusBarKeyguardViewManager mKeyguardViewController;
        public LatencyTracker mLatencyTracker;
        public LockPatternCheckerWrapper mLockPatternCheckerWrapper;
        public LockPatternUtils mLockPatternUtils;
        public KeyguardMessageAreaController.Factory mMessageAreaControllerFactory;
        public Resources mResources;
        public SecureLockDeviceInteractor mSecureLockDeviceInteractor;
        public DaggerReferenceGlobalRootComponent.KeyguardBouncerComponentImpl.SwitchingProvider.AnonymousClass1 mSecureLockDeviceViewModelFactory;
        public SelectedUserInteractor mSelectedUserInteractor;
        public TelephonyManager mTelephonyManager;
        public UiEventLogger mUiEventLogger;
        public UserActivityNotifier mUserActivityNotifier;
    }

    public KeyguardInputViewController(KeyguardInputView keyguardInputView, KeyguardSecurityModel.SecurityMode securityMode, KeyguardSecurityCallback keyguardSecurityCallback, EmergencyButtonController emergencyButtonController, KeyguardMessageAreaController.Factory factory, SelectedUserInteractor selectedUserInteractor, BouncerHapticPlayer bouncerHapticPlayer) {
        super(keyguardInputView);
        this.mNullCallback = new AnonymousClass1();
        this.mSecurityMode = securityMode;
        this.mKeyguardSecurityCallback = keyguardSecurityCallback;
        this.mEmergencyButtonController = emergencyButtonController;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mBouncerHapticPlayer = bouncerHapticPlayer;
        if (factory == null || (this instanceof KeyguardSecureLockDeviceBiometricAuthViewController)) {
            return;
        }
        try {
            KeyguardMessageAreaController keyguardMessageAreaControllerCreate = factory.create((BouncerKeyguardMessageArea) keyguardInputView.requireViewById(R.id.bouncer_message_area));
            this.mMessageAreaController = keyguardMessageAreaControllerCreate;
            keyguardMessageAreaControllerCreate.init();
            keyguardMessageAreaControllerCreate.setIsVisible(true);
        } catch (IllegalArgumentException unused) {
            Log.e("KeyguardInputViewController", "Ensure that a BouncerKeyguardMessageArea is included in the layout");
        }
    }

    public abstract int getInitialMessageResId();

    public final KeyguardSecurityCallback getKeyguardSecurityCallback() {
        return this.mPaused ? this.mNullCallback : this.mKeyguardSecurityCallback;
    }

    public void onPause() {
        this.mPaused = true;
    }

    public void onResume(int i) {
        this.mPaused = false;
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        updateMessageAreaVisibility();
        if (!TextUtils.isEmpty(((KeyguardMessageArea) keyguardMessageAreaController.mView).getText()) || getInitialMessageResId() == 0) {
            return;
        }
        keyguardMessageAreaController.setMessage(((KeyguardInputView) this.mView).getResources().getString(getInitialMessageResId()), false);
    }

    public void reset$1() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        keyguardMessageAreaController.setMessage("", false);
    }

    public abstract void showMessage(CharSequence charSequence, ColorStateList colorStateList, boolean z);

    public void startAppearAnimation() {
        ((KeyguardInputView) this.mView).startAppearAnimation();
    }

    public boolean startDisappearAnimation(Runnable runnable) {
        return ((KeyguardInputView) this.mView).startDisappearAnimation(runnable);
    }

    public void updateMessageAreaVisibility() {
        KeyguardMessageAreaController keyguardMessageAreaController = this.mMessageAreaController;
        if (keyguardMessageAreaController == null) {
            return;
        }
        KeyguardMessageArea keyguardMessageArea = (KeyguardMessageArea) keyguardMessageAreaController.mView;
        keyguardMessageArea.mIsDisabled = true;
        keyguardMessageArea.update();
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
    }

    public void showPromptReason(int i) {
    }
}
