package com.android.systemui.animation;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.view.LaunchableFrameLayout;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedDialog$startAnimation$controller$1 implements TransitionAnimator.Controller {
    public /* synthetic */ TransitionAnimator.Controller $endController;
    public /* synthetic */ TransitionAnimator.State $endState;
    public /* synthetic */ Function0 $onLaunchAnimationEnd;
    public /* synthetic */ Function0 $onLaunchAnimationStart;
    public /* synthetic */ TransitionAnimator.Controller $startController;
    public /* synthetic */ AnimatedDialog this$0;

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        return this.$startController.createAnimatorState();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        return this.$startController.getTransitionContainer();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        TransitionAnimator.Controller controller = this.$startController;
        TransitionAnimator.Controller controller2 = this.$endController;
        Function0 function0 = this.$onLaunchAnimationEnd;
        AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0 animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0 = new AnimatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0();
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$0 = controller;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$1 = z;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$2 = controller2;
        animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0.f$3 = function0;
        VarHandle.storeStoreFence();
        Executor mainExecutor = this.this$0.dialog.getContext().getMainExecutor();
        AnimatedDialog$start$3 animatedDialog$start$3 = new AnimatedDialog$start$3(3);
        animatedDialog$start$3.$tmp0 = animatedDialog$startAnimation$controller$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        mainExecutor.execute(animatedDialog$start$3);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        this.$startController.onTransitionAnimationProgress(state, f, f2);
        state.visible = !state.visible;
        TransitionAnimator.Controller controller = this.$endController;
        controller.onTransitionAnimationProgress(state, f, f2);
        LaunchableFrameLayout launchableFrameLayout = this.this$0.dialogTouchInterceptorView;
        if (launchableFrameLayout != null) {
            int i = state.right - state.left;
            int i2 = state.bottom - state.top;
            ViewGroup.LayoutParams layoutParams = launchableFrameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.MarginLayoutParams(i, i2);
            } else {
                layoutParams.width = i;
                layoutParams.height = i2;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = state.left;
                int i3 = state.top;
                ViewParent parent = launchableFrameLayout.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                marginLayoutParams.topMargin = i3 - (viewGroup != null ? viewGroup.getPaddingTop() : 0);
            }
            launchableFrameLayout.setLayoutParams(layoutParams);
        }
        if (controller instanceof GhostedViewTransitionAnimatorController) {
            ((GhostedViewTransitionAnimatorController) controller).fillGhostedViewState(this.$endState);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        this.$onLaunchAnimationStart.invoke();
        this.$startController.onTransitionAnimationStart(z);
        this.$endController.onTransitionAnimationStart(z);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
        this.$startController.setTransitionContainer(viewGroup);
        this.$endController.setTransitionContainer(viewGroup);
    }
}
