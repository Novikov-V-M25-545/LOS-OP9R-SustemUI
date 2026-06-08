package com.android.settingslib.volume.shared.model;

import android.media.AudioSystem;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioStreamModel {
    public final int audioStream;
    public final boolean isAffectedByMute;
    public final boolean isAffectedByRingerMode;
    public final boolean isMuted;
    public final int maxVolume;
    public final int minVolume;
    public final int volume;

    public AudioStreamModel(int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3) {
        this.audioStream = i;
        this.volume = i2;
        this.minVolume = i3;
        this.maxVolume = i4;
        this.isAffectedByMute = z;
        this.isAffectedByRingerMode = z2;
        this.isMuted = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioStreamModel)) {
            return false;
        }
        AudioStreamModel audioStreamModel = (AudioStreamModel) obj;
        int i = audioStreamModel.audioStream;
        Set set = AudioStream.supportedStreamTypes;
        return this.audioStream == i && this.volume == audioStreamModel.volume && this.minVolume == audioStreamModel.minVolume && this.maxVolume == audioStreamModel.maxVolume && this.isAffectedByMute == audioStreamModel.isAffectedByMute && this.isAffectedByRingerMode == audioStreamModel.isAffectedByRingerMode && this.isMuted == audioStreamModel.isMuted;
    }

    public final int hashCode() {
        Set set = AudioStream.supportedStreamTypes;
        return Boolean.hashCode(this.isMuted) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.maxVolume, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.minVolume, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.volume, Integer.hashCode(this.audioStream) * 31, 31), 31), 31), 31, this.isAffectedByMute), 31, this.isAffectedByRingerMode);
    }

    public final String toString() {
        Set set = AudioStream.supportedStreamTypes;
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(this.volume, "AudioStreamModel(audioStream=", AudioSystem.streamToString(this.audioStream), ", volume=", ", minVolume=");
        ViewPager$$ExternalSyntheticOutline0.m(sbM791m, this.minVolume, ", maxVolume=", this.maxVolume, ", isAffectedByMute=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isAffectedByRingerMode=", ", isMuted=", sbM791m, this.isAffectedByMute, this.isAffectedByRingerMode);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM791m, this.isMuted, ")");
    }
}
