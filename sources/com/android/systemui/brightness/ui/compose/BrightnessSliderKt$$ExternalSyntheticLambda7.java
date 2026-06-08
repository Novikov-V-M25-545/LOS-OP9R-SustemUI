package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SliderHapticsViewModel f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ MutableIntState f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$2;
        Function1 function1 = this.f$3;
        MutableIntState mutableIntState = this.f$4;
        if (z && !z2) {
            sliderHapticsViewModel.onValueChangeEnded();
            function1.invoke(Integer.valueOf(((ParcelableSnapshotMutableIntState) mutableIntState).getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
