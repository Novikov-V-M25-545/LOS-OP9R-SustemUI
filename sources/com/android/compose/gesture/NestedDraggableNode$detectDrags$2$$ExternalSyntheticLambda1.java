package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import com.android.compose.gesture.NestedDraggable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ NestedDraggable.Controller f$1;
    public /* synthetic */ VelocityTracker f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NestedDraggableNode nestedDraggableNode = this.f$0;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        NestedDraggableNode.access$onDrag(nestedDraggableNode, this.f$1, pointerInputChange, nestedDraggableNode.m848toFloatk4lQ0M$1(PointerEventKt.positionChangeInternal(pointerInputChange, false)), this.f$2);
        pointerInputChange.consume();
        return Unit.INSTANCE;
    }
}
