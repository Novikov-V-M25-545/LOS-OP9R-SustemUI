package com.android.systemui.authentication.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationResultModel {
    public final boolean isSuccessful;
    public final int lockoutDurationMs;

    public AuthenticationResultModel(int i, boolean z) {
        this.isSuccessful = z;
        this.lockoutDurationMs = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationResultModel)) {
            return false;
        }
        AuthenticationResultModel authenticationResultModel = (AuthenticationResultModel) obj;
        return this.isSuccessful == authenticationResultModel.isSuccessful && this.lockoutDurationMs == authenticationResultModel.lockoutDurationMs;
    }

    public final int hashCode() {
        return Integer.hashCode(this.lockoutDurationMs) + (Boolean.hashCode(this.isSuccessful) * 31);
    }

    public final String toString() {
        return "AuthenticationResultModel(isSuccessful=" + this.isSuccessful + ", lockoutDurationMs=" + this.lockoutDurationMs + ")";
    }
}
