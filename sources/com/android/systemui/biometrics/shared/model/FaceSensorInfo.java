package com.android.systemui.biometrics.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceSensorInfo {
    public int id;
    public SensorStrength strength;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceSensorInfo)) {
            return false;
        }
        FaceSensorInfo faceSensorInfo = (FaceSensorInfo) obj;
        return this.id == faceSensorInfo.id && this.strength == faceSensorInfo.strength;
    }

    public final int hashCode() {
        return this.strength.hashCode() + (Integer.hashCode(this.id) * 31);
    }

    public final String toString() {
        return "FaceSensorInfo(id=" + this.id + ", strength=" + this.strength + ")";
    }
}
