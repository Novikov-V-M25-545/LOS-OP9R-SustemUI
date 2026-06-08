package com.android.wm.shell.desktopmode.multidesks.animation;

import android.animation.Animator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeskWallpaperAnimator$startAnimation$lambda$2$$inlined$addListener$default$1 implements Animator.AnimatorListener {
    public /* synthetic */ float $finalOffset$inlined;
    public /* synthetic */ float $initialOffset$inlined;
    public /* synthetic */ float $offsetStep$inlined;
    public /* synthetic */ float $offsetStep$inlined$1;
    public /* synthetic */ DeskWallpaperAnimator this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
            DeskWallpaperAnimator.logD("startAnimation(end): finalOffset=%d", Float.valueOf(this.$finalOffset$inlined));
        }
        this.this$0.setWallpaperOffset(this.$offsetStep$inlined, this.$finalOffset$inlined);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        if (DeskSwitchAnimationUtils.DEBUG_ANIMATION) {
            DeskWallpaperAnimator.logD("startAnimation(start): initialOffset=%d", Float.valueOf(this.$initialOffset$inlined));
        }
        this.this$0.setWallpaperOffset(this.$offsetStep$inlined$1, this.$initialOffset$inlined);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }
}
