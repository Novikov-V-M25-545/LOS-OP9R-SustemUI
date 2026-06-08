package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SelectionGesturesKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TextDragObserver f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        this.f$0.mo195onDragk4lQ0M(PointerEventKt.positionChangeInternal(pointerInputChange, false));
        pointerInputChange.consume();
        return Unit.INSTANCE;
    }
}
