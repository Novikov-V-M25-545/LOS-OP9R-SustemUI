package com.android.systemui.biometrics.data.repository;

import android.graphics.Point;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraInfo {
    public String cameraId;
    public Point cameraLocation;
    public String cameraPhysicalId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraInfo)) {
            return false;
        }
        CameraInfo cameraInfo = (CameraInfo) obj;
        return Intrinsics.areEqual(this.cameraId, cameraInfo.cameraId) && Intrinsics.areEqual(this.cameraPhysicalId, cameraInfo.cameraPhysicalId) && Intrinsics.areEqual(this.cameraLocation, cameraInfo.cameraLocation);
    }

    public final int hashCode() {
        int iHashCode = this.cameraId.hashCode() * 31;
        String str = this.cameraPhysicalId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Point point = this.cameraLocation;
        return iHashCode2 + (point != null ? point.hashCode() : 0);
    }

    public final String toString() {
        String str = this.cameraId;
        String str2 = this.cameraPhysicalId;
        Point point = this.cameraLocation;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("CameraInfo(cameraId=", str, ", cameraPhysicalId=", str2, ", cameraLocation=");
        sbM.append(point);
        sbM.append(")");
        return sbM.toString();
    }
}
