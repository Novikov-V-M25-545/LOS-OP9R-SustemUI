package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ AuthenticationPolicyManager f$0;
    public /* synthetic */ SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AuthenticationPolicyManager authenticationPolicyManager = this.f$0;
        SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 = this.f$1;
        if (authenticationPolicyManager != null) {
            authenticationPolicyManager.unregisterSecureLockDeviceStatusListener(secureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1);
        }
        return Unit.INSTANCE;
    }
}
