package androidx.compose.ui.semantics;

import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.SemanticsModifierNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SemanticsNode {
    public SemanticsNode fakeNodeParent;
    public final int id;
    public boolean isFake;
    public final LayoutNode layoutNode;
    public final boolean mergingEnabled;
    public final Modifier.Node outerSemanticsNode;
    public final SemanticsConfiguration unmergedConfig;

    public SemanticsNode(Modifier.Node node, boolean z, LayoutNode layoutNode, SemanticsConfiguration semanticsConfiguration) {
        this.outerSemanticsNode = node;
        this.mergingEnabled = z;
        this.layoutNode = layoutNode;
        this.unmergedConfig = semanticsConfiguration;
        this.id = layoutNode.semanticsId;
    }

    public static /* synthetic */ List getChildren$ui_release$default(int i, SemanticsNode semanticsNode) {
        return semanticsNode.getChildren$ui_release((i & 1) != 0 ? !semanticsNode.mergingEnabled : false, (i & 2) == 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final Rect boundsInImportantForBoundsAncestor(NodeCoordinator nodeCoordinator) {
        ?? Access$pop;
        SemanticsNode parent = getParent();
        if (parent == null) {
            return Rect.Zero;
        }
        Modifier.Node node = parent.layoutNode.nodes.head;
        if ((node.aggregateChildKindSet & 8) != 0) {
            loop0: while (node != null) {
                if ((node.kindSet & 8) != 0) {
                    Access$pop = node;
                    ?? mutableVector = 0;
                    while (Access$pop != 0) {
                        if (Access$pop instanceof SemanticsModifierNode) {
                            if (((SemanticsModifierNode) Access$pop).isImportantForBounds()) {
                                break loop0;
                            }
                        } else if ((Access$pop.kindSet & 8) != 0 && (Access$pop instanceof DelegatingNode)) {
                            Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                            int i = 0;
                            Access$pop = Access$pop;
                            mutableVector = mutableVector;
                            while (node2 != null) {
                                if ((node2.kindSet & 8) != 0) {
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
                if ((node.aggregateChildKindSet & 8) == 0) {
                    break;
                }
                node = node.child;
            }
            Access$pop = 0;
        } else {
            Access$pop = 0;
        }
        SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) Access$pop;
        NodeCoordinator nodeCoordinatorM576requireCoordinator64DMado = semanticsModifierNode != null ? DelegatableNodeKt.m576requireCoordinator64DMado(semanticsModifierNode, 8) : null;
        return nodeCoordinatorM576requireCoordinator64DMado == null ? parent.boundsInImportantForBoundsAncestor(nodeCoordinator) : nodeCoordinatorM576requireCoordinator64DMado.localBoundingBoxOf(nodeCoordinator, true);
    }

    /* JADX INFO: renamed from: fakeSemanticsNode-ypyhhiA, reason: not valid java name */
    public final SemanticsNode m645fakeSemanticsNodeypyhhiA(Role role, Function1 function1) {
        SemanticsConfiguration semanticsConfiguration = new SemanticsConfiguration();
        semanticsConfiguration.isMergingSemanticsOfDescendants = false;
        semanticsConfiguration.isClearingSemantics = false;
        function1.invoke(semanticsConfiguration);
        SemanticsNode semanticsNode = new SemanticsNode(new SemanticsNode$fakeSemanticsNode$fakeNode$1(function1), false, new LayoutNode(this.id + (role != null ? 1000000000 : 2000000000), true), semanticsConfiguration);
        semanticsNode.isFake = true;
        semanticsNode.fakeNodeParent = this;
        return semanticsNode;
    }

    public final void fillOneLayerOfSemanticsWrappers(LayoutNode layoutNode, List list) {
        MutableVector zSortedChildren = layoutNode.getZSortedChildren();
        Object[] objArr = zSortedChildren.content;
        int i = zSortedChildren.size;
        for (int i2 = 0; i2 < i; i2++) {
            LayoutNode layoutNode2 = (LayoutNode) objArr[i2];
            if (layoutNode2.isAttached() && !layoutNode2.isDeactivated) {
                if (layoutNode2.nodes.m606hasH91voCI$ui_release(8)) {
                    list.add(SemanticsNodeKt.SemanticsNode(layoutNode2, this.mergingEnabled));
                } else {
                    fillOneLayerOfSemanticsWrappers(layoutNode2, list);
                }
            }
        }
    }

    public final NodeCoordinator findCoordinatorToGetBounds$ui_release() {
        if (!this.isFake) {
            SemanticsModifierNode semanticsModifierNodeFindSemanticsModifierNodeToGetBounds = findSemanticsModifierNodeToGetBounds();
            return semanticsModifierNodeFindSemanticsModifierNodeToGetBounds != null ? DelegatableNodeKt.m576requireCoordinator64DMado(semanticsModifierNodeFindSemanticsModifierNodeToGetBounds, 8) : this.layoutNode.nodes.innerCoordinator;
        }
        SemanticsNode parent = getParent();
        if (parent != null) {
            return parent.findCoordinatorToGetBounds$ui_release();
        }
        return null;
    }

    public final void findOneLayerOfMergingSemanticsNodes(List list, List list2) {
        ArrayList arrayList = (ArrayList) list;
        unmergedChildren$ui_release(list, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            SemanticsNode semanticsNode = (SemanticsNode) arrayList.get(size2);
            if (semanticsNode.isMergingSemanticsOfDescendants()) {
                list2.add(semanticsNode);
            } else if (!semanticsNode.unmergedConfig.isClearingSemantics) {
                semanticsNode.findOneLayerOfMergingSemanticsNodes(list, list2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v10 */
    public final SemanticsModifierNode findSemanticsModifierNodeToGetBounds() {
        ?? Access$pop;
        NodeChain nodeChain = this.layoutNode.nodes;
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        if (this.unmergedConfig.isMergingSemanticsOfDescendants) {
            Modifier.Node node = nodeChain.head;
            if ((node.aggregateChildKindSet & 8) != 0) {
                Access$pop = 0;
                while (node != null) {
                    if ((node.kindSet & 8) != 0) {
                        ?? Access$pop2 = node;
                        ?? mutableVector = 0;
                        while (Access$pop2 != 0) {
                            if (Access$pop2 instanceof SemanticsModifierNode) {
                                SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) Access$pop2;
                                if (semanticsModifierNode.isImportantForBounds()) {
                                    if (semanticsModifierNode.getShouldMergeDescendantSemantics()) {
                                        return semanticsModifierNode;
                                    }
                                    if (Access$pop == 0) {
                                        Access$pop = semanticsModifierNode;
                                    }
                                }
                            } else if ((Access$pop2.kindSet & 8) != 0 && (Access$pop2 instanceof DelegatingNode)) {
                                Modifier.Node node2 = ((DelegatingNode) Access$pop2).delegate;
                                int i = 0;
                                Access$pop2 = Access$pop2;
                                mutableVector = mutableVector;
                                while (node2 != null) {
                                    if ((node2.kindSet & 8) != 0) {
                                        i++;
                                        mutableVector = mutableVector;
                                        if (i == 1) {
                                            Access$pop2 = node2;
                                        } else {
                                            if (mutableVector == 0) {
                                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                            }
                                            if (Access$pop2 != 0) {
                                                mutableVector.add(Access$pop2);
                                                Access$pop2 = 0;
                                            }
                                            mutableVector.add(node2);
                                        }
                                    }
                                    node2 = node2.child;
                                    Access$pop2 = Access$pop2;
                                    mutableVector = mutableVector;
                                }
                                if (i == 1) {
                                }
                            }
                            Access$pop2 = DelegatableNodeKt.access$pop(mutableVector);
                        }
                    }
                    if ((node.aggregateChildKindSet & 8) == 0) {
                        break;
                    }
                    node = node.child;
                    Access$pop = Access$pop;
                }
                r4 = Access$pop;
            }
        } else {
            Modifier.Node node3 = nodeChain.head;
            if ((node3.aggregateChildKindSet & 8) != 0) {
                loop3: while (node3 != null) {
                    if ((node3.kindSet & 8) != 0) {
                        Access$pop = node3;
                        ?? mutableVector2 = 0;
                        while (Access$pop != 0) {
                            if (Access$pop instanceof SemanticsModifierNode) {
                                if (((SemanticsModifierNode) Access$pop).isImportantForBounds()) {
                                    r4 = Access$pop;
                                }
                            } else if ((Access$pop.kindSet & 8) != 0 && (Access$pop instanceof DelegatingNode)) {
                                Modifier.Node node4 = ((DelegatingNode) Access$pop).delegate;
                                int i2 = 0;
                                Access$pop = Access$pop;
                                mutableVector2 = mutableVector2;
                                while (node4 != null) {
                                    if ((node4.kindSet & 8) != 0) {
                                        i2++;
                                        mutableVector2 = mutableVector2;
                                        if (i2 == 1) {
                                            Access$pop = node4;
                                        } else {
                                            if (mutableVector2 == 0) {
                                                mutableVector2 = new MutableVector(0, new Modifier.Node[16]);
                                            }
                                            if (Access$pop != 0) {
                                                mutableVector2.add(Access$pop);
                                                Access$pop = 0;
                                            }
                                            mutableVector2.add(node4);
                                        }
                                    }
                                    node4 = node4.child;
                                    Access$pop = Access$pop;
                                    mutableVector2 = mutableVector2;
                                }
                                if (i2 == 1) {
                                }
                            }
                            Access$pop = DelegatableNodeKt.access$pop(mutableVector2);
                        }
                    }
                    if ((node3.aggregateChildKindSet & 8) == 0) {
                        break;
                    }
                    node3 = node3.child;
                }
            }
        }
        return (SemanticsModifierNode) r4;
    }

    public final Rect getBoundsInRoot() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.getTail().isAttached) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
                return LayoutCoordinatesKt.findRootCoordinates(nodeCoordinatorFindCoordinatorToGetBounds$ui_release).localBoundingBoxOf(nodeCoordinatorFindCoordinatorToGetBounds$ui_release, true);
            }
        }
        return Rect.Zero;
    }

    public final Rect getBoundsInWindow() {
        NodeCoordinator nodeCoordinatorFindCoordinatorToGetBounds$ui_release = findCoordinatorToGetBounds$ui_release();
        if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
            if (!nodeCoordinatorFindCoordinatorToGetBounds$ui_release.getTail().isAttached) {
                nodeCoordinatorFindCoordinatorToGetBounds$ui_release = null;
            }
            if (nodeCoordinatorFindCoordinatorToGetBounds$ui_release != null) {
                return LayoutCoordinatesKt.boundsInWindow(nodeCoordinatorFindCoordinatorToGetBounds$ui_release);
            }
        }
        return Rect.Zero;
    }

    public final List getChildren$ui_release(boolean z, boolean z2) {
        if (!z && this.unmergedConfig.isClearingSemantics) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        if (!isMergingSemanticsOfDescendants()) {
            return unmergedChildren$ui_release(arrayList, z2);
        }
        ArrayList arrayList2 = new ArrayList();
        findOneLayerOfMergingSemanticsNodes(arrayList, arrayList2);
        return arrayList2;
    }

    public final SemanticsConfiguration getConfig() {
        SemanticsConfiguration semanticsConfiguration = this.unmergedConfig;
        if (!isMergingSemanticsOfDescendants()) {
            return semanticsConfiguration;
        }
        SemanticsConfiguration semanticsConfigurationCopy = semanticsConfiguration.copy();
        mergeConfig(semanticsConfigurationCopy, new ArrayList());
        return semanticsConfigurationCopy;
    }

    public final SemanticsNode getParent() {
        LayoutNode parent$ui_release;
        LayoutNode layoutNode = this.layoutNode;
        SemanticsNode semanticsNode = this.fakeNodeParent;
        if (semanticsNode != null) {
            return semanticsNode;
        }
        boolean z = this.mergingEnabled;
        if (z) {
            parent$ui_release = layoutNode.getParent$ui_release();
            while (parent$ui_release != null) {
                SemanticsConfiguration semanticsConfiguration = parent$ui_release.getSemanticsConfiguration();
                if (semanticsConfiguration != null && semanticsConfiguration.isMergingSemanticsOfDescendants) {
                    break;
                }
                parent$ui_release = parent$ui_release.getParent$ui_release();
            }
            parent$ui_release = null;
        } else {
            parent$ui_release = null;
        }
        if (parent$ui_release == null) {
            LayoutNode parent$ui_release2 = layoutNode.getParent$ui_release();
            while (true) {
                if (parent$ui_release2 == null) {
                    parent$ui_release = null;
                    break;
                }
                if (parent$ui_release2.nodes.m606hasH91voCI$ui_release(8)) {
                    parent$ui_release = parent$ui_release2;
                    break;
                }
                parent$ui_release2 = parent$ui_release2.getParent$ui_release();
            }
        }
        if (parent$ui_release == null) {
            return null;
        }
        return SemanticsNodeKt.SemanticsNode(parent$ui_release, z);
    }

    public final boolean isMergingSemanticsOfDescendants() {
        return this.mergingEnabled && this.unmergedConfig.isMergingSemanticsOfDescendants;
    }

    public final boolean isUnmergedLeafNode$ui_release() {
        if (this.isFake || !getChildren$ui_release$default(4, this).isEmpty()) {
            return false;
        }
        LayoutNode parent$ui_release = this.layoutNode.getParent$ui_release();
        while (true) {
            if (parent$ui_release == null) {
                parent$ui_release = null;
                break;
            }
            SemanticsConfiguration semanticsConfiguration = parent$ui_release.getSemanticsConfiguration();
            if (semanticsConfiguration != null && semanticsConfiguration.isMergingSemanticsOfDescendants) {
                break;
            }
            parent$ui_release = parent$ui_release.getParent$ui_release();
        }
        return parent$ui_release == null;
    }

    public final void mergeConfig(SemanticsConfiguration semanticsConfiguration, List list) {
        if (this.unmergedConfig.isClearingSemantics) {
            return;
        }
        ArrayList arrayList = (ArrayList) list;
        unmergedChildren$ui_release(list, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            SemanticsNode semanticsNode = (SemanticsNode) arrayList.get(size2);
            if (!semanticsNode.isMergingSemanticsOfDescendants()) {
                semanticsConfiguration.mergeChild$ui_release(semanticsNode.unmergedConfig);
                semanticsNode.mergeConfig(semanticsConfiguration, list);
            }
        }
    }

    public final List unmergedChildren$ui_release(List list, boolean z) {
        if (this.isFake) {
            return EmptyList.INSTANCE;
        }
        fillOneLayerOfSemanticsWrappers(this.layoutNode, list);
        if (z) {
            SemanticsConfiguration semanticsConfiguration = this.unmergedConfig;
            final Role role = (Role) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsProperties.Role);
            if (role != null && semanticsConfiguration.isMergingSemanticsOfDescendants && !list.isEmpty()) {
                list.add(m645fakeSemanticsNodeypyhhiA(role, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        SemanticsPropertiesKt.m647setRolekuIjeqM((SemanticsConfiguration) obj, role.value);
                        return Unit.INSTANCE;
                    }
                }));
            }
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.ContentDescription;
            if (semanticsConfiguration.props.containsKey(semanticsPropertyKey) && !list.isEmpty() && semanticsConfiguration.isMergingSemanticsOfDescendants) {
                List list2 = (List) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, semanticsPropertyKey);
                final String str = list2 != null ? (String) CollectionsKt.firstOrNull(list2) : null;
                if (str != null) {
                    list.add(0, m645fakeSemanticsNodeypyhhiA(null, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsNode$emitFakeNodes$fakeNode$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, str);
                            return Unit.INSTANCE;
                        }
                    }));
                }
            }
        }
        return list;
    }
}
