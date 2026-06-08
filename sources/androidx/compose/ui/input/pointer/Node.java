package androidx.compose.ui.input.pointer;

import androidx.collection.LongSparseArray;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.util.PointerIdArray;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Node extends NodeParent {
    public NodeCoordinator coordinates;
    public boolean hasExited;
    public boolean isIn;
    public Modifier.Node modifierNode;
    public PointerEvent pointerEvent;
    public PointerIdArray pointerIds;
    public LongSparseArray relevantChanges;
    public boolean wasIn;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0179  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    @Override // androidx.compose.ui.input.pointer.NodeParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean buildCache(androidx.collection.LongSparseArray r54, androidx.compose.ui.layout.LayoutCoordinates r55, androidx.compose.ui.input.pointer.InternalPointerEvent r56, boolean r57) {
        /*
            Method dump skipped, instruction units count: 746
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.input.pointer.Node.buildCache(androidx.collection.LongSparseArray, androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.input.pointer.InternalPointerEvent, boolean):boolean");
    }

    @Override // androidx.compose.ui.input.pointer.NodeParent
    public final void cleanUpHits(InternalPointerEvent internalPointerEvent) {
        super.cleanUpHits(internalPointerEvent);
        PointerEvent pointerEvent = this.pointerEvent;
        if (pointerEvent == null) {
            return;
        }
        this.wasIn = this.isIn;
        List list = pointerEvent.changes;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            PointerInputChange pointerInputChange = (PointerInputChange) list.get(i);
            boolean z = pointerInputChange.pressed;
            long j = pointerInputChange.id;
            boolean zM531activeHoverEvent0FcD4WY = internalPointerEvent.m531activeHoverEvent0FcD4WY(j);
            boolean z2 = this.isIn;
            if ((!z && !zM531activeHoverEvent0FcD4WY) || (!z && !z2)) {
                this.pointerIds.remove(j);
            }
        }
        this.isIn = false;
        this.hasExited = pointerEvent.type == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r8v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final void dispatchCancel() {
        MutableVector mutableVector = this.children;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            ((Node) objArr[i2]).dispatchCancel();
        }
        ?? Access$pop = this.modifierNode;
        ?? mutableVector2 = 0;
        while (Access$pop != 0) {
            if (Access$pop instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) Access$pop).onCancelPointerInput();
            } else if ((Access$pop.kindSet & 16) != 0 && (Access$pop instanceof DelegatingNode)) {
                Modifier.Node node = ((DelegatingNode) Access$pop).delegate;
                int i3 = 0;
                mutableVector2 = mutableVector2;
                Access$pop = Access$pop;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i3++;
                        mutableVector2 = mutableVector2;
                        if (i3 == 1) {
                            Access$pop = node;
                        } else {
                            if (mutableVector2 == 0) {
                                mutableVector2 = new MutableVector(0, new Modifier.Node[16]);
                            }
                            if (Access$pop != 0) {
                                mutableVector2.add(Access$pop);
                                Access$pop = 0;
                            }
                            mutableVector2.add(node);
                        }
                    }
                    node = node.child;
                    mutableVector2 = mutableVector2;
                    Access$pop = Access$pop;
                }
                if (i3 == 1) {
                }
            }
            Access$pop = DelegatableNodeKt.access$pop(mutableVector2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean dispatchFinalEventPass(InternalPointerEvent internalPointerEvent) {
        Modifier.Node node = this.modifierNode;
        LongSparseArray longSparseArray = this.relevantChanges;
        boolean z = false;
        z = false;
        if (longSparseArray.size() != 0 && node.isAttached) {
            PointerEvent pointerEvent = this.pointerEvent;
            pointerEvent.getClass();
            NodeCoordinator nodeCoordinator = this.coordinates;
            nodeCoordinator.getClass();
            long j = nodeCoordinator.measuredSize;
            ?? Access$pop = node;
            ?? mutableVector = 0;
            while (Access$pop != 0) {
                if (Access$pop instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) Access$pop).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Final, j);
                } else if ((Access$pop.kindSet & 16) != 0 && (Access$pop instanceof DelegatingNode)) {
                    Modifier.Node node2 = ((DelegatingNode) Access$pop).delegate;
                    int i = 0;
                    Access$pop = Access$pop;
                    mutableVector = mutableVector;
                    while (node2 != null) {
                        if ((node2.kindSet & 16) != 0) {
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
            if (node.isAttached) {
                MutableVector mutableVector2 = this.children;
                Object[] objArr = mutableVector2.content;
                int i2 = mutableVector2.size;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((Node) objArr[i3]).dispatchFinalEventPass(internalPointerEvent);
                }
            }
            z = true;
        }
        cleanUpHits(internalPointerEvent);
        longSparseArray.clear();
        this.coordinates = null;
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v10, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean dispatchMainEventPass(InternalPointerEvent internalPointerEvent, boolean z) {
        ?? Access$pop = this.modifierNode;
        if (this.relevantChanges.size() == 0 || !Access$pop.isAttached) {
            return false;
        }
        PointerEvent pointerEvent = this.pointerEvent;
        pointerEvent.getClass();
        NodeCoordinator nodeCoordinator = this.coordinates;
        nodeCoordinator.getClass();
        long j = nodeCoordinator.measuredSize;
        ?? Access$pop2 = Access$pop;
        ?? mutableVector = 0;
        while (Access$pop2 != 0) {
            if (Access$pop2 instanceof PointerInputModifierNode) {
                ((PointerInputModifierNode) Access$pop2).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Initial, j);
            } else if ((Access$pop2.kindSet & 16) != 0 && (Access$pop2 instanceof DelegatingNode)) {
                Modifier.Node node = ((DelegatingNode) Access$pop2).delegate;
                int i = 0;
                Access$pop2 = Access$pop2;
                mutableVector = mutableVector;
                while (node != null) {
                    if ((node.kindSet & 16) != 0) {
                        i++;
                        mutableVector = mutableVector;
                        if (i == 1) {
                            Access$pop2 = node;
                        } else {
                            if (mutableVector == 0) {
                                mutableVector = new MutableVector(0, new Modifier.Node[16]);
                            }
                            if (Access$pop2 != 0) {
                                mutableVector.add(Access$pop2);
                                Access$pop2 = 0;
                            }
                            mutableVector.add(node);
                        }
                    }
                    node = node.child;
                    Access$pop2 = Access$pop2;
                    mutableVector = mutableVector;
                }
                if (i == 1) {
                }
            }
            Access$pop2 = DelegatableNodeKt.access$pop(mutableVector);
        }
        if (Access$pop.isAttached) {
            MutableVector mutableVector2 = this.children;
            Object[] objArr = mutableVector2.content;
            int i2 = mutableVector2.size;
            for (int i3 = 0; i3 < i2; i3++) {
                Node node2 = (Node) objArr[i3];
                this.coordinates.getClass();
                node2.dispatchMainEventPass(internalPointerEvent, z);
            }
        }
        if (Access$pop.isAttached) {
            ?? mutableVector3 = 0;
            while (Access$pop != 0) {
                if (Access$pop instanceof PointerInputModifierNode) {
                    ((PointerInputModifierNode) Access$pop).mo21onPointerEventH0pRuoY(pointerEvent, PointerEventPass.Main, j);
                } else if ((Access$pop.kindSet & 16) != 0 && (Access$pop instanceof DelegatingNode)) {
                    Modifier.Node node3 = ((DelegatingNode) Access$pop).delegate;
                    int i4 = 0;
                    Access$pop = Access$pop;
                    mutableVector3 = mutableVector3;
                    while (node3 != null) {
                        if ((node3.kindSet & 16) != 0) {
                            i4++;
                            mutableVector3 = mutableVector3;
                            if (i4 == 1) {
                                Access$pop = node3;
                            } else {
                                if (mutableVector3 == 0) {
                                    mutableVector3 = new MutableVector(0, new Modifier.Node[16]);
                                }
                                if (Access$pop != 0) {
                                    mutableVector3.add(Access$pop);
                                    Access$pop = 0;
                                }
                                mutableVector3.add(node3);
                            }
                        }
                        node3 = node3.child;
                        Access$pop = Access$pop;
                        mutableVector3 = mutableVector3;
                    }
                    if (i4 == 1) {
                    }
                }
                Access$pop = DelegatableNodeKt.access$pop(mutableVector3);
            }
        }
        return true;
    }

    public final void removeInvalidPointerIdsAndChanges(long j, MutableObjectList mutableObjectList) {
        PointerIdArray pointerIdArray = this.pointerIds;
        if (pointerIdArray.contains(j) && mutableObjectList.indexOf(this) < 0) {
            pointerIdArray.remove(j);
            this.relevantChanges.remove(j);
        }
        MutableVector mutableVector = this.children;
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            ((Node) objArr[i2]).removeInvalidPointerIdsAndChanges(j, mutableObjectList);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.modifierNode + ", children=" + this.children + ", pointerIds=" + this.pointerIds + ')';
    }
}
