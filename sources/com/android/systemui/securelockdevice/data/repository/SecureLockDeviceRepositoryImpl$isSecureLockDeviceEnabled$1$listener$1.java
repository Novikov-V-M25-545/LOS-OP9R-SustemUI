package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$listener$1 implements AuthenticationPolicyManager.SecureLockDeviceStatusListener {
    public /* synthetic */ SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 $updateSecureLockDeviceEnabledState;

    public final void onSecureLockDeviceEnabledStatusChanged(boolean z) {
        this.$updateSecureLockDeviceEnabledState.invoke(Boolean.valueOf(z));
    }

    public final void onSecureLockDeviceAvailableStatusChanged(int i) {
    }
}
