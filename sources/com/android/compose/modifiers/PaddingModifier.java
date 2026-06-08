package com.android.compose.modifiers;

import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PaddingModifier extends InspectorValueInfo implements LayoutModifier {
    public final Function1 bottom;
    public final Function1 end;
    public final Function1 start;
    public final Function1 top;

    public PaddingModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14) {
        this.start = function1;
        this.top = function12;
        this.end = function13;
        this.bottom = function14;
    }

    public final boolean equals(Object obj) {
        PaddingModifier paddingModifier = obj instanceof PaddingModifier ? (PaddingModifier) obj : null;
        return paddingModifier != null && Intrinsics.areEqual(this.start, paddingModifier.start) && Intrinsics.areEqual(this.top, paddingModifier.top) && Intrinsics.areEqual(this.end, paddingModifier.end) && Intrinsics.areEqual(this.bottom, paddingModifier.bottom);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.bottom.hashCode() + ((this.end.hashCode() + ((this.top.hashCode() + (this.start.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo108measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iIntValue = ((Number) this.start.invoke(measureScope)).intValue();
        int iIntValue2 = ((Number) this.top.invoke(measureScope)).intValue();
        int iIntValue3 = ((Number) this.end.invoke(measureScope)).intValue() + iIntValue;
        int iIntValue4 = ((Number) this.bottom.invoke(measureScope)).intValue() + iIntValue2;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.m736offsetNN6EwU(-iIntValue3, -iIntValue4, j));
        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(placeableMo549measureBRTryo0.width + iIntValue3, j);
        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(placeableMo549measureBRTryo0.height + iIntValue4, j);
        PaddingModifier$$ExternalSyntheticLambda0 paddingModifier$$ExternalSyntheticLambda0 = new PaddingModifier$$ExternalSyntheticLambda0();
        paddingModifier$$ExternalSyntheticLambda0.f$0 = this;
        paddingModifier$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        paddingModifier$$ExternalSyntheticLambda0.f$2 = iIntValue;
        paddingModifier$$ExternalSyntheticLambda0.f$3 = iIntValue2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM735constrainWidthK40F9xA, iM734constrainHeightK40F9xA, null, paddingModifier$$ExternalSyntheticLambda0, 4, null);
    }
}
