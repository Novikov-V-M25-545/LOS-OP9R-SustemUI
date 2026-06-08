package com.android.systemui.statusbar.phone;

import android.content.res.Resources;
import android.hardware.display.AmbientDisplayConfiguration;
import android.net.Uri;
import android.os.Handler;
import android.os.PowerManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.doze.AlwaysOnDisplayPolicy;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.DozeInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.DozeParameters.SettingsObserver;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.util.settings.SecureSettings;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DozeParameters_Factory implements Provider {
    public static DozeParameters newInstance(Handler handler, Resources resources, AmbientDisplayConfiguration ambientDisplayConfiguration, AlwaysOnDisplayPolicy alwaysOnDisplayPolicy, PowerManager powerManager, BatteryController batteryController, TunerService tunerService, DumpManager dumpManager, ScreenOffAnimationController screenOffAnimationController, Optional optional, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, KeyguardUpdateMonitor keyguardUpdateMonitor, ConfigurationController configurationController, StatusBarStateController statusBarStateController, UserTracker userTracker, DozeInteractor dozeInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, SecureSettings secureSettings, Optional optional2) {
        DozeParameters dozeParameters = new DozeParameters();
        DozeParameters.AnonymousClass1 anonymousClass1 = new DozeParameters.AnonymousClass1();
        anonymousClass1.this$0 = dozeParameters;
        VarHandle.storeStoreFence();
        dozeParameters.mKeyguardVisibilityCallback = anonymousClass1;
        dozeParameters.mResources = resources;
        dozeParameters.mAmbientDisplayConfiguration = ambientDisplayConfiguration;
        dozeParameters.mAlwaysOnPolicy = alwaysOnDisplayPolicy;
        dozeParameters.mBatteryController = batteryController;
        dumpManager.registerDumpable("DozeParameters", dozeParameters);
        boolean displayNeedsBlanking = dozeParameters.getDisplayNeedsBlanking();
        dozeParameters.mControlScreenOffAnimation = !displayNeedsBlanking;
        dozeParameters.mPowerManager = powerManager;
        powerManager.setDozeAfterScreenOff(displayNeedsBlanking);
        dozeParameters.mScreenOffAnimationController = screenOffAnimationController;
        dozeParameters.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        dozeParameters.mUserTracker = userTracker;
        dozeParameters.mDozeInteractor = dozeInteractor;
        dozeParameters.mTransitionInteractor = keyguardTransitionInteractor;
        dozeParameters.mMinModeManager = optional2;
        keyguardUpdateMonitor.registerCallback(anonymousClass1);
        tunerService.addTunable(dozeParameters, "doze_always_on", "accessibility_display_inversion_enabled");
        configurationController.addCallback(dozeParameters);
        statusBarStateController.addCallback(dozeParameters);
        FoldAodAnimationController foldAodAnimationController = (FoldAodAnimationController) optional.map(new DozeParameters$$ExternalSyntheticLambda0()).orElse(null);
        if (foldAodAnimationController != null) {
            foldAodAnimationController.statusListeners.add(dozeParameters);
        }
        DozeParameters.SettingsObserver settingsObserver = dozeParameters.new SettingsObserver(handler, secureSettings);
        settingsObserver.mSecureSettings.registerContentObserverForUserAsync(settingsObserver.mQuickPickupGesture, settingsObserver);
        settingsObserver.mSecureSettings.registerContentObserverForUserAsync(settingsObserver.mPickupGesture, settingsObserver);
        SecureSettings secureSettings2 = settingsObserver.mSecureSettings;
        Uri uri = settingsObserver.mAlwaysOnEnabled;
        DozeParameters$SettingsObserver$$ExternalSyntheticLambda0 dozeParameters$SettingsObserver$$ExternalSyntheticLambda0 = new DozeParameters$SettingsObserver$$ExternalSyntheticLambda0(0);
        dozeParameters$SettingsObserver$$ExternalSyntheticLambda0.f$0 = settingsObserver;
        VarHandle.storeStoreFence();
        secureSettings2.registerContentObserverForUserAsync(uri, settingsObserver, -1, dozeParameters$SettingsObserver$$ExternalSyntheticLambda0);
        DozeParameters.AnonymousClass2 anonymousClass2 = new DozeParameters.AnonymousClass2();
        anonymousClass2.this$0 = dozeParameters;
        VarHandle.storeStoreFence();
        ((BatteryControllerImpl) batteryController).addCallback(anonymousClass2);
        VarHandle.storeStoreFence();
        return dozeParameters;
    }
}
