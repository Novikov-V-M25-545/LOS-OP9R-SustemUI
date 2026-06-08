package com.android.systemui.brightness.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda19 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ Function4 f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Animatable f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ Animatable f$5;
    public /* synthetic */ MutableState f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SliderState sliderState = this.f$0;
        Function4 function4 = this.f$1;
        long j = this.f$2;
        Animatable animatable = this.f$3;
        long j2 = this.f$4;
        Animatable animatable2 = this.f$5;
        MutableState mutableState = this.f$6;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
        float f = 2;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() & 4294967295L)) / f;
        long j3 = Dimensions.IconSize;
        float fIntBitsToFloat2 = fIntBitsToFloat - (Float.intBitsToFloat((int) (canvasDrawScope.mo59toSizeXkaWNTQ(j3) & 4294967295L)) / f);
        float coercedValueAsFraction = sliderState.getCoercedValueAsFraction() * Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32));
        float f2 = Dimensions.ThumbTrackGapSize;
        float fMo58toPx0680j_4 = coercedValueAsFraction - layoutNodeDrawScope.mo58toPx0680j_4(f2);
        float fMo58toPx0680j_42 = (layoutNodeDrawScope.mo58toPx0680j_4(f2) * f) + fMo58toPx0680j_4;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (canvasDrawScope.mo504getSizeNHjbRc() >> 32));
        float f3 = fMo58toPx0680j_4 - 0.0f;
        float f4 = fIntBitsToFloat3 - fMo58toPx0680j_42;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (canvasDrawScope.mo59toSizeXkaWNTQ(j3) >> 32));
        float f5 = Dimensions.IconPadding;
        if (fIntBitsToFloat4 < f4 - (layoutNodeDrawScope.mo58toPx0680j_4(f5) * f)) {
            mutableState.setValue(Boolean.FALSE);
            function4.invoke(layoutNodeDrawScope, Offset.m379boximpl((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), Color.m434boximpl(j), animatable.internalState.value$delegate.getValue());
        } else if (Float.intBitsToFloat((int) (canvasDrawScope.mo59toSizeXkaWNTQ(j3) >> 32)) < f3 - (layoutNodeDrawScope.mo58toPx0680j_4(f5) * f)) {
            mutableState.setValue(Boolean.TRUE);
            function4.invoke(layoutNodeDrawScope, Offset.m379boximpl((((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)), Color.m434boximpl(j2), animatable2.internalState.value$delegate.getValue());
        }
        return Unit.INSTANCE;
    }
}
