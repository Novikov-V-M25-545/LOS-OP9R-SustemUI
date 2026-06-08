package com.android.systemui.biometrics;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AuthContainerView$$ExternalSyntheticLambda1 implements View.OnKeyListener {
    public /* synthetic */ AuthContainerView f$0;

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        AuthContainerView authContainerView = this.f$0;
        authContainerView.getClass();
        if (i != 4) {
            return false;
        }
        if (keyEvent.getAction() == 1) {
            authContainerView.onBackInvoked();
        }
        return true;
    }
}
