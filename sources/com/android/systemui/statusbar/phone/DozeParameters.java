package com.android.systemui.statusbar.phone;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.display.AmbientDisplayConfiguration;
import android.net.Uri;
import android.os.Handler;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.MathUtils;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.doze.AlwaysOnDisplayPolicy;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.minmode.MinModeManagerImpl;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DozeParameters implements TunerService.Tunable, com.android.systemui.plugins.statusbar.DozeParameters, Dumpable, ConfigurationController.ConfigurationListener, StatusBarStateController.StateListener, FoldAodAnimationController.FoldAodAnimationStatus {
    public AlwaysOnDisplayPolicy mAlwaysOnPolicy;
    public AmbientDisplayConfiguration mAmbientDisplayConfiguration;
    public BatteryController mBatteryController;
    public boolean mControlScreenOffAnimation;
    public boolean mDozeAlwaysOn;
    public DozeInteractor mDozeInteractor;
    public boolean mIsQuickPickupEnabled;
    KeyguardUpdateMonitorCallback mKeyguardVisibilityCallback;
    public boolean mKeyguardVisible;
    public Optional mMinModeManager;
    public PowerManager mPowerManager;
    public Resources mResources;
    public ScreenOffAnimationController mScreenOffAnimationController;
    public KeyguardTransitionInteractor mTransitionInteractor;
    public UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public UserTracker mUserTracker;
    public static final boolean FORCE_NO_BLANKING = SystemProperties.getBoolean("debug.force_no_blanking", false);
    public static final boolean FORCE_BLANKING = SystemProperties.getBoolean("debug.force_blanking", false);

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeParameters$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ DozeParameters this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            DozeParameters dozeParameters = this.this$0;
            dozeParameters.mKeyguardVisible = z;
            dozeParameters.updateControlScreenOff();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onShadeExpandedChanged(boolean z) {
            this.this$0.updateControlScreenOff();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserSwitchComplete(int i) {
            DozeParameters dozeParameters = this.this$0;
            dozeParameters.mIsQuickPickupEnabled = dozeParameters.mAmbientDisplayConfiguration.quickPickupSensorEnabled(((UserTrackerImpl) dozeParameters.mUserTracker).getUserId());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.DozeParameters$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ DozeParameters this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            this.this$0.dispatchAlwaysOnEvent();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SettingsObserver extends ContentObserver {
        public final Uri mAlwaysOnEnabled;
        public final Handler mHandler;
        public final Uri mPickupGesture;
        public final Uri mQuickPickupGesture;
        public final SecureSettings mSecureSettings;

        public SettingsObserver(Handler handler, SecureSettings secureSettings) {
            super(handler);
            this.mQuickPickupGesture = Settings.Secure.getUriFor("doze_quick_pickup_gesture");
            this.mPickupGesture = Settings.Secure.getUriFor("doze_pulse_on_pick_up");
            this.mAlwaysOnEnabled = Settings.Secure.getUriFor("doze_always_on");
            this.mHandler = handler;
            this.mSecureSettings = secureSettings;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            update(uri);
        }

        public final void update(Uri uri) {
            if (uri == null || this.mQuickPickupGesture.equals(uri) || this.mPickupGesture.equals(uri) || this.mAlwaysOnEnabled.equals(uri)) {
                DozeParameters dozeParameters = DozeParameters.this;
                dozeParameters.mIsQuickPickupEnabled = dozeParameters.mAmbientDisplayConfiguration.quickPickupSensorEnabled(((UserTrackerImpl) dozeParameters.mUserTracker).getUserId());
            }
        }
    }

    public final boolean canControlUnlockedScreenOff() {
        return getAlwaysOn() && !getDisplayNeedsBlanking();
    }

    public final void dispatchAlwaysOnEvent() {
        ScreenOffAnimationController screenOffAnimationController = this.mScreenOffAnimationController;
        boolean alwaysOn = getAlwaysOn();
        Iterator it = screenOffAnimationController.animations.iterator();
        while (it.hasNext()) {
            ((ScreenOffAnimation) it.next()).onAlwaysOnChanged(alwaysOn);
        }
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(getAlwaysOn(), this.mDozeInteractor.keyguardRepository._isAodAvailable, null);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("getAlwaysOn(): ");
        printWriter.println(getAlwaysOn());
        printWriter.print("getDisplayStateSupported(): ");
        printWriter.println(SystemProperties.getBoolean("doze.display.supported", this.mResources.getBoolean(R.bool.doze_display_state_supported)));
        printWriter.print("getPulseDuration(): ");
        printWriter.println(getInt(R.integer.doze_pulse_duration_out, "doze.pulse.duration.out") + getInt(R.integer.doze_pulse_duration_visible, "doze.pulse.duration.visible") + getInt(R.integer.doze_pulse_duration_in, "doze.pulse.duration.in"));
        printWriter.print("getPulseInDuration(): ");
        printWriter.println(getInt(R.integer.doze_pulse_duration_in, "doze.pulse.duration.in"));
        printWriter.print("getPulseInVisibleDuration(): ");
        printWriter.println(getInt(R.integer.doze_pulse_duration_visible, "doze.pulse.duration.visible"));
        printWriter.print("getPulseOutDuration(): ");
        printWriter.println(getInt(R.integer.doze_pulse_duration_out, "doze.pulse.duration.out"));
        printWriter.print("getPulseOnSigMotion(): ");
        printWriter.println(SystemProperties.getBoolean("doze.pulse.sigmotion", this.mResources.getBoolean(R.bool.doze_pulse_on_significant_motion)));
        printWriter.print("getVibrateOnSigMotion(): ");
        printWriter.println(SystemProperties.getBoolean("doze.vibrate.sigmotion", false));
        printWriter.print("getVibrateOnPickup(): ");
        printWriter.println(SystemProperties.getBoolean("doze.vibrate.pickup", false));
        printWriter.print("getProxCheckBeforePulse(): ");
        printWriter.println(SystemProperties.getBoolean("doze.pulse.proxcheck", this.mResources.getBoolean(R.bool.doze_proximity_check_before_pulse)));
        printWriter.print("getPickupVibrationThreshold(): ");
        printWriter.println(getInt(R.integer.doze_pickup_vibration_threshold, "doze.pickup.vibration.threshold"));
        printWriter.print("getSelectivelyRegisterSensorsUsingProx(): ");
        printWriter.println(SystemProperties.getBoolean("doze.prox.selectively_register", this.mResources.getBoolean(R.bool.doze_selectively_register_prox)));
        printWriter.print("isQuickPickupEnabled(): ");
        printWriter.println(this.mIsQuickPickupEnabled);
        printWriter.print("isMinModeActive(): ");
        isMinModeActive();
        printWriter.println(false);
    }

    public final boolean getAlwaysOn() {
        if (this.mDozeAlwaysOn && !((BatteryControllerImpl) this.mBatteryController).mAodPowerSave) {
            return true;
        }
        isMinModeActive();
        return false;
    }

    public final boolean getDisplayNeedsBlanking() {
        if (FORCE_BLANKING) {
            return true;
        }
        return !FORCE_NO_BLANKING && this.mResources.getBoolean(android.R.bool.config_dockBigOverlayWindows);
    }

    public final int getInt(int i, String str) {
        return MathUtils.constrain(SystemProperties.getInt(str, this.mResources.getInteger(i)), 0, 60000);
    }

    public final void isMinModeActive() {
        if (this.mMinModeManager.isPresent()) {
            ((MinModeManagerImpl) this.mMinModeManager.get()).getClass();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.unfold.FoldAodAnimationController.FoldAodAnimationStatus
    public final void onFoldToAodAnimationChanged() {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onStatePostChange() {
        updateControlScreenOff();
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        this.mDozeAlwaysOn = this.mAmbientDisplayConfiguration.alwaysOnEnabled(((UserTrackerImpl) this.mUserTracker).getUserId());
        if (str.equals("doze_always_on")) {
            updateControlScreenOff();
        }
        dispatchAlwaysOnEvent();
    }

    @Override // com.android.systemui.plugins.statusbar.DozeParameters
    public final boolean shouldControlScreenOff() {
        return this.mControlScreenOffAnimation;
    }

    public final boolean shouldShowLightRevealScrim() {
        List list = this.mScreenOffAnimationController.animations;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).shouldPlayAnimation()) {
                return true;
            }
        }
        return false;
    }

    public final void updateControlScreenOff() {
        if (getDisplayNeedsBlanking()) {
            return;
        }
        boolean z = getAlwaysOn() && (this.mKeyguardVisible || this.mUnlockedScreenOffAnimationController.shouldPlayUnlockedScreenOffAnimation());
        if (this.mControlScreenOffAnimation == z) {
            return;
        }
        this.mControlScreenOffAnimation = z;
        this.mPowerManager.setDozeAfterScreenOff(!z);
    }
}
