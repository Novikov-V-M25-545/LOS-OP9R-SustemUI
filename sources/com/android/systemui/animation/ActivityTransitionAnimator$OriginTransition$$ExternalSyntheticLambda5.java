package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ TransitionInfo f$0;
    public /* synthetic */ SurfaceControl.Transaction f$1;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$2;
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition f$3;
    public /* synthetic */ IBinder f$4;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionInfo transitionInfo = this.f$0;
        SurfaceControl.Transaction transaction = this.f$1;
        IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.f$2;
        ActivityTransitionAnimator.OriginTransition originTransition = this.f$3;
        IBinder iBinder = this.f$4;
        ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate = (ActivityTransitionAnimator.TransitionAnimationDelegate) obj;
        ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0(2);
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$0 = iRemoteTransitionFinishedCallback;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$1 = originTransition;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$2 = iBinder;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0.f$3 = transitionInfo;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = transitionAnimationDelegate.impl;
        ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(2);
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$0 = transitionAnimationDelegate;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$1 = transitionInfo;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.Controller controller = animationDelegateInternal.controller;
        ActivityTransitionAnimator.AnimatedWindow upAnimation = animationDelegateInternal.setUpAnimation(activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0);
        if (upAnimation != null) {
            boolean z = false;
            if (controller.getWindowAnimatorState() == null) {
                animationDelegateInternal.startAnimation(upAnimation, false, transaction, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0);
            } else {
                if (!controller.isLaunching() && upAnimation.startState != null) {
                    z = true;
                }
                animationDelegateInternal.startAnimation(upAnimation, z, transaction, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0);
            }
        }
        return Unit.INSTANCE;
    }
}
