package com.android.systemui.deviceentry.shared.model;

import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceDetectionStatus {
    public long createdAt;
    public boolean isStrongBiometric;
    public int sensorId;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceDetectionStatus)) {
            return false;
        }
        FaceDetectionStatus faceDetectionStatus = (FaceDetectionStatus) obj;
        return this.sensorId == faceDetectionStatus.sensorId && this.userId == faceDetectionStatus.userId && this.isStrongBiometric == faceDetectionStatus.isStrongBiometric && this.createdAt == faceDetectionStatus.createdAt;
    }

    public final int hashCode() {
        return Long.hashCode(this.createdAt) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.userId, Integer.hashCode(this.sensorId) * 31, 31), 31, this.isStrongBiometric);
    }

    public final String toString() {
        int i = this.sensorId;
        int i2 = this.userId;
        boolean z = this.isStrongBiometric;
        long j = this.createdAt;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "FaceDetectionStatus(sensorId=", ", userId=", ", isStrongBiometric=");
        sbM.append(z);
        sbM.append(", createdAt=");
        sbM.append(j);
        sbM.append(")");
        return sbM.toString();
    }
}
