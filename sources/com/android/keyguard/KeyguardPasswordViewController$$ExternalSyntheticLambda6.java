package com.android.keyguard;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda6 implements View.OnKeyListener {
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        keyguardPasswordViewController.getClass();
        if (keyEvent == null || !KeyEvent.isConfirmKey(i) || i == 62 || keyEvent.getAction() != 1) {
            return false;
        }
        keyguardPasswordViewController.verifyPasswordAndUnlock();
        return true;
    }
}
