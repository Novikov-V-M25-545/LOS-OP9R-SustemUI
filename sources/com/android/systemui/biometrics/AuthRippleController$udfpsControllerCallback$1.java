package com.android.systemui.biometrics;

import com.android.systemui.biometrics.UdfpsController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthRippleController$udfpsControllerCallback$1 implements UdfpsController.Callback {
    public /* synthetic */ AuthRippleController this$0;

    @Override // com.android.systemui.biometrics.UdfpsController.Callback
    public final void onFingerDown() {
        AuthRippleController authRippleController = this.this$0;
        if (authRippleController.keyguardUpdateMonitor.isFingerprintDetectionRunning()) {
            AuthRippleController.access$showDwellRipple(authRippleController);
        }
    }

    @Override // com.android.systemui.biometrics.UdfpsController.Callback
    public final void onFingerUp() {
        ((AuthRippleView) this.this$0.mView).retractDwellRipple();
    }
}
