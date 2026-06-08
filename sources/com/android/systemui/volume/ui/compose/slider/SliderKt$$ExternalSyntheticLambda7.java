package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.haptics.ui.VolumeHapticsConfigs;
import com.android.systemui.volume.ui.compose.slider.Haptics;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ SliderHapticsViewModel.Factory f$0;
    public /* synthetic */ MutableInteractionSource f$1;
    public /* synthetic */ ClosedFloatingPointRange f$2;
    public /* synthetic */ Haptics.Enabled f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderHapticsViewModel.Factory factory = this.f$0;
        MutableInteractionSource mutableInteractionSource = this.f$1;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$2;
        Haptics.Enabled enabled = this.f$3;
        Orientation orientation = enabled.orientation;
        VolumeHapticsConfigs volumeHapticsConfigs = enabled.hapticConfigs;
        return factory.create(mutableInteractionSource, closedFloatingPointRange, orientation, volumeHapticsConfigs.hapticFeedbackConfig, volumeHapticsConfigs.sliderTrackerConfig);
    }
}
