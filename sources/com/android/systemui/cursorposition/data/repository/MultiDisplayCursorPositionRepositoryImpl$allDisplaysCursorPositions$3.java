package com.android.systemui.cursorposition.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 extends SuspendLambda implements Function2 {
    /* synthetic */ int I$0;
    int label;
    final /* synthetic */ MultiDisplayCursorPositionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(MultiDisplayCursorPositionRepositoryImpl multiDisplayCursorPositionRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = multiDisplayCursorPositionRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3 = new MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3(this.this$0, continuation);
        multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3.I$0 = ((Number) obj).intValue();
        return multiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MultiDisplayCursorPositionRepositoryImpl$allDisplaysCursorPositions$3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
        int i = this.I$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SingleDisplayCursorPositionRepositoryImpl singleDisplayCursorPositionRepositoryImpl = (SingleDisplayCursorPositionRepositoryImpl) this.this$0.cursorRepositories.get(i);
        return (singleDisplayCursorPositionRepositoryImpl == null || (flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = singleDisplayCursorPositionRepositoryImpl.cursorPositions) == null) ? EmptyFlow.INSTANCE : flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;
    }
}
