package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LookaheadDelegate;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LookaheadLayoutCoordinates implements LayoutCoordinates {
    public LookaheadDelegate lookaheadDelegate;

    /* JADX INFO: renamed from: getLookaheadOffset-F1C5BW0, reason: not valid java name */
    public final long m563getLookaheadOffsetF1C5BW0() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate);
        return Offset.m383minusMKHz9U(mo553localPositionOfS_NoaFU(rootLookaheadDelegate.lookaheadLayoutCoordinates, 0L, true), lookaheadDelegate.coordinator.mo553localPositionOfS_NoaFU(rootLookaheadDelegate.coordinator, 0L, true));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final LayoutCoordinates getParentLayoutCoordinates() {
        LookaheadDelegate lookaheadDelegate;
        if (!isAttached()) {
            InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        NodeCoordinator nodeCoordinator = this.lookaheadDelegate.coordinator.layoutNode.nodes.outerCoordinator.wrappedBy;
        if (nodeCoordinator == null || (lookaheadDelegate = nodeCoordinator.getLookaheadDelegate()) == null) {
            return null;
        }
        return lookaheadDelegate.lookaheadLayoutCoordinates;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: getSize-YbymL2g */
    public final long mo551getSizeYbymL2g() {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        return (((long) lookaheadDelegate.width) << 32) | (((long) lookaheadDelegate.height) & 4294967295L);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final boolean isAttached() {
        return this.lookaheadDelegate.coordinator.getTail().isAttached;
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public final Rect localBoundingBoxOf(LayoutCoordinates layoutCoordinates, boolean z) {
        return this.lookaheadDelegate.coordinator.localBoundingBoxOf(layoutCoordinates, z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-R5De75A */
    public final long mo552localPositionOfR5De75A(LayoutCoordinates layoutCoordinates, long j) {
        return mo553localPositionOfS_NoaFU(layoutCoordinates, j, true);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localPositionOf-S_NoaFU */
    public final long mo553localPositionOfS_NoaFU(LayoutCoordinates layoutCoordinates, long j, boolean z) {
        LookaheadDelegate lookaheadDelegate = this.lookaheadDelegate;
        if (!(layoutCoordinates instanceof LookaheadLayoutCoordinates)) {
            LookaheadDelegate rootLookaheadDelegate = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate);
            NodeCoordinator nodeCoordinator = rootLookaheadDelegate.coordinator;
            long jM383minusMKHz9U = Offset.m383minusMKHz9U(mo553localPositionOfS_NoaFU(rootLookaheadDelegate.lookaheadLayoutCoordinates, j, z), (4294967295L & ((long) Float.floatToRawIntBits((int) (rootLookaheadDelegate.position & 4294967295L)))) | (Float.floatToRawIntBits((int) (r5 >> 32)) << 32));
            if (!nodeCoordinator.getTail().isAttached) {
                InlineClassHelperKt.throwIllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
            }
            nodeCoordinator.onCoordinatesUsed$ui_release();
            NodeCoordinator nodeCoordinator2 = nodeCoordinator.wrappedBy;
            if (nodeCoordinator2 != null) {
                nodeCoordinator = nodeCoordinator2;
            }
            return Offset.m384plusMKHz9U(jM383minusMKHz9U, nodeCoordinator.mo553localPositionOfS_NoaFU(layoutCoordinates, 0L, z));
        }
        LookaheadDelegate lookaheadDelegate2 = ((LookaheadLayoutCoordinates) layoutCoordinates).lookaheadDelegate;
        NodeCoordinator nodeCoordinator3 = lookaheadDelegate2.coordinator;
        nodeCoordinator3.onCoordinatesUsed$ui_release();
        LookaheadDelegate lookaheadDelegate3 = lookaheadDelegate.coordinator.findCommonAncestor$ui_release(nodeCoordinator3).getLookaheadDelegate();
        if (lookaheadDelegate3 != null) {
            boolean z2 = !z;
            long jM751minusqkQi6aY = IntOffset.m751minusqkQi6aY(IntOffset.m752plusqkQi6aY(lookaheadDelegate2.m595positionIniSbpLlY$ui_release(lookaheadDelegate3, z2), IntOffsetKt.m755roundk4lQ0M(j)), lookaheadDelegate.m595positionIniSbpLlY$ui_release(lookaheadDelegate3, z2));
            return (((long) Float.floatToRawIntBits((int) (jM751minusqkQi6aY >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jM751minusqkQi6aY & 4294967295L))) & 4294967295L);
        }
        LookaheadDelegate rootLookaheadDelegate2 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate2);
        boolean z3 = !z;
        long jM752plusqkQi6aY = IntOffset.m752plusqkQi6aY(IntOffset.m752plusqkQi6aY(lookaheadDelegate2.m595positionIniSbpLlY$ui_release(rootLookaheadDelegate2, z3), rootLookaheadDelegate2.position), IntOffsetKt.m755roundk4lQ0M(j));
        LookaheadDelegate rootLookaheadDelegate3 = LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(lookaheadDelegate);
        long jM751minusqkQi6aY2 = IntOffset.m751minusqkQi6aY(jM752plusqkQi6aY, IntOffset.m752plusqkQi6aY(lookaheadDelegate.m595positionIniSbpLlY$ui_release(rootLookaheadDelegate3, z3), rootLookaheadDelegate3.position));
        long jFloatToRawIntBits = Float.floatToRawIntBits((int) (jM751minusqkQi6aY2 >> 32));
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits((int) (jM751minusqkQi6aY2 & 4294967295L))) & 4294967295L;
        NodeCoordinator nodeCoordinator4 = rootLookaheadDelegate3.coordinator.wrappedBy;
        nodeCoordinator4.getClass();
        NodeCoordinator nodeCoordinator5 = rootLookaheadDelegate2.coordinator.wrappedBy;
        nodeCoordinator5.getClass();
        return nodeCoordinator4.mo553localPositionOfS_NoaFU(nodeCoordinator5, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), z);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToRoot-MK-Hz9U */
    public final long mo554localToRootMKHz9U(long j) {
        return this.lookaheadDelegate.coordinator.mo554localToRootMKHz9U(Offset.m384plusMKHz9U(j, m563getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToScreen-MK-Hz9U */
    public final long mo555localToScreenMKHz9U(long j) {
        return this.lookaheadDelegate.coordinator.mo555localToScreenMKHz9U(Offset.m384plusMKHz9U(0L, m563getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: localToWindow-MK-Hz9U */
    public final long mo556localToWindowMKHz9U(long j) {
        return this.lookaheadDelegate.coordinator.mo556localToWindowMKHz9U(Offset.m384plusMKHz9U(j, m563getLookaheadOffsetF1C5BW0()));
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U */
    public final long mo557screenToLocalMKHz9U(long j) {
        return Offset.m384plusMKHz9U(this.lookaheadDelegate.coordinator.mo557screenToLocalMKHz9U(j), m563getLookaheadOffsetF1C5BW0());
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformFrom-EL8BTi8 */
    public final void mo558transformFromEL8BTi8(LayoutCoordinates layoutCoordinates, float[] fArr) {
        this.lookaheadDelegate.coordinator.mo558transformFromEL8BTi8(layoutCoordinates, fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: transformToScreen-58bKbWc */
    public final void mo559transformToScreen58bKbWc(float[] fArr) {
        this.lookaheadDelegate.coordinator.mo559transformToScreen58bKbWc(fArr);
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* JADX INFO: renamed from: windowToLocal-MK-Hz9U */
    public final long mo560windowToLocalMKHz9U(long j) {
        return Offset.m384plusMKHz9U(this.lookaheadDelegate.coordinator.mo560windowToLocalMKHz9U(j), m563getLookaheadOffsetF1C5BW0());
    }
}
