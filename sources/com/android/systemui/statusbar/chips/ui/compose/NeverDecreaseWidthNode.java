package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NeverDecreaseWidthNode extends Modifier.Node implements LayoutModifierNode {
    public int minWidth;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.m733constrainN9IONVI(ConstraintsKt.Constraints$default(this.minWidth, 0, 0, 0, 14), j));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        this.minWidth = Math.max(this.minWidth, i);
        NeverDecreaseWidthNode$$ExternalSyntheticLambda0 neverDecreaseWidthNode$$ExternalSyntheticLambda0 = new NeverDecreaseWidthNode$$ExternalSyntheticLambda0();
        neverDecreaseWidthNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, neverDecreaseWidthNode$$ExternalSyntheticLambda0, 4, null);
    }
}
