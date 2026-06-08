package com.android.systemui.deviceentry.shared.model;

import android.hardware.face.FaceManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SuccessFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public long createdAt;
    public FaceManager.AuthenticationResult successResult;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuccessFaceAuthenticationStatus)) {
            return false;
        }
        SuccessFaceAuthenticationStatus successFaceAuthenticationStatus = (SuccessFaceAuthenticationStatus) obj;
        return Intrinsics.areEqual(this.successResult, successFaceAuthenticationStatus.successResult) && this.createdAt == successFaceAuthenticationStatus.createdAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt) + (this.successResult.hashCode() * 31);
    }

    public final String toString() {
        return "SuccessFaceAuthenticationStatus(successResult=" + this.successResult + ", createdAt=" + this.createdAt + ")";
    }
}
