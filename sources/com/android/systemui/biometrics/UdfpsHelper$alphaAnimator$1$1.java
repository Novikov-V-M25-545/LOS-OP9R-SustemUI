package com.android.systemui.biometrics;

import android.animation.ValueAnimator;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsHelper$alphaAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ UdfpsHelper this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        this.this$0.dimLayoutParams.alpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        try {
            UdfpsHelper udfpsHelper = this.this$0;
            udfpsHelper.windowManager.updateViewLayout(udfpsHelper.view, udfpsHelper.dimLayoutParams);
        } catch (IllegalArgumentException e) {
            Log.e("UdfpsHelper", "View not attached to WindowManager", e);
        }
    }
}
