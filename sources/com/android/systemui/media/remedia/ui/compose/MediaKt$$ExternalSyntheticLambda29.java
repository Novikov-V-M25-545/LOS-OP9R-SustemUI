package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda29 implements Function3 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Constraints constraints = (Constraints) obj3;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(constraints.value, 0, Math.min(Math.round(this.f$0 * this.f$1), Constraints.m726getMaxWidthimpl(constraints.value)), 0, 0, 13, null));
        int measuredWidth = placeableMo549measureBRTryo0.getMeasuredWidth();
        int measuredHeight = placeableMo549measureBRTryo0.getMeasuredHeight();
        MediaKt$$ExternalSyntheticLambda31 mediaKt$$ExternalSyntheticLambda31 = new MediaKt$$ExternalSyntheticLambda31(1);
        mediaKt$$ExternalSyntheticLambda31.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, mediaKt$$ExternalSyntheticLambda31, 4, null);
    }
}
