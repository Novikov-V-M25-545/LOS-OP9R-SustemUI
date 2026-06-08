package com.android.systemui.statusbar;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardIndicationController$$ExternalSyntheticLambda9 implements View.OnClickListener {
    public /* synthetic */ KeyguardIndicationController f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        KeyguardIndicationController keyguardIndicationController = this.f$0;
        if (keyguardIndicationController.mFalsingManager.isFalseTap(1)) {
            return;
        }
        keyguardIndicationController.mUserLogoutInteractor.logOut();
    }
}
