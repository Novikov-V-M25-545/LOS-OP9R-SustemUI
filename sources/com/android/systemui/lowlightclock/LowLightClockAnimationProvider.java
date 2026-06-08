package com.android.systemui.lowlightclock;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import com.android.app.animation.Interpolators;
import com.android.dream.lowlight.util.TruncatedInterpolator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LowLightClockAnimationProvider {
    public long mAlphaAnimationDurationMillis;
    public long mAlphaAnimationInStartDelayMillis;
    public TruncatedInterpolator mTranslationOutInterpolator;
    public long mYTranslationAnimationInDurationMillis;
    public int mYTranslationAnimationInStartOffset;

    public final Animator provideAnimationOut(View... viewArr) {
        long j = this.mAlphaAnimationDurationMillis;
        AnimatorSet animatorSet = new AnimatorSet();
        for (View view : viewArr) {
            if (view != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
                objectAnimatorOfFloat.setDuration(j);
                objectAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, this.mYTranslationAnimationInStartOffset);
                objectAnimatorOfFloat2.setDuration(j);
                objectAnimatorOfFloat2.setInterpolator(this.mTranslationOutInterpolator);
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            }
        }
        return animatorSet;
    }
}
