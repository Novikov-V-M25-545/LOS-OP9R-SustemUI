package com.android.systemui.media.controls.ui.animation;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AnimatingColorTransition implements ValueAnimator.AnimatorUpdateListener {
    public Function1 applyColor;
    public ArgbEvaluator argbEvaluator;
    public int currentColor;
    public int defaultColor;
    public Function1 extractColor;
    public int sourceColor;
    public int targetColor;
    public ValueAnimator valueAnimator;

    public ValueAnimator buildAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(333L);
        valueAnimatorOfFloat.addUpdateListener(this);
        return valueAnimatorOfFloat;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) this.argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(this.sourceColor), Integer.valueOf(this.targetColor))).intValue();
        this.currentColor = iIntValue;
        this.applyColor.invoke(Integer.valueOf(iIntValue));
    }
}
