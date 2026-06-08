package com.android.systemui;

import android.graphics.Path;
import android.graphics.Rect;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraProtectionInfo {
    public final Rect bounds;
    public final Path cutoutProtectionPath;
    public final String displayUniqueId;
    public final String logicalCameraId;
    public final String physicalCameraId;

    public CameraProtectionInfo(String str, String str2, Path path, Rect rect, String str3) {
        this.logicalCameraId = str;
        this.physicalCameraId = str2;
        this.cutoutProtectionPath = path;
        this.bounds = rect;
        this.displayUniqueId = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraProtectionInfo)) {
            return false;
        }
        CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) obj;
        return Intrinsics.areEqual(this.logicalCameraId, cameraProtectionInfo.logicalCameraId) && Intrinsics.areEqual(this.physicalCameraId, cameraProtectionInfo.physicalCameraId) && Intrinsics.areEqual(this.cutoutProtectionPath, cameraProtectionInfo.cutoutProtectionPath) && Intrinsics.areEqual(this.bounds, cameraProtectionInfo.bounds) && Intrinsics.areEqual(this.displayUniqueId, cameraProtectionInfo.displayUniqueId);
    }

    public final int hashCode() {
        int iHashCode = this.logicalCameraId.hashCode() * 31;
        String str = this.physicalCameraId;
        int iHashCode2 = (this.bounds.hashCode() + ((this.cutoutProtectionPath.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31;
        String str2 = this.displayUniqueId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        Path path = this.cutoutProtectionPath;
        Rect rect = this.bounds;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("CameraProtectionInfo(logicalCameraId=", this.logicalCameraId, ", physicalCameraId=", this.physicalCameraId, ", cutoutProtectionPath=");
        sbM.append(path);
        sbM.append(", bounds=");
        sbM.append(rect);
        sbM.append(", displayUniqueId=");
        return MediaType$$ExternalSyntheticOutline0.m(sbM, this.displayUniqueId, ")");
    }
}
