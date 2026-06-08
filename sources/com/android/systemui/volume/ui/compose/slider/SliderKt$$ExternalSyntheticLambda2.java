package com.android.systemui.volume.ui.compose.slider;

import androidx.compose.material3.SliderState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ SliderHapticsViewModel f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ SliderState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderHapticsViewModel sliderHapticsViewModel = this.f$0;
        Function1 function1 = this.f$1;
        SliderState sliderState = this.f$2;
        if (sliderHapticsViewModel != null) {
            sliderHapticsViewModel.onValueChangeEnded();
        }
        if (function1 != null) {
            function1.invoke(Float.valueOf(sliderState.valueState$delegate.getFloatValue()));
        }
        return Unit.INSTANCE;
    }
}
