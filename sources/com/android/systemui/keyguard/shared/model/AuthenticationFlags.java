package com.android.systemui.keyguard.shared.model;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationFlags {
    public final int flag;
    public final boolean isInUserLockdown;
    public final boolean isPrimaryAuthRequiredAfterDpmLockdown;
    public final boolean isPrimaryAuthRequiredAfterLockout;
    public final boolean isPrimaryAuthRequiredAfterReboot;
    public final boolean isPrimaryAuthRequiredAfterTimeout;
    public final boolean isPrimaryAuthRequiredForSecureLockDevice;
    public final boolean isPrimaryAuthRequiredForUnattendedUpdate;
    public final boolean isSomeAuthRequiredAfterAdaptiveAuthRequest;
    public final boolean isStrongBiometricAuthRequiredForSecureLockDevice;
    public final boolean someAuthRequiredAfterTrustAgentExpired;
    public final boolean someAuthRequiredAfterUserRequest;
    public final boolean strongerAuthRequiredAfterNonStrongBiometricsTimeout;
    public final int userId;

    public AuthenticationFlags(int i, int i2) {
        this.userId = i;
        this.flag = i2;
        this.isInUserLockdown = AuthenticationFlagsKt.access$containsFlag(i2, 32);
        this.isPrimaryAuthRequiredAfterReboot = AuthenticationFlagsKt.access$containsFlag(i2, 1);
        this.isPrimaryAuthRequiredAfterTimeout = AuthenticationFlagsKt.access$containsFlag(i2, 16);
        this.isPrimaryAuthRequiredAfterLockout = AuthenticationFlagsKt.access$containsFlag(i2, 8);
        this.isPrimaryAuthRequiredAfterDpmLockdown = AuthenticationFlagsKt.access$containsFlag(i2, 2);
        this.isPrimaryAuthRequiredForSecureLockDevice = AuthenticationFlagsKt.access$containsFlag(i2, LineageHardwareManager.FEATURE_TOUCH_HOVERING);
        this.isStrongBiometricAuthRequiredForSecureLockDevice = AuthenticationFlagsKt.access$containsFlag(i2, LineageHardwareManager.FEATURE_AUTO_CONTRAST);
        this.someAuthRequiredAfterUserRequest = AuthenticationFlagsKt.access$containsFlag(i2, 4);
        this.someAuthRequiredAfterTrustAgentExpired = AuthenticationFlagsKt.access$containsFlag(i2, LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT);
        this.isPrimaryAuthRequiredForUnattendedUpdate = AuthenticationFlagsKt.access$containsFlag(i2, 64);
        this.strongerAuthRequiredAfterNonStrongBiometricsTimeout = AuthenticationFlagsKt.access$containsFlag(i2, 128);
        this.isSomeAuthRequiredAfterAdaptiveAuthRequest = AuthenticationFlagsKt.access$containsFlag(i2, 512);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationFlags)) {
            return false;
        }
        AuthenticationFlags authenticationFlags = (AuthenticationFlags) obj;
        return this.userId == authenticationFlags.userId && this.flag == authenticationFlags.flag;
    }

    public final int hashCode() {
        return Integer.hashCode(this.flag) + (Integer.hashCode(this.userId) * 31);
    }

    public final String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m(this.userId, this.flag, "AuthenticationFlags(userId=", ", flag=", ")");
    }
}
