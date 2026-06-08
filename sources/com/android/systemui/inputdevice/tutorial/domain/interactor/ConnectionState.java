package com.android.systemui.inputdevice.tutorial.domain.interactor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConnectionState {
    public final boolean keyboardConnected;
    public final boolean touchpadConnected;

    public ConnectionState(boolean z, boolean z2) {
        this.keyboardConnected = z;
        this.touchpadConnected = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ConnectionState)) {
            return false;
        }
        ConnectionState connectionState = (ConnectionState) obj;
        return this.keyboardConnected == connectionState.keyboardConnected && this.touchpadConnected == connectionState.touchpadConnected;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.touchpadConnected) + (Boolean.hashCode(this.keyboardConnected) * 31);
    }

    public final String toString() {
        return "ConnectionState(keyboardConnected=" + this.keyboardConnected + ", touchpadConnected=" + this.touchpadConnected + ")";
    }
}
