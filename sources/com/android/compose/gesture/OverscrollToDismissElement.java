package com.android.compose.gesture;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import com.android.compose.gesture.OverscrollToDismissNode;
import com.android.mechanics.DistanceGestureContext;
import com.android.mechanics.spec.InputDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class OverscrollToDismissElement extends ModifierNodeElement {
    public boolean enabled;
    public Function0 onDismissed;
    public Orientation orientation;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Orientation orientation = this.orientation;
        boolean z = this.enabled;
        Function0 function0 = this.onDismissed;
        OverscrollToDismissNode overscrollToDismissNode = new OverscrollToDismissNode();
        overscrollToDismissNode.onDismissed = function0;
        overscrollToDismissNode.gestureContext = new DistanceGestureContext(1.0f, InputDirection.Max);
        overscrollToDismissNode.dragState$delegate = SnapshotStateKt.mutableStateOf$default(OverscrollToDismissNode.DragState.Idle);
        NestedDraggableRootNode nestedDraggableRootNode = new NestedDraggableRootNode(overscrollToDismissNode, orientation, null, z, true);
        overscrollToDismissNode.delegate(nestedDraggableRootNode);
        overscrollToDismissNode.delegateNode = nestedDraggableRootNode;
        VarHandle.storeStoreFence();
        return overscrollToDismissNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OverscrollToDismissElement)) {
            return false;
        }
        OverscrollToDismissElement overscrollToDismissElement = (OverscrollToDismissElement) obj;
        return this.orientation == overscrollToDismissElement.orientation && this.enabled == overscrollToDismissElement.enabled && Intrinsics.areEqual(this.onDismissed, overscrollToDismissElement.onDismissed);
    }

    public final int hashCode() {
        return this.onDismissed.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(this.orientation.hashCode() * 31, 31, this.enabled);
    }

    public final String toString() {
        return "OverscrollToDismissElement(orientation=" + this.orientation + ", enabled=" + this.enabled + ", onDismissed=" + this.onDismissed + ")";
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        OverscrollToDismissNode overscrollToDismissNode = (OverscrollToDismissNode) node;
        Orientation orientation = this.orientation;
        boolean z = this.enabled;
        overscrollToDismissNode.onDismissed = this.onDismissed;
        overscrollToDismissNode.delegateNode.update(overscrollToDismissNode, orientation, null, z, true);
    }
}
