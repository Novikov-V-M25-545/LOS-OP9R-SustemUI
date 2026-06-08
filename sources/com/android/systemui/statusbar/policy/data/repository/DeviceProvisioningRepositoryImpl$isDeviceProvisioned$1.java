package com.android.systemui.statusbar.policy.data.repository;

import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DeviceProvisioningRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1(DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = deviceProvisioningRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1 = new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1(this.this$0, continuation);
        deviceProvisioningRepositoryImpl$isDeviceProvisioned$1.L$0 = obj;
        return deviceProvisioningRepositoryImpl$isDeviceProvisioned$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl = this.this$0;
            DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1 = new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1();
            deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1.this$0 = deviceProvisioningRepositoryImpl;
            VarHandle.storeStoreFence();
            ((DeviceProvisionedControllerImpl) deviceProvisioningRepositoryImpl.deviceProvisionedController).addCallback(deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1);
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(((DeviceProvisionedControllerImpl) this.this$0.deviceProvisionedController).deviceProvisioned.get()));
            DeviceProvisioningRepositoryImpl deviceProvisioningRepositoryImpl2 = this.this$0;
            DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0 deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0 = new DeviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0();
            deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0.f$0 = deviceProvisioningRepositoryImpl2;
            deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0.f$1 = deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, deviceProvisioningRepositoryImpl$isDeviceProvisioned$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
