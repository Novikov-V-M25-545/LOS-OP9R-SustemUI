package com.android.wm.shell.desktopmode.animation;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.view.Choreographer;
import android.view.SurfaceControl;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopToFullscreenTaskAnimator$animate$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl $leash;
    public /* synthetic */ float $scaleX;
    public /* synthetic */ float $scaleY;
    public /* synthetic */ Point $startPosition;
    public /* synthetic */ SurfaceControl.Transaction $updateTransaction;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Point point = this.$startPosition;
        float f = 1;
        float f2 = f - animatedFraction;
        float f3 = point.x * f2;
        float f4 = point.y * f2;
        float f5 = this.$scaleX;
        float fM = AndroidFlingSpline$$ExternalSyntheticOutline0.m(f, f5, animatedFraction, f5);
        float f6 = this.$scaleY;
        this.$updateTransaction.setPosition(this.$leash, f3, f4).setScale(this.$leash, fM, AndroidFlingSpline$$ExternalSyntheticOutline0.m(f, f6, animatedFraction, f6)).show(this.$leash).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
    }
}
