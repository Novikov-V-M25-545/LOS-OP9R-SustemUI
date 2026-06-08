package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReturnToDragStartAnimator$start$1$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $taskSurface;
    public /* synthetic */ SurfaceControl.Transaction $tx;
    public /* synthetic */ ReturnToDragStartAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ReturnToDragStartAnimator returnToDragStartAnimator = this.this$0;
        SurfaceControl surfaceControl = this.$taskSurface;
        if (!surfaceControl.isValid()) {
            Animator animator = returnToDragStartAnimator.boundsAnimator;
            if (animator != null) {
                animator.cancel();
            }
            surfaceControl = null;
        }
        if (surfaceControl != null) {
            SurfaceControl.Transaction transaction = this.$tx;
            Rect rect = (Rect) valueAnimator.getAnimatedValue();
            transaction.setPosition(surfaceControl, rect.left, rect.top).show(surfaceControl).apply();
        }
    }
}
