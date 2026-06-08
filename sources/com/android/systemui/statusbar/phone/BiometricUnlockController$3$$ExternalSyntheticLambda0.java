package com.android.systemui.statusbar.phone;

import com.android.systemui.statusbar.phone.BiometricUnlockController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BiometricUnlockController$3$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BiometricUnlockController.AnonymousClass3 f$0;
    public /* synthetic */ BiometricUnlockController.PendingAuthenticated f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BiometricUnlockController.AnonymousClass3 anonymousClass3 = this.f$0;
        BiometricUnlockController.PendingAuthenticated pendingAuthenticated = this.f$1;
        anonymousClass3.this$0.onBiometricAuthenticated(pendingAuthenticated.userId, pendingAuthenticated.biometricSourceType, pendingAuthenticated.isStrongBiometric);
    }
}
