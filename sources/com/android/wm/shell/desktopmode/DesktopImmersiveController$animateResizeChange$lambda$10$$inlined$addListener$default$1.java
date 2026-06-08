package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ Rect $endBounds$inlined;
    public /* synthetic */ Transitions.TransitionFinishCallback $finishCallback$inlined;
    public /* synthetic */ SurfaceControl.Transaction $finishTransaction$inlined;
    public /* synthetic */ SurfaceControl $leash$inlined;
    public /* synthetic */ int $taskId$inlined;
    public /* synthetic */ DesktopImmersiveController this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        SurfaceControl.Transaction transaction = this.$finishTransaction$inlined;
        SurfaceControl surfaceControl = this.$leash$inlined;
        Rect rect = this.$endBounds$inlined;
        transaction.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(this.$leash$inlined, this.$endBounds$inlined.width(), this.$endBounds$inlined.height()).apply();
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl != null) {
            exclusionRegionListenerImpl.onAnimationEnd(this.$taskId$inlined);
        }
        this.$finishCallback$inlined.onTransitionFinished(null);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
