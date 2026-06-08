package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.BluetoothEventManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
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
final class DeviceItemInteractor$deviceItemUpdateRequest$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceItemInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceItemInteractor$deviceItemUpdateRequest$1(DeviceItemInteractor deviceItemInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceItemInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceItemInteractor$deviceItemUpdateRequest$1 deviceItemInteractor$deviceItemUpdateRequest$1 = new DeviceItemInteractor$deviceItemUpdateRequest$1(this.this$0, continuation);
        deviceItemInteractor$deviceItemUpdateRequest$1.L$0 = obj;
        return deviceItemInteractor$deviceItemUpdateRequest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceItemInteractor$deviceItemUpdateRequest$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BluetoothEventManager bluetoothEventManager;
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceItemInteractor deviceItemInteractor = this.this$0;
            DeviceItemInteractor$deviceItemUpdateRequest$1$listener$1 deviceItemInteractor$deviceItemUpdateRequest$1$listener$1 = new DeviceItemInteractor$deviceItemUpdateRequest$1$listener$1();
            deviceItemInteractor$deviceItemUpdateRequest$1$listener$1.this$0 = deviceItemInteractor;
            deviceItemInteractor$deviceItemUpdateRequest$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            LocalBluetoothManager localBluetoothManager = deviceItemInteractor.localBluetoothManager;
            if (localBluetoothManager != null && (bluetoothEventManager = localBluetoothManager.mEventManager) != null) {
                bluetoothEventManager.registerCallback(deviceItemInteractor$deviceItemUpdateRequest$1$listener$1);
            }
            DeviceItemInteractor deviceItemInteractor2 = this.this$0;
            DeviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0 deviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0 = new DeviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0();
            deviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0.f$0 = deviceItemInteractor2;
            deviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0.f$1 = deviceItemInteractor$deviceItemUpdateRequest$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, deviceItemInteractor$deviceItemUpdateRequest$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
