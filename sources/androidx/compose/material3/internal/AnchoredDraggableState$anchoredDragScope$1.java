package androidx.compose.material3.internal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$anchoredDragScope$1 {
    public /* synthetic */ AnchoredDraggableState this$0;

    public static void dragTo$default(AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1, float f) {
        AnchoredDraggableState anchoredDraggableState = anchoredDraggableState$anchoredDragScope$1.this$0;
        anchoredDraggableState.offset$delegate.setFloatValue(f);
        anchoredDraggableState.lastVelocity$delegate.setFloatValue(0.0f);
    }
}
