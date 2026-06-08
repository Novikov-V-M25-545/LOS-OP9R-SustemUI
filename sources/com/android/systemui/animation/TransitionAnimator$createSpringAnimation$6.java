package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.systemui.animation.TransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionAnimator$createSpringAnimation$6 implements Runnable {
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TransitionAnimator.Controller controller = this.$controller;
        boolean z = this.$isExpandingFullyAbove;
        GradientDrawable gradientDrawable = this.$windowBackgroundLayer;
        ViewGroupOverlay viewGroupOverlay = this.$transitionContainerOverlay;
        ViewOverlay viewOverlay = this.$openingWindowSyncViewOverlay;
        controller.onTransitionAnimationStart(z);
        if (controller.isLaunching() || viewOverlay == null) {
            viewGroupOverlay.add(gradientDrawable);
        } else {
            viewOverlay.add(gradientDrawable);
        }
    }
}
