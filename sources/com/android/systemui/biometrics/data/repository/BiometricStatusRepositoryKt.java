package com.android.systemui.biometrics.data.repository;

import com.android.systemui.biometrics.shared.model.AuthenticationReason;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricStatusRepositoryKt {
    public static final AuthenticationReason access$toAuthenticationReason(int i) {
        switch (i) {
            case 1:
                return new AuthenticationReason.SettingsAuthentication(AuthenticationReason.SettingsOperations.ENROLL_FIND_SENSOR);
            case 2:
                return new AuthenticationReason.SettingsAuthentication(AuthenticationReason.SettingsOperations.ENROLL_ENROLLING);
            case 3:
                return AuthenticationReason.BiometricPromptAuthentication.INSTANCE;
            case 4:
                return AuthenticationReason.DeviceEntryAuthentication.INSTANCE;
            case 5:
                return AuthenticationReason.OtherAuthentication.INSTANCE;
            case 6:
                return new AuthenticationReason.SettingsAuthentication(AuthenticationReason.SettingsOperations.OTHER);
            default:
                return AuthenticationReason.Unknown.INSTANCE;
        }
    }
}
