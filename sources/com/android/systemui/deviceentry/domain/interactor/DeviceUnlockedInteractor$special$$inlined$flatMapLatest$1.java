package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ DeviceEntryFaceAuthInteractor $faceAuthInteractor$inlined;
    final /* synthetic */ DeviceEntryFingerprintAuthInteractor $fingerprintAuthInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceUnlockedInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, DeviceUnlockedInteractor deviceUnlockedInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, DeviceEntryFingerprintAuthInteractor deviceEntryFingerprintAuthInteractor) {
        super(3, continuation);
        this.this$0 = deviceUnlockedInteractor;
        this.$faceAuthInteractor$inlined = deviceEntryFaceAuthInteractor;
        this.$fingerprintAuthInteractor$inlined = deviceEntryFingerprintAuthInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1 deviceUnlockedInteractor$special$$inlined$flatMapLatest$1 = new DeviceUnlockedInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$faceAuthInteractor$inlined, this.$fingerprintAuthInteractor$inlined);
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceUnlockedInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceUnlockedInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Triple triple = (Triple) obj2;
            boolean zBooleanValue = ((Boolean) triple.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) triple.component2()).booleanValue();
            boolean zBooleanValue3 = ((Boolean) triple.component3()).booleanValue();
            if (zBooleanValue || zBooleanValue2 || zBooleanValue3) {
                ChannelFlowTransformLatest channelFlowTransformLatest = this.this$0.biometricSettingsInteractor.authenticationFlags;
                StateFlow stateFlowIsLockedOut = this.$faceAuthInteractor$inlined.isLockedOut();
                StateFlow stateFlow = this.$fingerprintAuthInteractor$inlined.isLockedOut;
                DeviceUnlockedInteractor deviceUnlockedInteractor = this.this$0;
                flowCombine = FlowKt.combine(channelFlowTransformLatest, stateFlowIsLockedOut, stateFlow, deviceUnlockedInteractor.trustInteractor.isTrustAgentCurrentlyAllowed, new DeviceUnlockedInteractor$deviceEntryRestrictionReason$1$1(deviceUnlockedInteractor, this.$faceAuthInteractor$inlined, zBooleanValue3, null));
            } else {
                ChannelFlowTransformLatest channelFlowTransformLatest2 = this.this$0.biometricSettingsInteractor.authenticationFlags;
                DeviceUnlockedInteractor$special$$inlined$filter$1 deviceUnlockedInteractor$special$$inlined$filter$1 = new DeviceUnlockedInteractor$special$$inlined$filter$1(i2);
                deviceUnlockedInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = channelFlowTransformLatest2;
                VarHandle.storeStoreFence();
                flowCombine = deviceUnlockedInteractor$special$$inlined$filter$1;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowCombine, this) == coroutineSingletons) {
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
