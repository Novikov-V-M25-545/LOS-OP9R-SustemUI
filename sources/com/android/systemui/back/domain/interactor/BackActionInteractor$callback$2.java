package com.android.systemui.back.domain.interactor;

import android.window.OnBackInvokedCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BackActionInteractor$callback$2 implements OnBackInvokedCallback {
    public /* synthetic */ BackActionInteractor this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.onBackRequested();
    }
}
