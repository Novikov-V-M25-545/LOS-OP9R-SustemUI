package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AnchoredDraggableNode f$0;
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnchoredDraggableNode anchoredDraggableNode = this.f$0;
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f$1;
        long jM385timestuRUvjQ = Offset.m385timestuRUvjQ(anchoredDraggableNode.isReverseDirection() ? -1.0f : 1.0f, ((DragEvent.DragDelta) obj).delta);
        anchoredDraggableState$anchoredDragScope$1.dragTo(anchoredDraggableNode.state.newOffsetForDelta$foundation(Float.intBitsToFloat((int) (anchoredDraggableNode.orientation == Orientation.Vertical ? jM385timestuRUvjQ & 4294967295L : jM385timestuRUvjQ >> 32))), 0.0f);
        return Unit.INSTANCE;
    }
}
