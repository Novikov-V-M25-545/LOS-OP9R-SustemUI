package com.android.wm.shell.shared.startingsurface;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.window.SplashScreenView;
import com.android.wm.shell.shared.animation.Interpolators;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplashScreenExitAnimationUtils$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ViewGroup f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        View iconView;
        View brandingView;
        int i = this.f$0;
        int i2 = this.f$1;
        ViewGroup viewGroup = this.f$2;
        float f = this.f$3;
        float f2 = this.f$4;
        int i3 = this.f$5;
        int i4 = this.f$6;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float interpolation = ((PathInterpolator) SplashScreenExitAnimationUtils.ICON_INTERPOLATOR).getInterpolation(SplashScreenExitAnimationUtils.getProgress(fFloatValue, i2, 0L, i));
        if (viewGroup instanceof SplashScreenView) {
            SplashScreenView splashScreenView = (SplashScreenView) viewGroup;
            iconView = splashScreenView.getIconView();
            brandingView = splashScreenView.getBrandingView();
        } else {
            iconView = null;
            brandingView = null;
        }
        if (iconView != null) {
            iconView.setAlpha((1.0f - interpolation) * f);
        }
        if (brandingView != null) {
            brandingView.setAlpha((1.0f - interpolation) * f2);
        }
        viewGroup.setAlpha(1.0f - ((PathInterpolator) Interpolators.ALPHA_OUT).getInterpolation(SplashScreenExitAnimationUtils.getProgress(fFloatValue, i2, i3, i4)));
    }
}
