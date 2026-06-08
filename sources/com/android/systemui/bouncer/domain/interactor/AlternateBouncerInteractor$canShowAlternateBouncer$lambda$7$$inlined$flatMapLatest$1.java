package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBiometricsAllowedInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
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
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AlternateBouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1(Continuation continuation, AlternateBouncerInteractor alternateBouncerInteractor) {
        super(3, continuation);
        this.this$0 = alternateBouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1 alternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1 = new AlternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        alternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        alternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1.L$1 = obj2;
        return alternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowCombine;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Triple triple = (Triple) obj2;
            KeyguardState keyguardState = (KeyguardState) triple.component1();
            if (((Boolean) triple.component3()).booleanValue() || keyguardState == KeyguardState.GONE) {
                flowCombine = FlowKt.flowOf(Boolean.FALSE);
            } else {
                ReadonlyStateFlow readonlyStateFlow = ((DeviceEntryBiometricsAllowedInteractor) this.this$0.deviceEntryBiometricsAllowedInteractor.get()).isFingerprintAuthCurrentlyAllowed;
                StateFlowImpl stateFlowImpl = ((KeyguardInteractor) this.this$0.keyguardInteractor.get()).isKeyguardDismissible;
                AlternateBouncerInteractor alternateBouncerInteractor = this.this$0;
                flowCombine = FlowKt.combine(readonlyStateFlow, stateFlowImpl, alternateBouncerInteractor.bouncerRepository.primaryBouncerShow, alternateBouncerInteractor.isDozingOrAod, alternateBouncerInteractor.currentDisplayModeSupported, new AlternateBouncerInteractor$canShowAlternateBouncer$1$4$1(null));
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
