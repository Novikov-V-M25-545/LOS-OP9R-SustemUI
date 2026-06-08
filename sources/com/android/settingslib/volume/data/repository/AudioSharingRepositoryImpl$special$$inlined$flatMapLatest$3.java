package com.android.settingslib.volume.data.repository;

import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistantCallbackExtKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3 audioSharingRepositoryImpl$special$$inlined$flatMapLatest$3 = new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$3(this.this$0, (Continuation) obj3);
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$3.L$0 = (FlowCollector) obj;
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$3.L$1 = obj2;
        return audioSharingRepositoryImpl$special$$inlined$flatMapLatest$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                CallbackFlowBuilder onSourceConnectedOrRemoved = LocalBluetoothLeBroadcastAssistantCallbackExtKt.getOnSourceConnectedOrRemoved(this.this$0.btManager.mProfileManager.mLeAudioBroadcastAssistant);
                AudioSharingRepositoryImpl audioSharingRepositoryImpl = this.this$0;
                AudioSharingRepositoryImpl$special$$inlined$map$4 audioSharingRepositoryImpl$special$$inlined$map$4 = new AudioSharingRepositoryImpl$special$$inlined$map$4(i2);
                audioSharingRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = onSourceConnectedOrRemoved;
                audioSharingRepositoryImpl$special$$inlined$map$4.this$0 = audioSharingRepositoryImpl;
                VarHandle.storeStoreFence();
                flow = audioSharingRepositoryImpl$special$$inlined$map$4;
            } else {
                flow = EmptyFlow.INSTANCE;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
