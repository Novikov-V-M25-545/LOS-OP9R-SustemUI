package com.android.systemui.shade.domain.interactor;

import com.android.app.tracing.TraceStateLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ TraceStateLogger $stateLogger;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2(TraceStateLogger traceStateLogger, Continuation continuation) {
        super(2, continuation);
        this.$stateLogger = traceStateLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2 shadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2 = new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2(this.$stateLogger, continuation);
        shadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2.L$0 = obj;
        return shadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2 shadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2 = (ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2) create(obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        shadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2 = this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$stateLogger.log(String.valueOf(obj2));
        return Unit.INSTANCE;
    }
}
