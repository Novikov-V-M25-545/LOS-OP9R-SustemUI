package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Resources;
import android.os.PowerManager;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.android.internal.logging.MetricsLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.emergency.EmergencyGestureModule$emergencyGestureIntentFactory$1;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.recents.ScreenPinningRequest;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.wm.shell.R;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CentralSurfacesCommandQueueCallbacks_Factory implements Provider {
    public static CentralSurfacesCommandQueueCallbacks newInstance(CentralSurfaces centralSurfaces, QuickSettingsController quickSettingsController, Context context, Resources resources, ScreenPinningRequest screenPinningRequest, ShadeController shadeController, CommandQueue commandQueue, PanelExpansionInteractor panelExpansionInteractor, Lazy lazy, ShadeHeaderController shadeHeaderController, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, MetricsLogger metricsLogger, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, HeadsUpManager headsUpManager, WakefulnessLifecycle wakefulnessLifecycle, DeviceProvisionedController deviceProvisionedController, StatusBarKeyguardViewManager statusBarKeyguardViewManager, AssistManager assistManager, DozeServiceHost dozeServiceHost, NotificationStackScrollLayoutController notificationStackScrollLayoutController, StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager, PowerManager powerManager, Optional optional, int i, Lazy lazy2, UserTracker userTracker, QSHostAdapter qSHostAdapter, ActivityStarter activityStarter, KeyguardInteractor keyguardInteractor, EmergencyGestureModule$emergencyGestureIntentFactory$1 emergencyGestureModule$emergencyGestureIntentFactory$1, QuickAccessWalletController quickAccessWalletController) {
        VibrationEffect vibrationEffectCreateWaveform;
        CentralSurfacesCommandQueueCallbacks centralSurfacesCommandQueueCallbacks = new CentralSurfacesCommandQueueCallbacks();
        centralSurfacesCommandQueueCallbacks.mCentralSurfaces = centralSurfaces;
        centralSurfacesCommandQueueCallbacks.mQsController = quickSettingsController;
        centralSurfacesCommandQueueCallbacks.mContext = context;
        centralSurfacesCommandQueueCallbacks.mScreenPinningRequest = screenPinningRequest;
        centralSurfacesCommandQueueCallbacks.mShadeController = shadeController;
        centralSurfacesCommandQueueCallbacks.mCommandQueue = commandQueue;
        centralSurfacesCommandQueueCallbacks.mPanelExpansionInteractor = panelExpansionInteractor;
        centralSurfacesCommandQueueCallbacks.mShadeInteractorLazy = lazy;
        centralSurfacesCommandQueueCallbacks.mShadeHeaderController = shadeHeaderController;
        centralSurfacesCommandQueueCallbacks.mRemoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
        centralSurfacesCommandQueueCallbacks.mMetricsLogger = metricsLogger;
        centralSurfacesCommandQueueCallbacks.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        centralSurfacesCommandQueueCallbacks.mKeyguardStateController = keyguardStateController;
        centralSurfacesCommandQueueCallbacks.mHeadsUpManager = headsUpManager;
        centralSurfacesCommandQueueCallbacks.mWakefulnessLifecycle = wakefulnessLifecycle;
        centralSurfacesCommandQueueCallbacks.mDeviceProvisionedController = deviceProvisionedController;
        centralSurfacesCommandQueueCallbacks.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        centralSurfacesCommandQueueCallbacks.mAssistManager = assistManager;
        centralSurfacesCommandQueueCallbacks.mDozeServiceHost = dozeServiceHost;
        centralSurfacesCommandQueueCallbacks.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        centralSurfacesCommandQueueCallbacks.mStatusBarHideIconsForBouncerManager = statusBarHideIconsForBouncerManager;
        centralSurfacesCommandQueueCallbacks.mPowerManager = powerManager;
        centralSurfacesCommandQueueCallbacks.mVibratorOptional = optional;
        centralSurfacesCommandQueueCallbacks.mDisplayId = i;
        centralSurfacesCommandQueueCallbacks.mCameraLauncherLazy = lazy2;
        centralSurfacesCommandQueueCallbacks.mUserTracker = userTracker;
        centralSurfacesCommandQueueCallbacks.mQSHost = qSHostAdapter;
        centralSurfacesCommandQueueCallbacks.mKeyguardInteractor = keyguardInteractor;
        centralSurfacesCommandQueueCallbacks.mVibrateOnOpening = resources.getBoolean(R.bool.config_vibrateOnIconAnimation);
        if (optional.isPresent() && ((Vibrator) optional.get()).areAllPrimitivesSupported(4, 1)) {
            vibrationEffectCreateWaveform = VibrationEffect.startComposition().addPrimitive(4).addPrimitive(1, 1.0f, 50).compose();
        } else if (optional.isPresent() && ((Vibrator) optional.get()).hasAmplitudeControl()) {
            vibrationEffectCreateWaveform = VibrationEffect.createWaveform(CentralSurfaces.CAMERA_LAUNCH_GESTURE_VIBRATION_TIMINGS, CentralSurfaces.CAMERA_LAUNCH_GESTURE_VIBRATION_AMPLITUDES, -1);
        } else {
            int[] intArray = resources.getIntArray(R.array.config_cameraLaunchGestureVibePattern);
            long[] jArr = new long[intArray.length];
            for (int i2 = 0; i2 < intArray.length; i2++) {
                jArr[i2] = intArray[i2];
            }
            vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, -1);
        }
        centralSurfacesCommandQueueCallbacks.mCameraLaunchGestureVibrationEffect = vibrationEffectCreateWaveform;
        centralSurfacesCommandQueueCallbacks.mActivityStarter = activityStarter;
        centralSurfacesCommandQueueCallbacks.mEmergencyGestureIntentFactory = emergencyGestureModule$emergencyGestureIntentFactory$1;
        centralSurfacesCommandQueueCallbacks.mWalletController = quickAccessWalletController;
        VarHandle.storeStoreFence();
        return centralSurfacesCommandQueueCallbacks;
    }
}
