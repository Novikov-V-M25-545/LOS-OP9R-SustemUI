package com.android.keyguard;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordViewController$$ExternalSyntheticLambda5 implements TextView.OnEditorActionListener {
    public /* synthetic */ KeyguardPasswordViewController f$0;

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        KeyguardPasswordViewController keyguardPasswordViewController = this.f$0;
        keyguardPasswordViewController.getClass();
        if (keyEvent != null) {
            return false;
        }
        if (i != 0 && i != 6 && i != 5) {
            return false;
        }
        keyguardPasswordViewController.verifyPasswordAndUnlock();
        return true;
    }
}
