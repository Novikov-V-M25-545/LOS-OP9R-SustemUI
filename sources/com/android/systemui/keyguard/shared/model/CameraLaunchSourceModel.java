package com.android.systemui.keyguard.shared.model;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CameraLaunchSourceModel {
    public final long detectedTime;
    public final boolean isSecureCamera;
    public final CameraLaunchType type;

    public CameraLaunchSourceModel(CameraLaunchType cameraLaunchType, boolean z, int i) {
        cameraLaunchType = (i & 1) != 0 ? CameraLaunchType.IGNORE : cameraLaunchType;
        z = (i & 2) != 0 ? false : z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.type = cameraLaunchType;
        this.isSecureCamera = z;
        this.detectedTime = jCurrentTimeMillis;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CameraLaunchSourceModel)) {
            return false;
        }
        CameraLaunchSourceModel cameraLaunchSourceModel = (CameraLaunchSourceModel) obj;
        return this.type == cameraLaunchSourceModel.type && this.isSecureCamera == cameraLaunchSourceModel.isSecureCamera && this.detectedTime == cameraLaunchSourceModel.detectedTime;
    }

    public final int hashCode() {
        return Long.hashCode(this.detectedTime) + TransitionData$$ExternalSyntheticOutline0.m(this.type.hashCode() * 31, 31, this.isSecureCamera);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraLaunchSourceModel(type=");
        sb.append(this.type);
        sb.append(", isSecureCamera=");
        sb.append(this.isSecureCamera);
        sb.append(", detectedTime=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(this.detectedTime, ")", sb);
    }
}
