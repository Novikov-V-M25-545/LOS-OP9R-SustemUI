package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.view.Choreographer;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ SurfaceControl.Transaction $transaction;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$transaction.setAlpha(this.$leash, ((Float) valueAnimator.getAnimatedValue()).floatValue()).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
    }
}
