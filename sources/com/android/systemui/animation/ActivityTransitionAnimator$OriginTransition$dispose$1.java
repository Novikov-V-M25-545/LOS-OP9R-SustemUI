package com.android.systemui.animation;

import android.util.Log;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$OriginTransition$dispose$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ActivityTransitionAnimator.OriginTransition this$0;

    public /* synthetic */ ActivityTransitionAnimator$OriginTransition$dispose$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.this$0.cleanUp;
                if (function0 != null) {
                    function0.invoke();
                }
                ActivityTransitionAnimator.OriginTransition originTransition = this.this$0;
                originTransition.delegate = null;
                originTransition.cancelled = false;
                originTransition.getClass();
                break;
            case 1:
                ActivityTransitionAnimator.OriginTransition originTransition2 = this.this$0;
                if (!originTransition2.cancelled) {
                    Log.w("ActivityTransitionAnimator", "Remote animation timed out");
                    if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
                        Log.d("ActivityTransitionAnimator", "Calling controller.onTransitionAnimationCancelled() [animation timed out]");
                    }
                    BuildersKt.launch$default(originTransition2.scope, null, null, new ActivityTransitionAnimator$OriginTransition$onAnimationTimedOut$1(originTransition2, null), 3);
                    ActivityTransitionAnimator.Listener listener = originTransition2.listener;
                    if (listener != null) {
                        listener.onTransitionAnimationCancelled();
                    }
                    break;
                }
                break;
            case 2:
                ActivityTransitionAnimator.OriginTransition originTransition3 = this.this$0;
                originTransition3.cancelled = true;
                ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate = originTransition3.delegate;
                if (transitionAnimationDelegate != null) {
                    transitionAnimationDelegate.impl.onAnimationCancelled();
                }
                break;
            default:
                ActivityTransitionAnimator.OriginTransition originTransition4 = this.this$0;
                originTransition4.cancelled = true;
                ActivityTransitionAnimator.TransitionAnimationDelegate transitionAnimationDelegate2 = originTransition4.delegate;
                if (transitionAnimationDelegate2 != null) {
                    transitionAnimationDelegate2.impl.onAnimationCancelled();
                }
                break;
        }
    }
}
