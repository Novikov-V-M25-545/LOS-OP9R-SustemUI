package com.android.systemui.settings.brightness;

import android.animation.ValueAnimator;
import android.content.Context;
import android.database.ContentObserver;
import android.hardware.display.BrightnessInfo;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.service.vr.IVrManager;
import android.util.Log;
import android.util.MathUtils;
import com.android.internal.display.BrightnessSynchronizer;
import com.android.internal.logging.MetricsLogger;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.RestrictedLockUtilsInternal;
import com.android.settingslib.display.BrightnessUtils;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.settings.DisplayTrackerImpl$removeCallback$1$changed$1;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.settings.brightness.ui.BrightnessWarningToast;
import com.android.systemui.util.settings.SecureSettings;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BrightnessController {
    public static final Uri BRIGHTNESS_MODE_URI = Settings.System.getUriFor("screen_brightness_mode");
    public volatile boolean mAutomatic;
    public Handler mBackgroundHandler;
    public DisplayTracker.Callback mBrightnessListener;
    public float mBrightnessMax;
    public float mBrightnessMin;
    public BrightnessObserver mBrightnessObserver;
    public Context mContext;
    public ToggleSlider mControl;
    public boolean mControlValueInitialized;
    public int mDisplayId;
    public DisplayManager mDisplayManager;
    public DisplayTracker mDisplayTracker;
    public boolean mExternalChange;
    public AnonymousClass7 mHandlerCallback;
    public boolean mIsBrightnessOverriddenByWindow;
    public volatile boolean mIsVrModeEnabled;
    public boolean mListening;
    public LogBuffer mLogBuffer;
    public Executor mMainExecutor;
    public Handler mMainHandler;
    public SecureSettings mSecureSettings;
    public ValueAnimator mSliderAnimator;
    public AnonymousClass2 mStartListeningRunnable;
    public AnonymousClass2 mStopListeningRunnable;
    public boolean mTrackingTouch;
    public AnonymousClass2 mUpdateModeRunnable;
    public AnonymousClass2 mUpdateSliderRunnable;
    public UserTracker.Callback mUserChangedCallback;
    public UserTracker mUserTracker;
    public IVrManager mVrManager;
    public AnonymousClass6 mVrStateCallbacks;

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ BrightnessController this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayChanged() {
            BrightnessController brightnessController = this.this$0;
            brightnessController.mBackgroundHandler.post(brightnessController.mUpdateSliderRunnable);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BrightnessController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    BrightnessController brightnessController = this.this$0;
                    if (brightnessController.mListening) {
                        return;
                    }
                    brightnessController.mListening = true;
                    IVrManager iVrManager = brightnessController.mVrManager;
                    if (iVrManager != null) {
                        try {
                            iVrManager.registerListener(brightnessController.mVrStateCallbacks);
                            BrightnessController brightnessController2 = this.this$0;
                            brightnessController2.mIsVrModeEnabled = brightnessController2.mVrManager.getVrModeState();
                        } catch (RemoteException e) {
                            Log.e("CentralSurfaces.BrightnessController", "Failed to register VR mode state listener: ", e);
                        }
                        break;
                    }
                    BrightnessObserver brightnessObserver = this.this$0.mBrightnessObserver;
                    if (!brightnessObserver.mObserving) {
                        brightnessObserver.mObserving = true;
                        BrightnessController.this.mSecureSettings.registerContentObserverForUserAsync(BrightnessController.BRIGHTNESS_MODE_URI, brightnessObserver);
                    }
                    BrightnessController brightnessController3 = this.this$0;
                    DisplayTracker displayTracker = brightnessController3.mDisplayTracker;
                    DisplayTracker.Callback callback = brightnessController3.mBrightnessListener;
                    HandlerExecutor handlerExecutor = new HandlerExecutor(this.this$0.mMainHandler);
                    DisplayTrackerImpl displayTrackerImpl = (DisplayTrackerImpl) displayTracker;
                    synchronized (displayTrackerImpl.brightnessCallbacks) {
                        try {
                            if (displayTrackerImpl.brightnessCallbacks.isEmpty()) {
                                displayTrackerImpl.displayManager.registerDisplayListener(displayTrackerImpl.displayBrightnessChangedListener, displayTrackerImpl.backgroundHandler, 32L);
                            }
                            displayTrackerImpl.brightnessCallbacks.add(new DisplayTrackerImpl.DisplayTrackerDataItem(new WeakReference(callback), handlerExecutor));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    BrightnessController brightnessController4 = this.this$0;
                    ((UserTrackerImpl) brightnessController4.mUserTracker).addCallback(brightnessController4.mUserChangedCallback, brightnessController4.mMainExecutor);
                    this.this$0.mUpdateModeRunnable.run();
                    this.this$0.mUpdateSliderRunnable.run();
                    this.this$0.mMainHandler.sendEmptyMessage(2);
                    return;
                case 1:
                    int userId = ((UserTrackerImpl) this.this$0.mUserTracker).getUserId();
                    RestrictedLockUtils.EnforcedAdmin enforcedAdminCheckIfRestrictionEnforced = RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.this$0.mContext, "no_config_brightness", userId);
                    if (enforcedAdminCheckIfRestrictionEnforced == null && RestrictedLockUtilsInternal.hasBaseUserRestriction(this.this$0.mContext, "no_config_brightness", userId)) {
                        enforcedAdminCheckIfRestrictionEnforced = new RestrictedLockUtils.EnforcedAdmin();
                    }
                    BrightnessSliderController brightnessSliderController = (BrightnessSliderController) this.this$0.mControl;
                    if (enforcedAdminCheckIfRestrictionEnforced == null) {
                        ToggleSeekBar toggleSeekBar = ((BrightnessSliderView) brightnessSliderController.mView).mSlider;
                        toggleSeekBar.mAdminBlocker = null;
                        toggleSeekBar.setEnabled(true);
                        return;
                    }
                    BrightnessSliderView brightnessSliderView = (BrightnessSliderView) brightnessSliderController.mView;
                    BrightnessSliderController$$ExternalSyntheticLambda1 brightnessSliderController$$ExternalSyntheticLambda1 = new BrightnessSliderController$$ExternalSyntheticLambda1();
                    brightnessSliderController$$ExternalSyntheticLambda1.f$0 = brightnessSliderController;
                    brightnessSliderController$$ExternalSyntheticLambda1.f$1 = enforcedAdminCheckIfRestrictionEnforced;
                    VarHandle.storeStoreFence();
                    ToggleSeekBar toggleSeekBar2 = brightnessSliderView.mSlider;
                    toggleSeekBar2.mAdminBlocker = brightnessSliderController$$ExternalSyntheticLambda1;
                    toggleSeekBar2.setEnabled(false);
                    return;
                case 2:
                    BrightnessController brightnessController5 = this.this$0;
                    if (brightnessController5.mListening) {
                        brightnessController5.mListening = false;
                        IVrManager iVrManager2 = brightnessController5.mVrManager;
                        if (iVrManager2 != null) {
                            try {
                                iVrManager2.unregisterListener(brightnessController5.mVrStateCallbacks);
                            } catch (RemoteException e2) {
                                Log.e("CentralSurfaces.BrightnessController", "Failed to unregister VR mode state listener: ", e2);
                            }
                            break;
                        }
                        BrightnessObserver brightnessObserver2 = this.this$0.mBrightnessObserver;
                        BrightnessController.this.mSecureSettings.unregisterContentObserverAsync(brightnessObserver2);
                        brightnessObserver2.mObserving = false;
                        BrightnessController brightnessController6 = this.this$0;
                        DisplayTracker displayTracker2 = brightnessController6.mDisplayTracker;
                        DisplayTracker.Callback callback2 = brightnessController6.mBrightnessListener;
                        DisplayTrackerImpl displayTrackerImpl2 = (DisplayTrackerImpl) displayTracker2;
                        synchronized (displayTrackerImpl2.displayCallbacks) {
                            List list = displayTrackerImpl2.displayCallbacks;
                            DisplayTrackerImpl$removeCallback$1$changed$1 displayTrackerImpl$removeCallback$1$changed$1 = new DisplayTrackerImpl$removeCallback$1$changed$1(0);
                            displayTrackerImpl$removeCallback$1$changed$1.$callback = callback2;
                            VarHandle.storeStoreFence();
                            if (((ArrayList) list).removeIf(displayTrackerImpl$removeCallback$1$changed$1) && displayTrackerImpl2.displayCallbacks.isEmpty()) {
                                displayTrackerImpl2.displayManager.unregisterDisplayListener(displayTrackerImpl2.displayChangedListener);
                            }
                            break;
                        }
                        synchronized (displayTrackerImpl2.brightnessCallbacks) {
                            List list2 = displayTrackerImpl2.brightnessCallbacks;
                            DisplayTrackerImpl$removeCallback$1$changed$1 displayTrackerImpl$removeCallback$1$changed$12 = new DisplayTrackerImpl$removeCallback$1$changed$1(1);
                            displayTrackerImpl$removeCallback$1$changed$12.$callback = callback2;
                            VarHandle.storeStoreFence();
                            if (((ArrayList) list2).removeIf(displayTrackerImpl$removeCallback$1$changed$12) && displayTrackerImpl2.brightnessCallbacks.isEmpty()) {
                                displayTrackerImpl2.displayManager.unregisterDisplayListener(displayTrackerImpl2.displayBrightnessChangedListener);
                            }
                            break;
                        }
                        BrightnessController brightnessController7 = this.this$0;
                        ((UserTrackerImpl) brightnessController7.mUserTracker).removeCallback(brightnessController7.mUserChangedCallback);
                        this.this$0.mMainHandler.sendEmptyMessage(3);
                        return;
                    }
                    return;
                case 3:
                    int intForUser = Settings.System.getIntForUser(this.this$0.mContext.getContentResolver(), "screen_brightness_mode", 0, ((UserTrackerImpl) this.this$0.mUserTracker).getUserId());
                    this.this$0.mAutomatic = intForUser != 0;
                    return;
                default:
                    boolean z = this.this$0.mIsVrModeEnabled;
                    BrightnessInfo brightnessInfo = this.this$0.getBrightnessInfo();
                    if (brightnessInfo == null) {
                        return;
                    }
                    BrightnessController brightnessController8 = this.this$0;
                    brightnessController8.getClass();
                    brightnessController8.mBrightnessMax = brightnessInfo.brightnessMaximum;
                    brightnessController8.mBrightnessMin = brightnessInfo.brightnessMinimum;
                    brightnessController8.mIsBrightnessOverriddenByWindow = brightnessInfo.isBrightnessOverrideByWindow;
                    this.this$0.mMainHandler.obtainMessage(1, Float.floatToIntBits(brightnessInfo.brightness), z ? 1 : 0).sendToTarget();
                    return;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements Handler.Callback {
        public /* synthetic */ BrightnessController this$0;

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            BrightnessController brightnessController = this.this$0;
            brightnessController.mExternalChange = true;
            try {
                int i = message.what;
                if (i == 1) {
                    brightnessController.updateSlider(Float.intBitsToFloat(message.arg1));
                } else if (i == 2) {
                    ((BrightnessSliderController) brightnessController.mControl).mListener = brightnessController;
                } else if (i == 3) {
                    ((BrightnessSliderController) brightnessController.mControl).mListener = null;
                } else {
                    if (i != 4) {
                        brightnessController.mExternalChange = false;
                        return false;
                    }
                    boolean z = message.arg1 != 0;
                    if (brightnessController.mIsVrModeEnabled != z) {
                        brightnessController.mIsVrModeEnabled = z;
                        brightnessController.mBackgroundHandler.post(brightnessController.mUpdateSliderRunnable);
                    }
                }
                this.this$0.mExternalChange = false;
                return true;
            } catch (Throwable th) {
                this.this$0.mExternalChange = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessController$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements UserTracker.Callback {
        public /* synthetic */ BrightnessController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            BrightnessController brightnessController = this.this$0;
            Handler handler = brightnessController.mBackgroundHandler;
            handler.post(brightnessController.mUpdateModeRunnable);
            handler.post(brightnessController.mUpdateSliderRunnable);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.settings.brightness.BrightnessController$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 implements Runnable {
        public /* synthetic */ BrightnessController this$0;
        public /* synthetic */ float val$valFloat;

        @Override // java.lang.Runnable
        public final void run() {
            BrightnessController brightnessController = this.this$0;
            brightnessController.logBrightnessChange(this.val$valFloat, false, brightnessController.mDisplayId);
            BrightnessController brightnessController2 = this.this$0;
            brightnessController2.mDisplayManager.setBrightness(brightnessController2.mDisplayId, this.val$valFloat);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BrightnessObserver extends ContentObserver {
        public boolean mObserving;

        public BrightnessObserver(Handler handler) {
            super(handler);
            this.mObserving = false;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            if (z) {
                return;
            }
            if (BrightnessController.BRIGHTNESS_MODE_URI.equals(uri)) {
                BrightnessController brightnessController = BrightnessController.this;
                brightnessController.mBackgroundHandler.post(brightnessController.mUpdateModeRunnable);
                BrightnessController brightnessController2 = BrightnessController.this;
                brightnessController2.mBackgroundHandler.post(brightnessController2.mUpdateSliderRunnable);
                return;
            }
            BrightnessController brightnessController3 = BrightnessController.this;
            brightnessController3.mBackgroundHandler.post(brightnessController3.mUpdateModeRunnable);
            BrightnessController brightnessController4 = BrightnessController.this;
            brightnessController4.mBackgroundHandler.post(brightnessController4.mUpdateSliderRunnable);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        BrightnessController create(ToggleSlider toggleSlider);
    }

    public BrightnessInfo getBrightnessInfo() {
        return this.mContext.getDisplay().getBrightnessInfo();
    }

    public final void logBrightnessChange(float f, boolean z, int i) {
        LogBuffer logBuffer = this.mLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("CentralSurfaces.BrightnessController", LogLevel.DEBUG, new BrightnessController$$ExternalSyntheticLambda0(), null);
        ((LogMessageImpl) logMessageObtain).int1 = i;
        double d = f;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.double1 = d;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void onChanged(int i, boolean z, boolean z2) {
        boolean z3 = !this.mTrackingTouch && z;
        this.mTrackingTouch = z;
        if (z3 && this.mIsBrightnessOverriddenByWindow) {
            BrightnessSliderController brightnessSliderController = (BrightnessSliderController) this.mControl;
            BrightnessWarningToast brightnessWarningToast = brightnessSliderController.mBrightnessWarningToast;
            if (!brightnessWarningToast.isToastActive()) {
                brightnessWarningToast.show(((BrightnessSliderView) brightnessSliderController.mView).getContext());
            }
        }
        if (this.mExternalChange || this.mIsBrightnessOverriddenByWindow) {
            return;
        }
        ValueAnimator valueAnimator = this.mSliderAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i2 = this.mAutomatic ? 219 : 218;
        float f = this.mBrightnessMin;
        float f2 = this.mBrightnessMax;
        float fMin = MathUtils.min(BrightnessUtils.convertGammaToLinearFloat(i, f, f2), f2);
        if (z2) {
            MetricsLogger.action(this.mContext, i2, BrightnessSynchronizer.brightnessFloatToInt(fMin));
        }
        this.mDisplayManager.setTemporaryBrightness(this.mDisplayId, fMin);
        if (z3) {
            logBrightnessChange(fMin, true, this.mDisplayId);
        }
        if (z) {
            return;
        }
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        anonymousClass9.val$valFloat = fMin;
        VarHandle.storeStoreFence();
        AsyncTask.execute(anonymousClass9);
    }

    public final void updateSlider(float f) {
        float f2 = this.mBrightnessMin;
        float f3 = this.mBrightnessMax;
        ValueAnimator valueAnimator = this.mSliderAnimator;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.mSliderAnimator.cancel();
        }
        if (BrightnessSynchronizer.floatEquals(f, BrightnessUtils.convertGammaToLinearFloat(((BrightnessSliderView) ((BrightnessSliderController) this.mControl).mView).mSlider.getProgress(), f2, f3))) {
            return;
        }
        int iConvertLinearToGammaFloat = BrightnessUtils.convertLinearToGammaFloat(f, f2, f3);
        if (!this.mControlValueInitialized || !((BrightnessSliderView) ((BrightnessSliderController) this.mControl).mView).isVisibleToUser() || (!this.mAutomatic && !this.mTrackingTouch)) {
            ((BrightnessSliderController) this.mControl).setValue(iConvertLinearToGammaFloat);
            this.mControlValueInitialized = true;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((BrightnessSliderView) ((BrightnessSliderController) this.mControl).mView).mSlider.getProgress(), iConvertLinearToGammaFloat);
        this.mSliderAnimator = valueAnimatorOfInt;
        BrightnessController$$ExternalSyntheticLambda1 brightnessController$$ExternalSyntheticLambda1 = new BrightnessController$$ExternalSyntheticLambda1();
        brightnessController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(brightnessController$$ExternalSyntheticLambda1);
        this.mSliderAnimator.setDuration((Math.abs(((BrightnessSliderView) ((BrightnessSliderController) this.mControl).mView).mSlider.getProgress() - iConvertLinearToGammaFloat) * 3000) / 65535);
        this.mSliderAnimator.start();
    }
}
