package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ DozingToLockscreenTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2(Continuation continuation, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel) {
        super(3, continuation);
        this.this$0 = dozingToLockscreenTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2 = new DozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2((Continuation) obj3, this.this$0);
        dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return dozingToLockscreenTransitionViewModel$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = ((Boolean) obj2).booleanValue() ? KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(this.this$0.transitionAnimation, 0L, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$1.INSTANCE$1, 0L, null, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$2.INSTANCE$1, DozingToLockscreenTransitionViewModel$nonAuthUIAlpha$1$2.INSTANCE$2, null, null, 205) : this.this$0.transitionAnimation.immediatelyTransitionTo(0.0f);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default, this) == coroutineSingletons) {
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
