package com.android.systemui.haptics.slider;

import android.view.VelocityTracker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HapticSliderPlugin$dragVelocityProvider$1 implements SliderDragVelocityProvider {
    public /* synthetic */ SliderHapticFeedbackConfig $sliderHapticFeedbackConfig;
    public /* synthetic */ HapticSliderPlugin this$0;

    @Override // com.android.systemui.haptics.slider.SliderDragVelocityProvider
    public final float getTrackedVelocity() {
        HapticSliderPlugin hapticSliderPlugin = this.this$0;
        VelocityTracker velocityTracker = hapticSliderPlugin.velocityTracker;
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig = this.$sliderHapticFeedbackConfig;
        velocityTracker.computeCurrentVelocity(1000, sliderHapticFeedbackConfig.maxVelocityToScale);
        if (hapticSliderPlugin.velocityTracker.isAxisSupported(sliderHapticFeedbackConfig.velocityAxis)) {
            return hapticSliderPlugin.velocityTracker.getAxisVelocity(sliderHapticFeedbackConfig.velocityAxis);
        }
        return 0.0f;
    }
}
