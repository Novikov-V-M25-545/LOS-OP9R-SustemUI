package com.android.compose.gesture;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NestedDraggableElement extends ModifierNodeElement {
    public NestedDraggable draggable;
    public boolean enabled;
    public boolean nestedDragsEnabled;
    public Orientation orientation;
    public OverscrollEffect overscrollEffect;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new NestedDraggableRootNode(this.draggable, this.orientation, this.overscrollEffect, this.enabled, this.nestedDragsEnabled);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NestedDraggableElement)) {
            return false;
        }
        NestedDraggableElement nestedDraggableElement = (NestedDraggableElement) obj;
        return Intrinsics.areEqual(this.draggable, nestedDraggableElement.draggable) && this.orientation == nestedDraggableElement.orientation && Intrinsics.areEqual(this.overscrollEffect, nestedDraggableElement.overscrollEffect) && this.enabled == nestedDraggableElement.enabled && this.nestedDragsEnabled == nestedDraggableElement.nestedDragsEnabled;
    }

    public final int hashCode() {
        int iHashCode = (this.orientation.hashCode() + (this.draggable.hashCode() * 31)) * 31;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        return Boolean.hashCode(this.nestedDragsEnabled) + TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (overscrollEffect == null ? 0 : overscrollEffect.hashCode())) * 31, 31, this.enabled);
    }

    public final String toString() {
        NestedDraggable nestedDraggable = this.draggable;
        Orientation orientation = this.orientation;
        OverscrollEffect overscrollEffect = this.overscrollEffect;
        boolean z = this.enabled;
        boolean z2 = this.nestedDragsEnabled;
        StringBuilder sb = new StringBuilder("NestedDraggableElement(draggable=");
        sb.append(nestedDraggable);
        sb.append(", orientation=");
        sb.append(orientation);
        sb.append(", overscrollEffect=");
        sb.append(overscrollEffect);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", nestedDragsEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ((NestedDraggableRootNode) node).update(this.draggable, this.orientation, this.overscrollEffect, this.enabled, this.nestedDragsEnabled);
    }
}
