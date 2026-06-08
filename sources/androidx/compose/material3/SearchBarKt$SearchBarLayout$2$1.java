package androidx.compose.material3;

import androidx.activity.BackEventCompat;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SearchBarKt$SearchBarLayout$2$1 implements MeasurePolicy {
    public /* synthetic */ Animatable $animationProgress;
    public /* synthetic */ MutableState $currentBackEvent;
    public /* synthetic */ MutableFloatState $finalBackProgress;
    public /* synthetic */ MutableState $firstBackEvent;
    public /* synthetic */ MutableWindowInsets $unconsumedInsets;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Object obj;
        Placeable placeableMo549measureBRTryo0;
        int iM725getMaxHeightimpl;
        MeasureScope measureScope2 = measureScope;
        MutableState mutableState = this.$currentBackEvent;
        float fFloatValue = ((Number) this.$animationProgress.internalState.value$delegate.getValue()).floatValue();
        int size = list.size();
        int i = 0;
        while (i < size) {
            Measurable measurable = (Measurable) list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "InputField")) {
                int size2 = list.size();
                int i2 = 0;
                while (i2 < size2) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "Surface")) {
                        int size3 = list.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size3) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj), "Content")) {
                                break;
                            }
                            i3++;
                        }
                        Measurable measurable3 = (Measurable) obj;
                        int top = this.$unconsumedInsets.getTop(measureScope2);
                        float f = SearchBarKt.SearchBarVerticalPadding;
                        int iMo52roundToPx0680j_4 = measureScope2.mo52roundToPx0680j_4(f) + top;
                        int iMo52roundToPx0680j_42 = measureScope2.mo52roundToPx0680j_4(f);
                        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(measurable.maxIntrinsicWidth(Constraints.m725getMaxHeightimpl(j)), j);
                        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(measurable.minIntrinsicHeight(Constraints.m726getMaxWidthimpl(j)), j);
                        int iRoundToInt = MathKt.roundToInt(Constraints.m726getMaxWidthimpl(j) * 0.9f);
                        int iRoundToInt2 = MathKt.roundToInt(Constraints.m725getMaxHeightimpl(j) * 0.9f);
                        BackEventCompat backEventCompat = (BackEventCompat) mutableState.getValue();
                        float floatValue = ((ParcelableSnapshotMutableFloatState) this.$finalBackProgress).getFloatValue();
                        float f2 = 0.0f;
                        if (backEventCompat != null) {
                            if (Float.isNaN(floatValue)) {
                                f2 = 1.0f;
                            } else if (floatValue > 0.0f) {
                                f2 = fFloatValue / floatValue;
                            }
                        }
                        float f3 = f2;
                        int iLerp = MathHelpersKt.lerp(iM735constrainWidthK40F9xA, f3, iRoundToInt);
                        int i4 = iMo52roundToPx0680j_4 + iM734constrainHeightK40F9xA;
                        int iLerp2 = MathHelpersKt.lerp(i4, f3, iRoundToInt2);
                        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
                        int iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(j);
                        int iLerp3 = MathHelpersKt.lerp(iLerp, fFloatValue, iM726getMaxWidthimpl);
                        int iLerp4 = MathHelpersKt.lerp(iLerp2, fFloatValue, iM725getMaxHeightimpl2);
                        int iLerp5 = MathHelpersKt.lerp(iMo52roundToPx0680j_4, fFloatValue, 0);
                        int iLerp6 = MathHelpersKt.lerp(0, fFloatValue, iMo52roundToPx0680j_42);
                        Placeable placeableMo549measureBRTryo02 = measurable.mo549measureBRTryo0(ConstraintsKt.Constraints(iLerp3, iM726getMaxWidthimpl, iM734constrainHeightK40F9xA, iM734constrainHeightK40F9xA));
                        int i5 = placeableMo549measureBRTryo02.width;
                        int i6 = iLerp4 - iLerp5;
                        if (!((i6 >= 0) & (i5 >= 0))) {
                            InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
                        }
                        Placeable placeableMo549measureBRTryo03 = measurable2.mo549measureBRTryo0(ConstraintsKt.createConstraints(i5, i5, i6, i6));
                        if (measurable3 != null) {
                            if (Constraints.m721getHasBoundedHeightimpl(j)) {
                                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j) - (i4 + iMo52roundToPx0680j_42);
                                if (iM725getMaxHeightimpl < 0) {
                                    iM725getMaxHeightimpl = 0;
                                }
                            } else {
                                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
                            }
                            placeableMo549measureBRTryo0 = measurable3.mo549measureBRTryo0(ConstraintsKt.Constraints(i5, i5, 0, iM725getMaxHeightimpl));
                        } else {
                            placeableMo549measureBRTryo0 = null;
                        }
                        MutableState mutableState2 = this.$firstBackEvent;
                        SearchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0 searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0 = new SearchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0();
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$0 = measureScope2;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$1 = j;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$2 = mutableState;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$3 = fFloatValue;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$4 = f3;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$5 = mutableState2;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$6 = iLerp4;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$7 = placeableMo549measureBRTryo03;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$8 = iLerp5;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$9 = placeableMo549measureBRTryo02;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$10 = iMo52roundToPx0680j_4;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$11 = placeableMo549measureBRTryo0;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$12 = iLerp6;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, i5, iLerp4, null, searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0, 4, null);
                    }
                    i2++;
                    measureScope2 = measureScope;
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i++;
            measureScope2 = measureScope;
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }
}
