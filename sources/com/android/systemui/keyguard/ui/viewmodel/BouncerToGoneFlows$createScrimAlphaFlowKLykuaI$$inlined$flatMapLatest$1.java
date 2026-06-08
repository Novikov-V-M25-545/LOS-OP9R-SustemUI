package com.android.systemui.keyguard.ui.viewmodel;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: renamed from: com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$createScrimAlphaFlow-KLykuaI$$inlined$flatMapLatest$1, reason: invalid class name */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ long $duration$inlined;
    final /* synthetic */ Ref$ObjectRef $startState$inlined;
    final /* synthetic */ KeyguardTransitionAnimationFlow.FlowBuilder $transitionAnimation$inlined;
    final /* synthetic */ Function0 $willRunAnimationOnKeyguard$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ BouncerToGoneFlows this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1(Continuation continuation, KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder, long j, Ref$ObjectRef ref$ObjectRef, BouncerToGoneFlows bouncerToGoneFlows, Function0 function0) {
        super(3, continuation);
        this.$transitionAnimation$inlined = flowBuilder;
        this.$duration$inlined = j;
        this.$startState$inlined = ref$ObjectRef;
        this.this$0 = bouncerToGoneFlows;
        this.$willRunAnimationOnKeyguard$inlined = function0;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1 bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1 = new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1((Continuation) obj3, this.$transitionAnimation$inlined, this.$duration$inlined, this.$startState$inlined, this.this$0, this.$willRunAnimationOnKeyguard$inlined);
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1.L$1 = obj2;
        return bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Interpolator interpolator = Interpolators.EMPHASIZED_ACCELERATE;
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.$transitionAnimation$inlined;
        long j = this.$duration$inlined;
        Ref$ObjectRef ref$ObjectRef = this.$startState$inlined;
        BouncerToGoneFlows bouncerToGoneFlows = this.this$0;
        Function0 function0 = this.$willRunAnimationOnKeyguard$inlined;
        BouncerToGoneFlows$createScrimAlphaFlow$2$2 bouncerToGoneFlows$createScrimAlphaFlow$2$2 = new BouncerToGoneFlows$createScrimAlphaFlow$2$2();
        bouncerToGoneFlows$createScrimAlphaFlow$2$2.$startState = ref$ObjectRef;
        bouncerToGoneFlows$createScrimAlphaFlow$2$2.this$0 = bouncerToGoneFlows;
        bouncerToGoneFlows$createScrimAlphaFlow$2$2.$willRunAnimationOnKeyguard = function0;
        bouncerToGoneFlows$createScrimAlphaFlow$2$2.$isAnyExpanded = zBooleanValue;
        VarHandle.storeStoreFence();
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m2321sharedFlow74qcysc$default(flowBuilder, j, BouncerToGoneFlows$createScrimAlphaFlow$2$1.INSTANCE, 0L, bouncerToGoneFlows$createScrimAlphaFlow$2$2, null, null, interpolator, null, 180);
        BouncerToGoneFlows bouncerToGoneFlows2 = this.this$0;
        Ref$ObjectRef ref$ObjectRef2 = this.$startState$inlined;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2 bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2 = new BouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2();
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.this$0 = bouncerToGoneFlows2;
        bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2.$startState$inlined = ref$ObjectRef2;
        VarHandle.storeStoreFence();
        Object objCollect = keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1M2321sharedFlow74qcysc$default.collect(bouncerToGoneFlows$createScrimAlphaFlow_KLykuaI$lambda$8$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
