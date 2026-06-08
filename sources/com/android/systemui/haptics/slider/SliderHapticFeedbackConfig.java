package com.android.systemui.haptics.slider;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderHapticFeedbackConfig {
    public final float additionalVelocityMaxBump;
    public final float deltaMillisForDragInterval;
    public final float deltaProgressForDragThreshold;
    public final float exponent;
    public final SliderHapticFeedbackFilter filter;
    public final float lowerBookendScale;
    public final float maxVelocityToScale;
    public final int numberOfLowTicks;
    public final float progressBasedDragMaxScale;
    public final float progressBasedDragMinScale;
    public final float progressInterpolatorFactor;
    public final float sliderStepSize;
    public final float upperBookendScale;
    public final int velocityAxis;
    public final float velocityInterpolatorFactor;

    public SliderHapticFeedbackConfig(float f, float f2, float f3, float f4, int i, float f5, float f6, float f7, SliderHapticFeedbackFilter sliderHapticFeedbackFilter, int i2) {
        f = (i2 & 4) != 0 ? 0.0f : f;
        f2 = (i2 & 8) != 0 ? 0.2f : f2;
        f3 = (i2 & 16) != 0 ? 0.15f : f3;
        f4 = (i2 & 64) != 0 ? 0.015f : f4;
        i = (i2 & 128) != 0 ? 5 : i;
        f5 = (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? 2000.0f : f5;
        f6 = (i2 & LineageHardwareManager.FEATURE_TOUCH_HOVERING) != 0 ? 0.05f : f6;
        f7 = (i2 & LineageHardwareManager.FEATURE_DISPLAY_MODES) != 0 ? 0.0f : f7;
        sliderHapticFeedbackFilter = (i2 & LineageHardwareManager.FEATURE_READING_ENHANCEMENT) != 0 ? new SliderHapticFeedbackFilter(3, false) : sliderHapticFeedbackFilter;
        this.velocityInterpolatorFactor = 1.0f;
        this.progressInterpolatorFactor = 1.0f;
        this.progressBasedDragMinScale = f;
        this.progressBasedDragMaxScale = f2;
        this.additionalVelocityMaxBump = f3;
        this.deltaMillisForDragInterval = 0.0f;
        this.deltaProgressForDragThreshold = f4;
        this.numberOfLowTicks = i;
        this.maxVelocityToScale = f5;
        this.velocityAxis = 0;
        this.upperBookendScale = 1.0f;
        this.lowerBookendScale = f6;
        this.exponent = 1.1235955f;
        this.sliderStepSize = f7;
        this.filter = sliderHapticFeedbackFilter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SliderHapticFeedbackConfig)) {
            return false;
        }
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig = (SliderHapticFeedbackConfig) obj;
        return Float.compare(this.velocityInterpolatorFactor, sliderHapticFeedbackConfig.velocityInterpolatorFactor) == 0 && Float.compare(this.progressInterpolatorFactor, sliderHapticFeedbackConfig.progressInterpolatorFactor) == 0 && Float.compare(this.progressBasedDragMinScale, sliderHapticFeedbackConfig.progressBasedDragMinScale) == 0 && Float.compare(this.progressBasedDragMaxScale, sliderHapticFeedbackConfig.progressBasedDragMaxScale) == 0 && Float.compare(this.additionalVelocityMaxBump, sliderHapticFeedbackConfig.additionalVelocityMaxBump) == 0 && Float.compare(this.deltaMillisForDragInterval, sliderHapticFeedbackConfig.deltaMillisForDragInterval) == 0 && Float.compare(this.deltaProgressForDragThreshold, sliderHapticFeedbackConfig.deltaProgressForDragThreshold) == 0 && this.numberOfLowTicks == sliderHapticFeedbackConfig.numberOfLowTicks && Float.compare(this.maxVelocityToScale, sliderHapticFeedbackConfig.maxVelocityToScale) == 0 && this.velocityAxis == sliderHapticFeedbackConfig.velocityAxis && Float.compare(this.upperBookendScale, sliderHapticFeedbackConfig.upperBookendScale) == 0 && Float.compare(this.lowerBookendScale, sliderHapticFeedbackConfig.lowerBookendScale) == 0 && Float.compare(this.exponent, sliderHapticFeedbackConfig.exponent) == 0 && Float.compare(this.sliderStepSize, sliderHapticFeedbackConfig.sliderStepSize) == 0 && Intrinsics.areEqual(this.filter, sliderHapticFeedbackConfig.filter);
    }

    public final int hashCode() {
        return this.filter.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.velocityAxis, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.numberOfLowTicks, FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.velocityInterpolatorFactor) * 31, this.progressInterpolatorFactor, 31), this.progressBasedDragMinScale, 31), this.progressBasedDragMaxScale, 31), this.additionalVelocityMaxBump, 31), this.deltaMillisForDragInterval, 31), this.deltaProgressForDragThreshold, 31), 31), this.maxVelocityToScale, 31), 31), this.upperBookendScale, 31), this.lowerBookendScale, 31), this.exponent, 31), this.sliderStepSize, 31);
    }

    public final String toString() {
        StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("SliderHapticFeedbackConfig(velocityInterpolatorFactor=", this.velocityInterpolatorFactor, ", progressInterpolatorFactor=", this.progressInterpolatorFactor, ", progressBasedDragMinScale=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, this.progressBasedDragMinScale, ", progressBasedDragMaxScale=", this.progressBasedDragMaxScale, ", additionalVelocityMaxBump=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, this.additionalVelocityMaxBump, ", deltaMillisForDragInterval=", this.deltaMillisForDragInterval, ", deltaProgressForDragThreshold=");
        sbM.append(this.deltaProgressForDragThreshold);
        sbM.append(", numberOfLowTicks=");
        sbM.append(this.numberOfLowTicks);
        sbM.append(", maxVelocityToScale=");
        sbM.append(this.maxVelocityToScale);
        sbM.append(", velocityAxis=");
        sbM.append(this.velocityAxis);
        sbM.append(", upperBookendScale=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, this.upperBookendScale, ", lowerBookendScale=", this.lowerBookendScale, ", exponent=");
        CubicBezierEasing$$ExternalSyntheticOutline0.m(sbM, this.exponent, ", sliderStepSize=", this.sliderStepSize, ", filter=");
        sbM.append(this.filter);
        sbM.append(")");
        return sbM.toString();
    }
}
