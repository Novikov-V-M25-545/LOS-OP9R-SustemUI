package com.android.systemui.biometrics.ui.binder;

import android.window.OnBackInvokedCallback;
import com.android.systemui.biometrics.AuthContainerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialPasswordViewBinder$bind$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ AuthContainerView $host;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        AuthContainerView authContainerView = this.$host;
        authContainerView.sendEarlyUserCanceled();
        authContainerView.animateAway(3, true);
    }
}
