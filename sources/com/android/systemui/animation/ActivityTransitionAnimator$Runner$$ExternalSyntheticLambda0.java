package com.android.systemui.animation;

import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RemoteAnimationTarget[] f$1;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RemoteAnimationTarget[] remoteAnimationTargetArr = this.f$1;
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$4;
        ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate = (ActivityTransitionAnimator.LegacyAnimationDelegate) obj;
        int i = ActivityTransitionAnimator.Runner.$r8$clinit;
        ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = legacyAnimationDelegate.impl;
        ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0(0);
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$0 = legacyAnimationDelegate;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0.f$1 = remoteAnimationTargetArr;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 = new ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(0);
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$0 = iRemoteAnimationFinishedCallback;
        activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1.f$1 = legacyAnimationDelegate;
        VarHandle.storeStoreFence();
        ActivityTransitionAnimator.Controller controller = animationDelegateInternal.controller;
        ActivityTransitionAnimator.AnimatedWindow upAnimation = animationDelegateInternal.setUpAnimation(activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda0, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
        if (upAnimation != null) {
            if (controller.getWindowAnimatorState() == null) {
                animationDelegateInternal.startAnimation(upAnimation, false, null, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
            } else {
                controller.isLaunching();
                animationDelegateInternal.startAnimation(upAnimation, false, null, activityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1);
            }
        }
        return Unit.INSTANCE;
    }
}
