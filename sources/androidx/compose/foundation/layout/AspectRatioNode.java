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
import androidx.compose.ui.unit.InlineClassHelperKt;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    public float aspectRatio;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : measurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : measurable.maxIntrinsicWidth(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jM102tryMaxWidthJN0ABg = m102tryMaxWidthJN0ABg(j, true);
        if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
            jM102tryMaxWidthJN0ABg = m101tryMaxHeightJN0ABg(j, true);
            if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                jM102tryMaxWidthJN0ABg = m104tryMinWidthJN0ABg(j, true);
                if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                    jM102tryMaxWidthJN0ABg = m103tryMinHeightJN0ABg(j, true);
                    if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                        jM102tryMaxWidthJN0ABg = m102tryMaxWidthJN0ABg(j, false);
                        if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                            jM102tryMaxWidthJN0ABg = m101tryMaxHeightJN0ABg(j, false);
                            if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                                jM102tryMaxWidthJN0ABg = m104tryMinWidthJN0ABg(j, false);
                                if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                                    jM102tryMaxWidthJN0ABg = m103tryMinHeightJN0ABg(j, false);
                                    if (IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
                                        jM102tryMaxWidthJN0ABg = 0;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!IntSize.m762equalsimpl0(jM102tryMaxWidthJN0ABg, 0L)) {
            int i = (int) (jM102tryMaxWidthJN0ABg >> 32);
            int i2 = (int) (4294967295L & jM102tryMaxWidthJN0ABg);
            if (!((i >= 0) & (i2 >= 0))) {
                InlineClassHelperKt.throwIllegalArgumentException("width and height must be >= 0");
            }
            j = ConstraintsKt.createConstraints(i, i, i2, i2);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(j);
        int i3 = placeableMo549measureBRTryo0.width;
        int i4 = placeableMo549measureBRTryo0.height;
        AspectRatioNode$$ExternalSyntheticLambda0 aspectRatioNode$$ExternalSyntheticLambda0 = new AspectRatioNode$$ExternalSyntheticLambda0();
        aspectRatioNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i3, i4, null, aspectRatioNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : measurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : measurable.minIntrinsicWidth(i);
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    public final long m101tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
        if (iM725getMaxHeightimpl == Integer.MAX_VALUE || (iRound = Math.round(iM725getMaxHeightimpl * this.aspectRatio)) <= 0) {
            return 0L;
        }
        if (!z || AspectRatioKt.m100isSatisfiedByNN6EwU(iRound, iM725getMaxHeightimpl, j)) {
            return (((long) iRound) << 32) | (((long) iM725getMaxHeightimpl) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    public final long m102tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
        if (iM726getMaxWidthimpl == Integer.MAX_VALUE || (iRound = Math.round(iM726getMaxWidthimpl / this.aspectRatio)) <= 0) {
            return 0L;
        }
        if (!z || AspectRatioKt.m100isSatisfiedByNN6EwU(iM726getMaxWidthimpl, iRound, j)) {
            return (((long) iM726getMaxWidthimpl) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    public final long m103tryMinHeightJN0ABg(long j, boolean z) {
        int iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
        int iRound = Math.round(iM727getMinHeightimpl * this.aspectRatio);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || AspectRatioKt.m100isSatisfiedByNN6EwU(iRound, iM727getMinHeightimpl, j)) {
            return (((long) iRound) << 32) | (((long) iM727getMinHeightimpl) & 4294967295L);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    public final long m104tryMinWidthJN0ABg(long j, boolean z) {
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
        int iRound = Math.round(iM728getMinWidthimpl / this.aspectRatio);
        if (iRound <= 0) {
            return 0L;
        }
        if (!z || AspectRatioKt.m100isSatisfiedByNN6EwU(iM728getMinWidthimpl, iRound, j)) {
            return (((long) iM728getMinWidthimpl) << 32) | (((long) iRound) & 4294967295L);
        }
        return 0L;
    }
}
