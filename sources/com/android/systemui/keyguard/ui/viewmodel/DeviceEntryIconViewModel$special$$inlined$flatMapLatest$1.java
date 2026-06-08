package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ShadeInteractor $shadeInteractor$inlined;
    final /* synthetic */ KeyguardTransitionInteractor $transitionInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DeviceEntryIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, KeyguardTransitionInteractor keyguardTransitionInteractor, DeviceEntryIconViewModel deviceEntryIconViewModel, ShadeInteractor shadeInteractor) {
        super(3, continuation);
        this.$transitionInteractor$inlined = keyguardTransitionInteractor;
        this.this$0 = deviceEntryIconViewModel;
        this.$shadeInteractor$inlined = shadeInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1 deviceEntryIconViewModel$special$$inlined$flatMapLatest$1 = new DeviceEntryIconViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$transitionInteractor$inlined, this.this$0, this.$shadeInteractor$inlined);
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return deviceEntryIconViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
            if (((Boolean) obj2).booleanValue()) {
                StateFlow stateFlow = this.$transitionInteractor$inlined.startedKeyguardTransitionStep;
                DeviceEntryIconViewModel deviceEntryIconViewModel = this.this$0;
                flowFlowOf = FlowKt.combine(stateFlow, deviceEntryIconViewModel.animatedBurnInOffsets, deviceEntryIconViewModel.nonAnimatedBurnInOffsets, new DeviceEntryIconViewModel$burnInOffsets$1$1(this.$shadeInteractor$inlined, null));
            } else {
                flowFlowOf = FlowKt.flowOf(new BurnInOffsets(0, 0, 0.0f));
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
