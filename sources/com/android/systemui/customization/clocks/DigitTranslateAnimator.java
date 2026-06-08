package com.android.systemui.customization.clocks;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup$animateCharge$2$1$1;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup$onViewAdded$1$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitTranslateAnimator {
    public long baseTranslation;
    public ValueAnimator bounceAnimator;
    public long currentTranslation;
    public long targetTranslation;
    public FlexClockViewGroup$onViewAdded$1$1 updateCallback;

    /* JADX INFO: renamed from: animatePosition-u3Bl9h0$default, reason: not valid java name */
    public static void m964animatePositionu3Bl9h0$default(final DigitTranslateAnimator digitTranslateAnimator, boolean z, long j, TimeInterpolator timeInterpolator, long j2, final FlexClockViewGroup$animateCharge$2$1$1 flexClockViewGroup$animateCharge$2$1$1, int i) {
        if ((i & 32) != 0) {
            flexClockViewGroup$animateCharge$2$1$1 = null;
        }
        digitTranslateAnimator.targetTranslation = j2;
        if (!z) {
            digitTranslateAnimator.currentTranslation = j2;
            digitTranslateAnimator.baseTranslation = j2;
            digitTranslateAnimator.updateCallback.invoke(VPointF.m2396boximpl(j2));
            return;
        }
        digitTranslateAnimator.bounceAnimator.cancel();
        digitTranslateAnimator.bounceAnimator.setStartDelay(0L);
        digitTranslateAnimator.bounceAnimator.setDuration(j);
        if (timeInterpolator != null) {
            digitTranslateAnimator.bounceAnimator.setInterpolator(timeInterpolator);
        }
        if (flexClockViewGroup$animateCharge$2$1$1 != null) {
            digitTranslateAnimator.bounceAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.customization.clocks.DigitTranslateAnimator$animatePosition$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    digitTranslateAnimator.bounceAnimator.removeListener(this);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    flexClockViewGroup$animateCharge$2$1$1.run();
                    digitTranslateAnimator.bounceAnimator.removeListener(this);
                }
            });
        }
        digitTranslateAnimator.bounceAnimator.start();
    }
}
