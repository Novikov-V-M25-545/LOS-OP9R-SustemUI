package androidx.compose.material3;

import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SheetState$animateTo$2$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AnchoredDraggableState$anchoredDragScope$1 f$0;
    public /* synthetic */ Ref$FloatRef f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.f$0;
        Ref$FloatRef ref$FloatRef = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        AnchoredDraggableState anchoredDraggableState = anchoredDraggableState$anchoredDragScope$1.this$0;
        anchoredDraggableState.offset$delegate.setFloatValue(fFloatValue);
        anchoredDraggableState.lastVelocity$delegate.setFloatValue(fFloatValue2);
        ref$FloatRef.element = fFloatValue;
        return Unit.INSTANCE;
    }
}
