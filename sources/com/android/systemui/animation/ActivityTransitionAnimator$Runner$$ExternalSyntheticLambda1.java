package com.android.systemui.animation;

import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ RemoteAnimationTarget[] f$0;
    public /* synthetic */ WindowAnimationState[] f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$3;

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$0;
        WindowAnimationState[] windowAnimationStateArr = this.f$1;
        SurfaceControl.Transaction transaction = this.f$2;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$3;
        ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate = (ActivityTransitionAnimator.LegacyAnimationDelegate) obj;
        int i = ActivityTransitionAnimator.Runner.$r8$clinit;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = legacyAnimationDelegate.impl;
        boolean z = false;
        z = false;
        z = false;
        ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2(z ? 1 : 0);
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$0 = legacyAnimationDelegate;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$1 = remoteAnimationTargetArr;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2.f$2 = windowAnimationStateArr;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(1);
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$0 = iRemoteAnimationFinishedCallback;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$1 = legacyAnimationDelegate;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.AnimatedWindow upAnimation = animationDelegateInternal.setUpAnimation(activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
        if (upAnimation != null) {
            if (!animationDelegateInternal.controller.isLaunching() && upAnimation.startState != null && transaction != null) {
                z = true;
            }
            animationDelegateInternal.startAnimation(upAnimation, z, transaction, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
        }
        return Unit.INSTANCE;
    }
}
