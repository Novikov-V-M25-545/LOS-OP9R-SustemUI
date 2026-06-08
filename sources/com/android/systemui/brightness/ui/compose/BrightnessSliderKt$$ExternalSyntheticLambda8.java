package com.android.systemui.brightness.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.DpKt;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda8 implements Function3 {
    public /* synthetic */ MutableInteractionSource f$0;
    public /* synthetic */ SliderColors f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableInteractionSource mutableInteractionSource = this.f$0;
        SliderColors sliderColors = this.f$1;
        boolean z = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.brightness.ui.compose.BrightnessSlider.<anonymous>.<anonymous> (BrightnessSlider.kt:290)");
            }
            SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
            float f = Dimensions.SliderBackgroundRoundedCorner;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.brightness.ui.compose.Dimensions.<get-ThumbWidth> (BrightnessSlider.kt:593)");
            }
            float fDimensionResource = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_thumb_width, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.brightness.ui.compose.Dimensions.<get-ThumbHeight> (BrightnessSlider.kt:587)");
            }
            float fDimensionResource2 = PrimitiveResources_androidKt.dimensionResource(R.dimen.overlay_qs_layout_brightness_thumb_height, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            sliderDefaults.m295Thumb9LiSoMs(mutableInteractionSource, null, sliderColors, z, DpKt.m742DpSizeYgX7TsA(fDimensionResource, fDimensionResource2), composer, 196614, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
