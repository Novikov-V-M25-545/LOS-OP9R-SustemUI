package com.android.compose.gesture.effect;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OffsetOverscrollEffect$node$1 extends Modifier.Node implements LayoutModifierNode {
    public final /* synthetic */ OffsetOverscrollEffect this$0;

    public OffsetOverscrollEffect$node$1(OffsetOverscrollEffect offsetOverscrollEffect) {
        this.this$0 = offsetOverscrollEffect;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        OffsetOverscrollEffect$node$1$$ExternalSyntheticLambda0 offsetOverscrollEffect$node$1$$ExternalSyntheticLambda0 = new OffsetOverscrollEffect$node$1$$ExternalSyntheticLambda0();
        offsetOverscrollEffect$node$1$$ExternalSyntheticLambda0.f$0 = measureScope;
        offsetOverscrollEffect$node$1$$ExternalSyntheticLambda0.f$1 = this.this$0;
        offsetOverscrollEffect$node$1$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, offsetOverscrollEffect$node$1$$ExternalSyntheticLambda0, 4, null);
    }
}
