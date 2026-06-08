package androidx.compose.foundation.gestures;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableNode$fling$2$scrollScope$1 implements ScrollScope {
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 $$this$anchoredDrag;
    public /* synthetic */ AnchoredDraggableNode this$0;

    @Override // androidx.compose.foundation.gestures.ScrollScope
    public final float scrollBy(float f) {
        AnchoredDraggableNode anchoredDraggableNode = this.this$0;
        float fNewOffsetForDelta$foundation = anchoredDraggableNode.state.newOffsetForDelta$foundation(f);
        float floatValue = fNewOffsetForDelta$foundation - anchoredDraggableNode.state.offset$delegate.getFloatValue();
        this.$$this$anchoredDrag.dragTo(fNewOffsetForDelta$foundation, 0.0f);
        return floatValue;
    }
}
