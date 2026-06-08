package com.android.settingslib.volume.data.repository;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2 audioSharingRepositoryImpl$isAudioSharingProfilesReady$2 = new AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2(this.this$0, continuation);
        audioSharingRepositoryImpl$isAudioSharingProfilesReady$2.L$0 = obj;
        return audioSharingRepositoryImpl$isAudioSharingProfilesReady$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioSharingRepositoryImpl$isAudioSharingProfilesReady$2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean boolValueOf = Boolean.valueOf(AudioSharingRepositoryImpl.access$isAudioSharingProfilesReady(this.this$0));
            this.L$0 = null;
            this.label = 1;
            if (flowCollector.emit(boolValueOf, this) == coroutineSingletons) {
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
