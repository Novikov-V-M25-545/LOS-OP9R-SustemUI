package com.android.systemui.volume.haptics.ui;

import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackFilter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VolumeHapticsConfigsProvider {
    public static VolumeHapticsConfigs provideConfigs(float f, SliderHapticFeedbackFilter sliderHapticFeedbackFilter) {
        SeekableSliderTrackerConfig seekableSliderTrackerConfig;
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig;
        if (f == 0.0f) {
            sliderHapticFeedbackConfig = new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.1f, 0.02f, 4, 0.5f, 0.0f, 0.0f, sliderHapticFeedbackFilter, 15919);
            seekableSliderTrackerConfig = new SeekableSliderTrackerConfig(3, 0.01f, 0.99f);
        } else {
            SliderHapticFeedbackConfig sliderHapticFeedbackConfig2 = new SliderHapticFeedbackConfig(0.2f, 0.5f, 0.2f, 0.0f, 0, 0.1f, 0.2f, f, sliderHapticFeedbackFilter, 5795);
            seekableSliderTrackerConfig = new SeekableSliderTrackerConfig(3, 0.0f, 1.0f);
            sliderHapticFeedbackConfig = sliderHapticFeedbackConfig2;
        }
        VolumeHapticsConfigs volumeHapticsConfigs = new VolumeHapticsConfigs();
        volumeHapticsConfigs.hapticFeedbackConfig = sliderHapticFeedbackConfig;
        volumeHapticsConfigs.sliderTrackerConfig = seekableSliderTrackerConfig;
        VarHandle.storeStoreFence();
        return volumeHapticsConfigs;
    }
}
