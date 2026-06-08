package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.ui.geometry.Offset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DraggableNode$drag$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DragScope f$0;
    public /* synthetic */ DraggableNode f$1;

    /* JADX WARN: Failed to inline method: androidx.compose.foundation.gestures.DraggableKt.access$toFloat-3MmeM6k(long, androidx.compose.foundation.gestures.Orientation):float */
    /* JADX WARN: Not passed register '(r0v1 'orientation' androidx.compose.foundation.gestures.Orientation)' in method call: androidx.compose.foundation.gestures.DraggableKt.access$toFloat-3MmeM6k(long, androidx.compose.foundation.gestures.Orientation):float */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DragScope dragScope = this.f$0;
        DraggableNode draggableNode = this.f$1;
        dragScope.dragBy(DraggableKt.m78access$toFloat3MmeM6k(Offset.m385timestuRUvjQ(draggableNode.reverseDirection ? -1.0f : 1.0f, ((DragEvent.DragDelta) obj).delta), draggableNode.orientation));
        return Unit.INSTANCE;
    }
}
