package com.android.systemui.volume.dialog.ringer.shared.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.shared.model.RingerMode;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogRingerModel {
    public List availableModes;
    public int currentRingerMode;
    public boolean isMuted;
    public boolean isSingleVolume;
    public int level;
    public int levelMax;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeDialogRingerModel)) {
            return false;
        }
        VolumeDialogRingerModel volumeDialogRingerModel = (VolumeDialogRingerModel) obj;
        if (!Intrinsics.areEqual(this.availableModes, volumeDialogRingerModel.availableModes)) {
            return false;
        }
        int i = this.currentRingerMode;
        int i2 = volumeDialogRingerModel.currentRingerMode;
        Set set = RingerMode.supportedRingerModes;
        return i == i2 && this.isMuted == volumeDialogRingerModel.isMuted && this.level == volumeDialogRingerModel.level && this.levelMax == volumeDialogRingerModel.levelMax && this.isSingleVolume == volumeDialogRingerModel.isSingleVolume;
    }

    public final int hashCode() {
        int iHashCode = this.availableModes.hashCode() * 31;
        int i = this.currentRingerMode;
        Set set = RingerMode.supportedRingerModes;
        return Boolean.hashCode(this.isSingleVolume) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.levelMax, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.level, TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(i, iHashCode, 31), 31, this.isMuted), 31), 31);
    }

    public final String toString() {
        return "VolumeDialogRingerModel(availableModes=" + this.availableModes + ", currentRingerMode=" + RingerMode.m923toStringimpl(this.currentRingerMode) + ", isMuted=" + this.isMuted + ", level=" + this.level + ", levelMax=" + this.levelMax + ", isSingleVolume=" + this.isSingleVolume + ")";
    }
}
