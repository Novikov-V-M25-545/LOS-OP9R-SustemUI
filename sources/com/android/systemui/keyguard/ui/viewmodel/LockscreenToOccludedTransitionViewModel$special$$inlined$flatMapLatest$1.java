package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import java.lang.invoke.VarHandle;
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
public final class LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ LockscreenToOccludedTransitionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1(Continuation continuation, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel) {
        super(3, continuation);
        this.this$0 = lockscreenToOccludedTransitionViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1 lockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1 = new LockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        lockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        lockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return lockscreenToOccludedTransitionViewModel$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int iIntValue = ((Number) obj2).intValue();
            KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.this$0.transitionAnimation;
            long j = FromLockscreenTransitionInteractor.TO_OCCLUDED_DURATION;
            Interpolator interpolator = Interpolators.EMPHASIZED_ACCELERATE;
            LockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$1 lockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$1 = new LockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$1();
            lockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$1.$translatePx = iIntValue;
            VarHandle.storeStoreFence();
            KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, j, lockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$1, 0L, null, LockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$2.INSTANCE, LockscreenToOccludedTransitionViewModel$lockscreenTranslationY$1$2.INSTANCE$1, interpolator, null, 140);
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
