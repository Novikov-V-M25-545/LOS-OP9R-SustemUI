package com.android.settingslib.bluetooth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ProducerScope $$this$callbackFlow;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1(ProducerScope producerScope, Continuation continuation) {
        super(2, continuation);
        this.$$this$callbackFlow = producerScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1(this.$$this$callbackFlow, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1 localBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1 = (LocalBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.INSTANCE;
        localBluetoothLeBroadcastCallbackExtKt$onBroadcastStartedOrStopped$1$listener$1$onBroadcastStartFailed$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ProducerCoroutine producerCoroutine = (ProducerCoroutine) this.$$this$callbackFlow;
        Unit unit = Unit.INSTANCE;
        producerCoroutine.mo2676trySendJP2dKIU(unit);
        return unit;
    }
}
