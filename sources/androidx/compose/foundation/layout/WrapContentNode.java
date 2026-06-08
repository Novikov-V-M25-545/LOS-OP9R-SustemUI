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
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WrapContentNode extends Modifier.Node implements LayoutModifierNode {
    public Function2 alignmentCallback;
    public Direction direction;
    public boolean unbounded;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Direction direction = this.direction;
        Direction direction2 = Direction.Vertical;
        int iM728getMinWidthimpl = direction != direction2 ? 0 : Constraints.m728getMinWidthimpl(j);
        Direction direction3 = this.direction;
        Direction direction4 = Direction.Horizontal;
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(ConstraintsKt.Constraints(iM728getMinWidthimpl, (this.direction == direction2 || !this.unbounded) ? Constraints.m726getMaxWidthimpl(j) : Integer.MAX_VALUE, direction3 == direction4 ? Constraints.m727getMinHeightimpl(j) : 0, (this.direction == direction4 || !this.unbounded) ? Constraints.m725getMaxHeightimpl(j) : Integer.MAX_VALUE));
        int iCoerceIn = RangesKt.coerceIn(placeableMo549measureBRTryo0.width, Constraints.m728getMinWidthimpl(j), Constraints.m726getMaxWidthimpl(j));
        int iCoerceIn2 = RangesKt.coerceIn(placeableMo549measureBRTryo0.height, Constraints.m727getMinHeightimpl(j), Constraints.m725getMaxHeightimpl(j));
        WrapContentNode$$ExternalSyntheticLambda0 wrapContentNode$$ExternalSyntheticLambda0 = new WrapContentNode$$ExternalSyntheticLambda0();
        wrapContentNode$$ExternalSyntheticLambda0.f$0 = this;
        wrapContentNode$$ExternalSyntheticLambda0.f$1 = iCoerceIn;
        wrapContentNode$$ExternalSyntheticLambda0.f$2 = placeableMo549measureBRTryo0;
        wrapContentNode$$ExternalSyntheticLambda0.f$3 = iCoerceIn2;
        wrapContentNode$$ExternalSyntheticLambda0.f$4 = measureScope;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iCoerceIn, iCoerceIn2, null, wrapContentNode$$ExternalSyntheticLambda0, 4, null);
    }
}
