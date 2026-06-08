package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.policy.KeyguardStateController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardBypassController$faceAuthEnabledChangedCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ KeyguardBypassController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onFaceEnrolledChanged() {
        this.this$0.notifyListeners$2();
    }
}
