package com.android.systemui.volume.panel.component.anc.domain.interactor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncSliceInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AncSliceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AncSliceInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, AncSliceInteractor ancSliceInteractor) {
        super(3, continuation);
        this.this$0 = ancSliceInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AncSliceInteractor$special$$inlined$flatMapLatest$2 ancSliceInteractor$special$$inlined$flatMapLatest$2 = new AncSliceInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        ancSliceInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        ancSliceInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return ancSliceInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            AncSliceInteractor ancSliceInteractor = this.this$0;
            ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(ancSliceInteractor.audioOutputInteractor.currentAudioDevice, new AncSliceInteractor$ancSlice$$inlined$flatMapLatest$1(null, ancSliceInteractor, iIntValue, false, false));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, channelFlowTransformLatestTransformLatest, this) == coroutineSingletons) {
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
