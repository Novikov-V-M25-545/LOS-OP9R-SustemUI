package com.android.systemui.haptics.slider;

import android.os.VibrationAttributes;
import android.view.animation.AccelerateInterpolator;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.google.android.msdl.domain.MSDLPlayer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderHapticFeedbackProvider {
    public static final VibrationAttributes VIBRATION_ATTRIBUTES_PIPELINING = new VibrationAttributes.Builder().setUsage(18).setFlags(8).build();
    public final SystemClock clock;
    public final SliderHapticFeedbackConfig config;
    public float dragTextureLastProgress;
    public long dragTextureLastTime;
    public boolean hasVibratedAtLowerBookend;
    public boolean hasVibratedAtUpperBookend;
    public final MSDLPlayer msdlPlayer;
    public final AccelerateInterpolator positionAccelerateInterpolator;
    public final float thresholdUntilNextDragCallMillis;
    public final AccelerateInterpolator velocityAccelerateInterpolator;
    public final SliderDragVelocityProvider velocityProvider;

    public SliderHapticFeedbackProvider(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SliderDragVelocityProvider sliderDragVelocityProvider, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SystemClock systemClock) {
        this.msdlPlayer = mSDLPlayer;
        this.velocityProvider = sliderDragVelocityProvider;
        this.config = sliderHapticFeedbackConfig;
        this.clock = systemClock;
        this.velocityAccelerateInterpolator = new AccelerateInterpolator(sliderHapticFeedbackConfig.velocityInterpolatorFactor);
        this.positionAccelerateInterpolator = new AccelerateInterpolator(sliderHapticFeedbackConfig.progressInterpolatorFactor);
        ((SystemClockImpl) systemClock).getClass();
        this.dragTextureLastTime = android.os.SystemClock.elapsedRealtime();
        this.dragTextureLastProgress = -1.0f;
        this.thresholdUntilNextDragCallMillis = (vibratorHelper.mVibrator.getPrimitiveDurations(8)[0] * sliderHapticFeedbackConfig.numberOfLowTicks) + sliderHapticFeedbackConfig.deltaMillisForDragInterval;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onProgress(float r10) {
        /*
            r9 = this;
            com.android.systemui.haptics.slider.SliderDragVelocityProvider r0 = r9.velocityProvider
            float r0 = r0.getTrackedVelocity()
            float r0 = java.lang.Math.abs(r0)
            com.android.systemui.util.time.SystemClock r1 = r9.clock
            com.android.systemui.util.time.impl.SystemClockImpl r1 = (com.android.systemui.util.time.impl.SystemClockImpl) r1
            r1.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r3 = r9.dragTextureLastTime
            long r3 = r1 - r3
            float r3 = (float) r3
            float r4 = r9.thresholdUntilNextDragCallMillis
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L21
            goto L7b
        L21:
            float r3 = r9.dragTextureLastProgress
            float r3 = r10 - r3
            float r3 = java.lang.Math.abs(r3)
            com.android.systemui.haptics.slider.SliderHapticFeedbackConfig r4 = r9.config
            float r5 = r4.deltaProgressForDragThreshold
            float r4 = r4.sliderStepSize
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L34
            goto L7b
        L34:
            r3 = 0
            int r5 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r5 <= 0) goto L52
            int r6 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r6 > 0) goto L3e
            goto L7b
        L3e:
            float r6 = r10 / r4
            double r7 = (double) r6
            double r7 = java.lang.Math.rint(r7)
            float r7 = (float) r7
            float r6 = r6 - r7
            float r6 = java.lang.Math.abs(r6)
            r7 = 981668463(0x3a83126f, float:0.001)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 >= 0) goto L7b
        L52:
            float r0 = r9.scaleOnDragTexture(r0, r10)
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            com.google.android.msdl.domain.MSDLPlayer r4 = r9.msdlPlayer
            if (r3 != 0) goto L69
            com.google.android.msdl.domain.InteractionProperties$DynamicVibrationScale r3 = new com.google.android.msdl.domain.InteractionProperties$DynamicVibrationScale
            android.os.VibrationAttributes r5 = com.android.systemui.haptics.slider.SliderHapticFeedbackProvider.VIBRATION_ATTRIBUTES_PIPELINING
            r3.<init>(r0, r5)
            com.google.android.msdl.data.model.MSDLToken r0 = com.google.android.msdl.data.model.MSDLToken.DRAG_INDICATOR_CONTINUOUS
            r4.playToken(r0, r3)
            goto L77
        L69:
            if (r5 <= 0) goto L77
            com.google.android.msdl.domain.InteractionProperties$DynamicVibrationScale r3 = new com.google.android.msdl.domain.InteractionProperties$DynamicVibrationScale
            android.os.VibrationAttributes r5 = com.android.systemui.haptics.slider.SliderHapticFeedbackProvider.VIBRATION_ATTRIBUTES_PIPELINING
            r3.<init>(r0, r5)
            com.google.android.msdl.data.model.MSDLToken r0 = com.google.android.msdl.data.model.MSDLToken.DRAG_INDICATOR_DISCRETE
            r4.playToken(r0, r3)
        L77:
            r9.dragTextureLastTime = r1
            r9.dragTextureLastProgress = r10
        L7b:
            r10 = 0
            r9.hasVibratedAtUpperBookend = r10
            r9.hasVibratedAtLowerBookend = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.slider.SliderHapticFeedbackProvider.onProgress(float):void");
    }

    public final float scaleOnDragTexture(float f, float f2) {
        float interpolation = this.velocityAccelerateInterpolator.getInterpolation(Math.min(f / this.config.maxVelocityToScale, 1.0f));
        return (float) Math.pow((interpolation * r1.additionalVelocityMaxBump) + (this.positionAccelerateInterpolator.getInterpolation(f2) * (r1.progressBasedDragMaxScale - r1.progressBasedDragMinScale)) + r1.progressBasedDragMinScale, r1.exponent);
    }

    public final float scaleOnEdgeCollision(float f) {
        AccelerateInterpolator accelerateInterpolator = this.velocityAccelerateInterpolator;
        SliderHapticFeedbackConfig sliderHapticFeedbackConfig = this.config;
        float interpolation = accelerateInterpolator.getInterpolation(Math.min(f / sliderHapticFeedbackConfig.maxVelocityToScale, 1.0f));
        float f2 = sliderHapticFeedbackConfig.upperBookendScale;
        float f3 = sliderHapticFeedbackConfig.lowerBookendScale;
        return (float) Math.pow(AndroidFlingSpline$$ExternalSyntheticOutline0.m(f2, f3, interpolation, f3), sliderHapticFeedbackConfig.exponent);
    }
}
