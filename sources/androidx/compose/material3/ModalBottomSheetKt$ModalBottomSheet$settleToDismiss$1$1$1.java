package androidx.compose.material3;

import androidx.compose.material3.internal.AnchoredDraggableKt;
import androidx.compose.material3.internal.AnchoredDraggableState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ float $it;
    final /* synthetic */ SheetState $sheetState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(SheetState sheetState, float f, Continuation continuation) {
        super(2, continuation);
        this.$sheetState = sheetState;
        this.$it = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(this.$sheetState, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objAnimateTo;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        SheetState sheetState = this.$sheetState;
        float f = this.$it;
        this.label = 1;
        AnchoredDraggableState anchoredDraggableState = sheetState.anchoredDraggableState;
        Object value = anchoredDraggableState.currentValue$delegate.getValue();
        Object objComputeTarget = anchoredDraggableState.computeTarget(anchoredDraggableState.requireOffset(), f, value);
        if (!((Boolean) anchoredDraggableState.confirmValueChange.invoke(objComputeTarget)).booleanValue() ? (objAnimateTo = AnchoredDraggableKt.animateTo(anchoredDraggableState, value, f, this)) != coroutineSingletons : (objAnimateTo = AnchoredDraggableKt.animateTo(anchoredDraggableState, objComputeTarget, f, this)) != coroutineSingletons) {
            objAnimateTo = unit;
        }
        if (objAnimateTo != coroutineSingletons) {
            objAnimateTo = unit;
        }
        return objAnimateTo == coroutineSingletons ? coroutineSingletons : unit;
    }
}
