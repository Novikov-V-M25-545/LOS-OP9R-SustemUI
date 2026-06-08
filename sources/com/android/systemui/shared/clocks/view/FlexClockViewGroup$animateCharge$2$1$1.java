package com.android.systemui.shared.clocks.view;

import android.view.animation.Interpolator;
import com.android.app.animation.Interpolators;
import com.android.systemui.customization.clocks.DigitTranslateAnimator;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroup$animateCharge$2$1$1 implements Runnable {
    public /* synthetic */ DigitTranslateAnimator $it;
    public /* synthetic */ FlexClockTextView $textView;
    public /* synthetic */ FlexClockViewGroup this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.this$0.isAnimationEnabled;
        Interpolator interpolator = Interpolators.EMPHASIZED;
        Interpolator interpolator2 = FlexClockViewGroup.STEP_INTERPOLATOR;
        int id = this.$textView.getId();
        FlexClockViewGroup flexClockViewGroup = this.this$0;
        DigitTranslateAnimator.m964animatePositionu3Bl9h0$default(this.$it, z, 300L, interpolator, FlexClockViewGroup.Companion.m2567updateDirectionalTargetTranslate3VAJFok(id, flexClockViewGroup.dozeFraction == 1.0f ? flexClockViewGroup.aodTranslate : flexClockViewGroup.lockscreenTranslate), null, 34);
    }
}
