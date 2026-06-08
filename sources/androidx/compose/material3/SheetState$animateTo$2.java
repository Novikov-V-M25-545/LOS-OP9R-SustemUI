package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.material3.internal.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.material3.internal.MapDraggableAnchors;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SheetState$animateTo$2 extends SuspendLambda implements Function4 {
    final /* synthetic */ FiniteAnimationSpec $animationSpec;
    final /* synthetic */ float $velocity;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ SheetState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SheetState$animateTo$2(SheetState sheetState, float f, FiniteAnimationSpec finiteAnimationSpec, Continuation continuation) {
        super(4, continuation);
        this.this$0 = sheetState;
        this.$velocity = f;
        this.$animationSpec = finiteAnimationSpec;
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SheetState$animateTo$2 sheetState$animateTo$2 = new SheetState$animateTo$2(this.this$0, this.$velocity, this.$animationSpec, (Continuation) obj4);
        sheetState$animateTo$2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
        sheetState$animateTo$2.L$1 = (MapDraggableAnchors) obj2;
        sheetState$animateTo$2.L$2 = (SheetValue) obj3;
        return sheetState$animateTo$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
            float fPositionOf = ((MapDraggableAnchors) this.L$1).positionOf((SheetValue) this.L$2);
            if (!Float.isNaN(fPositionOf)) {
                Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
                float floatValue = Float.isNaN(this.this$0.anchoredDraggableState.offset$delegate.getFloatValue()) ? 0.0f : this.this$0.anchoredDraggableState.offset$delegate.getFloatValue();
                ref$FloatRef.element = floatValue;
                float f = this.$velocity;
                FiniteAnimationSpec finiteAnimationSpec = this.$animationSpec;
                SheetState$animateTo$2$$ExternalSyntheticLambda0 sheetState$animateTo$2$$ExternalSyntheticLambda0 = new SheetState$animateTo$2$$ExternalSyntheticLambda0();
                sheetState$animateTo$2$$ExternalSyntheticLambda0.f$0 = anchoredDraggableState$anchoredDragScope$1;
                sheetState$animateTo$2$$ExternalSyntheticLambda0.f$1 = ref$FloatRef;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (SuspendAnimationKt.animate(floatValue, fPositionOf, f, finiteAnimationSpec, sheetState$animateTo$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
