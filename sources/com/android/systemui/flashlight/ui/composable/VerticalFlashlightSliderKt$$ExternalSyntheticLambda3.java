package com.android.systemui.flashlight.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SliderHapticsViewModel f$1;
    public /* synthetic */ IntRange f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ MutableIntState f$4;
    public /* synthetic */ MutableState f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$1;
        IntRange intRange = this.f$2;
        Function1 function1 = this.f$3;
        MutableIntState mutableIntState = this.f$4;
        MutableState mutableState = this.f$5;
        float fFloatValue = ((Float) obj).floatValue();
        if (z) {
            sliderHapticsViewModel.onValueChange(fFloatValue);
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = (ParcelableSnapshotMutableIntState) mutableIntState;
            parcelableSnapshotMutableIntState.setIntValue((int) fFloatValue);
            mutableState.setValue(Boolean.valueOf(parcelableSnapshotMutableIntState.getIntValue() != intRange.first));
            function1.invoke(Integer.valueOf(parcelableSnapshotMutableIntState.getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
