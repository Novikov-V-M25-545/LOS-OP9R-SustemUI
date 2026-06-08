package com.android.keyguard;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPinViewController$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ KeyguardPinViewController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardPinViewController keyguardPinViewController = this.f$0;
        keyguardPinViewController.getKeyguardSecurityCallback().reset();
        keyguardPinViewController.getKeyguardSecurityCallback().onCancelClicked();
    }
}
