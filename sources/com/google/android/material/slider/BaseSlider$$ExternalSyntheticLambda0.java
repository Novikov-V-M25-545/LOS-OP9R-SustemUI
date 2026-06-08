package com.google.android.material.slider;

import android.animation.ValueAnimator;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.tooltip.TooltipDrawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BaseSlider$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ BaseSlider f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BaseSlider baseSlider = this.f$0;
        baseSlider.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        for (TooltipDrawable tooltipDrawable : baseSlider.labels) {
            tooltipDrawable.tooltipScaleX = fFloatValue;
            tooltipDrawable.tooltipScaleY = fFloatValue;
            tooltipDrawable.labelOpacity = AnimationUtils.lerp(0.0f, 1.0f, 0.19f, 1.0f, fFloatValue);
            tooltipDrawable.invalidateSelf();
        }
        baseSlider.postInvalidateOnAnimation();
    }
}
