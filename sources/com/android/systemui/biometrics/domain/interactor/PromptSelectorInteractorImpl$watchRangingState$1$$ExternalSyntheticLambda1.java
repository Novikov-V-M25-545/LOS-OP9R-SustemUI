package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.IIdentityCheckStateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PromptSelectorInteractorImpl$watchRangingState$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ PromptSelectorInteractorImpl f$0;
    public /* synthetic */ PromptSelectorInteractorImpl$watchRangingState$1$identityCheckStateListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.f$0;
        IIdentityCheckStateListener iIdentityCheckStateListener = this.f$1;
        BiometricManager biometricManager = promptSelectorInteractorImpl.biometricManager;
        if (biometricManager != null) {
            biometricManager.unregisterIdentityCheckStateListener(iIdentityCheckStateListener);
        }
        return Unit.INSTANCE;
    }
}
