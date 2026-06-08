package com.android.keyguard;

import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda1 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ KeyguardSecurityContainerController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        switch (this.$r8$classId) {
            case 0:
                keyguardInputViewController.onPause();
                break;
            case 1:
                keyguardInputViewController.onStartingToHide();
                break;
            case 2:
                keyguardInputViewController.onPause();
                break;
            case 3:
                keyguardInputViewController.onResume(1);
                break;
            default:
                keyguardInputViewController.startAppearAnimation();
                break;
        }
    }
}
