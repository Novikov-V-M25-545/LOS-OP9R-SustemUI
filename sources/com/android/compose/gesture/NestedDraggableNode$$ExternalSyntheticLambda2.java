package com.android.compose.gesture;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.TraversableNode;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.gesture.NestedDraggableNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NestedDraggableNode$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ NestedDraggableNode$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TraversableNode traversableNode;
        NodeChain nodeChain;
        switch (this.$r8$classId) {
            case 0:
                NestedDraggableNode nestedDraggableNode = this.f$0;
                NestedDraggableNode.NestedScrollController nestedScrollController = (NestedDraggableNode.NestedScrollController) this.f$1;
                float fM848toFloatk4lQ0M$1 = nestedDraggableNode.m848toFloatk4lQ0M$1(((Offset) obj).packedValue);
                float fOnDrag = nestedScrollController.controller.onDrag(fM848toFloatk4lQ0M$1);
                if (nestedScrollController.controller.getAutoStopNestedDrags() && fOnDrag != fM848toFloatk4lQ0M$1) {
                    nestedScrollController.ensureOnDragStoppedIsCalled();
                    nestedDraggableNode.nestedScrollController = null;
                }
                return Offset.m379boximpl(nestedDraggableNode.m849toOffsettuRUvjQ$1(fOnDrag));
            default:
                NestedDraggableNode nestedDraggableNode2 = this.f$0;
                NestedDraggable.Controller controller = (NestedDraggable.Controller) this.f$1;
                long j = ((Offset) obj).packedValue;
                NestedScrollNode nestedScrollNode = nestedDraggableNode2.nestedScrollDispatcher.nestedScrollNode;
                NestedScrollNode nestedScrollNode2 = null;
                nestedScrollNode2 = null;
                if (nestedScrollNode != null && nestedScrollNode.isAttached) {
                    if (!nestedScrollNode.node.isAttached) {
                        InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                    }
                    Modifier.Node node = nestedScrollNode.node.parent;
                    LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(nestedScrollNode);
                    while (true) {
                        if (layoutNodeRequireLayoutNode != null) {
                            if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                                while (node != null) {
                                    if ((node.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                                        ?? mutableVector = 0;
                                        ?? Access$pop = node;
                                        while (Access$pop != 0) {
                                            if (Access$pop instanceof TraversableNode) {
                                                TraversableNode traversableNode2 = (TraversableNode) Access$pop;
                                                traversableNode = (Intrinsics.areEqual(nestedScrollNode.getTraverseKey(), traversableNode2.getTraverseKey()) && NestedScrollNode.class == traversableNode2.getClass()) ? traversableNode2 : null;
                                            } else if ((Access$pop.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0 && (Access$pop instanceof DelegatingNode)) {
                                                Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                                                int i = 0;
                                                Access$pop = Access$pop;
                                                mutableVector = mutableVector;
                                                while (node2 != null) {
                                                    if ((node2.kindSet & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
                                                        i++;
                                                        mutableVector = mutableVector;
                                                        if (i == 1) {
                                                            Access$pop = node2;
                                                        } else {
                                                            if (mutableVector == 0) {
                                                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                            }
                                                            if (Access$pop != 0) {
                                                                mutableVector.add(Access$pop);
                                                                Access$pop = 0;
                                                            }
                                                            mutableVector.add(node2);
                                                        }
                                                    }
                                                    node2 = node2.child;
                                                    Access$pop = Access$pop;
                                                    mutableVector = mutableVector;
                                                }
                                                if (i == 1) {
                                                }
                                            }
                                            Access$pop = DelegatableNodeKt.access$pop(mutableVector);
                                        }
                                    }
                                    node = node.parent;
                                }
                            }
                            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                            node = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
                        }
                    }
                    nestedScrollNode2 = (NestedScrollNode) traversableNode;
                }
                long jMo171onPreScrollOzD1aCk = nestedScrollNode2 != null ? nestedScrollNode2.mo171onPreScrollOzD1aCk(1, j) : 0L;
                long jM383minusMKHz9U = Offset.m383minusMKHz9U(j, jMo171onPreScrollOzD1aCk);
                long j2 = Offset.m379boximpl(nestedDraggableNode2.m849toOffsettuRUvjQ$1(controller.onDrag(nestedDraggableNode2.m848toFloatk4lQ0M$1(Offset.m379boximpl(jM383minusMKHz9U).packedValue)))).packedValue;
                return Offset.m379boximpl(Offset.m384plusMKHz9U(Offset.m384plusMKHz9U(j2, jMo171onPreScrollOzD1aCk), nestedDraggableNode2.nestedScrollDispatcher.m527dispatchPostScrollDzOQY0M(1, j2, Offset.m383minusMKHz9U(jM383minusMKHz9U, j2))));
        }
    }
}
