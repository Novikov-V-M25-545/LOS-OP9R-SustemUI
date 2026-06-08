package com.android.systemui.statusbar.policy;

import android.window.OnBackInvokedCallback;
import com.android.systemui.statusbar.policy.RemoteInputView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RemoteInputView$RemoteEditText$$ExternalSyntheticLambda1 implements OnBackInvokedCallback {
    public /* synthetic */ RemoteInputView.RemoteEditText f$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        RemoteInputView.RemoteEditText remoteEditText = this.f$0;
        int i = RemoteInputView.RemoteEditText.$r8$clinit;
        remoteEditText.defocusIfNeeded(true);
    }
}
