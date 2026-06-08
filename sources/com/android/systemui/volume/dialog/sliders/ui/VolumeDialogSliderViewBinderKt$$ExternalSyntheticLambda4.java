package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda4 implements Function4 {
    public /* synthetic */ VolumeDialogSliderStateModel f$0;
    public /* synthetic */ SliderColors f$2;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$0;
        SliderColors sliderColors = this.f$2;
        SliderState sliderState = (SliderState) obj;
        MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if ((iIntValue & 6) == 0) {
            i = ((iIntValue & 8) == 0 ? composer.changed(sliderState) : composer.changedInstance(sliderState) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= composer.changed(mutableInteractionSource) ? 32 : 16;
        }
        if (composer.shouldExecute((i & 147) != 146, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.dialog.sliders.ui.VolumeDialogSlider.<anonymous> (VolumeDialogSliderViewBinder.kt:176)");
            }
            SliderDefaults.INSTANCE.m296ThumbHwbPF3A(mutableInteractionSource, sliderState, null, sliderColors, !volumeDialogSliderStateModel.isDisabled, DpKt.m742DpSizeYgX7TsA(Dp.m739constructorimpl(52), Dp.m739constructorimpl(4)), composer, ((i >> 3) & 14) | 1572928 | ((i << 3) & 112));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
