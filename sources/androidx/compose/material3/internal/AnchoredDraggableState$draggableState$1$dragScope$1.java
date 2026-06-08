package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.DragScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1$dragScope$1 implements DragScope {
    public /* synthetic */ AnchoredDraggableState this$0;

    @Override // androidx.compose.foundation.gestures.DragScope
    public final void dragBy(float f) {
        AnchoredDraggableState anchoredDraggableState = this.this$0;
        AnchoredDraggableState$anchoredDragScope$1.dragTo$default(anchoredDraggableState.anchoredDragScope, anchoredDraggableState.newOffsetForDelta$material3(f));
    }
}
