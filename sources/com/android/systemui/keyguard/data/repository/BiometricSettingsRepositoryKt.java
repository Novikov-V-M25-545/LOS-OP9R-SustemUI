package com.android.systemui.keyguard.data.repository;

import android.app.admin.DevicePolicyManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricSettingsRepositoryKt {
    public static final boolean isNotActive(DevicePolicyManager devicePolicyManager, int i, int i2) {
        return (devicePolicyManager.getKeyguardDisabledFeatures(null, i) & i2) == 0;
    }
}
