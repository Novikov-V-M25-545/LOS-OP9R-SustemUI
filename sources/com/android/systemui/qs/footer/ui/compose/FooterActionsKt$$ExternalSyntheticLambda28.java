package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda28 implements Function3 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Constraints constraints = (Constraints) obj3;
        int iRoundToInt = MathKt.roundToInt(((Number) this.f$0.invoke()).floatValue() * Constraints.m725getMaxHeightimpl(constraints.value));
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(constraints.value, 0, 0, iRoundToInt, iRoundToInt, 3, null));
        long j = constraints.value;
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        FooterActionsKt$$ExternalSyntheticLambda31 footerActionsKt$$ExternalSyntheticLambda31 = new FooterActionsKt$$ExternalSyntheticLambda31(0);
        footerActionsKt$$ExternalSyntheticLambda31.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM726getMaxWidthimpl, iM725getMaxHeightimpl, null, footerActionsKt$$ExternalSyntheticLambda31, 4, null);
    }
}
