package com.android.systemui.animation;

import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroupOverlay;
import android.view.ViewOverlay;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;
import com.android.systemui.animation.TransitionAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransitionAnimator$createSpringAnimation$3$2 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ TransitionAnimator.Controller $controller;
    public /* synthetic */ boolean $isExpandingFullyAbove;
    public /* synthetic */ boolean $moveBackgroundLayerWhenAppVisibilityChanges;
    public /* synthetic */ ViewOverlay $openingWindowSyncViewOverlay;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionAnimator.SpringState $springState;
    public /* synthetic */ ViewGroupOverlay $transitionContainerOverlay;
    public /* synthetic */ GradientDrawable $windowBackgroundLayer;
    public /* synthetic */ TransitionAnimator this$0;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                TransitionAnimator.SpringState springState = this.$springState;
                springState.isCenterXDone = true;
                TransitionAnimator transitionAnimator = this.this$0;
                TransitionAnimator.Controller controller = this.$controller;
                boolean z2 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay = this.$openingWindowSyncViewOverlay;
                boolean z3 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                if (springState.isCenterYDone && springState.isScaleDone) {
                    transitionAnimator.onAnimationEnd(controller, z2, gradientDrawable, viewGroupOverlay, viewOverlay, z3);
                    break;
                }
                break;
            case 1:
                TransitionAnimator.SpringState springState2 = this.$springState;
                springState2.isCenterYDone = true;
                TransitionAnimator transitionAnimator2 = this.this$0;
                TransitionAnimator.Controller controller2 = this.$controller;
                boolean z4 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable2 = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay2 = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay2 = this.$openingWindowSyncViewOverlay;
                boolean z5 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                if (springState2.isCenterXDone && springState2.isScaleDone) {
                    transitionAnimator2.onAnimationEnd(controller2, z4, gradientDrawable2, viewGroupOverlay2, viewOverlay2, z5);
                    break;
                }
                break;
            default:
                TransitionAnimator.SpringState springState3 = this.$springState;
                springState3.isScaleDone = true;
                TransitionAnimator transitionAnimator3 = this.this$0;
                TransitionAnimator.Controller controller3 = this.$controller;
                boolean z6 = this.$isExpandingFullyAbove;
                GradientDrawable gradientDrawable3 = this.$windowBackgroundLayer;
                ViewGroupOverlay viewGroupOverlay3 = this.$transitionContainerOverlay;
                ViewOverlay viewOverlay3 = this.$openingWindowSyncViewOverlay;
                boolean z7 = this.$moveBackgroundLayerWhenAppVisibilityChanges;
                if (springState3.isCenterXDone && springState3.isCenterYDone) {
                    transitionAnimator3.onAnimationEnd(controller3, z6, gradientDrawable3, viewGroupOverlay3, viewOverlay3, z7);
                    break;
                }
                break;
        }
    }
}
