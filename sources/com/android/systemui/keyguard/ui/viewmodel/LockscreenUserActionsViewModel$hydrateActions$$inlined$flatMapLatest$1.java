package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LockscreenUserActionsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1(Continuation continuation, LockscreenUserActionsViewModel lockscreenUserActionsViewModel) {
        super(3, continuation);
        this.this$0 = lockscreenUserActionsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1 lockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1 = new LockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        lockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1.L$1 = obj2;
        return lockscreenUserActionsViewModel$hydrateActions$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow stateFlow = (StateFlow) this.this$0.deviceEntryInteractor.isUnlocked$delegate.getValue();
                LockscreenUserActionsViewModel lockscreenUserActionsViewModel = this.this$0;
                flowCombine = FlowKt.combine(stateFlow, lockscreenUserActionsViewModel.communalInteractor.isCommunalAvailable, lockscreenUserActionsViewModel.shadeModeInteractor.shadeMode, new LockscreenUserActionsViewModel$hydrateActions$2$1(4, null));
            } else {
                flowCombine = FlowKt.flowOf(MapsKt.emptyMap());
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, this) == coroutineSingletons) {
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
