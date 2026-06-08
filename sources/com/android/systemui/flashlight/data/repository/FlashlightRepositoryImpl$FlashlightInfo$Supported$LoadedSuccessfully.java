package com.android.systemui.flashlight.data.repository;

import com.android.systemui.flashlight.data.repository.FlashlightRepositoryImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully implements FlashlightRepositoryImpl.FlashlightInfo {
    public String cameraId;
    public Integer defaultLevel;
    public boolean hasAdjustableLevels;
    public Integer maxLevel;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully)) {
            return false;
        }
        FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully = (FlashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully) obj;
        return Intrinsics.areEqual(this.cameraId, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.cameraId) && Intrinsics.areEqual(this.defaultLevel, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.defaultLevel) && Intrinsics.areEqual(this.maxLevel, flashlightRepositoryImpl$FlashlightInfo$Supported$LoadedSuccessfully.maxLevel);
    }

    public final int hashCode() {
        int iHashCode = this.cameraId.hashCode() * 31;
        Integer num = this.defaultLevel;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxLevel;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "LoadedSuccessfully(cameraId=" + this.cameraId + ", defaultLevel=" + this.defaultLevel + ", maxLevel=" + this.maxLevel + ")";
    }
}
