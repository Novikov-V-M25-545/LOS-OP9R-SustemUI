package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopImmersiveController$animateResizeChange$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ int $taskId;
    public /* synthetic */ SurfaceControl.Transaction $updateTransaction;
    public /* synthetic */ DesktopImmersiveController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = (Rect) valueAnimator.getAnimatedValue();
        this.$updateTransaction.setPosition(this.$leash, rect.left, rect.top).setWindowCrop(this.$leash, rect.width(), rect.height()).apply();
        DesktopModeWindowDecorViewModel.ExclusionRegionListenerImpl exclusionRegionListenerImpl = this.this$0.onTaskResizeAnimationListener;
        if (exclusionRegionListenerImpl != null) {
            exclusionRegionListenerImpl.onBoundsChange(this.$taskId, this.$updateTransaction, rect);
        } else {
            this.$updateTransaction.apply();
        }
    }
}
