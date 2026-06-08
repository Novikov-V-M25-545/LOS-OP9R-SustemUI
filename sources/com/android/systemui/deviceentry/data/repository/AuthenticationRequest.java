package com.android.systemui.deviceentry.data.repository;

import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRequest {
    public boolean fallbackToDetection;
    public FaceAuthUiEvent uiEvent;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationRequest)) {
            return false;
        }
        AuthenticationRequest authenticationRequest = (AuthenticationRequest) obj;
        return this.uiEvent == authenticationRequest.uiEvent && this.fallbackToDetection == authenticationRequest.fallbackToDetection;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.fallbackToDetection) + (this.uiEvent.hashCode() * 31);
    }

    public final String toString() {
        return "AuthenticationRequest(uiEvent=" + this.uiEvent + ", fallbackToDetection=" + this.fallbackToDetection + ")";
    }
}
