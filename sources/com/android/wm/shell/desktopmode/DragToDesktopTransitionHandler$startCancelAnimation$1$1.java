package com.android.wm.shell.desktopmode;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragToDesktopTransitionHandler$startCancelAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $dx;
    public /* synthetic */ float $dy;
    public /* synthetic */ SurfaceControl $sc;
    public /* synthetic */ SurfaceControl.Transaction $tx;
    public /* synthetic */ float $x;
    public /* synthetic */ float $y;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = (this.$dx * animatedFraction) + this.$x;
        float f2 = (this.$dy * animatedFraction) + this.$y;
        SurfaceControl.Transaction transaction = this.$tx;
        SurfaceControl surfaceControl = this.$sc;
        transaction.setPosition(surfaceControl, f, f2);
        transaction.setScale(surfaceControl, fFloatValue, fFloatValue);
        transaction.show(surfaceControl);
        transaction.apply();
    }
}
