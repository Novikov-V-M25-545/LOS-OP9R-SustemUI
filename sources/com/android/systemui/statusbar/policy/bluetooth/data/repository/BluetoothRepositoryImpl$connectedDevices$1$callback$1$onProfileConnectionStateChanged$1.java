package com.android.systemui.statusbar.policy.bluetooth.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ BluetoothRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1(ProducerScope producerScope, BluetoothRepositoryImpl bluetoothRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.$$this$conflatedCallbackFlow = producerScope;
        this.this$0 = bluetoothRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1(this.$$this$conflatedCallbackFlow, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BluetoothRepositoryImpl$connectedDevices$1$callback$1$onProfileConnectionStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SendChannel sendChannel;
        ChannelExt channelExt;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
            BluetoothRepositoryImpl bluetoothRepositoryImpl = this.this$0;
            ChannelExt channelExt2 = ChannelExt.INSTANCE;
            this.L$0 = channelExt2;
            this.L$1 = producerScope;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(bluetoothRepositoryImpl.bgDispatcher, new BluetoothRepositoryImpl$getCurrentConnectedDevices$2(bluetoothRepositoryImpl, null), this);
            if (objWithContext == coroutineSingletons) {
                return coroutineSingletons;
            }
            sendChannel = producerScope;
            obj = objWithContext;
            channelExt = channelExt2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sendChannel = (SendChannel) this.L$1;
            channelExt = (ChannelExt) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        channelExt.getClass();
        ChannelExt.trySendWithFailureLogging(sendChannel, obj, "BluetoothRepositoryImpl", "onProfileConnectionStateChanged");
        return Unit.INSTANCE;
    }
}
