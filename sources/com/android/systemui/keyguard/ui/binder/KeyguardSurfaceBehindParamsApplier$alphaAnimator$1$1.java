package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.animatedAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.applyToSurfaceBehind();
    }
}
