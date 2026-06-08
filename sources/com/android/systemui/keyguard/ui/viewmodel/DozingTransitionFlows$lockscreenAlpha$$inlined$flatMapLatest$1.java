package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DozingTransitionFlows this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1(Continuation continuation, DozingTransitionFlows dozingTransitionFlows) {
        super(3, continuation);
        this.this$0 = dozingTransitionFlows;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1 dozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1 = new DozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        dozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        dozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1.L$1 = obj2;
        return dozingTransitionFlows$lockscreenAlpha$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFilterNotNull;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((TransitionStep) obj2).to == KeyguardState.DOZING) {
                DozingTransitionFlows dozingTransitionFlows = this.this$0;
                Flow flow = dozingTransitionFlows.keyguardInteractor.dozeTransitionModel;
                DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1 = new DozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1(i2);
                dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
                dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1.$from$inlined = dozingTransitionFlows;
                VarHandle.storeStoreFence();
                flowFilterNotNull = FlowKt.filterNotNull(dozingTransitionFlows$nonAuthUIAlpha$$inlined$filter$1);
            } else {
                flowFilterNotNull = EmptyFlow.INSTANCE;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFilterNotNull, this) == coroutineSingletons) {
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
