package com.android.systemui.bouncer.domain.interactor;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import dagger.Lazy;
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
public final class AlternateBouncerInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ Lazy $keyguardTransitionInteractor$inlined;
    final /* synthetic */ Lazy $sceneInteractor$inlined;
    final /* synthetic */ Lazy $secureLockDeviceInteractor$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AlternateBouncerInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlternateBouncerInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, Lazy lazy, Lazy lazy2, Lazy lazy3, AlternateBouncerInteractor alternateBouncerInteractor) {
        super(3, continuation);
        this.$keyguardTransitionInteractor$inlined = lazy;
        this.$sceneInteractor$inlined = lazy2;
        this.$secureLockDeviceInteractor$inlined = lazy3;
        this.this$0 = alternateBouncerInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AlternateBouncerInteractor$special$$inlined$flatMapLatest$2 alternateBouncerInteractor$special$$inlined$flatMapLatest$2 = new AlternateBouncerInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.$keyguardTransitionInteractor$inlined, this.$sceneInteractor$inlined, this.$secureLockDeviceInteractor$inlined, this.this$0);
        alternateBouncerInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        alternateBouncerInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return alternateBouncerInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowTransformLatest = ((Boolean) obj2).booleanValue() ? FlowKt.transformLatest(FlowKt.combine(((KeyguardTransitionInteractor) this.$keyguardTransitionInteractor$inlined.get()).currentKeyguardState, ((SceneInteractor) this.$sceneInteractor$inlined.get()).currentScene, ((SecureLockDeviceInteractor) this.$secureLockDeviceInteractor$inlined.get()).isSecureLockDeviceEnabled, AlternateBouncerInteractor$canShowAlternateBouncer$1$3.INSTANCE), new AlternateBouncerInteractor$canShowAlternateBouncer$lambda$7$$inlined$flatMapLatest$1(null, this.this$0)) : FlowKt.flowOf(Boolean.FALSE);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowTransformLatest, this) == coroutineSingletons) {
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
