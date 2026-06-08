package com.android.systemui.deviceentry.shared.model;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FailedFaceAuthenticationStatus extends FaceAuthenticationStatus {
    public long createdAt;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FailedFaceAuthenticationStatus) && this.createdAt == ((FailedFaceAuthenticationStatus) obj).createdAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt);
    }

    public final String toString() {
        return PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m("FailedFaceAuthenticationStatus(createdAt=", ")", this.createdAt);
    }
}
