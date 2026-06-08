package com.android.systemui.deviceentry.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockStatus {
    public final DeviceUnlockSource deviceUnlockSource;
    public final boolean isUnlocked;

    public DeviceUnlockStatus(boolean z, DeviceUnlockSource deviceUnlockSource) {
        this.isUnlocked = z;
        this.deviceUnlockSource = deviceUnlockSource;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeviceUnlockStatus)) {
            return false;
        }
        DeviceUnlockStatus deviceUnlockStatus = (DeviceUnlockStatus) obj;
        return this.isUnlocked == deviceUnlockStatus.isUnlocked && Intrinsics.areEqual(this.deviceUnlockSource, deviceUnlockStatus.deviceUnlockSource);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isUnlocked) * 31;
        DeviceUnlockSource deviceUnlockSource = this.deviceUnlockSource;
        return iHashCode + (deviceUnlockSource == null ? 0 : deviceUnlockSource.hashCode());
    }

    public final String toString() {
        return "DeviceUnlockStatus(isUnlocked=" + this.isUnlocked + ", deviceUnlockSource=" + this.deviceUnlockSource + ")";
    }
}
