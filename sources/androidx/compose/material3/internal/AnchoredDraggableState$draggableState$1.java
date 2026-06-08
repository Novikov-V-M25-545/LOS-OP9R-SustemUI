package androidx.compose.material3.internal;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnchoredDraggableState$draggableState$1 implements DraggableState {
    public AnchoredDraggableState$draggableState$1$dragScope$1 dragScope;
    public /* synthetic */ AnchoredDraggableState this$0;

    @Override // androidx.compose.foundation.gestures.DraggableState
    public final Object drag(Continuation continuation, Function2 function2) {
        Object objAnchoredDrag = this.this$0.anchoredDrag(MutatePriority.UserInput, new AnchoredDraggableState$draggableState$1$drag$2(this, function2, null), (ContinuationImpl) continuation);
        return objAnchoredDrag == CoroutineSingletons.COROUTINE_SUSPENDED ? objAnchoredDrag : Unit.INSTANCE;
    }
}
