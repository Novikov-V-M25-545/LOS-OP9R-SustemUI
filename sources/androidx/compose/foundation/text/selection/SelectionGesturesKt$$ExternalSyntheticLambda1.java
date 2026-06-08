package androidx.compose.foundation.text.selection;

import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SelectionGesturesKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ MouseSelectionObserver f$0;
    public /* synthetic */ SelectionAdjustment$Companion$$ExternalSyntheticLambda0 f$1;
    public /* synthetic */ Ref$BooleanRef f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MouseSelectionObserver mouseSelectionObserver = this.f$0;
        SelectionAdjustment$Companion$$ExternalSyntheticLambda0 selectionAdjustment$Companion$$ExternalSyntheticLambda0 = this.f$1;
        Ref$BooleanRef ref$BooleanRef = this.f$2;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        if (mouseSelectionObserver.mo228onDrag3MmeM6k(pointerInputChange.position, selectionAdjustment$Companion$$ExternalSyntheticLambda0)) {
            pointerInputChange.consume();
            ref$BooleanRef.element = true;
        }
        return Unit.INSTANCE;
    }
}
