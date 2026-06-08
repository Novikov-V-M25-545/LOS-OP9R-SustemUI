package com.android.systemui.statusbar.phone;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LightBarTransitionsController$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ LightBarTransitionsController f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LightBarTransitionsController lightBarTransitionsController = this.f$0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        lightBarTransitionsController.mDarkIntensity = fFloatValue;
        lightBarTransitionsController.mApplier.applyDarkIntensity(MathUtils.lerp(fFloatValue, 0.0f, lightBarTransitionsController.mDozeAmount));
    }
}
