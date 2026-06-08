package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderKt$SliderImpl$2$1 implements MeasurePolicy {
    public /* synthetic */ SliderState $state;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int iMax;
        int iMax2;
        int i;
        int i2;
        int iRoundToInt;
        SliderState sliderState = this.$state;
        int i3 = sliderState.steps;
        float[] fArr = sliderState.tickFractions;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            Measurable measurable = (Measurable) list.get(i4);
            if (LayoutIdKt.getLayoutId(measurable) == SliderComponents.THUMB) {
                Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
                int size2 = list.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    Measurable measurable2 = (Measurable) list.get(i5);
                    if (LayoutIdKt.getLayoutId(measurable2) == SliderComponents.TRACK) {
                        Orientation orientation = sliderState.orientation;
                        Orientation orientation2 = Orientation.Vertical;
                        boolean z = true;
                        Placeable placeableMo549measureBRTryo02 = orientation == orientation2 ? measurable2.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(ConstraintsKt.m737offsetNN6EwU$default(0, -placeableMo549measureBRTryo0.height, j, 1), 0, 0, 0, 0, 14, null)) : measurable2.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(ConstraintsKt.m737offsetNN6EwU$default(-placeableMo549measureBRTryo0.width, 0, j, 2), 0, 0, 0, 0, 11, null));
                        Ref$IntRef ref$IntRef = new Ref$IntRef();
                        float coercedValueAsFraction = sliderState.getCoercedValueAsFraction();
                        if (!Intrinsics.areEqual(coercedValueAsFraction, fArr.length == 0 ? null : Float.valueOf(fArr[0]))) {
                            if (!Intrinsics.areEqual(coercedValueAsFraction, fArr.length != 0 ? Float.valueOf(fArr[fArr.length - 1]) : null)) {
                                z = false;
                            }
                        }
                        int i6 = placeableMo549measureBRTryo02.get(SliderKt.CornerSizeAlignmentLine);
                        int i7 = i6 != Integer.MIN_VALUE ? i6 : 0;
                        if (sliderState.orientation == orientation2) {
                            iMax = Math.max(placeableMo549measureBRTryo02.width, placeableMo549measureBRTryo0.width);
                            int i8 = placeableMo549measureBRTryo0.height;
                            int i9 = placeableMo549measureBRTryo02.height;
                            iMax2 = i8 + i9;
                            i = (iMax - placeableMo549measureBRTryo02.width) / 2;
                            i2 = i8 / 2;
                            iRoundToInt = (iMax - placeableMo549measureBRTryo0.width) / 2;
                            int iRoundToInt2 = (i3 <= 0 || z) ? MathKt.roundToInt(i9 * coercedValueAsFraction) : MathKt.roundToInt((i9 - (i7 * 2)) * coercedValueAsFraction) + i7;
                            ref$IntRef.element = iRoundToInt2;
                            if (sliderState.reverseVerticalDirection) {
                                ref$IntRef.element = placeableMo549measureBRTryo02.height - iRoundToInt2;
                            }
                        } else {
                            iMax = placeableMo549measureBRTryo0.width + placeableMo549measureBRTryo02.width;
                            iMax2 = Math.max(placeableMo549measureBRTryo02.height, placeableMo549measureBRTryo0.height);
                            i = placeableMo549measureBRTryo0.width / 2;
                            i2 = (iMax2 - placeableMo549measureBRTryo02.height) / 2;
                            iRoundToInt = (i3 <= 0 || z) ? MathKt.roundToInt(placeableMo549measureBRTryo02.width * coercedValueAsFraction) : MathKt.roundToInt((placeableMo549measureBRTryo02.width - (i7 * 2)) * coercedValueAsFraction) + i7;
                            ref$IntRef.element = (iMax2 - placeableMo549measureBRTryo0.height) / 2;
                        }
                        sliderState.totalWidth$delegate.setIntValue(iMax);
                        sliderState.totalHeight$delegate.setIntValue(iMax2);
                        SliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0 sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0 = new SliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0();
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo02;
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$1 = i;
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$2 = i2;
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$3 = placeableMo549measureBRTryo0;
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$4 = iRoundToInt;
                        sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0.f$5 = ref$IntRef;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, iMax, iMax2, null, sliderKt$SliderImpl$2$1$$ExternalSyntheticLambda0, 4, null);
                    }
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }
}
