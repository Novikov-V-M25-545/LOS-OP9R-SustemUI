package com.android.systemui.biometrics.shared.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricUserInfo {
    public final int deviceCredentialOwnerId;
    public final int userId;
    public final int userIdForPasswordEntry;

    public BiometricUserInfo(int i, int i2, int i3) {
        this.userId = i;
        this.deviceCredentialOwnerId = i2;
        this.userIdForPasswordEntry = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BiometricUserInfo)) {
            return false;
        }
        BiometricUserInfo biometricUserInfo = (BiometricUserInfo) obj;
        return this.userId == biometricUserInfo.userId && this.deviceCredentialOwnerId == biometricUserInfo.deviceCredentialOwnerId && this.userIdForPasswordEntry == biometricUserInfo.userIdForPasswordEntry;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userIdForPasswordEntry) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deviceCredentialOwnerId, Integer.hashCode(this.userId) * 31, 31);
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(this.userId, this.deviceCredentialOwnerId, "BiometricUserInfo(userId=", ", deviceCredentialOwnerId=", ", userIdForPasswordEntry="), this.userIdForPasswordEntry, ")");
    }
}
