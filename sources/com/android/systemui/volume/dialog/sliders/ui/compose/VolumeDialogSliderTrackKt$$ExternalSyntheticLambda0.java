package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogSliderTrackKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function4 f$10;
    public /* synthetic */ Function4 f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ int f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ SliderColors f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ boolean f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        boolean z = this.f$1;
        Modifier modifier = this.f$2;
        SliderColors sliderColors = this.f$3;
        float f = this.f$4;
        float f2 = this.f$5;
        float f3 = this.f$6;
        float f4 = this.f$7;
        boolean z2 = this.f$8;
        Function4 function4 = this.f$10;
        Function4 function42 = this.f$12;
        int i = this.f$13;
        int i2 = this.f$14;
        int i3 = this.f$15;
        ((Integer) obj2).getClass();
        VolumeDialogSliderTrackKt.m2604SliderTrackq58E_xs(sliderState, z, modifier, sliderColors, f, f2, f3, f4, z2, function4, function42, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }
}
