package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderState;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda15 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        return Integer.valueOf(((Density) obj).mo52roundToPx0680j_4(Dp.m739constructorimpl((sliderState.valueState$delegate.getFloatValue() / f) * Specs.TRACK_LENGTH)));
    }
}
