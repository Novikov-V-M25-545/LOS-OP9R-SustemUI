package com.android.systemui.animation;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import com.android.systemui.animation.ActivityTransitionAnimator;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$4;
    public /* synthetic */ WindowAnimationState[] f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ActivityTransitionAnimator.OriginTransition originTransition = this.f$0;
        IBinder iBinder = this.f$1;
        TransitionInfo transitionInfo = this.f$2;
        SurfaceControl.Transaction transaction = this.f$3;
        IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.f$4;
        WindowAnimationState[] windowAnimationStateArr = this.f$5;
        originTransition.transitionHelper.setUpAnimation(iBinder, transitionInfo, transaction);
        ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate = originTransition.delegate;
        ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4 activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4 = new ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4();
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$0 = transitionInfo;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$1 = transaction;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$2 = windowAnimationStateArr;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$3 = iRemoteTransitionFinishedCallback;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$4 = originTransition;
        activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4.f$5 = iBinder;
        VarHandle.storeStoreFence();
        return Boolean.valueOf(originTransition.performAnimation(transitionAnimationDelegate, activityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda4));
    }
}
