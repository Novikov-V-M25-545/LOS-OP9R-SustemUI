package com.android.systemui.surfaceeffects.ripple;

import android.animation.ValueAnimator;
import androidx.core.graphics.ColorUtils;
import com.android.systemui.surfaceeffects.ripple.RippleShader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RippleAnimation {
    public ValueAnimator animator;
    public RippleAnimationConfig config;
    public RippleShader rippleShader;

    public final void applyConfigToShader() {
        RippleShader rippleShader = this.rippleShader;
        RippleAnimationConfig rippleAnimationConfig = this.config;
        rippleShader.setFloatUniform("in_center", rippleAnimationConfig.centerX, rippleAnimationConfig.centerY);
        RippleShader.RippleSize rippleSize = rippleShader.rippleSize;
        rippleSize.setSizeAtProgresses(rippleSize.initialSize, new RippleShader.SizeAtProgress(1.0f, rippleAnimationConfig.maxWidth, rippleAnimationConfig.maxHeight));
        rippleShader.setPixelDensity(rippleAnimationConfig.pixelDensity);
        rippleShader.setColorUniform("in_color", ColorUtils.setAlphaComponent(rippleAnimationConfig.color, 100));
        rippleShader.setFloatUniform("in_sparkle_strength", 0.0f);
    }

    public static /* synthetic */ void getRippleShader$annotations() {
    }
}
