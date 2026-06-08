package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityViewFlipperController;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$2;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda5 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardSecurityContainerController f$0;
    public /* synthetic */ KeyguardSecurityViewFlipperController.OnViewInflatedCallback f$1;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        GlobalSettings globalSettings;
        FalsingManager falsingManager;
        UserSwitcherController userSwitcherController;
        GlobalSettings globalSettings2;
        FalsingManager falsingManager2;
        UserSwitcherController userSwitcherController2;
        GlobalSettings globalSettings3;
        FalsingManager falsingManager3;
        UserSwitcherController userSwitcherController3;
        switch (this.$r8$classId) {
            case 0:
                KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
                KeyguardBouncerViewBinder$bind$2.AnonymousClass1.C00851.AnonymousClass4.C00861 c00861 = (KeyguardBouncerViewBinder$bind$2.AnonymousClass1.C00851.AnonymousClass4.C00861) this.f$1;
                KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper = (KeyguardSecurityViewFlipper) keyguardSecurityContainer.findViewById(R.id.view_flipper);
                keyguardSecurityContainer.mSecurityViewFlipper = keyguardSecurityViewFlipper;
                if (keyguardSecurityViewFlipper != null && (globalSettings = keyguardSecurityContainer.mGlobalSettings) != null && (falsingManager = keyguardSecurityContainer.mFalsingManager) != null && (userSwitcherController = keyguardSecurityContainer.mUserSwitcherController) != null) {
                    keyguardSecurityContainer.mViewMode.init(keyguardSecurityContainer, globalSettings, keyguardSecurityViewFlipper, falsingManager, userSwitcherController, keyguardSecurityContainer.mFalsingA11yDelegate, keyguardSecurityContainer.mBouncerInteractor);
                }
                c00861.onViewInflated(keyguardInputViewController);
                break;
            case 1:
                KeyguardSecurityContainerController keyguardSecurityContainerController2 = this.f$0;
                KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1 = (KeyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1) this.f$1;
                KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) keyguardSecurityContainerController2.mView;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper2 = (KeyguardSecurityViewFlipper) keyguardSecurityContainer2.findViewById(R.id.view_flipper);
                keyguardSecurityContainer2.mSecurityViewFlipper = keyguardSecurityViewFlipper2;
                if (keyguardSecurityViewFlipper2 != null && (globalSettings2 = keyguardSecurityContainer2.mGlobalSettings) != null && (falsingManager2 = keyguardSecurityContainer2.mFalsingManager) != null && (userSwitcherController2 = keyguardSecurityContainer2.mUserSwitcherController) != null) {
                    keyguardSecurityContainer2.mViewMode.init(keyguardSecurityContainer2, globalSettings2, keyguardSecurityViewFlipper2, falsingManager2, userSwitcherController2, keyguardSecurityContainer2.mFalsingA11yDelegate, keyguardSecurityContainer2.mBouncerInteractor);
                }
                keyguardBouncerViewBinder$showSecureLockDeviceBiometricAuth$1.onViewInflated(keyguardInputViewController);
                break;
            default:
                KeyguardSecurityContainerController keyguardSecurityContainerController3 = this.f$0;
                KeyguardBouncerViewBinder$bind$2.AnonymousClass1.AnonymousClass2.AnonymousClass4.C00881 c00881 = (KeyguardBouncerViewBinder$bind$2.AnonymousClass1.AnonymousClass2.AnonymousClass4.C00881) this.f$1;
                KeyguardSecurityContainer keyguardSecurityContainer3 = (KeyguardSecurityContainer) keyguardSecurityContainerController3.mView;
                KeyguardSecurityViewFlipper keyguardSecurityViewFlipper3 = (KeyguardSecurityViewFlipper) keyguardSecurityContainer3.findViewById(R.id.view_flipper);
                keyguardSecurityContainer3.mSecurityViewFlipper = keyguardSecurityViewFlipper3;
                if (keyguardSecurityViewFlipper3 != null && (globalSettings3 = keyguardSecurityContainer3.mGlobalSettings) != null && (falsingManager3 = keyguardSecurityContainer3.mFalsingManager) != null && (userSwitcherController3 = keyguardSecurityContainer3.mUserSwitcherController) != null) {
                    keyguardSecurityContainer3.mViewMode.init(keyguardSecurityContainer3, globalSettings3, keyguardSecurityViewFlipper3, falsingManager3, userSwitcherController3, keyguardSecurityContainer3.mFalsingA11yDelegate, keyguardSecurityContainer3.mBouncerInteractor);
                }
                c00881.onViewInflated(keyguardInputViewController);
                break;
        }
    }
}
