package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToAodFoldTransitionInteractor$foldAnimator$1$startFoldToAodAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ToAodFoldTransitionInteractor this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardClockInteractor keyguardClockInteractor = this.this$0.keyguardClockInteractor;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        ClockController clockController = keyguardClockInteractor.clock$receiver.clock;
        if (clockController != null) {
            clockController.getSmallClock().getAnimations().fold(animatedFraction);
            clockController.getLargeClock().getAnimations().fold(animatedFraction);
        }
    }
}
