package com.android.systemui.animation;

import android.os.IBinder;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$OriginTransition$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$0;
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition f$1;
    public /* synthetic */ IBinder f$2;
    public /* synthetic */ TransitionInfo f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback = this.f$0;
                ActivityTransitionAnimator.OriginTransition originTransition = this.f$1;
                IBinder iBinder = this.f$2;
                TransitionInfo transitionInfo = this.f$3;
                if (iRemoteTransitionFinishedCallback != null) {
                    originTransition.invoke(iRemoteTransitionFinishedCallback, iBinder, transitionInfo);
                }
                break;
            case 1:
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback2 = this.f$0;
                ActivityTransitionAnimator.OriginTransition originTransition2 = this.f$1;
                IBinder iBinder2 = this.f$2;
                TransitionInfo transitionInfo2 = this.f$3;
                if (iRemoteTransitionFinishedCallback2 != null) {
                    originTransition2.invoke(iRemoteTransitionFinishedCallback2, iBinder2, transitionInfo2);
                }
                break;
            case 2:
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback3 = this.f$0;
                ActivityTransitionAnimator.OriginTransition originTransition3 = this.f$1;
                IBinder iBinder3 = this.f$2;
                TransitionInfo transitionInfo3 = this.f$3;
                if (iRemoteTransitionFinishedCallback3 != null) {
                    originTransition3.invoke(iRemoteTransitionFinishedCallback3, iBinder3, transitionInfo3);
                }
                break;
            default:
                IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback4 = this.f$0;
                ActivityTransitionAnimator.OriginTransition originTransition4 = this.f$1;
                IBinder iBinder4 = this.f$2;
                TransitionInfo transitionInfo4 = this.f$3;
                if (iRemoteTransitionFinishedCallback4 != null) {
                    originTransition4.invoke(iRemoteTransitionFinishedCallback4, iBinder4, transitionInfo4);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
