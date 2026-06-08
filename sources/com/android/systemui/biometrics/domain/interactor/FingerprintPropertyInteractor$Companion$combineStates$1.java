package com.android.systemui.biometrics.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class FingerprintPropertyInteractor$Companion$combineStates$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function2 $transform;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprintPropertyInteractor$Companion$combineStates$1(Continuation continuation, Function2 function2) {
        super(3, continuation);
        this.$transform = function2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FingerprintPropertyInteractor$Companion$combineStates$1 fingerprintPropertyInteractor$Companion$combineStates$1 = new FingerprintPropertyInteractor$Companion$combineStates$1((Continuation) obj3, this.$transform);
        fingerprintPropertyInteractor$Companion$combineStates$1.L$0 = obj;
        fingerprintPropertyInteractor$Companion$combineStates$1.L$1 = obj2;
        return fingerprintPropertyInteractor$Companion$combineStates$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        Object obj3 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$transform.invoke(obj2, obj3);
    }
}
