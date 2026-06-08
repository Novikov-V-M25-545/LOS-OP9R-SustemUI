package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.PlatformSliderColors;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeSliderKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ PlatformSliderColors f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ SliderHapticsViewModel.Factory f$5;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ VolumeSliderDimensions f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderState sliderState = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        PlatformSliderColors platformSliderColors = this.f$3;
        Modifier modifier = this.f$4;
        SliderHapticsViewModel.Factory factory = this.f$5;
        Function0 function02 = this.f$6;
        Function3 function3 = this.f$7;
        boolean z = this.f$8;
        VolumeSliderDimensions volumeSliderDimensions = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).getClass();
        VolumeSliderKt.VolumeSlider(sliderState, function1, function0, platformSliderColors, modifier, factory, function02, function3, z, volumeSliderDimensions, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
