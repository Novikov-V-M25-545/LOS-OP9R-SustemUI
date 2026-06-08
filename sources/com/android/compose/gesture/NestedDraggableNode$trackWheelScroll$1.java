package com.android.compose.gesture;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NestedDraggableNode$trackWheelScroll$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NestedDraggableNode this$0;

    public /* synthetic */ NestedDraggableNode$trackWheelScroll$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objAwaitEachGesture = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$trackWheelScroll$3(this.this$0, null), continuation);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                Unit unit = Unit.INSTANCE;
                if (objAwaitEachGesture != coroutineSingletons) {
                    objAwaitEachGesture = unit;
                }
                return objAwaitEachGesture == coroutineSingletons ? objAwaitEachGesture : unit;
            case 1:
                NestedDraggableNode nestedDraggableNode = this.this$0;
                nestedDraggableNode.getClass();
                Object objAwaitEachGesture2 = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$detectDrags$2(new VelocityTracker(), nestedDraggableNode, null), continuation);
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                Unit unit2 = Unit.INSTANCE;
                if (objAwaitEachGesture2 != coroutineSingletons2) {
                    objAwaitEachGesture2 = unit2;
                }
                return objAwaitEachGesture2 == coroutineSingletons2 ? objAwaitEachGesture2 : unit2;
            default:
                Object objAwaitEachGesture3 = ForEachGestureKt.awaitEachGesture(pointerInputScope, new NestedDraggableNode$trackDownPosition$2(this.this$0, null), continuation);
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                Unit unit3 = Unit.INSTANCE;
                if (objAwaitEachGesture3 != coroutineSingletons3) {
                    objAwaitEachGesture3 = unit3;
                }
                return objAwaitEachGesture3 == coroutineSingletons3 ? objAwaitEachGesture3 : unit3;
        }
    }
}
