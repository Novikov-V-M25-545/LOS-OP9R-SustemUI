package com.android.systemui.controls.management;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderSelectorActivity$mOnBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ ControlsProviderSelectorActivity this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.onBackPressed();
    }
}
