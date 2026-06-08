package com.android.systemui.volume.domain.interactor;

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
public final class AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AudioOutputInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1(Continuation continuation, AudioOutputInteractor audioOutputInteractor) {
        super(3, continuation);
        this.this$0 = audioOutputInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1 audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1 = new AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1.L$1 = obj2;
        return audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlow primaryDevice = this.this$0.audioSharingInteractor.audioSharingRepository.getPrimaryDevice();
                AudioOutputInteractor audioOutputInteractor = this.this$0;
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 = new AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1(1);
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.$this_unsafeTransform$inlined = primaryDevice;
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1.this$0 = audioOutputInteractor;
                VarHandle.storeStoreFence();
            } else {
                AudioOutputInteractor audioOutputInteractor2 = this.this$0;
                Flow flow = audioOutputInteractor2.mediaOutputInteractor.currentConnectedDevice;
                AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$12 = new AudioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1(2);
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$12.$this_unsafeTransform$inlined = flow;
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$12.this$0 = audioOutputInteractor2;
                VarHandle.storeStoreFence();
                audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1 = audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$12;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, audioOutputInteractor$currentAudioDevice$lambda$4$$inlined$map$1, this) == coroutineSingletons) {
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
