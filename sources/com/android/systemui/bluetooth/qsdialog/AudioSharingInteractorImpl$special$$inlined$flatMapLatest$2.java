package com.android.systemui.bluetooth.qsdialog;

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
public final class AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AudioSharingInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2(AudioSharingInteractorImpl audioSharingInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioSharingInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2 audioSharingInteractorImpl$special$$inlined$flatMapLatest$2 = new AudioSharingInteractorImpl$special$$inlined$flatMapLatest$2(this.this$0, (Continuation) obj3);
        audioSharingInteractorImpl$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        audioSharingInteractorImpl$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return audioSharingInteractorImpl$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowOnEach = ((Boolean) obj2).booleanValue() ? FlowKt.onEach(this.this$0.audioSharingRepository.getAudioSourceStateUpdate(), new AudioSharingInteractorImpl$audioSourceStateUpdate$2$1(this.this$0, null)) : EmptyFlow.INSTANCE;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnEach, this) == coroutineSingletons) {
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
