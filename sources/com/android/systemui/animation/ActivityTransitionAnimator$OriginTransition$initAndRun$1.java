package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActivityTransitionAnimator$OriginTransition$initAndRun$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $onFailure;
    final /* synthetic */ Function0 $performAnimation;
    int label;
    final /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;
    final /* synthetic */ ActivityTransitionAnimator this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$OriginTransition$initAndRun$1(Function0 function0, ActivityTransitionAnimator.OriginTransition originTransition, ActivityTransitionAnimator activityTransitionAnimator, Function0 function02, Continuation continuation) {
        super(2, continuation);
        this.$onFailure = function0;
        this.this$0 = originTransition;
        this.this$1 = activityTransitionAnimator;
        this.$performAnimation = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActivityTransitionAnimator$OriginTransition$initAndRun$1(this.$onFailure, this.this$0, this.this$1, this.$performAnimation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTransitionAnimator$OriginTransition$initAndRun$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1 activityTransitionAnimator$OriginTransition$initAndRun$1$success$1 = new ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1(this.this$0, this.this$1, this.$performAnimation, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(1000L, activityTransitionAnimator$OriginTransition$initAndRun$1$success$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Boolean bool = (Boolean) obj;
        if (!(bool != null ? bool.booleanValue() : false)) {
            this.$onFailure.invoke();
        }
        return Unit.INSTANCE;
    }
}
