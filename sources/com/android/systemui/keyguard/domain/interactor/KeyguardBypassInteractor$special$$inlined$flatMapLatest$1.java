package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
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
public final class KeyguardBypassInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ AlternateBouncerInteractor $alternateBouncerInteractor$inlined;
    final /* synthetic */ KeyguardQuickAffordanceInteractor $keyguardQuickAffordanceInteractor$inlined;
    final /* synthetic */ PulseExpansionInteractor $pulseExpansionInteractor$inlined;
    final /* synthetic */ SceneInteractor $sceneInteractor$inlined;
    final /* synthetic */ ShadeInteractor $shadeInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardBypassInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, SceneInteractor sceneInteractor, AlternateBouncerInteractor alternateBouncerInteractor, KeyguardQuickAffordanceInteractor keyguardQuickAffordanceInteractor, PulseExpansionInteractor pulseExpansionInteractor, ShadeInteractor shadeInteractor) {
        super(3, continuation);
        this.$sceneInteractor$inlined = sceneInteractor;
        this.$alternateBouncerInteractor$inlined = alternateBouncerInteractor;
        this.$keyguardQuickAffordanceInteractor$inlined = keyguardQuickAffordanceInteractor;
        this.$pulseExpansionInteractor$inlined = pulseExpansionInteractor;
        this.$shadeInteractor$inlined = shadeInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardBypassInteractor$special$$inlined$flatMapLatest$1 keyguardBypassInteractor$special$$inlined$flatMapLatest$1 = new KeyguardBypassInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$sceneInteractor$inlined, this.$alternateBouncerInteractor$inlined, this.$keyguardQuickAffordanceInteractor$inlined, this.$pulseExpansionInteractor$inlined, this.$shadeInteractor$inlined);
        keyguardBypassInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        keyguardBypassInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return keyguardBypassInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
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
                SceneInteractor sceneInteractor = this.$sceneInteractor$inlined;
                StateFlow stateFlow = sceneInteractor.currentOverlays;
                KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1 keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1 = new KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1(0);
                keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                VarHandle.storeStoreFence();
                ReadonlyStateFlow readonlyStateFlow = this.$alternateBouncerInteractor$inlined.isVisible;
                StateFlow stateFlow2 = sceneInteractor.currentScene;
                KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1 keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$12 = new KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1(1);
                keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$12.$this_unsafeTransform$inlined = stateFlow2;
                VarHandle.storeStoreFence();
                Flow[] flowArr = {keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1, readonlyStateFlow, keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$12, this.$keyguardQuickAffordanceInteractor$inlined.launchingAffordance, this.$pulseExpansionInteractor$inlined.isPulseExpanding, ((ShadeInteractorImpl) this.$shadeInteractor$inlined).baseShadeInteractor.isQsExpanded()};
                KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1 keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$13 = new KeyguardBypassInteractor$canBypass$lambda$3$$inlined$map$1(2);
                keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$13.$this_unsafeTransform$inlined = flowArr;
                VarHandle.storeStoreFence();
                flowFlowOf = keyguardBypassInteractor$canBypass$lambda$3$$inlined$map$13;
            } else {
                flowFlowOf = FlowKt.flowOf(Boolean.FALSE);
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
