package com.android.keyguard;

import android.content.res.ColorStateList;
import com.android.keyguard.KeyguardSecurityViewFlipperController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda8 implements KeyguardSecurityViewFlipperController.OnViewInflatedCallback {
    public /* synthetic */ CharSequence f$0;
    public /* synthetic */ ColorStateList f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.keyguard.KeyguardSecurityViewFlipperController.OnViewInflatedCallback
    public final void onViewInflated(KeyguardInputViewController keyguardInputViewController) {
        keyguardInputViewController.showMessage(this.f$0, this.f$1, this.f$2);
    }
}
