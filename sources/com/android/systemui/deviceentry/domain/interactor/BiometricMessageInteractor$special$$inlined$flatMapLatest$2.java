package com.android.systemui.deviceentry.domain.interactor;

import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricMessageInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BiometricMessageInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricMessageInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, BiometricMessageInteractor biometricMessageInteractor) {
        super(3, continuation);
        this.this$0 = biometricMessageInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BiometricMessageInteractor$special$$inlined$flatMapLatest$2 biometricMessageInteractor$special$$inlined$flatMapLatest$2 = new BiometricMessageInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        biometricMessageInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        biometricMessageInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return biometricMessageInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pair = (Pair) obj2;
            boolean zBooleanValue = ((Boolean) pair.component1()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.component2()).booleanValue();
            if (zBooleanValue && zBooleanValue2) {
                BiometricMessageInteractor$special$$inlined$map$3 biometricMessageInteractor$special$$inlined$map$3 = this.this$0.coExFaceAcquisitionMsgIdsToShow;
                BiometricMessageInteractor$special$$inlined$map$1 biometricMessageInteractor$special$$inlined$map$1 = new BiometricMessageInteractor$special$$inlined$map$1(i2);
                biometricMessageInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = biometricMessageInteractor$special$$inlined$map$3;
                VarHandle.storeStoreFence();
                flowFlowOf = biometricMessageInteractor$special$$inlined$map$1;
            } else {
                flowFlowOf = zBooleanValue2 ? FlowKt.flowOf(BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2.INSTANCE) : FlowKt.flowOf(BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2.INSTANCE$1);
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
