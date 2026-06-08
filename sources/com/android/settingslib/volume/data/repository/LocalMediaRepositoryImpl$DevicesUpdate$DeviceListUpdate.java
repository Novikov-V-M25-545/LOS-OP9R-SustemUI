package com.android.settingslib.volume.data.repository;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate {
    public List newDevices;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate) && Intrinsics.areEqual(this.newDevices, ((LocalMediaRepositoryImpl$DevicesUpdate$DeviceListUpdate) obj).newDevices);
    }

    public final int hashCode() {
        List list = this.newDevices;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        return "DeviceListUpdate(newDevices=" + this.newDevices + ")";
    }
}
