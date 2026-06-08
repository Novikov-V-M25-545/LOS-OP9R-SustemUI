package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToDesktopTransitionHandler$animateEndDragToDesktop$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $draggedTaskLeash;
    public /* synthetic */ float $startScale;
    public /* synthetic */ DragToDesktopTransitionHandler.TransitionState $state;
    public /* synthetic */ SurfaceControl.Transaction $tx;
    public /* synthetic */ DragToDesktopTransitionHandler this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = (Rect) valueAnimator.getAnimatedValue();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = this.$startScale;
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(1, f, animatedFraction, f);
        SurfaceControl.Transaction transaction = this.$tx;
        SurfaceControl surfaceControl = this.$draggedTaskLeash;
        transaction.setScale(surfaceControl, fM, fM);
        transaction.setPosition(surfaceControl, rect.left, rect.top);
        transaction.setWindowCrop(surfaceControl, rect.width(), rect.height());
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl == null) {
            exclusionRegionListenerImpl = null;
        }
        exclusionRegionListenerImpl.onBoundsChange(this.$state.getDraggedTaskId(), this.$tx, rect);
    }
}
