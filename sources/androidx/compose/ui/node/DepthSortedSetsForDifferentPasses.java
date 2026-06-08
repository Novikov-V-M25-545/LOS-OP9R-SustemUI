package androidx.compose.ui.node;

import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DepthSortedSetsForDifferentPasses {
    public DepthSortedSet approachSet;
    public DepthSortedSet lookaheadAndAncestorMeasureSet;
    public DepthSortedSet lookaheadAndAncestorPlaceSet;

    public final void add(LayoutNode layoutNode, Invalidation invalidation) {
        DepthSortedSet depthSortedSet = this.lookaheadAndAncestorMeasureSet;
        DepthSortedSet depthSortedSet2 = this.lookaheadAndAncestorPlaceSet;
        DepthSortedSet depthSortedSet3 = this.approachSet;
        int iOrdinal = invalidation.ordinal();
        if (iOrdinal == 0) {
            depthSortedSet.add(layoutNode);
            depthSortedSet3.add(layoutNode);
            return;
        }
        if (iOrdinal == 1) {
            depthSortedSet2.add(layoutNode);
            depthSortedSet3.add(layoutNode);
            return;
        }
        if (iOrdinal == 2) {
            if (layoutNode.lookaheadRoot != null) {
                depthSortedSet3.add(layoutNode);
                return;
            } else {
                depthSortedSet.add(layoutNode);
                return;
            }
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (layoutNode.lookaheadRoot != null) {
            depthSortedSet3.add(layoutNode);
        } else {
            depthSortedSet2.add(layoutNode);
        }
    }

    public final boolean contains(LayoutNode layoutNode) {
        return !(layoutNode.lookaheadRoot == null) && (this.lookaheadAndAncestorMeasureSet.set.contains(layoutNode) || this.lookaheadAndAncestorPlaceSet.set.contains(layoutNode));
    }

    public final boolean isNotEmpty() {
        return !(this.lookaheadAndAncestorMeasureSet.set.isEmpty() && this.approachSet.set.isEmpty() && this.lookaheadAndAncestorPlaceSet.set.isEmpty());
    }
}
