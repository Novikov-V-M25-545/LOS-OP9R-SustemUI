package com.android.compose.gesture;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NestedDraggableNode$detectDrags$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ NestedDraggableNode f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NestedDraggableNode nestedDraggableNode = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        float fFloatValue = ((Float) obj2).floatValue();
        if (nestedDraggableNode.draggable.shouldStartDrag(pointerInputChange)) {
            pointerInputChange.consume();
            ref$FloatRef.element = fFloatValue;
        }
        return Unit.INSTANCE;
    }
}
