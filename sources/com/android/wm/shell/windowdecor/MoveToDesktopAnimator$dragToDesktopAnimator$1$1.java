package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MoveToDesktopAnimator$dragToDesktopAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction $t;
    public /* synthetic */ MoveToDesktopAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        MoveToDesktopAnimator moveToDesktopAnimator = this.this$0;
        PointF pointF = moveToDesktopAnimator.mostRecentInput;
        moveToDesktopAnimator.setTaskPosition(pointF.x, pointF.y);
        SurfaceControl.Transaction transaction = this.$t;
        MoveToDesktopAnimator moveToDesktopAnimator2 = this.this$0;
        SurfaceControl.Transaction scale = transaction.setScale(moveToDesktopAnimator2.taskSurface, moveToDesktopAnimator2.getScale(), this.this$0.getScale());
        MoveToDesktopAnimator moveToDesktopAnimator3 = this.this$0;
        SurfaceControl.Transaction cornerRadius = scale.setCornerRadius(moveToDesktopAnimator3.taskSurface, moveToDesktopAnimator3.cornerRadius);
        MoveToDesktopAnimator moveToDesktopAnimator4 = this.this$0;
        SurfaceControl.Transaction frameTimeline = cornerRadius.setScale(moveToDesktopAnimator4.taskSurface, moveToDesktopAnimator4.getScale(), this.this$0.getScale()).setFrameTimeline(Choreographer.getInstance().getVsyncId());
        MoveToDesktopAnimator moveToDesktopAnimator5 = this.this$0;
        SurfaceControl surfaceControl = moveToDesktopAnimator5.taskSurface;
        PointF pointF2 = moveToDesktopAnimator5.position;
        frameTimeline.setPosition(surfaceControl, pointF2.x, pointF2.y).apply();
    }
}
