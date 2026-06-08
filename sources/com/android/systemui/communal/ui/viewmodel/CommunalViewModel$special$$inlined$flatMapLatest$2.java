package com.android.systemui.communal.ui.viewmodel;

import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalViewModel$special$$inlined$flatMapLatest$2(CommunalViewModel communalViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = communalViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalViewModel$special$$inlined$flatMapLatest$2 communalViewModel$special$$inlined$flatMapLatest$2 = new CommunalViewModel$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        communalViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        communalViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return communalViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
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
                flowCombine = FlowKt.flowOf(this.this$0.communalInteractor.tutorialContent);
            } else {
                CommunalViewModel communalViewModel = this.this$0;
                ChannelFlowTransformLatest channelFlowTransformLatest = communalViewModel.ongoingContent;
                CommunalInteractor communalInteractor = communalViewModel.communalInteractor;
                flowCombine = FlowKt.combine(channelFlowTransformLatest, communalInteractor.widgetContent, (Flow) communalInteractor.ctaTileContent$delegate.getValue(), new CommunalViewModel$latestCommunalContent$1$1(4, null));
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
