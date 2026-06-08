package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FillNode extends Modifier.Node implements LayoutModifierNode {
    public Direction direction;
    public float fraction;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM728getMinWidthimpl;
        int iM726getMaxWidthimpl;
        int iM725getMaxHeightimpl;
        int i;
        if (!Constraints.m722getHasBoundedWidthimpl(j) || this.direction == Direction.Vertical) {
            iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
            iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        } else {
            int iRound = Math.round(Constraints.m726getMaxWidthimpl(j) * this.fraction);
            int iM728getMinWidthimpl2 = Constraints.m728getMinWidthimpl(j);
            iM728getMinWidthimpl = Constraints.m726getMaxWidthimpl(j);
            if (iRound < iM728getMinWidthimpl2) {
                iRound = iM728getMinWidthimpl2;
            }
            if (iRound <= iM728getMinWidthimpl) {
                iM728getMinWidthimpl = iRound;
            }
            iM726getMaxWidthimpl = iM728getMinWidthimpl;
        }
        if (!Constraints.m721getHasBoundedHeightimpl(j) || this.direction == Direction.Horizontal) {
            int iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
            int iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(j);
            iM725getMaxHeightimpl = iM727getMinHeightimpl;
            i = iM725getMaxHeightimpl2;
        } else {
            int iRound2 = Math.round(Constraints.m725getMaxHeightimpl(j) * this.fraction);
            int iM727getMinHeightimpl2 = Constraints.m727getMinHeightimpl(j);
            iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
            if (iRound2 < iM727getMinHeightimpl2) {
                iRound2 = iM727getMinHeightimpl2;
            }
            if (iRound2 <= iM725getMaxHeightimpl) {
                iM725getMaxHeightimpl = iRound2;
            }
            i = iM725getMaxHeightimpl;
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.Constraints(iM728getMinWidthimpl, iM726getMaxWidthimpl, iM725getMaxHeightimpl, i));
        int i2 = placeableMo549measureBRTryo0.width;
        int i3 = placeableMo549measureBRTryo0.height;
        FillNode$$ExternalSyntheticLambda0 fillNode$$ExternalSyntheticLambda0 = new FillNode$$ExternalSyntheticLambda0();
        fillNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i2, i3, null, fillNode$$ExternalSyntheticLambda0, 4, null);
    }
}
