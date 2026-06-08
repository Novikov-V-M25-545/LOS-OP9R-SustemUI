package com.android.compose.gesture;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.node.DelegatingNode;
import com.android.compose.gesture.NestedDraggableNode;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedDraggableRootNode extends DelegatingNode {
    public NestedDraggableNode delegateNode;

    public NestedDraggableRootNode(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        this.delegateNode = z ? create(nestedDraggable, orientation, overscrollEffect, z2) : null;
    }

    public final NestedDraggableNode create(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z) {
        NestedDraggableNode nestedDraggableNode = new NestedDraggableNode();
        nestedDraggableNode.draggable = nestedDraggable;
        nestedDraggableNode.orientation = orientation;
        nestedDraggableNode.overscrollEffect = overscrollEffect;
        nestedDraggableNode.nestedDragsEnabled = z;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        nestedDraggableNode.nestedScrollDispatcher = nestedScrollDispatcher;
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$1 = new NestedDraggableNode$trackWheelScroll$1(0);
        nestedDraggableNode$trackWheelScroll$1.this$0 = nestedDraggableNode;
        VarHandle.storeStoreFence();
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$1);
        nestedDraggableNode.delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode);
        nestedDraggableNode.trackWheelScroll = suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode;
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$12 = new NestedDraggableNode$trackWheelScroll$1(2);
        nestedDraggableNode$trackWheelScroll$12.this$0 = nestedDraggableNode;
        VarHandle.storeStoreFence();
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode2 = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$12);
        nestedDraggableNode.delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode2);
        nestedDraggableNode.trackDownPositionDelegate = suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode2;
        NestedDraggableNode$trackWheelScroll$1 nestedDraggableNode$trackWheelScroll$13 = new NestedDraggableNode$trackWheelScroll$1(1);
        nestedDraggableNode$trackWheelScroll$13.this$0 = nestedDraggableNode;
        VarHandle.storeStoreFence();
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode3 = SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(nestedDraggableNode$trackWheelScroll$13);
        nestedDraggableNode.delegate(suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode3);
        nestedDraggableNode.detectDragsDelegate = suspendingPointerInputModifierNodeImplSuspendingPointerInputModifierNode3;
        nestedDraggableNode.pointersDown = new LinkedHashMap();
        nestedDraggableNode.delegate(new NestedScrollNode(nestedDraggableNode, nestedScrollDispatcher));
        VarHandle.storeStoreFence();
        delegate(nestedDraggableNode);
        return nestedDraggableNode;
    }

    public final void update(NestedDraggable nestedDraggable, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2) {
        if (!z) {
            NestedDraggableNode nestedDraggableNode = this.delegateNode;
            if (nestedDraggableNode != null) {
                undelegate(nestedDraggableNode);
            }
            this.delegateNode = null;
            return;
        }
        NestedDraggableNode nestedDraggableNode2 = this.delegateNode;
        if (nestedDraggableNode2 == null) {
            this.delegateNode = create(nestedDraggable, orientation, overscrollEffect, z2);
            return;
        }
        nestedDraggableNode2.draggable = nestedDraggable;
        nestedDraggableNode2.orientation = orientation;
        nestedDraggableNode2.overscrollEffect = overscrollEffect;
        nestedDraggableNode2.nestedDragsEnabled = z2;
        nestedDraggableNode2.trackWheelScroll.resetPointerInputHandler();
        nestedDraggableNode2.trackDownPositionDelegate.resetPointerInputHandler();
        nestedDraggableNode2.detectDragsDelegate.resetPointerInputHandler();
        NestedDraggableNode.NestedScrollController nestedScrollController = nestedDraggableNode2.nestedScrollController;
        if (nestedScrollController != null) {
            nestedScrollController.ensureOnDragStoppedIsCalled();
        }
        nestedDraggableNode2.nestedScrollController = null;
    }
}
