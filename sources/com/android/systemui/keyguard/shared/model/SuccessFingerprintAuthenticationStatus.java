package com.android.systemui.keyguard.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuccessFingerprintAuthenticationStatus extends FingerprintAuthenticationStatus {
    public boolean isStrongBiometric;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuccessFingerprintAuthenticationStatus)) {
            return false;
        }
        SuccessFingerprintAuthenticationStatus successFingerprintAuthenticationStatus = (SuccessFingerprintAuthenticationStatus) obj;
        return this.userId == successFingerprintAuthenticationStatus.userId && this.isStrongBiometric == successFingerprintAuthenticationStatus.isStrongBiometric;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isStrongBiometric) + (Integer.hashCode(this.userId) * 31);
    }

    public final String toString() {
        return "SuccessFingerprintAuthenticationStatus(userId=" + this.userId + ", isStrongBiometric=" + this.isStrongBiometric + ")";
    }
}
