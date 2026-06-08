package com.android.systemui.flashlight.ui.composable;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.ClosedFloatRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SliderHapticsViewModel.Factory f$0;
    public /* synthetic */ MutableInteractionSource f$1;
    public /* synthetic */ ClosedFloatRange f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.create(this.f$1, this.f$2, Orientation.Vertical, new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.0f, 0.0f, 0, 1.0f, 0.0f, 0.0f, null, 32511), new SeekableSliderTrackerConfig(15, 0.0f, 0.0f));
    }
}
