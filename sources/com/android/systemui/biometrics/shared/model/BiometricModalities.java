package com.android.systemui.biometrics.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricModalities {
    public final FaceSensorInfo faceSensorInfo;
    public final FingerprintSensorInfo fingerprintSensorInfo;

    public BiometricModalities(FingerprintSensorInfo fingerprintSensorInfo, FaceSensorInfo faceSensorInfo) {
        this.fingerprintSensorInfo = fingerprintSensorInfo;
        this.faceSensorInfo = faceSensorInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricModalities)) {
            return false;
        }
        BiometricModalities biometricModalities = (BiometricModalities) obj;
        return Intrinsics.areEqual(this.fingerprintSensorInfo, biometricModalities.fingerprintSensorInfo) && Intrinsics.areEqual(this.faceSensorInfo, biometricModalities.faceSensorInfo);
    }

    public final boolean getHasFace() {
        return this.faceSensorInfo != null;
    }

    public final boolean getHasFaceAndFingerprint() {
        return getHasFingerprint() && getHasFace();
    }

    public final boolean getHasFaceOnly() {
        return this.faceSensorInfo != null && this.fingerprintSensorInfo == null;
    }

    public final boolean getHasFingerprint() {
        return this.fingerprintSensorInfo != null;
    }

    public final boolean getHasSfps() {
        if (!getHasFingerprint()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        fingerprintSensorInfo.getClass();
        return fingerprintSensorInfo.type == FingerprintSensorType.POWER_BUTTON;
    }

    public final boolean getHasUdfps() {
        if (!getHasFingerprint()) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        fingerprintSensorInfo.getClass();
        return fingerprintSensorInfo.type == FingerprintSensorType.UDFPS_OPTICAL || fingerprintSensorInfo.type == FingerprintSensorType.UDFPS_ULTRASONIC;
    }

    public final int hashCode() {
        FingerprintSensorInfo fingerprintSensorInfo = this.fingerprintSensorInfo;
        int iHashCode = (fingerprintSensorInfo == null ? 0 : fingerprintSensorInfo.hashCode()) * 31;
        FaceSensorInfo faceSensorInfo = this.faceSensorInfo;
        return iHashCode + (faceSensorInfo != null ? faceSensorInfo.hashCode() : 0);
    }

    public final boolean isFaceStrong() {
        FaceSensorInfo faceSensorInfo = this.faceSensorInfo;
        return (faceSensorInfo != null ? faceSensorInfo.strength : null) == SensorStrength.STRONG;
    }

    public final String toString() {
        return "BiometricModalities(fingerprintSensorInfo=" + this.fingerprintSensorInfo + ", faceSensorInfo=" + this.faceSensorInfo + ")";
    }
}
