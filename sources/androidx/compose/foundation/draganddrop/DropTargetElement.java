package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.node.ModifierNodeElement;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class DropTargetElement extends ModifierNodeElement {
    public Function1 shouldStartDragAndDrop;
    public DragAndDropTarget target;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        DragAndDropTarget dragAndDropTarget = this.target;
        Function1 function1 = this.shouldStartDragAndDrop;
        DragAndDropTargetNode dragAndDropTargetNode = new DragAndDropTargetNode();
        dragAndDropTargetNode.shouldStartDragAndDrop = function1;
        dragAndDropTargetNode.target = dragAndDropTarget;
        return dragAndDropTargetNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DropTargetElement)) {
            return false;
        }
        DropTargetElement dropTargetElement = (DropTargetElement) obj;
        return Intrinsics.areEqual(this.target, dropTargetElement.target) && this.shouldStartDragAndDrop == dropTargetElement.shouldStartDragAndDrop;
    }

    public final int hashCode() {
        return this.shouldStartDragAndDrop.hashCode() + (this.target.hashCode() * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        DragAndDropTargetNode dragAndDropTargetNode = (DragAndDropTargetNode) node;
        DragAndDropTarget dragAndDropTarget = this.target;
        dragAndDropTargetNode.shouldStartDragAndDrop = this.shouldStartDragAndDrop;
        if (Intrinsics.areEqual(dragAndDropTarget, dragAndDropTargetNode.target)) {
            return;
        }
        DragAndDropNode dragAndDropNode = dragAndDropTargetNode.dragAndDropNode;
        if (dragAndDropNode != null) {
            dragAndDropTargetNode.undelegate(dragAndDropNode);
        }
        dragAndDropTargetNode.target = dragAndDropTarget;
        DragAndDropTargetNode$$ExternalSyntheticLambda0 dragAndDropTargetNode$$ExternalSyntheticLambda0 = new DragAndDropTargetNode$$ExternalSyntheticLambda0();
        dragAndDropTargetNode$$ExternalSyntheticLambda0.f$0 = dragAndDropTargetNode;
        VarHandle.storeStoreFence();
        DragAndDropNode dragAndDropNodeDragAndDropTargetModifierNode = DragAndDropNodeKt.DragAndDropTargetModifierNode(dragAndDropTargetNode$$ExternalSyntheticLambda0, dragAndDropTarget);
        dragAndDropTargetNode.delegate(dragAndDropNodeDragAndDropTargetModifierNode);
        dragAndDropTargetNode.dragAndDropNode = dragAndDropNodeDragAndDropTargetModifierNode;
    }
}
