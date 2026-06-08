package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LazyLayoutBeyondBoundsModifierElement extends ModifierNodeElement {
    public LazyLayoutBeyondBoundsInfo beyondBoundsInfo;
    public Orientation orientation;
    public LazyLayoutBeyondBoundsState state;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState = this.state;
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = this.beyondBoundsInfo;
        Orientation orientation = this.orientation;
        LazyLayoutBeyondBoundsModifierNode lazyLayoutBeyondBoundsModifierNode = new LazyLayoutBeyondBoundsModifierNode();
        lazyLayoutBeyondBoundsModifierNode.state = lazyLayoutBeyondBoundsState;
        lazyLayoutBeyondBoundsModifierNode.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        lazyLayoutBeyondBoundsModifierNode.orientation = orientation;
        return lazyLayoutBeyondBoundsModifierNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LazyLayoutBeyondBoundsModifierElement)) {
            return false;
        }
        LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = (LazyLayoutBeyondBoundsModifierElement) obj;
        return Intrinsics.areEqual(this.state, lazyLayoutBeyondBoundsModifierElement.state) && Intrinsics.areEqual(this.beyondBoundsInfo, lazyLayoutBeyondBoundsModifierElement.beyondBoundsInfo) && this.orientation == lazyLayoutBeyondBoundsModifierElement.orientation;
    }

    public final int hashCode() {
        return this.orientation.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((this.beyondBoundsInfo.hashCode() + (this.state.hashCode() * 31)) * 31, 31, false);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        LazyLayoutBeyondBoundsModifierNode lazyLayoutBeyondBoundsModifierNode = (LazyLayoutBeyondBoundsModifierNode) node;
        LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState = this.state;
        LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = this.beyondBoundsInfo;
        Orientation orientation = this.orientation;
        lazyLayoutBeyondBoundsModifierNode.state = lazyLayoutBeyondBoundsState;
        lazyLayoutBeyondBoundsModifierNode.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        lazyLayoutBeyondBoundsModifierNode.orientation = orientation;
    }
}
