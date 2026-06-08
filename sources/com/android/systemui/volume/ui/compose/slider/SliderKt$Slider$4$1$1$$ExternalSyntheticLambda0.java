package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.ui.compose.slider.Haptics;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$Slider$4$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Haptics f$1;
    public /* synthetic */ SliderHapticsViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        Haptics haptics = this.f$1;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$2;
        Animatable animatable = (Animatable) obj;
        sliderState.setValue(((Number) animatable.internalState.value$delegate.getValue()).floatValue());
        if ((haptics instanceof Haptics.Enabled) && !((Haptics.Enabled) haptics).isDiscrete() && sliderHapticsViewModel != null) {
            sliderHapticsViewModel.onValueChange(((Number) animatable.internalState.value$delegate.getValue()).floatValue());
        }
        return Unit.INSTANCE;
    }
}
