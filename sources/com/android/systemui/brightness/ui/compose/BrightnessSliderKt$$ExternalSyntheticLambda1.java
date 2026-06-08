package com.android.systemui.brightness.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((SliderHapticsViewModel.Factory) this.f$0).create((MutableInteractionSource) this.f$1, (ClosedFloatRange) this.f$2, Orientation.Horizontal, new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.0f, 0.0f, 0, 1.0f, 0.0f, 0.0f, null, 32511), new SeekableSliderTrackerConfig(15, 0.0f, 0.0f));
            default:
                IntRange intRange = (IntRange) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                int intValue = ((ParcelableSnapshotMutableIntState) ((MutableIntState) this.f$2)).getIntValue();
                int i = intRange.first;
                return Integer.valueOf(((Number) function1.invoke(Float.valueOf(((intValue - i) * 100.0f) / (intRange.last - i)))).intValue());
        }
    }
}
