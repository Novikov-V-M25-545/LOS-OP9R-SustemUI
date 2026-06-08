package com.android.systemui.user;

import android.app.Dialog;
import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CreateUserActivity$$ExternalSyntheticLambda3 implements OnBackInvokedCallback {
    public /* synthetic */ CreateUserActivity f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        CreateUserActivity createUserActivity = this.f$0;
        int i = CreateUserActivity.$r8$clinit;
        Dialog dialog = createUserActivity.mSetupUserDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        createUserActivity.finish();
    }
}
