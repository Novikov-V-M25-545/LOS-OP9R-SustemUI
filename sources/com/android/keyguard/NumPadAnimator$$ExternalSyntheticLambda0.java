package com.android.keyguard;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class NumPadAnimator$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NumPadAnimator f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        NumPadAnimator numPadAnimator = this.f$0;
        switch (i) {
            case 0:
                numPadAnimator.mBackground.setCornerRadius(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                numPadAnimator.mBackground.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                TextView textView = numPadAnimator.mDigitTextView;
                if (textView != null) {
                    textView.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
                Drawable drawable = numPadAnimator.mImageButton;
                if (drawable != null) {
                    drawable.setTint(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
                break;
            case 3:
                TextView textView2 = numPadAnimator.mDigitTextView;
                if (textView2 != null) {
                    textView2.setTextScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
            case 4:
                numPadAnimator.mBackground.setCornerRadius(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                numPadAnimator.mBackground.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 6:
                TextView textView3 = numPadAnimator.mDigitTextView;
                if (textView3 != null) {
                    textView3.setTextColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
                Drawable drawable2 = numPadAnimator.mImageButton;
                if (drawable2 != null) {
                    drawable2.setTint(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
                break;
            default:
                TextView textView4 = numPadAnimator.mDigitTextView;
                if (textView4 != null) {
                    textView4.setTextScaleX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                break;
        }
    }
}
