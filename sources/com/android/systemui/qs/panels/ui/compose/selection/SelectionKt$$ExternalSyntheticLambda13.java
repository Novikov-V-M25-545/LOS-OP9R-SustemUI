package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda13 implements Function3 {
    public /* synthetic */ ResizingState f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ResizingState resizingState = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        SelectionKt$$ExternalSyntheticLambda0 selectionKt$$ExternalSyntheticLambda0 = new SelectionKt$$ExternalSyntheticLambda0(3);
        selectionKt$$ExternalSyntheticLambda0.f$0 = resizingState;
        VarHandle.storeStoreFence();
        DerivedSnapshotState derivedSnapshotStateDerivedStateOf = SnapshotStateKt.derivedStateOf(selectionKt$$ExternalSyntheticLambda0);
        Integer numValueOf = Integer.valueOf(MathKt.roundToInt(resizingState.anchoredDraggableState.requireOffset()));
        if (((Boolean) derivedSnapshotStateDerivedStateOf.getValue()).booleanValue()) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : Constraints.m726getMaxWidthimpl(constraints.value);
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(constraints.value, iIntValue, iIntValue, 0, 0, 12, null));
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(constraints.value);
        int i = placeableMo549measureBRTryo0.height;
        SelectionKt$$ExternalSyntheticLambda17 selectionKt$$ExternalSyntheticLambda17 = new SelectionKt$$ExternalSyntheticLambda17(1);
        selectionKt$$ExternalSyntheticLambda17.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, i, null, selectionKt$$ExternalSyntheticLambda17, 4, null);
    }
}
