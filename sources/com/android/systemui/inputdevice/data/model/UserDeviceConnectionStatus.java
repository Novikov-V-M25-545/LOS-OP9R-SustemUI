package com.android.systemui.inputdevice.data.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserDeviceConnectionStatus {
    public final boolean isConnected;
    public final int userId;

    public UserDeviceConnectionStatus(int i, boolean z) {
        this.isConnected = z;
        this.userId = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserDeviceConnectionStatus)) {
            return false;
        }
        UserDeviceConnectionStatus userDeviceConnectionStatus = (UserDeviceConnectionStatus) obj;
        return this.isConnected == userDeviceConnectionStatus.isConnected && this.userId == userDeviceConnectionStatus.userId;
    }

    public final int hashCode() {
        return Integer.hashCode(this.userId) + (Boolean.hashCode(this.isConnected) * 31);
    }

    public final String toString() {
        return "UserDeviceConnectionStatus(isConnected=" + this.isConnected + ", userId=" + this.userId + ")";
    }
}
