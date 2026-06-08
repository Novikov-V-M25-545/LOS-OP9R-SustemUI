package com.android.systemui.statusbar.phone.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DarkIconInteractor receiver$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1(Continuation continuation, DarkIconInteractor darkIconInteractor) {
        super(3, continuation);
        this.receiver$inlined = darkIconInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1 shadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1 = new ShadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.receiver$inlined);
        shadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        shadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return shadeDarkIconInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowDarkState = this.receiver$inlined.repository.darkState(((Number) obj2).intValue());
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(1);
            darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowDarkState;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(darkIconInteractor$darkState$$inlined$map$1);
            DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$12 = new DarkIconInteractor$darkState$$inlined$map$1(2);
            darkIconInteractor$darkState$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.buffer$default(darkIconInteractor$darkState$$inlined$map$12, -1, 2));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowDistinctUntilChanged2, this) == coroutineSingletons) {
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
