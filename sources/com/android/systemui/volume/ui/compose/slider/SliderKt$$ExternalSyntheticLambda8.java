package com.android.systemui.volume.ui.compose.slider;

import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatRange;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ ClosedFloatingPointRange f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        float f2 = this.f$1;
        ClosedFloatingPointRange closedFloatingPointRange = this.f$2;
        Function1 function1 = this.f$3;
        float fFloatValue = ((Float) obj).floatValue();
        ClosedFloatRange closedFloatRange = (ClosedFloatRange) closedFloatingPointRange;
        function1.invoke(Float.valueOf(RangesKt.coerceIn(f + (f2 > 0.0f ? (fFloatValue > f ? 1.0f : fFloatValue < f ? -1.0f : 0.0f) * f2 : fFloatValue - f), closedFloatRange._start, closedFloatRange._endInclusive)));
        return Boolean.TRUE;
    }
}
