package com.android.systemui.cursorposition.data.repository;

import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ int $displayId;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(int i, Continuation continuation) {
        super(3, continuation);
        this.$displayId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2 = new SingleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2(this.$displayId, (Continuation) obj3);
        singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2.L$0 = (Throwable) obj2;
        Unit unit = Unit.INSTANCE;
        singleDisplayCursorPositionRepositoryImpl$createInputMonitorCallbackFlow$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Log.e("CursorPositionPerDisplayRepositoryImpl", "Error creating input monitor for display " + this.$displayId, th);
        return Unit.INSTANCE;
    }
}
