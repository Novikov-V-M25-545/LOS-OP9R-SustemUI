package com.android.systemui.media.taptotransfer.receiver;

import android.animation.ValueAnimator;
import com.android.systemui.surfaceeffects.ripple.RippleShader;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReceiverChipRippleView$expandToFull$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ float $startingPercentage;
    public /* synthetic */ ReceiverChipRippleView this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        ReceiverChipRippleView receiverChipRippleView = this.this$0;
        int i = ReceiverChipRippleView.$r8$clinit;
        RippleShader rippleShader = receiverChipRippleView.rippleShader;
        if (rippleShader == null) {
            rippleShader = null;
        }
        float f = this.$startingPercentage;
        float f2 = 1;
        rippleShader.setRawProgress(((f2 - f) * fFloatValue) + f);
        RippleShader rippleShader2 = this.this$0.rippleShader;
        RippleShader rippleShader3 = rippleShader2 != null ? rippleShader2 : null;
        if (rippleShader2 == null) {
            rippleShader2 = null;
        }
        rippleShader3.setDistortionStrength(f2 - rippleShader2.rawProgress);
        RippleShader rippleShader4 = this.this$0.rippleShader;
        RippleShader rippleShader5 = rippleShader4 != null ? rippleShader4 : null;
        if (rippleShader4 == null) {
            rippleShader4 = null;
        }
        rippleShader5.setPixelDensity(f2 - rippleShader4.rawProgress);
        RippleShader rippleShader6 = this.this$0.rippleShader;
        (rippleShader6 != null ? rippleShader6 : null).setFloatUniform("in_time", currentPlayTime);
        this.this$0.invalidate();
    }
}
