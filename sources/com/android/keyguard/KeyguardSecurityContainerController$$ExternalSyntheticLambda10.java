package com.android.keyguard;

import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSecurityContainerController$$ExternalSyntheticLambda10 implements Supplier {
    public /* synthetic */ KeyguardSecurityContainerController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        KeyguardSecurityContainerController keyguardSecurityContainerController = this.f$0;
        return keyguardSecurityContainerController.mSecurityModel.getSecurityMode(keyguardSecurityContainerController.mSelectedUserInteractor.getSelectedUserId());
    }
}
