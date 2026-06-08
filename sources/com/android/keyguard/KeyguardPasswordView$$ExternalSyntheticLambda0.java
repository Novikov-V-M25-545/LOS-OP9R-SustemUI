package com.android.keyguard;

import android.view.WindowInsets;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPasswordView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        KeyguardPasswordView keyguardPasswordView = this.f$0;
        switch (i) {
            case 0:
                if (keyguardPasswordView.mPasswordEntry.isAttachedToWindow() && !keyguardPasswordView.mPasswordEntry.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) {
                    keyguardPasswordView.mPasswordEntry.requestFocus();
                    keyguardPasswordView.mPasswordEntry.getWindowInsetsController().show(WindowInsets.Type.ime());
                    break;
                }
                break;
            default:
                if (keyguardPasswordView.mPasswordEntry.isAttachedToWindow()) {
                    keyguardPasswordView.mPasswordEntry.clearFocus();
                    keyguardPasswordView.mPasswordEntry.getWindowInsetsController().hide(WindowInsets.Type.ime());
                }
                break;
        }
    }
}
