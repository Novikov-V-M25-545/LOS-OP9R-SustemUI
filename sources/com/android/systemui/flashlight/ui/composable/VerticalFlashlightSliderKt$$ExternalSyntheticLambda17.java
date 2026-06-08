package com.android.systemui.flashlight.ui.composable;

import androidx.compose.material3.SliderState;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class VerticalFlashlightSliderKt$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        float f = this.f$1;
        MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) obj;
        Dp dpM738boximpl = Dp.m738boximpl(((Dp) this.f$2.getValue()).value);
        VerticalFlashlightSliderMotionTestKeys.INSTANCE.getClass();
        anonymousClass1.exportAs(dpM738boximpl, VerticalFlashlightSliderMotionTestKeys.TrackHeight);
        anonymousClass1.exportAs(Dp.m738boximpl(Dp.m739constructorimpl((sliderState.valueState$delegate.getFloatValue() / f) * Specs.TRACK_LENGTH)), VerticalFlashlightSliderMotionTestKeys.TrackWidth);
        return Unit.INSTANCE;
    }
}
