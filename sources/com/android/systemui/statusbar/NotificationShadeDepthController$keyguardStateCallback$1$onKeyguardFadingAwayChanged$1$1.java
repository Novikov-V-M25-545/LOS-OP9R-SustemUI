package com.android.systemui.statusbar;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        BlurUtils blurUtils = notificationShadeDepthController.blurUtils;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float fLerp = 0.0f;
        if (fFloatValue == 0.0f) {
            blurUtils.getClass();
        } else {
            fLerp = MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2, fFloatValue);
        }
        notificationShadeDepthController.setWakeAndUnlockBlurRadius(fLerp);
    }
}
