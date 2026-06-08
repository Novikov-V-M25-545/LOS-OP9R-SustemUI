package com.android.systemui.dialog.ui.composable;

import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlertDialogContentKt$AlertDialogButtons$2$1 implements MeasurePolicy {
    public static final AlertDialogContentKt$AlertDialogButtons$2$1 INSTANCE = new AlertDialogContentKt$AlertDialogButtons$2$1();

    public static final void measure_3p2s80s$lambda$4$place(Placeable placeable, Placeable.PlacementScope placementScope, int i, Ref$IntRef ref$IntRef) {
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i - placeable.width, ref$IntRef.element, 0.0f, 4, null);
        ref$IntRef.element += placeable.height;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo6measure3p2s80s(MeasureScope measureScope, List list, long j) {
        if (!Constraints.m722getHasBoundedWidthimpl(j)) {
            throw new IllegalStateException("AlertDialogButtons should not be composed in an horizontally scrollable layout");
        }
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            Object layoutId = LayoutIdKt.getLayoutId(measurable);
            if (Intrinsics.areEqual(layoutId, "positive")) {
                ref$ObjectRef.element = measurable.mo549measureBRTryo0(j);
            } else if (Intrinsics.areEqual(layoutId, "negative")) {
                ref$ObjectRef2.element = measurable.mo549measureBRTryo0(j);
            } else {
                if (!Intrinsics.areEqual(layoutId, "neutral")) {
                    throw new IllegalStateException(("Unexpected layoutId=" + layoutId).toString());
                }
                ref$ObjectRef3.element = measurable.mo549measureBRTryo0(j);
            }
        }
        float fMo58toPx0680j_4 = measureScope.mo58toPx0680j_4(Dp.m739constructorimpl(8));
        float size2 = (list.size() - 1) * fMo58toPx0680j_4;
        Placeable placeable = (Placeable) ref$ObjectRef.element;
        int i2 = placeable != null ? placeable.width : 0;
        Placeable placeable2 = (Placeable) ref$ObjectRef2.element;
        int i3 = i2 + (placeable2 != null ? placeable2.width : 0);
        Placeable placeable3 = (Placeable) ref$ObjectRef3.element;
        if (i3 + (placeable3 != null ? placeable3.width : 0) + size2 > iM726getMaxWidthimpl) {
            int i4 = (placeable != null ? placeable.height : 0) + (placeable2 != null ? placeable2.height : 0) + (placeable3 != null ? placeable3.height : 0);
            AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1 alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1 = new AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1();
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef2;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef3;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$3 = iM726getMaxWidthimpl;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, i4, null, alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1, 4, null);
        }
        int iMax = Math.max(placeable != null ? placeable.height : 0, Math.max(placeable2 != null ? placeable2.height : 0, placeable3 != null ? placeable3.height : 0));
        AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0 alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0 = new AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0();
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef2;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$2 = ref$ObjectRef3;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$3 = iM726getMaxWidthimpl;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$4 = fMo58toPx0680j_4;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iMax, null, alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0, 4, null);
    }
}
