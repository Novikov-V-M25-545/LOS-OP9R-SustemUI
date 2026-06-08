package com.android.systemui.settings.brightness;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.haptics.slider.HapticSlider$SeekBar;
import com.android.systemui.haptics.slider.HapticSliderPlugin;
import com.android.systemui.haptics.slider.HapticSliderViewBinder;
import com.android.systemui.haptics.slider.SeekableSliderTrackerConfig;
import com.android.systemui.haptics.slider.SliderHapticFeedbackConfig;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.BrightnessMirrorController;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessSliderController extends ViewController implements ToggleSlider {
    public ActivityStarter mActivityStarter;
    public HapticSliderPlugin mBrightnessSliderHapticPlugin;
    public BrightnessWarningToast mBrightnessWarningToast;
    public FalsingManager mFalsingManager;
    public BrightnessController mListener;
    public ToggleSlider mMirror;
    public BrightnessMirrorController mMirrorController;
    public AnonymousClass1 mOnInterceptListener;
    public AnonymousClass2 mSeekListener;
    public boolean mTracking;
    public UiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessSliderController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Gefingerpoken {
        public /* synthetic */ BrightnessSliderController this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mBrightnessSliderHapticPlugin.onTouchEvent(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            brightnessSliderController.mFalsingManager.isFalseTouch(10);
            return false;
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessSliderController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements SeekBar.OnSeekBarChangeListener {
        public /* synthetic */ BrightnessSliderController this$0;

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            BrightnessController brightnessController = brightnessSliderController.mListener;
            if (brightnessController != null) {
                brightnessController.onChanged(i, brightnessSliderController.mTracking, false);
                if (z) {
                    brightnessSliderController.mBrightnessSliderHapticPlugin.onProgressChanged(i, true);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mTracking = true;
            brightnessSliderController.mUiEventLogger.log(BrightnessSliderEvent.BRIGHTNESS_SLIDER_STARTED_TRACKING_TOUCH);
            BrightnessSliderController brightnessSliderController2 = this.this$0;
            BrightnessController brightnessController = brightnessSliderController2.mListener;
            if (brightnessController != null) {
                brightnessController.onChanged(((BrightnessSliderView) brightnessSliderController2.mView).mSlider.getProgress(), brightnessSliderController2.mTracking, false);
                HapticSliderPlugin hapticSliderPlugin = this.this$0.mBrightnessSliderHapticPlugin;
                if (hapticSliderPlugin.isTracking()) {
                    hapticSliderPlugin.sliderEventProducer.onStartTracking(true);
                }
            }
            BrightnessMirrorController brightnessMirrorController = this.this$0.mMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.mBrightnessMirror.setVisibility(0);
                brightnessMirrorController.mVisibilityCallback.accept(Boolean.TRUE);
                brightnessMirrorController.mNotificationPanel.setAlpha(0, true);
                brightnessMirrorController.mDepthController.setBrightnessMirrorVisible(true);
                BrightnessSliderController brightnessSliderController3 = this.this$0;
                BrightnessMirrorController brightnessMirrorController2 = brightnessSliderController3.mMirrorController;
                View view = brightnessSliderController3.mView;
                int[] iArr = brightnessMirrorController2.mInt2Cache;
                view.getLocationInWindow(iArr);
                int i = iArr[0];
                int i2 = iArr[1] - brightnessMirrorController2.mBrightnessMirrorBackgroundPadding;
                brightnessMirrorController2.mBrightnessMirror.setTranslationX(0.0f);
                brightnessMirrorController2.mBrightnessMirror.setTranslationY(0.0f);
                brightnessMirrorController2.mBrightnessMirror.getLocationInWindow(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                brightnessMirrorController2.mBrightnessMirror.setTranslationX((i - r4) - i3);
                brightnessMirrorController2.mBrightnessMirror.setTranslationY(i2 - i4);
                int measuredWidth = (brightnessMirrorController2.mBrightnessMirrorBackgroundPadding * 2) + view.getMeasuredWidth();
                if (measuredWidth != brightnessMirrorController2.mLastBrightnessSliderWidth) {
                    ViewGroup.LayoutParams layoutParams = brightnessMirrorController2.mBrightnessMirror.getLayoutParams();
                    layoutParams.width = measuredWidth;
                    brightnessMirrorController2.mBrightnessMirror.setLayoutParams(layoutParams);
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            BrightnessSliderController brightnessSliderController = this.this$0;
            brightnessSliderController.mTracking = false;
            brightnessSliderController.mUiEventLogger.log(BrightnessSliderEvent.BRIGHTNESS_SLIDER_STOPPED_TRACKING_TOUCH);
            BrightnessSliderController brightnessSliderController2 = this.this$0;
            BrightnessController brightnessController = brightnessSliderController2.mListener;
            if (brightnessController != null) {
                brightnessController.onChanged(((BrightnessSliderView) brightnessSliderController2.mView).mSlider.getProgress(), brightnessSliderController2.mTracking, true);
                HapticSliderPlugin hapticSliderPlugin = this.this$0.mBrightnessSliderHapticPlugin;
                if (hapticSliderPlugin.isTracking()) {
                    hapticSliderPlugin.sliderEventProducer.onStopTracking(true);
                }
            }
            BrightnessMirrorController brightnessMirrorController = this.this$0.mMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.mVisibilityCallback.accept(Boolean.FALSE);
                brightnessMirrorController.mNotificationPanel.setAlpha(255, true);
                brightnessMirrorController.mDepthController.setBrightnessMirrorVisible(false);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BrightnessSliderControllerFactory implements Factory {
        public ActivityStarter mActivityStarter;
        public BrightnessWarningToast mBrightnessWarningToast;
        public FalsingManager mFalsingManager;
        public MSDLPlayer mMSDLPlayer;
        public SystemClock mSystemClock;
        public UiEventLogger mUiEventLogger;
        public VibratorHelper mVibratorHelper;

        public final BrightnessSliderController create(Context context, ViewGroup viewGroup) {
            BrightnessSliderView brightnessSliderView = (BrightnessSliderView) LayoutInflater.from(context).inflate(R.layout.quick_settings_brightness_dialog, viewGroup, false);
            HapticSliderPlugin hapticSliderPlugin = new HapticSliderPlugin(this.mVibratorHelper, this.mMSDLPlayer, this.mSystemClock, new HapticSlider$SeekBar((SeekBar) brightnessSliderView.requireViewById(R.id.slider)), new SliderHapticFeedbackConfig(0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0.0f, null, 32767), new SeekableSliderTrackerConfig(15, 0.0f, 0.0f));
            HapticSliderViewBinder.bind(viewGroup, hapticSliderPlugin);
            FalsingManager falsingManager = this.mFalsingManager;
            UiEventLogger uiEventLogger = this.mUiEventLogger;
            ActivityStarter activityStarter = this.mActivityStarter;
            BrightnessWarningToast brightnessWarningToast = this.mBrightnessWarningToast;
            BrightnessSliderController brightnessSliderController = new BrightnessSliderController(brightnessSliderView);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = brightnessSliderController;
            VarHandle.storeStoreFence();
            brightnessSliderController.mOnInterceptListener = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = brightnessSliderController;
            VarHandle.storeStoreFence();
            brightnessSliderController.mSeekListener = anonymousClass2;
            brightnessSliderController.mFalsingManager = falsingManager;
            brightnessSliderController.mUiEventLogger = uiEventLogger;
            brightnessSliderController.mBrightnessSliderHapticPlugin = hapticSliderPlugin;
            brightnessSliderController.mActivityStarter = activityStarter;
            brightnessSliderController.mBrightnessWarningToast = brightnessWarningToast;
            VarHandle.storeStoreFence();
            return brightnessSliderController;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
    }

    public final boolean mirrorTouchEvent(MotionEvent motionEvent) {
        if (this.mMirror == null) {
            return ((BrightnessSliderView) this.mView).dispatchTouchEvent(motionEvent);
        }
        MotionEvent motionEventCopy = motionEvent.copy();
        ToggleSlider toggleSlider = this.mMirror;
        boolean zMirrorTouchEvent = toggleSlider != null ? ((BrightnessSliderController) toggleSlider).mirrorTouchEvent(motionEventCopy) : false;
        motionEventCopy.recycle();
        return zMirrorTouchEvent;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        BrightnessSliderView brightnessSliderView = (BrightnessSliderView) this.mView;
        brightnessSliderView.mSlider.setOnSeekBarChangeListener(this.mSeekListener);
        BrightnessSliderView brightnessSliderView2 = (BrightnessSliderView) this.mView;
        brightnessSliderView2.mOnInterceptListener = this.mOnInterceptListener;
        if (this.mMirror != null) {
            BrightnessSliderController$$ExternalSyntheticLambda0 brightnessSliderController$$ExternalSyntheticLambda0 = new BrightnessSliderController$$ExternalSyntheticLambda0();
            brightnessSliderController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            brightnessSliderView2.mListener = brightnessSliderController$$ExternalSyntheticLambda0;
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ((BrightnessSliderView) this.mView).mSlider.setOnSeekBarChangeListener(null);
        BrightnessSliderView brightnessSliderView = (BrightnessSliderView) this.mView;
        brightnessSliderView.mListener = null;
        brightnessSliderView.mOnInterceptListener = null;
    }

    public final void setMax(int i) {
        ((BrightnessSliderView) this.mView).mSlider.setMax(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            ((BrightnessSliderController) toggleSlider).setMax(i);
        }
    }

    public final void setMirror(ToggleSlider toggleSlider) {
        this.mMirror = toggleSlider;
        if (toggleSlider == null) {
            ((BrightnessSliderView) this.mView).mListener = null;
            return;
        }
        ((BrightnessSliderController) toggleSlider).setMax(((BrightnessSliderView) this.mView).mSlider.getMax());
        ((BrightnessSliderController) this.mMirror).setValue(((BrightnessSliderView) this.mView).mSlider.getProgress());
        BrightnessSliderView brightnessSliderView = (BrightnessSliderView) this.mView;
        BrightnessSliderController$$ExternalSyntheticLambda0 brightnessSliderController$$ExternalSyntheticLambda0 = new BrightnessSliderController$$ExternalSyntheticLambda0();
        brightnessSliderController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        brightnessSliderView.mListener = brightnessSliderController$$ExternalSyntheticLambda0;
    }

    public final void setValue(int i) {
        ((BrightnessSliderView) this.mView).mSlider.setProgress(i);
        ToggleSlider toggleSlider = this.mMirror;
        if (toggleSlider != null) {
            ((BrightnessSliderController) toggleSlider).setValue(i);
        }
    }
}
