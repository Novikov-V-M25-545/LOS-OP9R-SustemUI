package androidx.compose.ui.node;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.Constraints;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MeasureAndLayoutDelegate {
    public boolean duringFullMeasureLayoutPass;
    public boolean duringMeasureLayout;
    public MutableVector onLayoutCompletedListeners;
    public OnPositionedDispatcher onPositionedDispatcher;
    public MutableVector postponedMeasureRequests;
    public DepthSortedSetsForDifferentPasses relayoutNodes;
    public LayoutNode root;
    public Constraints rootConstraints;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PostponedRequest {
        public final boolean isForced;
        public final boolean isLookahead;
        public final LayoutNode node;

        public PostponedRequest(LayoutNode layoutNode, boolean z, boolean z2) {
            this.node = layoutNode;
            this.isLookahead = z;
            this.isForced = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX INFO: renamed from: doLookaheadRemeasure-sdFAvZA, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m598doLookaheadRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode r5, androidx.compose.ui.unit.Constraints r6) throws java.lang.Throwable {
        /*
            androidx.compose.ui.node.LayoutNode r0 = r5.lookaheadRoot
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r5.layoutDelegate
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            if (r6 == 0) goto L1a
            if (r0 == 0) goto L18
            androidx.compose.ui.node.LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            r0.getClass()
            long r3 = r6.value
            boolean r6 = r0.m597remeasureBRTryo0(r3)
            goto L2f
        L18:
            r6 = r2
            goto L2f
        L1a:
            androidx.compose.ui.node.LookaheadPassDelegate r6 = r1.lookaheadPassDelegate
            if (r6 == 0) goto L21
            androidx.compose.ui.unit.Constraints r1 = r6.lookaheadConstraints
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L18
            if (r0 == 0) goto L18
            r6.getClass()
            long r0 = r1.value
            boolean r6 = r6.m597remeasureBRTryo0(r0)
        L2f:
            androidx.compose.ui.node.LayoutNode r0 = r5.getParent$ui_release()
            if (r6 == 0) goto L57
            if (r0 == 0) goto L57
            androidx.compose.ui.node.LayoutNode r1 = r0.lookaheadRoot
            r3 = 3
            if (r1 != 0) goto L40
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r0, r2, r3)
            return r6
        L40:
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r5.getMeasuredByParentInLookahead$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            if (r1 != r4) goto L4c
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r0, r2, r3)
            return r6
        L4c:
            androidx.compose.ui.node.LayoutNode$UsageByParent r5 = r5.getMeasuredByParentInLookahead$ui_release()
            androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
            if (r5 != r1) goto L57
            r0.requestLookaheadRelayout$ui_release(r2)
        L57:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.m598doLookaheadRemeasuresdFAvZA(androidx.compose.ui.node.LayoutNode, androidx.compose.ui.unit.Constraints):boolean");
    }

    /* JADX INFO: renamed from: doRemeasure-sdFAvZA, reason: not valid java name */
    public static boolean m599doRemeasuresdFAvZA(LayoutNode layoutNode, Constraints constraints) {
        boolean zM585remeasure_Sx5XlM$ui_release = constraints != null ? layoutNode.m585remeasure_Sx5XlM$ui_release(constraints) : LayoutNode.m583remeasure_Sx5XlM$ui_release$default(layoutNode);
        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
        if (zM585remeasure_Sx5XlM$ui_release && parent$ui_release != null) {
            if (layoutNode.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock) {
                LayoutNode.requestRemeasure$ui_release$default(parent$ui_release, false, 3);
                return zM585remeasure_Sx5XlM$ui_release;
            }
            if (layoutNode.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InLayoutBlock) {
                parent$ui_release.requestRelayout$ui_release(false);
            }
        }
        return zM585remeasure_Sx5XlM$ui_release;
    }

    public static boolean getCanAffectParentInLookahead(LayoutNode layoutNode) {
        LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        if (layoutNode.layoutDelegate.lookaheadMeasurePending) {
            return (layoutNode.getMeasuredByParentInLookahead$ui_release() == LayoutNode.UsageByParent.NotUsed && ((lookaheadPassDelegate = layoutNode.layoutDelegate.lookaheadPassDelegate) == null || (lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines) == null || !lookaheadAlignmentLines.getRequired$ui_release())) ? false : true;
        }
        return false;
    }

    public static boolean getCanAffectPlacedParent(LayoutNode layoutNode) {
        if (!layoutNode.getMeasurePending$ui_release()) {
            return false;
        }
        do {
            if (layoutNode.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.NotUsed && !layoutNode.layoutDelegate.measurePassDelegate.alignmentLines.getRequired$ui_release()) {
                LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                if ((parent$ui_release != null ? parent$ui_release.layoutDelegate.layoutState : null) != LayoutNode.LayoutState.Measuring) {
                    return false;
                }
            }
            layoutNode = layoutNode.getParent$ui_release();
            if (layoutNode == null) {
                return false;
            }
        } while (!layoutNode.isPlaced());
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void callOnLayoutCompletedListeners() {
        Modifier.Node node;
        MutableVector mutableVector = this.onLayoutCompletedListeners;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            NodeChain nodeChain = ((LayoutNode) objArr[i2]).nodes;
            InnerNodeCoordinator innerNodeCoordinator = nodeChain.innerCoordinator;
            boolean zM624getIncludeSelfInTraversalH91voCI = NodeKindKt.m624getIncludeSelfInTraversalH91voCI(128);
            if (zM624getIncludeSelfInTraversalH91voCI) {
                node = innerNodeCoordinator.tail;
            } else {
                node = innerNodeCoordinator.tail.parent;
                if (node == null) {
                }
            }
            Function1 function1 = NodeCoordinator.onCommitAffectingLayerParams;
            for (Modifier.Node nodeHeadNode = innerNodeCoordinator.headNode(zM624getIncludeSelfInTraversalH91voCI); nodeHeadNode != null && (nodeHeadNode.aggregateChildKindSet & 128) != 0; nodeHeadNode = nodeHeadNode.child) {
                if ((nodeHeadNode.kindSet & 128) != 0) {
                    ?? Access$pop = nodeHeadNode;
                    ?? mutableVector2 = 0;
                    while (Access$pop != 0) {
                        if (Access$pop instanceof LayoutAwareModifierNode) {
                            ((LayoutAwareModifierNode) Access$pop).onPlaced(nodeChain.innerCoordinator);
                        } else if ((Access$pop.kindSet & 128) != 0 && (Access$pop instanceof DelegatingNode)) {
                            Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                            int i3 = 0;
                            Access$pop = Access$pop;
                            mutableVector2 = mutableVector2;
                            while (node2 != null) {
                                if ((node2.kindSet & 128) != 0) {
                                    i3++;
                                    mutableVector2 = mutableVector2;
                                    if (i3 == 1) {
                                        Access$pop = node2;
                                    } else {
                                        if (mutableVector2 == 0) {
                                            mutableVector2 = new MutableVector(0, new Modifier.Node[16]);
                                        }
                                        if (Access$pop != 0) {
                                            mutableVector2.add(Access$pop);
                                            Access$pop = 0;
                                        }
                                        mutableVector2.add(node2);
                                    }
                                }
                                node2 = node2.child;
                                Access$pop = Access$pop;
                                mutableVector2 = mutableVector2;
                            }
                            if (i3 == 1) {
                            }
                        }
                        Access$pop = DelegatableNodeKt.access$pop(mutableVector2);
                    }
                }
                if (nodeHeadNode != node) {
                }
            }
        }
        mutableVector.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dispatchOnPositionedCallbacks(boolean r7) {
        /*
            r6 = this;
            androidx.compose.ui.node.OnPositionedDispatcher r0 = r6.onPositionedDispatcher
            r1 = 1
            if (r7 == 0) goto L15
            androidx.compose.ui.node.LayoutNode r6 = r6.root
            androidx.compose.runtime.collection.MutableVector r7 = r0.layoutNodes
            int r2 = r6.globallyPositionedObservers
            if (r2 <= 0) goto L15
            r7.clear()
            r7.add(r6)
            r6.needsOnGloballyPositionedDispatch = r1
        L15:
            androidx.compose.runtime.collection.MutableVector r6 = r0.layoutNodes
            int r7 = r6.size
            if (r7 == 0) goto L5c
            androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator r2 = androidx.compose.ui.node.OnPositionedDispatcher$Companion$DepthComparator.INSTANCE
            java.lang.Object[] r3 = r6.content
            r4 = 0
            java.util.Arrays.sort(r3, r4, r7, r2)
            int r7 = r6.size
            androidx.compose.ui.node.LayoutNode[] r2 = r0.cachedNodes
            if (r2 == 0) goto L2c
            int r3 = r2.length
            if (r3 >= r7) goto L34
        L2c:
            r2 = 16
            int r2 = java.lang.Math.max(r2, r7)
            androidx.compose.ui.node.LayoutNode[] r2 = new androidx.compose.ui.node.LayoutNode[r2]
        L34:
            r3 = 0
            r0.cachedNodes = r3
        L37:
            if (r4 >= r7) goto L42
            java.lang.Object[] r5 = r6.content
            r5 = r5[r4]
            r2[r4] = r5
            int r4 = r4 + 1
            goto L37
        L42:
            r6.clear()
            int r7 = r7 - r1
        L46:
            r6 = -1
            if (r6 >= r7) goto L5a
            r6 = r2[r7]
            r6.getClass()
            boolean r1 = r6.needsOnGloballyPositionedDispatch
            if (r1 == 0) goto L55
            androidx.compose.ui.node.OnPositionedDispatcher.dispatchHierarchy(r6)
        L55:
            r2[r7] = r3
            int r7 = r7 + (-1)
            goto L46
        L5a:
            r0.cachedNodes = r2
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.MeasureAndLayoutDelegate.dispatchOnPositionedCallbacks(boolean):void");
    }

    public final void drainPostponedMeasureRequests() {
        MutableVector mutableVector = this.postponedMeasureRequests;
        int i = mutableVector.size;
        if (i != 0) {
            Object[] objArr = mutableVector.content;
            for (int i2 = 0; i2 < i; i2++) {
                PostponedRequest postponedRequest = (PostponedRequest) objArr[i2];
                LayoutNode layoutNode = postponedRequest.node;
                boolean z = postponedRequest.isForced;
                LayoutNode layoutNode2 = postponedRequest.node;
                if (layoutNode.isAttached()) {
                    if (postponedRequest.isLookahead) {
                        LayoutNode.requestLookaheadRemeasure$ui_release$default(layoutNode2, z, 2);
                    } else {
                        LayoutNode.requestRemeasure$ui_release$default(layoutNode2, z, 2);
                    }
                }
            }
            mutableVector.clear();
        }
    }

    public final void ensureSubtreeLookaheadReplaced(LayoutNode layoutNode) {
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (Intrinsics.areEqual(layoutNode2.isPlacedInLookahead(), Boolean.TRUE) && !layoutNode2.isDeactivated) {
                if (this.relayoutNodes.contains(layoutNode2)) {
                    layoutNode2.lookaheadReplace$ui_release();
                }
                ensureSubtreeLookaheadReplaced(layoutNode2);
            }
        }
    }

    public final void forceMeasureTheSubtree(LayoutNode layoutNode, boolean z) {
        if (!this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? layoutNode.layoutDelegate.lookaheadMeasurePending : layoutNode.getMeasurePending$ui_release()) {
            InlineClassHelperKt.throwIllegalArgumentException("node not yet measured");
        }
        forceMeasureTheSubtreeInternal(layoutNode, z);
    }

    public final void forceMeasureTheSubtreeInternal(LayoutNode layoutNode, boolean z) {
        LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if ((!z && (layoutNode2.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock || layoutNode2.layoutDelegate.measurePassDelegate.alignmentLines.getRequired$ui_release())) || (z && (layoutNode2.getMeasuredByParentInLookahead$ui_release() == LayoutNode.UsageByParent.InMeasureBlock || ((lookaheadPassDelegate = layoutNode2.layoutDelegate.lookaheadPassDelegate) != null && (lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines) != null && lookaheadAlignmentLines.getRequired$ui_release())))) {
                boolean zIsOutMostLookaheadRoot = LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(layoutNode2);
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode2.layoutDelegate;
                if (zIsOutMostLookaheadRoot && !z) {
                    if (layoutNodeLayoutDelegate.lookaheadMeasurePending && this.relayoutNodes.contains(layoutNode2)) {
                        remeasureAndRelayoutIfNeeded(layoutNode2, true, false);
                    } else {
                        forceMeasureTheSubtree(layoutNode2, true);
                    }
                }
                if (z ? layoutNodeLayoutDelegate.lookaheadMeasurePending : layoutNode2.getMeasurePending$ui_release()) {
                    remeasureAndRelayoutIfNeeded(layoutNode2, z, false);
                }
                if (!(z ? layoutNodeLayoutDelegate.lookaheadMeasurePending : layoutNode2.getMeasurePending$ui_release())) {
                    forceMeasureTheSubtreeInternal(layoutNode2, z);
                }
            }
        }
        if (z ? layoutNode.layoutDelegate.lookaheadMeasurePending : layoutNode.getMeasurePending$ui_release()) {
            remeasureAndRelayoutIfNeeded(layoutNode, z, false);
        }
    }

    public final boolean measureAndLayout(Function0 function0) {
        boolean z;
        boolean z2;
        LayoutNode layoutNode;
        boolean z3;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
        LayoutNode layoutNode2 = this.root;
        if (!layoutNode2.isAttached()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!layoutNode2.isPlaced()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = true;
            try {
                boolean zIsNotEmpty = depthSortedSetsForDifferentPasses.isNotEmpty();
                DepthSortedSet depthSortedSet = depthSortedSetsForDifferentPasses.lookaheadAndAncestorMeasureSet;
                if (zIsNotEmpty) {
                    z = false;
                    while (true) {
                        DepthSortedSet depthSortedSet2 = depthSortedSetsForDifferentPasses.approachSet;
                        DepthSortedSet depthSortedSet3 = depthSortedSetsForDifferentPasses.lookaheadAndAncestorPlaceSet;
                        if (!depthSortedSet.set.isEmpty()) {
                            layoutNode = (LayoutNode) depthSortedSet.set.first();
                            depthSortedSet.remove(layoutNode);
                            z3 = layoutNode.lookaheadRoot != null;
                            z2 = false;
                        } else if (!depthSortedSet3.set.isEmpty()) {
                            layoutNode = (LayoutNode) depthSortedSet3.set.first();
                            depthSortedSet3.remove(layoutNode);
                            z3 = layoutNode.lookaheadRoot != null;
                            z2 = true;
                        } else {
                            if (depthSortedSet2.set.isEmpty()) {
                                break;
                            }
                            LayoutNode layoutNode3 = (LayoutNode) depthSortedSet2.set.first();
                            depthSortedSet2.remove(layoutNode3);
                            z2 = true;
                            layoutNode = layoutNode3;
                            z3 = false;
                        }
                        boolean zRemeasureAndRelayoutIfNeeded = remeasureAndRelayoutIfNeeded(layoutNode, z3, z2);
                        if (!z2) {
                            if (layoutNode.layoutDelegate.lookaheadLayoutPending) {
                                depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.LookaheadPlacement);
                            }
                            if (layoutNode.getLayoutPending$ui_release()) {
                                depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.Placement);
                            }
                        }
                        if (layoutNode == layoutNode2 && zRemeasureAndRelayoutIfNeeded) {
                            z = true;
                        }
                    }
                    if (function0 != null) {
                        function0.invoke();
                    }
                } else {
                    z = false;
                }
                this.duringMeasureLayout = false;
                this.duringFullMeasureLayoutPass = false;
                z4 = z;
            } finally {
            }
        }
        callOnLayoutCompletedListeners();
        return z4;
    }

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m600measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        LayoutNode layoutNode2 = this.root;
        if (layoutNode.isDeactivated) {
            return;
        }
        if (layoutNode.equals(layoutNode2)) {
            InlineClassHelperKt.throwIllegalArgumentException("measureAndLayout called on root");
        }
        if (!layoutNode2.isAttached()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!layoutNode2.isPlaced()) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        if (this.rootConstraints != null) {
            this.duringMeasureLayout = true;
            this.duringFullMeasureLayoutPass = false;
            try {
                DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
                depthSortedSetsForDifferentPasses.lookaheadAndAncestorMeasureSet.remove(layoutNode);
                depthSortedSetsForDifferentPasses.lookaheadAndAncestorPlaceSet.remove(layoutNode);
                depthSortedSetsForDifferentPasses.approachSet.remove(layoutNode);
                if ((m598doLookaheadRemeasuresdFAvZA(layoutNode, Constraints.m717boximpl(j)) || layoutNode.layoutDelegate.lookaheadLayoutPending) && Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE)) {
                    layoutNode.lookaheadReplace$ui_release();
                }
                ensureSubtreeLookaheadReplaced(layoutNode);
                m599doRemeasuresdFAvZA(layoutNode, Constraints.m717boximpl(j));
                if (layoutNode.getLayoutPending$ui_release() && layoutNode.isPlaced()) {
                    layoutNode.replace$ui_release();
                    OnPositionedDispatcher onPositionedDispatcher = this.onPositionedDispatcher;
                    onPositionedDispatcher.getClass();
                    if (layoutNode.globallyPositionedObservers > 0) {
                        onPositionedDispatcher.layoutNodes.add(layoutNode);
                        layoutNode.needsOnGloballyPositionedDispatch = true;
                    }
                }
                drainPostponedMeasureRequests();
            } finally {
            }
        }
        callOnLayoutCompletedListeners();
    }

    public final void measureOnly() {
        LayoutNode layoutNode = this.root;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = this.relayoutNodes;
        if (depthSortedSetsForDifferentPasses.isNotEmpty()) {
            if (!layoutNode.isAttached()) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!layoutNode.isPlaced()) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.duringMeasureLayout) {
                InlineClassHelperKt.throwIllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (this.rootConstraints != null) {
                this.duringMeasureLayout = true;
                this.duringFullMeasureLayoutPass = false;
                try {
                    if (!depthSortedSetsForDifferentPasses.approachSet.set.isEmpty() && !depthSortedSetsForDifferentPasses.lookaheadAndAncestorMeasureSet.set.isEmpty()) {
                        if (layoutNode.lookaheadRoot != null) {
                            remeasureOnly(layoutNode, true);
                        } else {
                            remeasureLookaheadRootsInSubtree(layoutNode);
                        }
                    }
                    remeasureOnly(layoutNode, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } finally {
                        this.duringMeasureLayout = false;
                        this.duringFullMeasureLayoutPass = false;
                    }
                }
            }
        }
    }

    public final boolean remeasureAndRelayoutIfNeeded(LayoutNode layoutNode, boolean z, boolean z2) {
        Constraints constraints;
        boolean zM599doRemeasuresdFAvZA;
        Placeable.PlacementScope placementScope;
        InnerNodeCoordinator innerNodeCoordinator;
        LayoutNode parent$ui_release;
        LookaheadPassDelegate lookaheadPassDelegate;
        LookaheadAlignmentLines lookaheadAlignmentLines;
        LayoutNode layoutNode2 = this.root;
        boolean z3 = layoutNode.isDeactivated;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (z3 || (!layoutNode.isPlaced() && !layoutNodeLayoutDelegate.measurePassDelegate.isPlacedByParent && !getCanAffectPlacedParent(layoutNode) && !Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE) && !getCanAffectParentInLookahead(layoutNode) && !layoutNodeLayoutDelegate.measurePassDelegate.alignmentLines.getRequired$ui_release() && ((lookaheadPassDelegate = layoutNodeLayoutDelegate.lookaheadPassDelegate) == null || (lookaheadAlignmentLines = lookaheadPassDelegate.alignmentLines) == null || !lookaheadAlignmentLines.getRequired$ui_release()))) {
            return false;
        }
        if (layoutNode == layoutNode2) {
            constraints = this.rootConstraints;
            constraints.getClass();
        } else {
            constraints = null;
        }
        if (z) {
            zM599doRemeasuresdFAvZA = layoutNodeLayoutDelegate.lookaheadMeasurePending ? m598doLookaheadRemeasuresdFAvZA(layoutNode, constraints) : false;
            if (z2 && ((zM599doRemeasuresdFAvZA || layoutNodeLayoutDelegate.lookaheadLayoutPending) && Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE))) {
                layoutNode.lookaheadReplace$ui_release();
            }
        } else {
            zM599doRemeasuresdFAvZA = layoutNode.getMeasurePending$ui_release() ? m599doRemeasuresdFAvZA(layoutNode, constraints) : false;
            if (z2 && layoutNode.getLayoutPending$ui_release() && (layoutNode == layoutNode2 || ((parent$ui_release = layoutNode.getParent$ui_release()) != null && parent$ui_release.isPlaced() && layoutNodeLayoutDelegate.measurePassDelegate.isPlacedByParent))) {
                if (layoutNode == layoutNode2) {
                    if (layoutNode.intrinsicsUsageByParent == LayoutNode.UsageByParent.NotUsed) {
                        layoutNode.clearSubtreePlacementIntrinsicsUsage();
                    }
                    LayoutNode parent$ui_release2 = layoutNode.getParent$ui_release();
                    if (parent$ui_release2 == null || (innerNodeCoordinator = parent$ui_release2.nodes.innerCoordinator) == null || (placementScope = innerNodeCoordinator.placementScope) == null) {
                        placementScope = ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).getPlacementScope();
                    }
                    Placeable.PlacementScope.placeRelative$default(placementScope, layoutNodeLayoutDelegate.measurePassDelegate, 0, 0, 0.0f, 4, null);
                } else {
                    layoutNode.replace$ui_release();
                }
                OnPositionedDispatcher onPositionedDispatcher = this.onPositionedDispatcher;
                onPositionedDispatcher.getClass();
                if (layoutNode.globallyPositionedObservers > 0) {
                    onPositionedDispatcher.layoutNodes.add(layoutNode);
                    layoutNode.needsOnGloballyPositionedDispatch = true;
                }
                ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).rectManager.invalidateCallbacksFor(layoutNode);
            }
        }
        drainPostponedMeasureRequests();
        return zM599doRemeasuresdFAvZA;
    }

    public final void remeasureLookaheadRootsInSubtree(LayoutNode layoutNode) throws Throwable {
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (layoutNode2.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock || layoutNode2.layoutDelegate.measurePassDelegate.alignmentLines.getRequired$ui_release()) {
                if (LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(layoutNode2)) {
                    remeasureOnly(layoutNode2, true);
                } else {
                    remeasureLookaheadRootsInSubtree(layoutNode2);
                }
            }
        }
    }

    public final void remeasureOnly(LayoutNode layoutNode, boolean z) throws Throwable {
        Constraints constraints;
        if (layoutNode.isDeactivated) {
            return;
        }
        if (layoutNode == this.root) {
            constraints = this.rootConstraints;
            constraints.getClass();
        } else {
            constraints = null;
        }
        if (z) {
            m598doLookaheadRemeasuresdFAvZA(layoutNode, constraints);
        } else {
            m599doRemeasuresdFAvZA(layoutNode, constraints);
        }
    }

    public final boolean requestRemeasure(LayoutNode layoutNode, boolean z) {
        int iOrdinal = layoutNode.layoutDelegate.layoutState.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                this.postponedMeasureRequests.add(new PostponedRequest(layoutNode, false, z));
            } else {
                if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!layoutNode.getMeasurePending$ui_release() || z) {
                    layoutNode.layoutDelegate.measurePassDelegate.measurePending = true;
                    if (!layoutNode.isDeactivated && (layoutNode.isPlaced() || getCanAffectPlacedParent(layoutNode))) {
                        LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                        if (parent$ui_release == null || !parent$ui_release.getMeasurePending$ui_release()) {
                            this.relayoutNodes.add(layoutNode, Invalidation.Measurement);
                        }
                        if (!this.duringFullMeasureLayoutPass) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: updateRootConstraints-BRTryo0, reason: not valid java name */
    public final void m601updateRootConstraintsBRTryo0(long j) {
        LayoutNode layoutNode = this.root;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        Constraints constraints = this.rootConstraints;
        if (constraints == null ? false : Constraints.m720equalsimpl0(constraints.value, j)) {
            return;
        }
        if (this.duringMeasureLayout) {
            InlineClassHelperKt.throwIllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.rootConstraints = Constraints.m717boximpl(j);
        LayoutNode layoutNode2 = layoutNode.lookaheadRoot;
        if (layoutNode2 != null) {
            layoutNodeLayoutDelegate.lookaheadMeasurePending = true;
        }
        layoutNodeLayoutDelegate.measurePassDelegate.measurePending = true;
        this.relayoutNodes.add(layoutNode, layoutNode2 != null ? Invalidation.LookaheadMeasurement : Invalidation.Measurement);
    }
}
