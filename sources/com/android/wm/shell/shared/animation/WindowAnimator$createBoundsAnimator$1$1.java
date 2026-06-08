package com.android.wm.shell.shared.animation;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.Choreographer;
import android.view.SurfaceControl;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.wm.shell.shared.animation.WindowAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowAnimator$createBoundsAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ WindowAnimator.BoundsAnimationParams $boundsAnimDef;
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ SurfaceControl.Transaction $transaction;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        PointF pointF = (PointF) valueAnimator.getAnimatedValue();
        WindowAnimator.BoundsAnimationParams boundsAnimationParams = this.$boundsAnimDef;
        float f = boundsAnimationParams.startScale;
        float f2 = boundsAnimationParams.endScale;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (0.0f > animatedFraction || animatedFraction > 1.0f) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f2, f, animatedFraction, f);
        this.$transaction.setPosition(this.$leash, pointF.x, pointF.y).setScale(this.$leash, fM, fM).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
    }
}
