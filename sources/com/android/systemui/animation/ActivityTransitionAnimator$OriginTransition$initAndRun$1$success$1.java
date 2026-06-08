package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function0 $performAnimation;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;
    final /* synthetic */ ActivityTransitionAnimator this$1;

    /* JADX INFO: renamed from: com.android.systemui.animation.ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ((ActivityTransitionAnimator.OriginTransition) this.receiver).dispose();
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1(ActivityTransitionAnimator.OriginTransition originTransition, ActivityTransitionAnimator activityTransitionAnimator, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.this$0 = originTransition;
        this.this$1 = activityTransitionAnimator;
        this.$performAnimation = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1(this.this$0, this.this$1, this.$performAnimation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTransitionAnimator$OriginTransition$initAndRun$1$success$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActivityTransitionAnimator.OriginTransition originTransition;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActivityTransitionAnimator.OriginTransition originTransition2 = this.this$0;
            Executor executor = this.this$1.mainExecutor;
            Function1 function1 = originTransition2.createController;
            this.L$0 = originTransition2;
            this.L$1 = executor;
            this.label = 1;
            Object objInvoke = ((ActivityTransitionAnimator$registerTransition$remoteTransition$1) function1).invoke(this);
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            originTransition = originTransition2;
            obj = objInvoke;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            originTransition = (ActivityTransitionAnimator.OriginTransition) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ActivityTransitionAnimator.Controller controller = (ActivityTransitionAnimator.Controller) obj;
        ActivityTransitionAnimator.OriginTransition originTransition3 = this.this$0;
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = originTransition3.callback;
        ActivityTransitionAnimator.Listener listener = originTransition3.listener;
        ActivityTransitionAnimator.OriginTransition originTransition4 = this.this$0;
        ActivityTransitionAnimator.DelegatingAnimationCompletionListener delegatingAnimationCompletionListener = new ActivityTransitionAnimator.DelegatingAnimationCompletionListener(listener, new AnonymousClass1(0, originTransition4, ActivityTransitionAnimator.OriginTransition.class, "dispose", "dispose()V", 0));
        TransitionAnimator transitionAnimator = originTransition4.transitionAnimator;
        ActivityTransitionAnimator activityTransitionAnimator = this.this$1;
        boolean z = activityTransitionAnimator.disableWmTimeout;
        boolean z2 = activityTransitionAnimator.skipReparentTransaction;
        ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate = new ActivityTransitionAnimator.TransitionAnimationDelegate();
        transitionAnimationDelegate.controller = controller;
        transitionAnimationDelegate.impl = new ActivityTransitionAnimator.AnimationDelegateInternal(controller, anonymousClass4, delegatingAnimationCompletionListener, transitionAnimator, z, z2);
        VarHandle.storeStoreFence();
        originTransition.delegate = transitionAnimationDelegate;
        return this.$performAnimation.invoke();
    }
}
