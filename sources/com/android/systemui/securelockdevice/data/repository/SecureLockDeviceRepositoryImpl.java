package com.android.systemui.securelockdevice.data.repository;

import android.security.authenticationpolicy.AuthenticationPolicyManager;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl;
import com.android.systemui.keyguard.data.repository.BiometricSettingsRepositoryImpl$special$$inlined$map$1;
import java.util.concurrent.Executor;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SecureLockDeviceRepositoryImpl {
    public final CallbackFlowBuilder isSecureLockDeviceEnabled;
    public final BiometricSettingsRepositoryImpl$special$$inlined$map$1 requiresPrimaryAuthForSecureLockDevice;
    public final BiometricSettingsRepositoryImpl$special$$inlined$map$1 requiresStrongBiometricAuthForSecureLockDevice;
    public final StateFlowImpl suppressBouncerMessageUpdates = StateFlowKt.MutableStateFlow(Boolean.FALSE);

    public SecureLockDeviceRepositoryImpl(Executor executor, AuthenticationPolicyManager authenticationPolicyManager, BiometricSettingsRepositoryImpl biometricSettingsRepositoryImpl) {
        this.isSecureLockDeviceEnabled = FlowKt.callbackFlow(new SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1(authenticationPolicyManager, executor, null));
        this.requiresPrimaryAuthForSecureLockDevice = biometricSettingsRepositoryImpl.requiresPrimaryAuthForSecureLockDevice;
        this.requiresStrongBiometricAuthForSecureLockDevice = biometricSettingsRepositoryImpl.requiresStrongBiometricAuthForSecureLockDevice;
    }
}
