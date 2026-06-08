package com.android.systemui.surfaceeffects.ripple;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RippleAnimation$play$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ RippleAnimation this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        this.this$0.rippleShader.setRawProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        this.this$0.rippleShader.setDistortionStrength(0.0f);
        this.this$0.rippleShader.setFloatUniform("in_time", currentPlayTime);
    }
}
