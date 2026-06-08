package com.android.systemui.securelockdevice.dagger;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.securelockdevice.data.repository.SecureLockDeviceRepositoryImpl;
import dagger.internal.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SecureLockDeviceModule_Companion_ProvidesSecureLockDeviceRepositoryFactory implements Provider {
    public static SecureLockDeviceRepositoryImpl providesSecureLockDeviceRepository(Executor executor, AuthenticationPolicyManager authenticationPolicyManager, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl) {
        return new SecureLockDeviceRepositoryImpl(executor, authenticationPolicyManager, biometricSettingsRepositoryImpl);
    }
}
