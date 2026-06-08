package com.android.wm.shell.bubbles;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BadgedImageView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BadgedImageView f$0;
    public /* synthetic */ boolean f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BadgedImageView badgedImageView = this.f$0;
        boolean z = this.f$1;
        int i = BadgedImageView.$r8$clinit;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        if (!z) {
            animatedFraction = 1.0f - animatedFraction;
        }
        badgedImageView.mDotScale = animatedFraction;
        badgedImageView.invalidate();
    }
}
