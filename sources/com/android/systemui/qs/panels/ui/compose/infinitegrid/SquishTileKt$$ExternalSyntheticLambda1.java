package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.layout.ApproachMeasureScope;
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
public final /* synthetic */ class SquishTileKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ApproachMeasureScope approachMeasureScope = (ApproachMeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        float fFloatValue = ((Number) this.f$0.invoke()).floatValue();
        if (approachMeasureScope.isLookingAhead() || fFloatValue == 1.0f) {
            Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(constraints.value);
            int i = placeableMo549measureBRTryo0.width;
            int i2 = placeableMo549measureBRTryo0.height;
            SquishTileKt$$ExternalSyntheticLambda0 squishTileKt$$ExternalSyntheticLambda0 = new SquishTileKt$$ExternalSyntheticLambda0(1);
            squishTileKt$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(approachMeasureScope, i, i2, null, squishTileKt$$ExternalSyntheticLambda0, 4, null);
        }
        int iMo544getLookaheadSizeYbymL2g = (int) (approachMeasureScope.mo544getLookaheadSizeYbymL2g() & 4294967295L);
        Placeable placeableMo549measureBRTryo02 = measurable.mo549measureBRTryo0(approachMeasureScope.mo543getLookaheadConstraintsmsEJaDk());
        int iRoundToInt = MathKt.roundToInt(iMo544getLookaheadSizeYbymL2g * fFloatValue);
        int i3 = placeableMo549measureBRTryo02.width;
        SquishTileKt$$ExternalSyntheticLambda3 squishTileKt$$ExternalSyntheticLambda3 = new SquishTileKt$$ExternalSyntheticLambda3();
        squishTileKt$$ExternalSyntheticLambda3.f$0 = placeableMo549measureBRTryo02;
        squishTileKt$$ExternalSyntheticLambda3.f$1 = (iRoundToInt - iMo544getLookaheadSizeYbymL2g) / 2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(approachMeasureScope, i3, iRoundToInt, null, squishTileKt$$ExternalSyntheticLambda3, 4, null);
    }
}
