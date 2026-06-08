package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Rect $endBounds$inlined;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback$inlined;
    public /* synthetic */ SurfaceControl.Transaction $finishTransaction$inlined;
    public /* synthetic */ SurfaceControl $leash$inlined;
    public /* synthetic */ SurfaceControl $leash$inlined$1;
    public /* synthetic */ Rect $startBounds$inlined;
    public /* synthetic */ SurfaceControl.Transaction $startTransaction$inlined;
    public /* synthetic */ int $taskId$inlined;
    public /* synthetic */ int $taskId$inlined$1;
    public /* synthetic */ ToggleResizeDesktopTaskTransitionHandler this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SurfaceControl.Transaction transaction = this.$finishTransaction$inlined;
        SurfaceControl surfaceControl = this.$leash$inlined;
        Rect rect = this.$endBounds$inlined;
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(this.$leash$inlined, this.$endBounds$inlined.width(), this.$endBounds$inlined.height()).show(this.$leash$inlined);
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onAnimationEnd(this.$taskId$inlined);
        this.$finishCallback$inlined.onTransitionFinished(null);
        ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler = this.this$0;
        toggleResizeDesktopTaskTransitionHandler.initialBounds = null;
        toggleResizeDesktopTaskTransitionHandler.boundsAnimator = null;
        toggleResizeDesktopTaskTransitionHandler.interactionJankMonitor.end(104);
        this.this$0.interactionJankMonitor.end(119);
        this.this$0.interactionJankMonitor.end(118);
        Function0 function0 = this.this$0.callback;
        if (function0 != null) {
            function0.invoke();
        }
        this.this$0.callback = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        SurfaceControl.Transaction transaction = this.$startTransaction$inlined;
        SurfaceControl surfaceControl = this.$leash$inlined$1;
        Rect rect = this.$startBounds$inlined;
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(this.$leash$inlined$1, this.$startBounds$inlined.width(), this.$startBounds$inlined.height()).show(this.$leash$inlined$1);
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onAnimationStart(this.$taskId$inlined$1, this.$startTransaction$inlined, this.$startBounds$inlined);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
