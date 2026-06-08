package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.volume.dialog.sliders.ui.compose.VolumeDialogSliderTrackKt;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ VolumeSliderDimensions f$1;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ComposableLambda composableLambda;
        SliderState sliderState = this.f$0;
        VolumeSliderDimensions volumeSliderDimensions = this.f$1;
        SliderColors sliderColors = this.f$2;
        androidx.compose.material3.SliderState sliderState2 = (androidx.compose.material3.SliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState2) : composer.changedInstance(sliderState2) ? 4 : 2;
        }
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlider.<anonymous>.<anonymous>.<anonymous> (VolumeSlider.kt:163)");
            }
            boolean zIsEnabled = sliderState.isEnabled();
            float f = volumeSliderDimensions.trackHeight;
            Icon.Loaded icon = sliderState.getIcon();
            ComposableLambda composableLambdaRememberComposableLambda = null;
            if (icon == null) {
                composer.startReplaceGroup(-1921887035);
                composer.endReplaceGroup();
                composableLambda = null;
            } else {
                composer.startReplaceGroup(-1921887034);
                VolumeSliderKt$$ExternalSyntheticLambda5 volumeSliderKt$$ExternalSyntheticLambda5 = new VolumeSliderKt$$ExternalSyntheticLambda5(i);
                volumeSliderKt$$ExternalSyntheticLambda5.f$0 = icon;
                VarHandle.storeStoreFence();
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1742561013, true, volumeSliderKt$$ExternalSyntheticLambda5, composer, 54);
                composer.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda2;
            }
            Icon.Loaded icon2 = sliderState.getIcon();
            if (icon2 == null) {
                composer.startReplaceGroup(-1920685692);
            } else {
                composer.startReplaceGroup(-1920685691);
                VolumeSliderKt$$ExternalSyntheticLambda5 volumeSliderKt$$ExternalSyntheticLambda52 = new VolumeSliderKt$$ExternalSyntheticLambda5(i2);
                volumeSliderKt$$ExternalSyntheticLambda52.f$0 = icon2;
                VarHandle.storeStoreFence();
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1772645063, true, volumeSliderKt$$ExternalSyntheticLambda52, composer, 54);
            }
            composer.endReplaceGroup();
            VolumeDialogSliderTrackKt.m2604SliderTrackq58E_xs(sliderState2, zIsEnabled, null, sliderColors, 0.0f, 0.0f, 0.0f, f, false, composableLambda, composableLambdaRememberComposableLambda, composer, 8 | (iIntValue & 14), 0, 2932);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
