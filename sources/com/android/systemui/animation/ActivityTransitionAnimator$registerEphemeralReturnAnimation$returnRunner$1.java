package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1 extends DelegateTransitionAnimatorController {
    public final /* synthetic */ Ref$ObjectRef $cleanUpRunnable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTransitionAnimator$registerEphemeralReturnAnimation$returnRunner$1(ActivityTransitionAnimator.Controller controller, Ref$ObjectRef ref$ObjectRef) {
        super(controller);
        this.$cleanUpRunnable = ref$ObjectRef;
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return false;
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        super.onDispose();
        Runnable runnable = (Runnable) this.$cleanUpRunnable.element;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled() {
        super.onTransitionAnimationCancelled();
        onDispose();
    }

    @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        super.onTransitionAnimationEnd(z);
        onDispose();
    }
}
