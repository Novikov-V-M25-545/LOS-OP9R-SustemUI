package com.android.keyguard;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        if (((Boolean) obj).booleanValue()) {
            keyguardPasswordViewController.mPasswordEntry.setBackground(keyguardPasswordViewController.mFocusedPasswordFieldBackground);
        } else {
            keyguardPasswordViewController.mPasswordEntry.setBackground(keyguardPasswordViewController.mDefaultPasswordFieldBackground);
        }
    }
}
