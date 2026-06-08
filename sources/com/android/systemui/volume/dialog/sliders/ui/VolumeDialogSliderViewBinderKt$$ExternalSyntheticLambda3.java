package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.volume.dialog.sliders.ui.compose.VolumeDialogSliderTrackKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ VolumeDialogSliderStateModel f$0;
    public /* synthetic */ SliderColors f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$0;
        SliderColors sliderColors = this.f$1;
        SliderState sliderState = (SliderState) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous> (VolumeDialogSliderViewBinder.kt:144)");
            }
            boolean z = !volumeDialogSliderStateModel.isDisabled;
            VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 = new VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6(0);
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6.f$0 = volumeDialogSliderStateModel;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-288528839, true, volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6, composer, 54);
            VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6 volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62 = new VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda6(1);
            volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62.f$0 = volumeDialogSliderStateModel;
            VarHandle.storeStoreFence();
            VolumeDialogSliderTrackKt.m2604SliderTrackq58E_xs(sliderState, z, null, sliderColors, 0.0f, 0.0f, 0.0f, 0.0f, true, composableLambdaRememberComposableLambda, ComposableLambdaKt.rememberComposableLambda(-391825033, true, volumeDialogSliderViewBinderKt$$ExternalSyntheticLambda62, composer, 54), composer, 8 | (iIntValue & 14), 390, 2804);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
