package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UnspecifiedConstraintsNode extends Modifier.Node implements LayoutModifierNode {
    public float minHeight;
    public float minWidth;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int iMaxIntrinsicHeight = measurable.maxIntrinsicHeight(i);
        int iMo52roundToPx0680j_4 = !Float.isNaN(this.minHeight) ? lookaheadCapablePlaceable.mo52roundToPx0680j_4(this.minHeight) : 0;
        return iMaxIntrinsicHeight < iMo52roundToPx0680j_4 ? iMo52roundToPx0680j_4 : iMaxIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int iMaxIntrinsicWidth = measurable.maxIntrinsicWidth(i);
        int iMo52roundToPx0680j_4 = !Float.isNaN(this.minWidth) ? lookaheadCapablePlaceable.mo52roundToPx0680j_4(this.minWidth) : 0;
        return iMaxIntrinsicWidth < iMo52roundToPx0680j_4 ? iMo52roundToPx0680j_4 : iMaxIntrinsicWidth;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM728getMinWidthimpl;
        int iM727getMinHeightimpl;
        if (Float.isNaN(this.minWidth) || Constraints.m728getMinWidthimpl(j) != 0) {
            iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
        } else {
            int iMo52roundToPx0680j_4 = measureScope.mo52roundToPx0680j_4(this.minWidth);
            iM728getMinWidthimpl = Constraints.m726getMaxWidthimpl(j);
            if (iMo52roundToPx0680j_4 < 0) {
                iMo52roundToPx0680j_4 = 0;
            }
            if (iMo52roundToPx0680j_4 <= iM728getMinWidthimpl) {
                iM728getMinWidthimpl = iMo52roundToPx0680j_4;
            }
        }
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        if (Float.isNaN(this.minHeight) || Constraints.m727getMinHeightimpl(j) != 0) {
            iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
        } else {
            int iMo52roundToPx0680j_42 = measureScope.mo52roundToPx0680j_4(this.minHeight);
            iM727getMinHeightimpl = Constraints.m725getMaxHeightimpl(j);
            int i = iMo52roundToPx0680j_42 >= 0 ? iMo52roundToPx0680j_42 : 0;
            if (i <= iM727getMinHeightimpl) {
                iM727getMinHeightimpl = i;
            }
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.Constraints(iM728getMinWidthimpl, iM726getMaxWidthimpl, iM727getMinHeightimpl, Constraints.m725getMaxHeightimpl(j)));
        int i2 = placeableMo549measureBRTryo0.width;
        int i3 = placeableMo549measureBRTryo0.height;
        UnspecifiedConstraintsNode$$ExternalSyntheticLambda0 unspecifiedConstraintsNode$$ExternalSyntheticLambda0 = new UnspecifiedConstraintsNode$$ExternalSyntheticLambda0();
        unspecifiedConstraintsNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i3, null, unspecifiedConstraintsNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int iMinIntrinsicHeight = measurable.minIntrinsicHeight(i);
        int iMo52roundToPx0680j_4 = !Float.isNaN(this.minHeight) ? lookaheadCapablePlaceable.mo52roundToPx0680j_4(this.minHeight) : 0;
        return iMinIntrinsicHeight < iMo52roundToPx0680j_4 ? iMo52roundToPx0680j_4 : iMinIntrinsicHeight;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        int iMinIntrinsicWidth = measurable.minIntrinsicWidth(i);
        int iMo52roundToPx0680j_4 = !Float.isNaN(this.minWidth) ? lookaheadCapablePlaceable.mo52roundToPx0680j_4(this.minWidth) : 0;
        return iMinIntrinsicWidth < iMo52roundToPx0680j_4 ? iMo52roundToPx0680j_4 : iMinIntrinsicWidth;
    }
}
