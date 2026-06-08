package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureDetectorKt$detectHorizontalDragGestures$5$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Ref$FloatRef f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Ref$FloatRef ref$FloatRef = this.f$0;
        float fFloatValue = ((Float) obj2).floatValue();
        ((PointerInputChange) obj).consume();
        ref$FloatRef.element = fFloatValue;
        return Unit.INSTANCE;
    }
}
