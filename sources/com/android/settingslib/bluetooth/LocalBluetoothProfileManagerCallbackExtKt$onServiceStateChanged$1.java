package com.android.settingslib.bluetooth;

import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;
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
final class LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ LocalBluetoothProfileManager $this_onServiceStateChanged;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1(LocalBluetoothProfileManager localBluetoothProfileManager, Continuation continuation) {
        super(2, continuation);
        this.$this_onServiceStateChanged = localBluetoothProfileManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1 localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1 = new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1(this.$this_onServiceStateChanged, continuation);
        localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1.L$0 = obj;
        return localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1 localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1 = new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1();
            localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1.$$this$callbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((CopyOnWriteArrayList) this.$this_onServiceStateChanged.mServiceListeners).add(localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1);
            LocalBluetoothProfileManager localBluetoothProfileManager = this.$this_onServiceStateChanged;
            LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0 localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0 = new LocalBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0();
            localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0.f$0 = localBluetoothProfileManager;
            localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0.f$1 = localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, localBluetoothProfileManagerCallbackExtKt$onServiceStateChanged$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
