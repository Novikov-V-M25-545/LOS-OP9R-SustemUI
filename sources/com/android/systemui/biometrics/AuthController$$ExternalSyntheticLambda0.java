package com.android.systemui.biometrics;

import android.app.KeyguardManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthController$$ExternalSyntheticLambda0 implements KeyguardManager.KeyguardLockedStateListener {
    public /* synthetic */ AuthController f$0;

    @Override // android.app.KeyguardManager.KeyguardLockedStateListener
    public final void onKeyguardLockedStateChanged(boolean z) {
        AuthController authController = this.f$0;
        if (z) {
            authController.closeDialog(3, "Device lock");
        } else {
            authController.getClass();
        }
    }
}
