package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.InlineClassHelperKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda9 implements Function3 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float f = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(f);
        if (!((iMo52roundToPx0680j_4 >= 0) & (iMo52roundToPx0680j_4 >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.createConstraints(iMo52roundToPx0680j_4, iMo52roundToPx0680j_4, iMo52roundToPx0680j_4, iMo52roundToPx0680j_4));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        SelectionKt$$ExternalSyntheticLambda20 selectionKt$$ExternalSyntheticLambda20 = new SelectionKt$$ExternalSyntheticLambda20();
        selectionKt$$ExternalSyntheticLambda20.f$0 = constraints;
        selectionKt$$ExternalSyntheticLambda20.f$1 = function0;
        selectionKt$$ExternalSyntheticLambda20.f$2 = function02;
        selectionKt$$ExternalSyntheticLambda20.f$3 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, selectionKt$$ExternalSyntheticLambda20, 4, null);
    }
}
