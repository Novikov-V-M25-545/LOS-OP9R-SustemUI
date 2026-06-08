package androidx.compose.foundation.gestures;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DraggableElement extends ModifierNodeElement {
    public static final DraggableElement$$ExternalSyntheticLambda0 CanDrag = new DraggableElement$$ExternalSyntheticLambda0();
    public boolean enabled;
    public MutableInteractionSource interactionSource;
    public Function3 onDragStarted;
    public Function3 onDragStopped;
    public Orientation orientation;
    public boolean reverseDirection;
    public boolean startDragImmediately;
    public DraggableState state;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        DraggableState draggableState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.enabled;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        boolean z2 = this.startDragImmediately;
        Function3 function3 = this.onDragStarted;
        Function3 function32 = this.onDragStopped;
        boolean z3 = this.reverseDirection;
        DraggableNode draggableNode = new DraggableNode(CanDrag, z, mutableInteractionSource, orientation);
        draggableNode.state = draggableState;
        draggableNode.orientation = orientation;
        draggableNode.startDragImmediately = z2;
        draggableNode.onDragStarted = function3;
        draggableNode.onDragStopped = function32;
        draggableNode.reverseDirection = z3;
        return draggableNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || DraggableElement.class != obj.getClass()) {
            return false;
        }
        DraggableElement draggableElement = (DraggableElement) obj;
        return Intrinsics.areEqual(this.state, draggableElement.state) && this.orientation == draggableElement.orientation && this.enabled == draggableElement.enabled && Intrinsics.areEqual(this.interactionSource, draggableElement.interactionSource) && this.startDragImmediately == draggableElement.startDragImmediately && Intrinsics.areEqual(this.onDragStarted, draggableElement.onDragStarted) && Intrinsics.areEqual(this.onDragStopped, draggableElement.onDragStopped) && this.reverseDirection == draggableElement.reverseDirection;
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m((this.orientation.hashCode() + (this.state.hashCode() * 31)) * 31, 31, this.enabled);
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        return Boolean.hashCode(this.reverseDirection) + ((this.onDragStopped.hashCode() + ((this.onDragStarted.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iM + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 31, 31, this.startDragImmediately)) * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        boolean z;
        DraggableNode draggableNode = (DraggableNode) node;
        DraggableState draggableState = this.state;
        Orientation orientation = this.orientation;
        boolean z2 = this.enabled;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        boolean z3 = this.startDragImmediately;
        Function3 function3 = this.onDragStarted;
        Function3 function32 = this.onDragStopped;
        boolean z4 = this.reverseDirection;
        boolean z5 = true;
        if (Intrinsics.areEqual(draggableNode.state, draggableState)) {
            z = false;
        } else {
            draggableNode.state = draggableState;
            z = true;
        }
        if (draggableNode.orientation != orientation) {
            draggableNode.orientation = orientation;
            z = true;
        }
        if (draggableNode.reverseDirection != z4) {
            draggableNode.reverseDirection = z4;
        } else {
            z5 = z;
        }
        draggableNode.onDragStarted = function3;
        draggableNode.onDragStopped = function32;
        draggableNode.startDragImmediately = z3;
        draggableNode.update(CanDrag, z2, mutableInteractionSource, orientation, z5);
    }
}
