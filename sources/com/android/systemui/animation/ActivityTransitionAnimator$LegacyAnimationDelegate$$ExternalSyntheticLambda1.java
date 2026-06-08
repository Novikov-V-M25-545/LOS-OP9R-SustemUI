package com.android.systemui.animation;

import android.os.RemoteException;
import android.view.IRemoteAnimationFinishedCallback;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$0;
    public /* synthetic */ ActivityTransitionAnimator.LegacyAnimationDelegate f$1;

    public /* synthetic */ ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.f$0;
                ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate = this.f$1;
                if (iRemoteAnimationFinishedCallback != null) {
                    legacyAnimationDelegate.getClass();
                    try {
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    } catch (RemoteException e) {
                        e.printStackTrace();
                    }
                }
                break;
            default:
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = this.f$0;
                ActivityTransitionAnimator.LegacyAnimationDelegate legacyAnimationDelegate2 = this.f$1;
                if (iRemoteAnimationFinishedCallback2 != null) {
                    legacyAnimationDelegate2.getClass();
                    try {
                        iRemoteAnimationFinishedCallback2.onAnimationFinished();
                    } catch (RemoteException e2) {
                        e2.printStackTrace();
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
