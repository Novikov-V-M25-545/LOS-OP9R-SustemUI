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
final class LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LocalBluetoothLeBroadcast $this_onBroadcastMetadataChanged;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1(LocalBluetoothLeBroadcast localBluetoothLeBroadcast, Continuation continuation) {
        super(2, continuation);
        this.$this_onBroadcastMetadataChanged = localBluetoothLeBroadcast;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1 localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1 = new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1(this.$this_onBroadcastMetadataChanged, continuation);
        localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1.L$0 = obj;
        return localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1 localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1 = new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1();
            localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$this_onBroadcastMetadataChanged.registerServiceCallBack(ConcurrentUtils.DIRECT_EXECUTOR, localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1);
            LocalBluetoothLeBroadcast localBluetoothLeBroadcast = this.$this_onBroadcastMetadataChanged;
            LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0 localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0 = new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0(0);
            localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0.f$0 = localBluetoothLeBroadcast;
            localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0.f$1 = localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, localBluetoothLeBroadcastCallbackExtKt$onBroadcastMetadataChanged$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
