package com.android.systemui.haptics.slider;

import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.util.time.SystemClock;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HapticSliderPlugin {
    public final HapticSliderPlugin$dragVelocityProvider$1 dragVelocityProvider;
    public LifecycleCoroutineScopeImpl pluginScope;
    public final HapticSlider$SeekBar slider;
    public final SliderStateProducer sliderEventProducer;
    public final SliderHapticFeedbackProvider sliderHapticFeedbackProvider;
    public SliderStateTracker sliderTracker;
    public final SeekableSliderTrackerConfig sliderTrackerConfig;
    public final VelocityTracker velocityTracker = VelocityTracker.obtain();

    public HapticSliderPlugin(VibratorHelper vibratorHelper, MSDLPlayer mSDLPlayer, SystemClock systemClock, HapticSlider$SeekBar hapticSlider$SeekBar, SliderHapticFeedbackConfig sliderHapticFeedbackConfig, SeekableSliderTrackerConfig seekableSliderTrackerConfig) {
        this.slider = hapticSlider$SeekBar;
        this.sliderTrackerConfig = seekableSliderTrackerConfig;
        HapticSliderPlugin$dragVelocityProvider$1 hapticSliderPlugin$dragVelocityProvider$1 = new HapticSliderPlugin$dragVelocityProvider$1();
        hapticSliderPlugin$dragVelocityProvider$1.this$0 = this;
        hapticSliderPlugin$dragVelocityProvider$1.$sliderHapticFeedbackConfig = sliderHapticFeedbackConfig;
        VarHandle.storeStoreFence();
        this.dragVelocityProvider = hapticSliderPlugin$dragVelocityProvider$1;
        this.sliderEventProducer = new SliderStateProducer();
        this.sliderHapticFeedbackProvider = new SliderHapticFeedbackProvider(vibratorHelper, mSDLPlayer, hapticSliderPlugin$dragVelocityProvider$1, sliderHapticFeedbackConfig, systemClock);
    }

    public static float normalizeProgress(HapticSlider$SeekBar hapticSlider$SeekBar, int i) {
        if (hapticSlider$SeekBar.seekBar.getMax() == hapticSlider$SeekBar.seekBar.getMin()) {
            return 1.0f;
        }
        return (i - hapticSlider$SeekBar.seekBar.getMin()) / (hapticSlider$SeekBar.seekBar.getMax() - hapticSlider$SeekBar.seekBar.getMin());
    }

    public final boolean isTracking() {
        Job job;
        SliderStateTracker sliderStateTracker = this.sliderTracker;
        return (sliderStateTracker == null || (job = sliderStateTracker.job) == null || !job.isActive()) ? false : true;
    }

    public final void onProgressChanged(int i, boolean z) {
        SliderStateProducer sliderStateProducer = this.sliderEventProducer;
        if (isTracking()) {
            SliderStateTracker sliderStateTracker = this.sliderTracker;
            SliderState sliderState = sliderStateTracker != null ? sliderStateTracker.currentState : null;
            SliderState sliderState2 = SliderState.IDLE;
            HapticSlider$SeekBar hapticSlider$SeekBar = this.slider;
            if (sliderState != sliderState2 || z) {
                sliderStateProducer.onProgressChanged(normalizeProgress(hapticSlider$SeekBar, i), z);
                return;
            }
            float fNormalizeProgress = normalizeProgress(hapticSlider$SeekBar, i);
            StateFlowImpl stateFlowImpl = sliderStateProducer._currentEvent;
            SliderEvent sliderEvent = new SliderEvent(SliderEventType.NOTHING, fNormalizeProgress);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, sliderEvent);
            sliderStateProducer.onStartTracking(false);
        }
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
            this.velocityTracker.clear();
        } else if ((numValueOf != null && numValueOf.intValue() == 0) || (numValueOf != null && numValueOf.intValue() == 2)) {
            this.velocityTracker.addMovement(motionEvent);
        }
    }

    public static /* synthetic */ void isKeyUpTimerWaiting$annotations() {
    }
}
