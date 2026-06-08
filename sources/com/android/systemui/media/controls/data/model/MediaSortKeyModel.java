package com.android.systemui.media.controls.data.model;

import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaSortKeyModel {
    public boolean active;
    public InstanceId instanceId;
    public Boolean isPlaying;
    public boolean isResume;
    public long lastActive;
    public String notificationKey;
    public int playbackLocation;
    public long updateTime;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaSortKeyModel)) {
            return false;
        }
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj;
        return Intrinsics.areEqual(this.isPlaying, mediaSortKeyModel.isPlaying) && this.playbackLocation == mediaSortKeyModel.playbackLocation && this.active == mediaSortKeyModel.active && this.isResume == mediaSortKeyModel.isResume && this.lastActive == mediaSortKeyModel.lastActive && Intrinsics.areEqual(this.notificationKey, mediaSortKeyModel.notificationKey) && this.updateTime == mediaSortKeyModel.updateTime && Intrinsics.areEqual(this.instanceId, mediaSortKeyModel.instanceId);
    }

    public final int hashCode() {
        Boolean bool = this.isPlaying;
        int iM = Scale$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.playbackLocation, (bool == null ? 0 : bool.hashCode()) * 31, 31), 31, this.active), 31, this.isResume), 31, this.lastActive);
        String str = this.notificationKey;
        int iM2 = Scale$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.updateTime);
        InstanceId instanceId = this.instanceId;
        return iM2 + (instanceId != null ? instanceId.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.isPlaying;
        int i = this.playbackLocation;
        boolean z = this.active;
        boolean z2 = this.isResume;
        long j = this.lastActive;
        String str = this.notificationKey;
        long j2 = this.updateTime;
        InstanceId instanceId = this.instanceId;
        StringBuilder sb = new StringBuilder("MediaSortKeyModel(isPlaying=");
        sb.append(bool);
        sb.append(", playbackLocation=");
        sb.append(i);
        sb.append(", active=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isResume=", ", lastActive=", sb, z, z2);
        sb.append(j);
        sb.append(", notificationKey=");
        sb.append(str);
        sb.append(", updateTime=");
        sb.append(j2);
        sb.append(", instanceId=");
        sb.append(instanceId);
        sb.append(")");
        return sb.toString();
    }
}
