package com.android.systemui.animation;

import android.animation.ValueAnimator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextAnimator$buildAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TextAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.textInterpolator.progress = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.textInterpolator.linearProgress = valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration();
        TextAnimatorListener textAnimatorListener = this.this$0.listener;
        if (textAnimatorListener != null) {
            textAnimatorListener.onInvalidate();
        }
    }
}
