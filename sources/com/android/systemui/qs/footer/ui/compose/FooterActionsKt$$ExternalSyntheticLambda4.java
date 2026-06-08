package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda4 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jM719copyZbe2FdA$default;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(Dp.m739constructorimpl(4));
        int i = iMo52roundToPx0680j_4 * 2;
        long j = constraints.value;
        if (Constraints.m722getHasBoundedWidthimpl(j)) {
            long j2 = constraints.value;
            jM719copyZbe2FdA$default = Constraints.m719copyZbe2FdA$default(j2, 0, Constraints.m726getMaxWidthimpl(j2) + i, 0, 0, 13, null);
        } else {
            jM719copyZbe2FdA$default = j;
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(jM719copyZbe2FdA$default);
        int iM735constrainWidthK40F9xA = ConstraintsKt.m735constrainWidthK40F9xA(placeableMo549measureBRTryo0.width - i, j);
        int iM734constrainHeightK40F9xA = ConstraintsKt.m734constrainHeightK40F9xA(placeableMo549measureBRTryo0.height, j);
        FooterActionsKt$$ExternalSyntheticLambda7 footerActionsKt$$ExternalSyntheticLambda7 = new FooterActionsKt$$ExternalSyntheticLambda7();
        footerActionsKt$$ExternalSyntheticLambda7.f$0 = placeableMo549measureBRTryo0;
        footerActionsKt$$ExternalSyntheticLambda7.f$1 = iMo52roundToPx0680j_4;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM735constrainWidthK40F9xA, iM734constrainHeightK40F9xA, null, footerActionsKt$$ExternalSyntheticLambda7, 4, null);
    }
}
