package com.android.systemui.volume.haptics.ui;

import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeHapticsConfigs {
    public SliderHapticFeedbackConfig hapticFeedbackConfig;
    public SeekableSliderTrackerConfig sliderTrackerConfig;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VolumeHapticsConfigs)) {
            return false;
        }
        VolumeHapticsConfigs volumeHapticsConfigs = (VolumeHapticsConfigs) obj;
        return Intrinsics.areEqual(this.hapticFeedbackConfig, volumeHapticsConfigs.hapticFeedbackConfig) && Intrinsics.areEqual(this.sliderTrackerConfig, volumeHapticsConfigs.sliderTrackerConfig);
    }

    public final int hashCode() {
        return this.sliderTrackerConfig.hashCode() + (this.hapticFeedbackConfig.hashCode() * 31);
    }

    public final String toString() {
        return "VolumeHapticsConfigs(hapticFeedbackConfig=" + this.hapticFeedbackConfig + ", sliderTrackerConfig=" + this.sliderTrackerConfig + ")";
    }
}
