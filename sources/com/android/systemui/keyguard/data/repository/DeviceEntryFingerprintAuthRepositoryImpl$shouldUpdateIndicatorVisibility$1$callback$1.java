package com.android.systemui.keyguard.data.repository;

import android.hardware.biometrics.BiometricSourceType;
import com.android.keyguard.KeyguardUpdateMonitorCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$callback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ DeviceEntryFingerprintAuthRepositoryImpl$shouldUpdateIndicatorVisibility$1$$ExternalSyntheticLambda0 $sendShouldUpdateIndicatorVisibility;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
        this.$sendShouldUpdateIndicatorVisibility.invoke(Boolean.TRUE);
    }

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onStrongAuthStateChanged(int i) {
        this.$sendShouldUpdateIndicatorVisibility.invoke(Boolean.TRUE);
    }
}
