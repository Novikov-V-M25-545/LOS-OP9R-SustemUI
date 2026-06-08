package com.android.systemui.settings.brightness;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BrightnessController$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BrightnessController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BrightnessController brightnessController = this.f$0;
        brightnessController.mExternalChange = true;
        ((BrightnessSliderController) brightnessController.mControl).setValue(((Integer) valueAnimator.getAnimatedValue()).intValue());
        brightnessController.mExternalChange = false;
    }
}
