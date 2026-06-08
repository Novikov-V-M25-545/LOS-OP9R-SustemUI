package com.android.settingslib.bluetooth;

import com.android.internal.util.ConcurrentUtils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LocalBluetoothLeBroadcastAssistant $this_onSourceConnectedOrRemoved;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1(LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant, Continuation continuation) {
        super(2, continuation);
        this.$this_onSourceConnectedOrRemoved = localBluetoothLeBroadcastAssistant;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1(this.$this_onSourceConnectedOrRemoved, continuation);
        localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1.L$0 = obj;
        return localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1();
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_onSourceConnectedOrRemoved.registerServiceCallBack(ConcurrentUtils.DIRECT_EXECUTOR, localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1);
            LocalBluetoothLeBroadcastAssistant localBluetoothLeBroadcastAssistant = this.$this_onSourceConnectedOrRemoved;
            LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0 localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0();
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0.f$0 = localBluetoothLeBroadcastAssistant;
            localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0.f$1 = localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, localBluetoothLeBroadcastAssistantCallbackExtKt$onSourceConnectedOrRemoved$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
