package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor $deviceEntryFaceAuthInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor, Continuation continuation) {
        super(3, continuation);
        this.$deviceEntryFaceAuthInteractor$inlined = systemUIDeviceEntryFaceAuthInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerViewModel$special$$inlined$flatMapLatest$1 alternateBouncerViewModel$special$$inlined$flatMapLatest$1 = new AlternateBouncerViewModel$special$$inlined$flatMapLatest$1(this.$deviceEntryFaceAuthInteractor$inlined, (Continuation) obj3);
        alternateBouncerViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        alternateBouncerViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return alternateBouncerViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flow;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj2).booleanValue()) {
                StateFlowImpl stateFlowImpl = this.$deviceEntryFaceAuthInteractor$inlined.isLockedOut;
                AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$2 = new AlternateBouncerViewModel$special$$inlined$map$2(i2);
                alternateBouncerViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowImpl;
                VarHandle.storeStoreFence();
                AlternateBouncerViewModel$special$$inlined$map$2 alternateBouncerViewModel$special$$inlined$map$22 = new AlternateBouncerViewModel$special$$inlined$map$2(2);
                alternateBouncerViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = alternateBouncerViewModel$special$$inlined$map$2;
                VarHandle.storeStoreFence();
                flow = alternateBouncerViewModel$special$$inlined$map$22;
            } else {
                flow = EmptyFlow.INSTANCE;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flow, this) == coroutineSingletons) {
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
