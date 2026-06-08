package com.android.systemui.cursorposition.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MultiDisplayCursorPositionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(MultiDisplayCursorPositionRepositoryImpl multiDisplayCursorPositionRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = multiDisplayCursorPositionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2 = new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2(this.this$0, continuation);
        multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2.L$0 = obj;
        return multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3 flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3AsFlow = FlowKt.asFlow((Iterable) this.this$0.displayRepository.displayRepositoryFromLib.getDisplayIds().getValue());
            this.L$0 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowKt__BuildersKt$asFlow$$inlined$unsafeFlow$3AsFlow, this) == coroutineSingletons) {
                return coroutineSingletons;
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
