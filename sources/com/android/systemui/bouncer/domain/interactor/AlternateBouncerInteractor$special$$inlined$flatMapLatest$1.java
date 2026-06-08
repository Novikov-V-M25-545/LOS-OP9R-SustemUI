package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.biometrics.shared.model.FingerprintSensorType;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import dagger.Lazy;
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

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Lazy $displayStateInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, Lazy lazy) {
        super(3, continuation);
        this.$displayStateInteractor$inlined = lazy;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerInteractor$special$$inlined$flatMapLatest$1 alternateBouncerInteractor$special$$inlined$flatMapLatest$1 = new AlternateBouncerInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$displayStateInteractor$inlined);
        alternateBouncerInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        alternateBouncerInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return alternateBouncerInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FingerprintSensorType fingerprintSensorType = (FingerprintSensorType) obj2;
            fingerprintSensorType.getClass();
            if (fingerprintSensorType == FingerprintSensorType.POWER_BUTTON) {
                ReadonlyStateFlow readonlyStateFlow = ((DisplayStateInteractorImpl) ((DisplayStateInteractor) this.$displayStateInteractor$inlined.get())).isInRearDisplayMode;
                AlternateBouncerInteractor$special$$inlined$map$1 alternateBouncerInteractor$special$$inlined$map$1 = new AlternateBouncerInteractor$special$$inlined$map$1(1);
                alternateBouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
                VarHandle.storeStoreFence();
                flowFlowOf = alternateBouncerInteractor$special$$inlined$map$1;
            } else {
                flowFlowOf = FlowKt.flowOf(Boolean.TRUE);
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
