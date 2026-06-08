package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ DeviceEntryBypassInteractor $deviceEntryBypassInteractor$inlined;
    final /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
    final /* synthetic */ DeviceEntryFingerprintAuthInteractor $fingerprintAuthInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryBypassInteractor deviceEntryBypassInteractor) {
        super(3, continuation);
        this.this$0 = deviceUnlockedInteractor;
        this.$fingerprintAuthInteractor$inlined = deviceEntryFingerprintAuthInteractor;
        this.$faceAuthInteractor$inlined = deviceEntryFaceAuthInteractor;
        this.$deviceEntryBypassInteractor$inlined = deviceEntryBypassInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2 deviceUnlockedInteractor$special$$inlined$flatMapLatest$2 = new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0, this.$fingerprintAuthInteractor$inlined, this.$faceAuthInteractor$inlined, this.$deviceEntryBypassInteractor$inlined);
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return deviceUnlockedInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowMerge;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                ReadonlyStateFlow readonlyStateFlow = this.this$0.isFullyUnlockedAndReadyToDismissInSecureLockDevice;
                DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 = new DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1(1);
                deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(3);
                deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1;
                VarHandle.storeStoreFence();
                flowMerge = deviceUnlockedInteractor$special$$inlined$filter$1;
            } else {
                DeviceEntryFingerprintAuthInteractor$special$$inlined$map$1 deviceEntryFingerprintAuthInteractor$special$$inlined$map$1 = this.$fingerprintAuthInteractor$inlined.fingerprintSuccess;
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$12 = new DeviceUnlockedInteractor$special$$inlined$filter$1(4);
                deviceUnlockedInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = deviceEntryFingerprintAuthInteractor$special$$inlined$map$1;
                VarHandle.storeStoreFence();
                StateFlow stateFlowIsAuthenticated = this.$faceAuthInteractor$inlined.isAuthenticated();
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$13 = new DeviceUnlockedInteractor$special$$inlined$filter$1(2);
                deviceUnlockedInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = stateFlowIsAuthenticated;
                VarHandle.storeStoreFence();
                DeviceEntryBypassInteractor deviceEntryBypassInteractor = this.$deviceEntryBypassInteractor$inlined;
                DeviceUnlockedInteractor$special$$inlined$map$1 deviceUnlockedInteractor$special$$inlined$map$1 = new DeviceUnlockedInteractor$special$$inlined$map$1(i2);
                deviceUnlockedInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = deviceUnlockedInteractor$special$$inlined$filter$13;
                deviceUnlockedInteractor$special$$inlined$map$1.this$0 = deviceEntryBypassInteractor;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                ReadonlyStateFlow readonlyStateFlow2 = deviceUnlockedInteractor.trustInteractor.isTrusted;
                DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1 deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$12 = new DeviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$1(2);
                deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$14 = new DeviceUnlockedInteractor$special$$inlined$filter$1(5);
                deviceUnlockedInteractor$special$$inlined$filter$14.$this_unsafeTransform$inlined = deviceUnlockedInteractor$onActivated$2$2$invokeSuspend$$inlined$map$12;
                VarHandle.storeStoreFence();
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$15 = deviceUnlockedInteractor.onUnlockFromBouncer;
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$16 = new DeviceUnlockedInteractor$special$$inlined$filter$1(6);
                deviceUnlockedInteractor$special$$inlined$filter$16.$this_unsafeTransform$inlined = deviceUnlockedInteractor$special$$inlined$filter$15;
                VarHandle.storeStoreFence();
                flowMerge = FlowKt.merge(deviceUnlockedInteractor$special$$inlined$filter$12, deviceUnlockedInteractor$special$$inlined$map$1, deviceUnlockedInteractor$special$$inlined$filter$14, deviceUnlockedInteractor$special$$inlined$filter$16);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowMerge, this) == coroutineSingletons) {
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
