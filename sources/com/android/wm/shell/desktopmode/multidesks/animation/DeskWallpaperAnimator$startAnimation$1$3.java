package com.android.wm.shell.desktopmode.multidesks.animation;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeskWallpaperAnimator$startAnimation$1$3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $offsetStep;
    public /* synthetic */ DeskWallpaperAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Float f = (Float) valueAnimator.getAnimatedValue();
        float fFloatValue = f.floatValue();
        if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
            DeskWallpaperAnimator.logD("startAnimation(update): offset=%d", f);
        }
        this.this$0.setWallpaperOffset(this.$offsetStep, fFloatValue);
    }
}
