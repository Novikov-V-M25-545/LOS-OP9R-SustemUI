package com.android.keyguard;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ KeyguardSecurityContainerController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
        if (((Boolean) obj).booleanValue()) {
            KeyguardSecurityContainer keyguardSecurityContainer = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
            keyguardSecurityContainer.mTransparentModeEnabled = true;
            keyguardSecurityContainer.reloadBackgroundColor();
        } else {
            KeyguardSecurityContainer keyguardSecurityContainer2 = (KeyguardSecurityContainer) keyguardSecurityContainerController.mView;
            keyguardSecurityContainer2.mTransparentModeEnabled = false;
            keyguardSecurityContainer2.reloadBackgroundColor();
        }
    }
}
