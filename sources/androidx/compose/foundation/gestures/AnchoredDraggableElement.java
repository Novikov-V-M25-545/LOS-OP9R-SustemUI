package androidx.compose.foundation.gestures;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableElement extends ModifierNodeElement {
    public boolean enabled;
    public FlingBehavior flingBehavior;
    public MutableInteractionSource interactionSource;
    public Orientation orientation;
    public AnchoredDraggableState state;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        AnchoredDraggableState anchoredDraggableState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.enabled;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        FlingBehavior flingBehavior = this.flingBehavior;
        AnchoredDraggableNode anchoredDraggableNode = new AnchoredDraggableNode(AnchoredDraggableKt.AlwaysDrag, z, mutableInteractionSource, orientation);
        anchoredDraggableNode.state = anchoredDraggableState;
        anchoredDraggableNode.orientation = orientation;
        anchoredDraggableNode.flingBehavior = flingBehavior;
        return anchoredDraggableNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchoredDraggableElement)) {
            return false;
        }
        AnchoredDraggableElement anchoredDraggableElement = (AnchoredDraggableElement) obj;
        return Intrinsics.areEqual(this.state, anchoredDraggableElement.state) && this.orientation == anchoredDraggableElement.orientation && this.enabled == anchoredDraggableElement.enabled && Intrinsics.areEqual(this.interactionSource, anchoredDraggableElement.interactionSource) && Intrinsics.areEqual(this.flingBehavior, anchoredDraggableElement.flingBehavior);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m((this.orientation.hashCode() + (this.state.hashCode() * 31)) * 31, 961, this.enabled);
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        int iHashCode = (iM + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 29791;
        FlingBehavior flingBehavior = this.flingBehavior;
        return iHashCode + (flingBehavior != null ? flingBehavior.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        boolean z;
        AnchoredDraggableNode anchoredDraggableNode = (AnchoredDraggableNode) node;
        AnchoredDraggableState anchoredDraggableState = this.state;
        Orientation orientation = this.orientation;
        boolean z2 = this.enabled;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        FlingBehavior flingBehavior = this.flingBehavior;
        anchoredDraggableNode.flingBehavior = flingBehavior;
        boolean z3 = true;
        if (Intrinsics.areEqual(anchoredDraggableNode.state, anchoredDraggableState)) {
            z = false;
        } else {
            anchoredDraggableNode.state = anchoredDraggableState;
            anchoredDraggableNode.updateFlingBehavior(flingBehavior);
            z = true;
        }
        if (anchoredDraggableNode.orientation != orientation) {
            anchoredDraggableNode.orientation = orientation;
        } else {
            z3 = z;
        }
        anchoredDraggableNode.update(anchoredDraggableNode.canDrag, z2, mutableInteractionSource, orientation, z3);
    }
}
