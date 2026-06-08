package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RegionBoxKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ RegionBoxState f$2;
    public /* synthetic */ float f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Density density = this.f$0;
        Rect rect = this.f$1;
        RegionBoxState regionBoxState = this.f$2;
        float f = this.f$3;
        MeasureScope measureScope = (MeasureScope) obj;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
        float fMo58toPx0680j_4 = density.mo58toPx0680j_4(f);
        float f2 = ((rect.right - rect.left) - placeableMo549measureBRTryo0.width) / 2;
        float f3 = rect.bottom;
        float f4 = rect.top;
        float f5 = (f3 - f4) + fMo58toPx0680j_4;
        float floatValue = regionBoxState.screenHeight$delegate.getFloatValue() - f4;
        int i = placeableMo549measureBRTryo0.height;
        float f6 = (floatValue - i) - fMo58toPx0680j_4;
        if (f5 > f6) {
            f5 = f6;
        }
        int i2 = placeableMo549measureBRTryo0.width;
        RegionBoxKt$$ExternalSyntheticLambda2 regionBoxKt$$ExternalSyntheticLambda2 = new RegionBoxKt$$ExternalSyntheticLambda2();
        regionBoxKt$$ExternalSyntheticLambda2.f$0 = placeableMo549measureBRTryo0;
        regionBoxKt$$ExternalSyntheticLambda2.f$1 = f2;
        regionBoxKt$$ExternalSyntheticLambda2.f$2 = f5;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i, null, regionBoxKt$$ExternalSyntheticLambda2, 4, null);
    }
}
