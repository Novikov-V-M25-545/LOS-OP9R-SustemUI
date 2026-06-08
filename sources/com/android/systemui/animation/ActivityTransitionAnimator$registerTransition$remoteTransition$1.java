package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActivityTransitionAnimator$registerTransition$remoteTransition$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ ActivityTransitionAnimator.ControllerFactory $controllerFactory;
    final /* synthetic */ boolean $isLaunch;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$registerTransition$remoteTransition$1(ActivityTransitionAnimator.ControllerFactory controllerFactory, boolean z, Continuation continuation) {
        super(1, continuation);
        this.$controllerFactory = controllerFactory;
        this.$isLaunch = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new ActivityTransitionAnimator$registerTransition$remoteTransition$1(this.$controllerFactory, this.$isLaunch, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ActivityTransitionAnimator$registerTransition$remoteTransition$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ActivityTransitionAnimator.ControllerFactory controllerFactory = this.$controllerFactory;
        boolean z = this.$isLaunch;
        this.label = 1;
        Object objCreateController = controllerFactory.createController(z, this);
        return objCreateController == coroutineSingletons ? coroutineSingletons : objCreateController;
    }
}
