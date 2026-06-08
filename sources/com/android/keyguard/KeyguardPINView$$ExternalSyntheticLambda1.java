package com.android.keyguard;

import android.animation.ValueAnimator;
import android.app.FragmentBreadCrumbs;
import android.util.MathUtils;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPINView$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardPINView f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardPINView keyguardPINView = this.f$0;
        int i = KeyguardPINView.$r8$clinit;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Interpolator interpolator = Interpolators.STANDARD_DECELERATE;
        Interpolator interpolator2 = Interpolators.LEGACY_DECELERATE;
        float interpolation = ((PathInterpolator) interpolator).getInterpolation(animatedFraction);
        View view = keyguardPINView.mBouncerMessageArea;
        float f = keyguardPINView.mYTrans;
        view.setTranslationY(f - (f * interpolation));
        keyguardPINView.mBouncerMessageArea.setAlpha(interpolation);
        int i2 = 0;
        while (true) {
            View[][] viewArr = keyguardPINView.mViews;
            if (i2 >= viewArr.length) {
                return;
            }
            for (FragmentBreadCrumbs fragmentBreadCrumbs : viewArr[i2]) {
                if (fragmentBreadCrumbs != 0) {
                    float interpolation2 = ((PathInterpolator) interpolator2).getInterpolation(MathUtils.constrain((animatedFraction - (i2 * 0.075f)) / (1.0f - (keyguardPINView.mViews.length * 0.075f)), 0.0f, 1.0f));
                    fragmentBreadCrumbs.setAlpha(interpolation2);
                    float f2 = (keyguardPINView.mYTransOffset * i2) + keyguardPINView.mYTrans;
                    fragmentBreadCrumbs.setTranslationY(f2 - (f2 * interpolation));
                    if (fragmentBreadCrumbs instanceof NumPadAnimationListener) {
                        ((NumPadAnimationListener) fragmentBreadCrumbs).setProgress(interpolation2);
                    }
                }
            }
            i2++;
        }
    }
}
