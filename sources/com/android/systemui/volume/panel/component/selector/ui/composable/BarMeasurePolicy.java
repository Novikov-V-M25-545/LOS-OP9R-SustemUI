package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.material3.OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0;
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
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BarMeasurePolicy implements MeasurePolicy {
    public int buttonsCount;
    public Function1 onTargetIndicatorOffsetMeasured;
    public int selectedIndex;
    public int spacingPx;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        int i = this.spacingPx;
        long jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j, Constraints.m726getMaxWidthimpl(j), 0, 0, 0, 14, null);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable = (Measurable) list.get(i2);
            if (LayoutIdKt.getLayoutId(measurable) == RadioButtonBarComponent.Buttons) {
                Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(jM719copyZbe2FdA$default);
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Measurable measurable2 = (Measurable) list.get(i3);
                    if (LayoutIdKt.getLayoutId(measurable2) == RadioButtonBarComponent.Labels) {
                        Placeable placeableMo549measureBRTryo02 = measurable2.mo549measureBRTryo0(jM719copyZbe2FdA$default);
                        int size3 = list.size();
                        for (int i4 = 0; i4 < size3; i4++) {
                            Measurable measurable3 = (Measurable) list.get(i4);
                            if (LayoutIdKt.getLayoutId(measurable3) == RadioButtonBarComponent.ButtonsBackground) {
                                int i5 = placeableMo549measureBRTryo0.width;
                                int i6 = placeableMo549measureBRTryo0.height;
                                Placeable placeableMo549measureBRTryo03 = measurable3.mo549measureBRTryo0(ConstraintsKt.Constraints(i5, i5, i6, i6));
                                int i7 = this.buttonsCount;
                                int i8 = (placeableMo549measureBRTryo03.width - ((i7 - 1) * i)) / i7;
                                int size4 = list.size();
                                for (int i9 = 0; i9 < size4; i9++) {
                                    Measurable measurable4 = (Measurable) list.get(i9);
                                    if (LayoutIdKt.getLayoutId(measurable4) == RadioButtonBarComponent.Indicator) {
                                        int i10 = placeableMo549measureBRTryo03.height;
                                        Placeable placeableMo549measureBRTryo04 = measurable4.mo549measureBRTryo0(ConstraintsKt.Constraints(i8, i8, i10, i10));
                                        Function1 function1 = this.onTargetIndicatorOffsetMeasured;
                                        int i11 = this.selectedIndex;
                                        function1.invoke(Integer.valueOf((i * i11) + (i8 * i11)));
                                        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
                                        int i12 = placeableMo549measureBRTryo0.height + placeableMo549measureBRTryo02.height;
                                        BarMeasurePolicy$$ExternalSyntheticLambda0 barMeasurePolicy$$ExternalSyntheticLambda0 = new BarMeasurePolicy$$ExternalSyntheticLambda0();
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo03;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo04;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
                                        barMeasurePolicy$$ExternalSyntheticLambda0.f$3 = placeableMo549measureBRTryo02;
                                        VarHandle.storeStoreFence();
                                        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, i12, null, barMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
                                    }
                                }
                                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                            }
                        }
                        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                }
                throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw OutlinedTextFieldMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }
}
