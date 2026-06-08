package com.android.systemui.customization.clocks;

import android.animation.ValueAnimator;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup$onViewAdded$1$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DigitTranslateAnimator$bounceAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DigitTranslateAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DigitTranslateAnimator digitTranslateAnimator = this.this$0;
        FlexClockViewGroup$onViewAdded$1$1 flexClockViewGroup$onViewAdded$1$1 = digitTranslateAnimator.updateCallback;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        long j = digitTranslateAnimator.baseTranslation;
        flexClockViewGroup$onViewAdded$1$1.invoke(VPointF.m2396boximpl(VPointF.m2427plusity_Jpo(j, VPointF.Companion.m2448times3VAJFok(animatedFraction, VPointF.m2422minusity_Jpo(digitTranslateAnimator.targetTranslation, j)))));
    }
}
