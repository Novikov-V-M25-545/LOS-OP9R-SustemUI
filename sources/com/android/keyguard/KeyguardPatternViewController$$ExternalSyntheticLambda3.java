package com.android.keyguard;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPatternViewController$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ KeyguardPatternViewController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardPatternViewController keyguardPatternViewController = this.f$0;
        keyguardPatternViewController.getKeyguardSecurityCallback().reset();
        keyguardPatternViewController.getKeyguardSecurityCallback().onCancelClicked();
    }
}
