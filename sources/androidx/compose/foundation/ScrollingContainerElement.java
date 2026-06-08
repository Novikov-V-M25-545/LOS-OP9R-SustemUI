package androidx.compose.foundation;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.BringIntoViewSpec;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ScrollingContainerElement extends ModifierNodeElement {
    public BringIntoViewSpec bringIntoViewSpec;
    public boolean enabled;
    public FlingBehavior flingBehavior;
    public MutableInteractionSource interactionSource;
    public Orientation orientation;
    public OverscrollEffect overscrollEffect;
    public ScrollableState state;
    public boolean useLocalOverscrollFactory;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        ScrollableState scrollableState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.enabled;
        FlingBehavior flingBehavior = this.flingBehavior;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        boolean z2 = this.useLocalOverscrollFactory;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        ScrollingContainerNode scrollingContainerNode = new ScrollingContainerNode();
        scrollingContainerNode.state = scrollableState;
        scrollingContainerNode.orientation = orientation;
        scrollingContainerNode.enabled = z;
        scrollingContainerNode.flingBehavior = flingBehavior;
        scrollingContainerNode.interactionSource = mutableInteractionSource;
        scrollingContainerNode.bringIntoViewSpec = bringIntoViewSpec;
        scrollingContainerNode.useLocalOverscrollFactory = z2;
        scrollingContainerNode.userProvidedOverscrollEffect = overscrollEffect;
        return scrollingContainerNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ScrollingContainerElement.class != obj.getClass()) {
            return false;
        }
        ScrollingContainerElement scrollingContainerElement = (ScrollingContainerElement) obj;
        return Intrinsics.areEqual(this.state, scrollingContainerElement.state) && this.orientation == scrollingContainerElement.orientation && this.enabled == scrollingContainerElement.enabled && Intrinsics.areEqual(this.flingBehavior, scrollingContainerElement.flingBehavior) && Intrinsics.areEqual(this.interactionSource, scrollingContainerElement.interactionSource) && Intrinsics.areEqual(this.bringIntoViewSpec, scrollingContainerElement.bringIntoViewSpec) && this.useLocalOverscrollFactory == scrollingContainerElement.useLocalOverscrollFactory && Intrinsics.areEqual(this.overscrollEffect, scrollingContainerElement.overscrollEffect);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.orientation.hashCode() + (this.state.hashCode() * 31)) * 31, 31, this.enabled), 31, false);
        FlingBehavior flingBehavior = this.flingBehavior;
        int iHashCode = (iM + (flingBehavior != null ? flingBehavior.hashCode() : 0)) * 31;
        MutableInteractionSource mutableInteractionSource = this.interactionSource;
        int iHashCode2 = (iHashCode + (mutableInteractionSource != null ? mutableInteractionSource.hashCode() : 0)) * 31;
        BringIntoViewSpec bringIntoViewSpec = this.bringIntoViewSpec;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (bringIntoViewSpec != null ? bringIntoViewSpec.hashCode() : 0)) * 31, 31, this.useLocalOverscrollFactory);
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        return iM2 + (overscrollEffect != null ? overscrollEffect.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ScrollableState scrollableState = this.state;
        Orientation orientation = this.orientation;
        boolean z = this.useLocalOverscrollFactory;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        boolean z2 = this.enabled;
        ((ScrollingContainerNode) node).update(overscrollEffect, this.bringIntoViewSpec, this.flingBehavior, orientation, scrollableState, this.interactionSource, z, z2);
    }
}
