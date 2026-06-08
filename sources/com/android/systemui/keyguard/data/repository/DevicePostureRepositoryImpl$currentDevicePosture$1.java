package com.android.systemui.keyguard.data.repository;

import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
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
final class DevicePostureRepositoryImpl$currentDevicePosture$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DevicePostureRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DevicePostureRepositoryImpl$currentDevicePosture$1(DevicePostureRepositoryImpl devicePostureRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = devicePostureRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DevicePostureRepositoryImpl$currentDevicePosture$1 devicePostureRepositoryImpl$currentDevicePosture$1 = new DevicePostureRepositoryImpl$currentDevicePosture$1(this.this$0, continuation);
        devicePostureRepositoryImpl$currentDevicePosture$1.L$0 = obj;
        return devicePostureRepositoryImpl$currentDevicePosture$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DevicePostureRepositoryImpl$currentDevicePosture$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0 = new DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0();
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1 devicePostureRepositoryImpl$currentDevicePosture$1$callback$1 = new DevicePostureRepositoryImpl$currentDevicePosture$1$callback$1();
            devicePostureRepositoryImpl$currentDevicePosture$1$callback$1.$sendPostureUpdate = devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            ((DevicePostureControllerImpl) this.this$0.postureController).addCallback(devicePostureRepositoryImpl$currentDevicePosture$1$callback$1);
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda0.invoke(new Integer(((DevicePostureControllerImpl) this.this$0.postureController).getDevicePosture()));
            DevicePostureRepositoryImpl devicePostureRepositoryImpl = this.this$0;
            DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1 = new DevicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1();
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1.f$0 = devicePostureRepositoryImpl;
            devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1.f$1 = devicePostureRepositoryImpl$currentDevicePosture$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, devicePostureRepositoryImpl$currentDevicePosture$1$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
