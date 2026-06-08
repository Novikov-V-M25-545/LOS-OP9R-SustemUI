package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.Choreographer;
import android.view.SurfaceControl;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ToggleResizeDesktopTaskTransitionHandler$startAnimation$1$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ int $taskId;
    public /* synthetic */ SurfaceControl.Transaction $tx;
    public /* synthetic */ ToggleResizeDesktopTaskTransitionHandler this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = (Rect) valueAnimator.getAnimatedValue();
        this.$tx.setPosition(this.$leash, rect.left, rect.top).setWindowCrop(this.$leash, rect.width(), rect.height()).show(this.$leash).setFrameTimeline(Choreographer.getInstance().getVsyncId());
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onBoundsChange(this.$taskId, this.$tx, rect);
    }
}
