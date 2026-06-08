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
public final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    public boolean enforceIncoming;
    public float maxHeight;
    public float maxWidth;
    public float minHeight;
    public float minWidth;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX INFO: renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long m146getTargetConstraintsOenEA2s(androidx.compose.ui.layout.MeasureScope r7) {
        /*
            r6 = this;
            float r0 = r6.maxWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.maxWidth
            int r0 = r7.mo52roundToPx0680j_4(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.maxHeight
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.maxHeight
            int r3 = r7.mo52roundToPx0680j_4(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.minWidth
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.minWidth
            int r4 = r7.mo52roundToPx0680j_4(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.minHeight
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.minHeight
            int r6 = r7.mo52roundToPx0680j_4(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.SizeNode.m146getTargetConstraintsOenEA2s(androidx.compose.ui.layout.MeasureScope):long");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM146getTargetConstraintsOenEA2s = m146getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        if (Constraints.m723getHasFixedHeightimpl(jM146getTargetConstraintsOenEA2s)) {
            return Constraints.m725getMaxHeightimpl(jM146getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m735constrainWidthK40F9xA(i, jM146getTargetConstraintsOenEA2s);
        }
        return ConstraintsKt.m734constrainHeightK40F9xA(measurable.maxIntrinsicHeight(i), jM146getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int maxIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM146getTargetConstraintsOenEA2s = m146getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        if (Constraints.m724getHasFixedWidthimpl(jM146getTargetConstraintsOenEA2s)) {
            return Constraints.m726getMaxWidthimpl(jM146getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m734constrainHeightK40F9xA(i, jM146getTargetConstraintsOenEA2s);
        }
        return ConstraintsKt.m735constrainWidthK40F9xA(measurable.maxIntrinsicWidth(i), jM146getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo7measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM728getMinWidthimpl;
        int iM726getMaxWidthimpl;
        int iM727getMinHeightimpl;
        int iM725getMaxHeightimpl;
        long jConstraints;
        long jM146getTargetConstraintsOenEA2s = m146getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m733constrainN9IONVI(j, jM146getTargetConstraintsOenEA2s);
        } else {
            if (Float.isNaN(this.minWidth)) {
                iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j);
                int iM726getMaxWidthimpl2 = Constraints.m726getMaxWidthimpl(jM146getTargetConstraintsOenEA2s);
                if (iM728getMinWidthimpl > iM726getMaxWidthimpl2) {
                    iM728getMinWidthimpl = iM726getMaxWidthimpl2;
                }
            } else {
                iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(jM146getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.maxWidth)) {
                iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(j);
                int iM728getMinWidthimpl2 = Constraints.m728getMinWidthimpl(jM146getTargetConstraintsOenEA2s);
                if (iM726getMaxWidthimpl < iM728getMinWidthimpl2) {
                    iM726getMaxWidthimpl = iM728getMinWidthimpl2;
                }
            } else {
                iM726getMaxWidthimpl = Constraints.m726getMaxWidthimpl(jM146getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.minHeight)) {
                iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(j);
                int iM725getMaxHeightimpl2 = Constraints.m725getMaxHeightimpl(jM146getTargetConstraintsOenEA2s);
                if (iM727getMinHeightimpl > iM725getMaxHeightimpl2) {
                    iM727getMinHeightimpl = iM725getMaxHeightimpl2;
                }
            } else {
                iM727getMinHeightimpl = Constraints.m727getMinHeightimpl(jM146getTargetConstraintsOenEA2s);
            }
            if (Float.isNaN(this.maxHeight)) {
                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(j);
                int iM727getMinHeightimpl2 = Constraints.m727getMinHeightimpl(jM146getTargetConstraintsOenEA2s);
                if (iM725getMaxHeightimpl < iM727getMinHeightimpl2) {
                    iM725getMaxHeightimpl = iM727getMinHeightimpl2;
                }
            } else {
                iM725getMaxHeightimpl = Constraints.m725getMaxHeightimpl(jM146getTargetConstraintsOenEA2s);
            }
            jConstraints = ConstraintsKt.Constraints(iM728getMinWidthimpl, iM726getMaxWidthimpl, iM727getMinHeightimpl, iM725getMaxHeightimpl);
        }
        Placeable placeableMo549measureBRTryo0 = measurable.mo549measureBRTryo0(jConstraints);
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        SizeNode$$ExternalSyntheticLambda0 sizeNode$$ExternalSyntheticLambda0 = new SizeNode$$ExternalSyntheticLambda0();
        sizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, sizeNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicHeight(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM146getTargetConstraintsOenEA2s = m146getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        if (Constraints.m723getHasFixedHeightimpl(jM146getTargetConstraintsOenEA2s)) {
            return Constraints.m725getMaxHeightimpl(jM146getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m735constrainWidthK40F9xA(i, jM146getTargetConstraintsOenEA2s);
        }
        return ConstraintsKt.m734constrainHeightK40F9xA(measurable.minIntrinsicHeight(i), jM146getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public final int minIntrinsicWidth(LookaheadCapablePlaceable lookaheadCapablePlaceable, Measurable measurable, int i) {
        long jM146getTargetConstraintsOenEA2s = m146getTargetConstraintsOenEA2s(lookaheadCapablePlaceable);
        if (Constraints.m724getHasFixedWidthimpl(jM146getTargetConstraintsOenEA2s)) {
            return Constraints.m726getMaxWidthimpl(jM146getTargetConstraintsOenEA2s);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m734constrainHeightK40F9xA(i, jM146getTargetConstraintsOenEA2s);
        }
        return ConstraintsKt.m735constrainWidthK40F9xA(measurable.minIntrinsicWidth(i), jM146getTargetConstraintsOenEA2s);
    }
}
