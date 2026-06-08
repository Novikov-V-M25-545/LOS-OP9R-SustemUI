package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropNode;
import androidx.compose.ui.draganddrop.DragAndDropNodeKt;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.node.DelegatingNode;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DragAndDropTargetNode extends DelegatingNode {
    public DragAndDropNode dragAndDropNode;
    public Function1 shouldStartDragAndDrop;
    public DragAndDropTarget target;

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        DragAndDropTargetNode$$ExternalSyntheticLambda0 dragAndDropTargetNode$$ExternalSyntheticLambda0 = new DragAndDropTargetNode$$ExternalSyntheticLambda0();
        dragAndDropTargetNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        DragAndDropNode dragAndDropNodeDragAndDropTargetModifierNode = DragAndDropNodeKt.DragAndDropTargetModifierNode(dragAndDropTargetNode$$ExternalSyntheticLambda0, this.target);
        delegate(dragAndDropNodeDragAndDropTargetModifierNode);
        this.dragAndDropNode = dragAndDropNodeDragAndDropTargetModifierNode;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        DragAndDropNode dragAndDropNode = this.dragAndDropNode;
        dragAndDropNode.getClass();
        undelegate(dragAndDropNode);
    }
}
