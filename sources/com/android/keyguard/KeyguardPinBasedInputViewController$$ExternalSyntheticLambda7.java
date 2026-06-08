package com.android.keyguard;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinBasedInputViewController$$ExternalSyntheticLambda7 implements View.OnKeyListener {
    public /* synthetic */ KeyguardPinBasedInputViewController f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        KeyguardPinBasedInputViewController keyguardPinBasedInputViewController = this.f$0;
        keyguardPinBasedInputViewController.getClass();
        if (keyEvent.getAction() == 0) {
            return ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).onKeyDown(i, keyEvent);
        }
        if (keyEvent.getAction() == 1) {
            return ((KeyguardPinBasedInputView) keyguardPinBasedInputViewController.mView).onKeyUp(i, keyEvent);
        }
        return false;
    }
}
