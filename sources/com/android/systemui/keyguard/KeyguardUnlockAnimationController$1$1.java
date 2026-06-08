package com.android.systemui.keyguard;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardUnlockAnimationController$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardUnlockAnimationController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.surfaceBehindAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.updateSurfaceBehindAppearAmount();
                break;
            case 1:
                this.this$0.setWallpaperAppearAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.this$0.openingWallpaperTargets);
                break;
            case 2:
                this.this$0.setWallpaperAppearAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.this$0.closingWallpaperTargets);
                break;
            default:
                this.this$0.surfaceBehindAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                this.this$0.setSurfaceBehindAppearAmount(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
                break;
        }
    }
}
