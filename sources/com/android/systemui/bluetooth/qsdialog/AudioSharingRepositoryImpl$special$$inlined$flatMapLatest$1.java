package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistantCallbackExtKt;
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
public final class AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AudioSharingRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(AudioSharingRepositoryImpl audioSharingRepositoryImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = audioSharingRepositoryImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1 audioSharingRepositoryImpl$special$$inlined$flatMapLatest$1 = new AudioSharingRepositoryImpl$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        audioSharingRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return audioSharingRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Flow onSourceConnectedOrRemoved = EmptyFlow.INSTANCE;
            if (zBooleanValue && (localBluetoothLeBroadcastAssistant = this.this$0.localBluetoothManager.mProfileManager.mLeAudioBroadcastAssistant) != null) {
                onSourceConnectedOrRemoved = LocalBluetoothLeBroadcastAssistantCallbackExtKt.getOnSourceConnectedOrRemoved(localBluetoothLeBroadcastAssistant);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, onSourceConnectedOrRemoved, this) == coroutineSingletons) {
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
