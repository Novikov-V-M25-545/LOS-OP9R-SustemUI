package androidx.compose.ui.layout;

import androidx.collection.MutableIntSet;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeKt;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.TraversableNodeKt;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState$createPrecomposedSlotHandle$2 implements SubcomposeLayoutState.PrecomposedSlotHandle {
    public /* synthetic */ Object $slotId;
    public MutableIntSet hasPremeasured;
    public /* synthetic */ LayoutNodeSubcompositionsState this$0;

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
    public final void dispose() {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
        Object obj = this.$slotId;
        LayoutNode layoutNode = layoutNodeSubcompositionsState.root;
        layoutNodeSubcompositionsState.makeSureStateIsConsistent();
        LayoutNode layoutNode2 = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.remove(obj);
        if (layoutNode2 != null) {
            if (layoutNodeSubcompositionsState.precomposedCount <= 0) {
                InlineClassHelperKt.throwIllegalStateException("No pre-composed items to dispose");
            }
            int iIndexOf = ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.indexOf(layoutNode2);
            if (iIndexOf < ((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size - layoutNodeSubcompositionsState.precomposedCount) {
                InlineClassHelperKt.throwIllegalStateException("Item is not in pre-composed item range");
            }
            layoutNodeSubcompositionsState.reusableCount++;
            layoutNodeSubcompositionsState.precomposedCount--;
            LayoutNodeSubcompositionsState.NodeState nodeState = (LayoutNodeSubcompositionsState.NodeState) layoutNodeSubcompositionsState.nodeToNodeState.get(layoutNode2);
            if (nodeState != null) {
                LayoutNodeSubcompositionsState.cancelPausedPrecomposition(nodeState);
            }
            int i = (((MutableVector.MutableVectorList) layoutNode.getFoldedChildren$ui_release()).vector.size - layoutNodeSubcompositionsState.precomposedCount) - layoutNodeSubcompositionsState.reusableCount;
            layoutNode.ignoreRemeasureRequests = true;
            layoutNode.move$ui_release(iIndexOf, i, 1);
            layoutNode.ignoreRemeasureRequests = false;
            layoutNodeSubcompositionsState.disposeOrReuseStartingFromIndex(i);
        }
    }

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
    public final int getPlaceablesCount() {
        LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
        if (layoutNode != null) {
            return ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).vector.size;
        }
        return 0;
    }

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
    /* JADX INFO: renamed from: getSize-YEO4UFw, reason: not valid java name */
    public final long mo561getSizeYEO4UFw(int i) {
        LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
        if (layoutNode == null || !layoutNode.isAttached()) {
            return 0L;
        }
        int i2 = ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).vector.size;
        if (i < 0 || i >= i2) {
            InlineClassHelperKt.throwIndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
        if (!this.hasPremeasured.contains(i)) {
            return 0L;
        }
        int i3 = ((LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).get(i)).layoutDelegate.measurePassDelegate.width;
        return (((long) ((LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).get(i)).layoutDelegate.measurePassDelegate.height) & 4294967295L) | (((long) i3) << 32);
    }

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
    /* JADX INFO: renamed from: premeasure-0kLqBqw, reason: not valid java name */
    public final void mo562premeasure0kLqBqw(int i, long j) {
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.this$0;
        LayoutNode layoutNode = (LayoutNode) layoutNodeSubcompositionsState.precomposeMap.get(this.$slotId);
        if (layoutNode == null || !layoutNode.isAttached()) {
            return;
        }
        int i2 = ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).vector.size;
        if (i < 0 || i >= i2) {
            InlineClassHelperKt.throwIndexOutOfBoundsException("Index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
        if (layoutNode.isPlaced()) {
            InlineClassHelperKt.throwIllegalArgumentException("Pre-measure called on node that is not placed");
        }
        LayoutNode layoutNode2 = layoutNodeSubcompositionsState.root;
        layoutNode2.ignoreRemeasureRequests = true;
        ((AndroidComposeView) LayoutNodeKt.requireOwner(layoutNode)).m629measureAndLayout0kLqBqw((LayoutNode) ((MutableVector.MutableVectorList) layoutNode.getChildren$ui_release()).get(i), j);
        layoutNode2.ignoreRemeasureRequests = false;
        this.hasPremeasured.add(i);
    }

    @Override // androidx.compose.ui.layout.SubcomposeLayoutState.PrecomposedSlotHandle
    public final void traverseDescendants(PrefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0 prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0) {
        NodeChain nodeChain;
        Modifier.Node node;
        LayoutNode layoutNode = (LayoutNode) this.this$0.precomposeMap.get(this.$slotId);
        if (layoutNode == null || (nodeChain = layoutNode.nodes) == null || (node = nodeChain.head) == null) {
            return;
        }
        TraversableNodeKt.traverseDescendants(node, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", prefetchHandleProvider$HandleAndRequestImpl$$ExternalSyntheticLambda0);
    }
}
