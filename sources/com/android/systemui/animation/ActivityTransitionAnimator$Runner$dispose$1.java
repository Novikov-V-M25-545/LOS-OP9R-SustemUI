package com.android.systemui.animation;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$Runner$dispose$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ActivityTransitionAnimator.Runner runner = (ActivityTransitionAnimator.Runner) this.this$0;
                runner.delegate = null;
                runner.controller = null;
                break;
            case 1:
                ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = (ActivityTransitionAnimator.AnimationDelegateInternal) this.this$0;
                if (!animationDelegateInternal.cancelled) {
                    Log.w("ActivityTransitionAnimator", "Remote animation timed out");
                    animationDelegateInternal.timedOut = true;
                    if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                        Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [animation timed out]");
                    }
                    animationDelegateInternal.controller.onTransitionAnimationCancelled();
                    animationDelegateInternal.listener.onTransitionAnimationCancelled();
                    break;
                }
                break;
            default:
                ((ActivityTransitionAnimator.LegacyAnimationDelegate) this.this$0).impl.onAnimationCancelled();
                break;
        }
    }
}
