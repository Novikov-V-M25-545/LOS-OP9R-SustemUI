package com.android.compose.animation.scene;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentNode extends Modifier.Node implements LayoutModifierNode {
    public boolean isInvisible;
    public float zIndex;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        ContentNode$$ExternalSyntheticLambda0 contentNode$$ExternalSyntheticLambda0 = new ContentNode$$ExternalSyntheticLambda0();
        contentNode$$ExternalSyntheticLambda0.f$0 = this;
        contentNode$$ExternalSyntheticLambda0.f$1 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, contentNode$$ExternalSyntheticLambda0, 4, null);
    }
}
