package com.android.systemui.biometrics;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthRippleController$authControllerCallback$1 implements AuthController.Callback {
    public /* synthetic */ AuthRippleController this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onAllAuthenticatorsRegistered(int i) {
        this.this$0.updateUdfpsDependentParams();
    }

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        this.this$0.updateUdfpsDependentParams();
    }
}
