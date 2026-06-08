package com.android.systemui.flashlight.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderHapticsViewModel f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ MutableIntState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$1;
        Function1 function1 = this.f$2;
        MutableIntState mutableIntState = this.f$3;
        if (z) {
            sliderHapticsViewModel.onValueChangeEnded();
            function1.invoke(Integer.valueOf(((ParcelableSnapshotMutableIntState) mutableIntState).getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
