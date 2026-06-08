package com.android.systemui.biometrics.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintSensorInfo {
    public final SensorStrength strength;
    public final FingerprintSensorType type;

    public FingerprintSensorInfo(FingerprintSensorType fingerprintSensorType, SensorStrength sensorStrength) {
        this.type = fingerprintSensorType;
        this.strength = sensorStrength;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FingerprintSensorInfo)) {
            return false;
        }
        FingerprintSensorInfo fingerprintSensorInfo = (FingerprintSensorInfo) obj;
        return this.type == fingerprintSensorInfo.type && this.strength == fingerprintSensorInfo.strength;
    }

    public final int hashCode() {
        return this.strength.hashCode() + (this.type.hashCode() * 31);
    }

    public final String toString() {
        return "FingerprintSensorInfo(type=" + this.type + ", strength=" + this.strength + ")";
    }
}
