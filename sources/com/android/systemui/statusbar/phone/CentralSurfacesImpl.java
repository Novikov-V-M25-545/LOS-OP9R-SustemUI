package com.android.systemui.statusbar.phone;

import android.app.Fragment;
import android.app.IWallpaperManager;
import android.app.StatusBarManager;
import android.app.UiModeManager;
import android.app.WallpaperManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.devicestate.DeviceStateManager;
import android.metrics.LogMaker;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.telecom.TelecomManager;
import android.util.ArraySet;
import android.util.DisplayMetrics;
import android.util.EventLog;
import android.util.Log;
import android.view.Display;
import android.view.GestureDetector;
import android.view.ThreadedRenderer;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.widget.DateTimeView;
import android.widget.FrameLayout;
import android.window.DesktopExperienceFlags;
import android.window.WindowContext;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.RegisterStatusBarResult;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.InitController;
import com.android.systemui.Prefs;
import com.android.systemui.accessibility.floatingmenu.AccessibilityFloatingMenuController;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.biometrics.AuthRippleController;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.camera.CameraIntents$Companion;
import com.android.systemui.charging.WiredChargingRippleController;
import com.android.systemui.charging.WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1;
import com.android.systemui.charging.WiredChargingRippleController$registerCallbacks$configurationChangedListener$1;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeHost$Callback;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.doze.DozeLogger$$ExternalSyntheticLambda0;
import com.android.systemui.doze.DozeScreenState$$ExternalSyntheticLambda0;
import com.android.systemui.emergency.EmergencyGestureModule$emergencyGestureIntentFactory$1;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.fragments.ExtensionFragmentListener;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.OverlayPlugin;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginDependencyProvider;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.privacy.PrivacyType;
import com.android.systemui.qs.QSPanel;
import com.android.systemui.qs.QSPanelController;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.scrim.ScrimDrawable;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.settings.brightness.BrightnessSliderController;
import com.android.systemui.settings.brightness.data.repository.BrightnessMirrorShowingRepository;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.CameraLauncher;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl.SettingsObserver;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.NotificationShadeWindowViewController;
import com.android.systemui.shade.NotificationShadeWindowViewController$$ExternalSyntheticLambda6;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeExpansionStateManager;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.ShadeLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.ShadeSurface;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.core.StatusBarInitializerImpl;
import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.init.NotificationsController;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BrightnessMirrorController;
import com.android.systemui.statusbar.policy.BrightnessMirrorController$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.ExtensionControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import com.android.systemui.statusbar.policy.SensorPrivacyControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.unfold.FoldAodAnimationController;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.WallpaperController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.systemui.volume.VolumeDialogComponent;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.ArrayIterator;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CentralSurfacesImpl implements CoreStartable, CentralSurfaces {
    public static final UiEventLogger sUiEventLogger = new UiEventLoggerImpl();
    public final AccessibilityFloatingMenuController mAccessibilityFloatingMenuController;
    public final ActivityStarter mActivityStarter;
    public final ActivityTransitionAnimator mActivityTransitionAnimator;
    public final AnonymousClass4 mActivityTransitionAnimatorCallback;
    public final AnonymousClass20 mActivityTransitionAnimatorListener;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public View mAmbientIndicationContainer;
    public final Lazy mAssistManagerLazy;
    public final AutoHideController mAutoHideController;
    public IStatusBarService mBarService;
    public final BatteryController mBatteryController;
    public final AnonymousClass18 mBatteryStateChangeCallback;
    public BiometricUnlockController mBiometricUnlockController;
    public final Lazy mBiometricUnlockControllerLazy;
    public boolean mBouncerShowing;
    public BrightnessMirrorController mBrightnessMirrorController;
    public final BrightnessMirrorShowingRepository mBrightnessMirrorShowingRepository;
    public boolean mBrightnessMirrorVisible;
    public final BrightnessSliderController.BrightnessSliderControllerFactory mBrightnessSliderFactory;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass8 mBroadcastReceiver;
    public final Optional mBubblesOptional;
    public final Lazy mCameraLauncherLazy;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda4 mCheckBarModes;
    public boolean mCloseQsBeforeScreenOff;
    public final SysuiColorExtractor mColorExtractor;
    public final CommandQueue mCommandQueue;
    public CentralSurfacesCommandQueueCallbacks mCommandQueueCallbacks;
    public final Lazy mCommandQueueCallbacksLazy;
    public final CommunalInteractor mCommunalInteractor;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass16 mConfigurationListener;
    public final Context mContext;
    public final Point mCurrentDisplaySize;
    public final AnonymousClass21 mDemoModeCallback;
    public final DemoModeController mDemoModeController;
    public boolean mDeviceInteractive;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public final DeviceStateManager mDeviceStateManager;
    public boolean mDismissingShadeForActivityLaunch;
    public Display mDisplay;
    public int mDisplayId;
    public final DisplayMetrics mDisplayMetrics;
    public final DozeParameters mDozeParameters;
    public final DozeScrimController mDozeScrimController;
    DozeServiceHost mDozeServiceHost;
    public boolean mDozing;
    public final IDreamManager mDreamManager;
    public final EmergencyGestureModule$emergencyGestureIntentFactory$1 mEmergencyGestureIntentFactory;
    public final ExtensionControllerImpl mExtensionController;
    public final AnonymousClass13 mFalsingBeliefListener;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final FeatureFlags mFeatureFlags;
    public final FragmentService mFragmentService;
    public PowerManager.WakeLock mGestureWakeLock;
    public final GlanceableHubContainerController mGlanceableHubContainerController;
    public final NotificationGutsManager mGutsManager;
    public final HeadsUpManager mHeadsUpManager;
    public final PhoneStatusBarPolicy mIconPolicy;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda1 mIdleOnCommunalConsumer;
    public final InitController mInitController;
    public int mInteractingWindows;
    public boolean mIsIdleOnCommunal;
    public boolean mIsLaunchingActivityOverLockscreen;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardIndicationController mKeyguardIndicationController;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass1 mKeyguardStateControllerCallback;
    public final KeyguardUnlockAnimationController mKeyguardUnlockAnimationController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardViewMediator mKeyguardViewMediator;
    public final KeyguardViewMediator.AnonymousClass5 mKeyguardViewMediatorCallback;
    public int mLastCameraLaunchSource;
    public int mLastLoggedStateFingerprint;
    public boolean mLaunchCameraOnFinishedGoingToSleep;
    public boolean mLaunchCameraWhenFinishedWaking;
    public boolean mLaunchEmergencyActionOnFinishedGoingToSleep;
    public boolean mLaunchEmergencyActionWhenFinishedWaking;
    public StatusBarKeyguardViewManager.AnonymousClass6 mLaunchTransitionCancelRunnable;
    public StatusBarKeyguardViewManager.AnonymousClass6 mLaunchTransitionEndRunnable;
    public boolean mLaunchWalletOnFinishedGoingToSleep;
    public boolean mLaunchWalletWhenFinishedWaking;
    public final LifecycleRegistry mLifecycle;
    public final LightBarControllerImpl mLightBarController;
    public final LightRevealScrim mLightRevealScrim;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final DelayableExecutor mMainExecutor;
    public final NotificationMediaManager mMediaManager;
    public final MessageRouterImpl mMessageRouter;
    public final MetricsLogger mMetricsLogger;
    public final NavigationBarControllerImpl mNavigationBarController;
    public boolean mNoAnimationOnNextBarModeChange;
    public final Lazy mNoteTaskControllerLazy;
    public final NotificationStackScrollLayoutController.NotificationListContainerImpl mNotifListContainer;
    public final Lazy mNotificationActivityStarterLazy;
    public final NotificationLaunchAnimatorControllerProvider mNotificationAnimationProvider;
    public final Lazy mNotificationShadeDepthControllerLazy;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final Lazy mNotificationShadeWindowViewControllerLazy;
    public final NotificationsController mNotificationsController;
    public final CentralSurfacesImpl$$ExternalSyntheticLambda3 mOnColorsChangedListener;
    public PhoneStatusBarViewController mPhoneStatusBarViewController;
    public final PluginDependencyProvider mPluginDependencyProvider;
    public final PluginManager mPluginManager;
    public final PowerInteractor mPowerInteractor;
    public final PowerManager mPowerManager;
    public final Lazy mPresenterLazy;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public QSPanelController mQSPanelController;
    public final QuickSettingsController mQsController;
    public final Object mQueueLock;
    public final NotificationRemoteInputManager mRemoteInputManager;
    public View mReportRejectedTouch;
    public final ScreenLifecycle mScreenLifecycle;
    public final AnonymousClass10 mScreenObserver;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final ScrimController mScrimController;
    public final ShadeController mShadeController;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeLogger mShadeLogger;
    public final ShadeSurface mShadeSurface;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public boolean mShouldDelayLockscreenTransitionFromAod;
    public final NotificationStackScrollLayout mStackScroller;
    public final NotificationStackScrollLayoutController mStackScrollerController;
    public final Optional mStartingSurfaceOptional;
    public int mState;
    public final AnonymousClass17 mStateListener;
    public final StatusBarHideIconsForBouncerManager mStatusBarHideIconsForBouncerManager;
    public final StatusBarInitializer mStatusBarInitializer;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarModeRepositoryStore mStatusBarModeRepository;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public LogMaker mStatusBarStateLog;
    public PhoneStatusBarTransitions mStatusBarTransitions;
    public final StatusBarWindowControllerStore mStatusBarWindowControllerStore;
    public int mStatusBarWindowState;
    public final TopUiController mTopUiController;
    public float mTransitionToFullShadeProgress = 0.0f;
    public final Executor mUiBgExecutor;
    public UiModeManager mUiModeManager;
    public final AnonymousClass4 mUnlockScrimCallback;
    public final KeyguardUpdateMonitorCallback mUpdateCallback;
    public final UserInfoControllerImpl mUserInfoControllerImpl;
    protected boolean mUserSetup;
    public final AnonymousClass15 mUserSetupObserver;
    public final UserTracker mUserTracker;
    public final VolumeDialogComponent mVolumeComponent;
    public final NotificationWakeUpCoordinator mWakeUpCoordinator;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    final WakefulnessLifecycle.Observer mWakefulnessObserver;
    public final QuickAccessWalletController mWalletController;
    public final WallpaperController mWallpaperController;
    public final WallpaperManager mWallpaperManager;
    public boolean mWallpaperSupported;
    public final WindowManager mWindowManager;
    public final WindowManagerProvider mWindowManagerProvider;
    public final WindowRootViewVisibilityInteractor mWindowRootViewVisibilityInteractor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            boolean z = ((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mOccluded;
            StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = centralSurfacesImpl.mStatusBarHideIconsForBouncerManager;
            statusBarHideIconsForBouncerManager.isOccluded = z;
            statusBarHideIconsForBouncerManager.updateHideIconsForBouncer(false);
            ScrimController scrimController = centralSurfacesImpl.mScrimController;
            if (scrimController.mKeyguardOccluded == z) {
                return;
            }
            scrimController.mKeyguardOccluded = z;
            scrimController.updateScrims();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 implements ScreenLifecycle.Observer {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOff() {
            Trace.beginSection("CentralSurfaces#onScreenTurnedOff");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mFalsingCollector.onScreenOff();
            centralSurfacesImpl.mScrimController.mScreenOn = false;
            if (centralSurfacesImpl.mCloseQsBeforeScreenOff) {
                centralSurfacesImpl.mQsController.closeQs();
                centralSurfacesImpl.mCloseQsBeforeScreenOff = false;
            }
            centralSurfacesImpl.updateIsKeyguard(false);
            Trace.endSection();
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurnedOn() {
            ScrimController scrimController = this.this$0.mScrimController;
            scrimController.mScreenOn = true;
            if (scrimController.mHandler.hasCallbacks(scrimController.mBlankingTransitionRunnable)) {
                ScrimController.debugLog$1("Shorter blanking because screen turned on. All good.");
                scrimController.mHandler.removeCallbacks(scrimController.mBlankingTransitionRunnable);
                scrimController.mBlankingTransitionRunnable.run();
            }
        }

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOn() {
            this.this$0.mFalsingCollector.onScreenTurningOn();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements ScrimController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public final void onFinished() {
            DozeServiceHost dozeServiceHost = this.this$0.mDozeServiceHost;
            DozeScreenState$$ExternalSyntheticLambda0 dozeScreenState$$ExternalSyntheticLambda0 = dozeServiceHost.mPendingScreenOffCallback;
            if (dozeScreenState$$ExternalSyntheticLambda0 == null) {
                return;
            }
            dozeScreenState$$ExternalSyntheticLambda0.run();
            dozeServiceHost.mPendingScreenOffCallback = null;
            dozeServiceHost.mHasPendingScreenOffCallbackChangeListener.getClass();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass12 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDreamingStateChanged(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.updateScrimController();
            if (z) {
                CentralSurfacesImpl.m2580$$Nest$mmaybeEscalateHeadsUp(centralSurfacesImpl);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$13, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass13 implements FalsingManager.FalsingBeliefListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.plugins.FalsingManager.FalsingBeliefListener
        public final void onFalse() {
            this.this$0.mStatusBarKeyguardViewManager.reset(true, true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$15, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass15 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            boolean zIsCurrentUserSetup = ((DeviceProvisionedControllerImpl) centralSurfacesImpl.mDeviceProvisionedController).isCurrentUserSetup();
            Log.d("CentralSurfaces", "mUserSetupObserver - DeviceProvisionedListener called for current user");
            if (zIsCurrentUserSetup != centralSurfacesImpl.mUserSetup) {
                centralSurfacesImpl.mUserSetup = zIsCurrentUserSetup;
                if (zIsCurrentUserSetup || centralSurfacesImpl.mState != 0) {
                    return;
                }
                centralSurfacesImpl.mShadeController.animateCollapseShade(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$16, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass16 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.updateResources();
            centralSurfacesImpl.mDisplay.getMetrics(centralSurfacesImpl.mDisplayMetrics);
            centralSurfacesImpl.mDisplay.getSize(centralSurfacesImpl.mCurrentDisplaySize);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            BrightnessMirrorController brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate$1();
            }
            centralSurfacesImpl.mUserInfoControllerImpl.reloadUserInfo();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            BrightnessMirrorController brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate$1();
            }
            centralSurfacesImpl.mShadeSurface.onThemeChanged();
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = centralSurfacesImpl.mStatusBarKeyguardViewManager;
            if (statusBarKeyguardViewManager != null) {
                StateFlowImpl stateFlowImpl = statusBarKeyguardViewManager.mPrimaryBouncerInteractor.repository._resourceUpdateRequests;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onUiModeChanged() {
            BrightnessMirrorController brightnessMirrorController = this.this$0.mBrightnessMirrorController;
            if (brightnessMirrorController != null) {
                brightnessMirrorController.reinflate$1();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$18, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass18 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onPowerSaveChanged(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            ((ExecutorImpl) centralSurfacesImpl.mMainExecutor).execute(centralSurfacesImpl.mCheckBarModes);
            DozeServiceHost dozeServiceHost = centralSurfacesImpl.mDozeServiceHost;
            if (dozeServiceHost == null) {
                return;
            }
            Assert.isMainThread();
            Iterator it = dozeServiceHost.mCallbacks.iterator();
            while (true) {
                ArrayIterator arrayIterator = (ArrayIterator) it;
                if (!arrayIterator.hasNext()) {
                    return;
                } else {
                    ((DozeHost$Callback) arrayIterator.next()).onPowerSaveChanged();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements PluginListener {
        public ArraySet mOverlays;
        public /* synthetic */ CentralSurfacesImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$3$Callback */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Callback implements OverlayPlugin.Callback {
            public OverlayPlugin mPlugin;
            public /* synthetic */ AnonymousClass3 this$1;

            @Override // com.android.systemui.plugins.OverlayPlugin.Callback
            public final void onHoldStatusBarOpenChange() {
                AnonymousClass3 anonymousClass3 = this.this$1;
                OverlayPlugin overlayPlugin = this.mPlugin;
                if (overlayPlugin.holdStatusBarOpen()) {
                    anonymousClass3.mOverlays.add(overlayPlugin);
                } else {
                    anonymousClass3.mOverlays.remove(overlayPlugin);
                }
                DelayableExecutor delayableExecutor = anonymousClass3.this$0.mMainExecutor;
                CentralSurfacesImpl$$ExternalSyntheticLambda24 centralSurfacesImpl$$ExternalSyntheticLambda24 = new CentralSurfacesImpl$$ExternalSyntheticLambda24(1);
                centralSurfacesImpl$$ExternalSyntheticLambda24.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda24);
            }
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginConnected(Plugin plugin, Context context) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$3$$ExternalSyntheticLambda0 centralSurfacesImpl$3$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$3$$ExternalSyntheticLambda0(0);
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$1 = (OverlayPlugin) plugin;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$3$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.plugins.PluginListener
        public final void onPluginDisconnected(Plugin plugin) {
            DelayableExecutor delayableExecutor = this.this$0.mMainExecutor;
            CentralSurfacesImpl$3$$ExternalSyntheticLambda0 centralSurfacesImpl$3$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$3$$ExternalSyntheticLambda0(1);
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$0 = this;
            centralSurfacesImpl$3$$ExternalSyntheticLambda0.f$1 = (OverlayPlugin) plugin;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$3$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements ScrimController.Callback, ShadeController.ShadeVisibilityListener, AutoHideUiElement {
        public /* synthetic */ CentralSurfacesImpl this$0;

        public void expandedVisibleChanged(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (z) {
                centralSurfacesImpl.setInteracting(1, true);
                return;
            }
            centralSurfacesImpl.setInteracting(1, false);
            if (((StatusBarNotificationActivityStarter) ((NotificationActivityStarter) centralSurfacesImpl.mNotificationActivityStarterLazy.get())).mIsCollapsingToShowActivityOverLockscreen) {
                return;
            }
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = centralSurfacesImpl.mStatusBarKeyguardViewManager;
            if (centralSurfacesImpl.mKeyguardViewMediator.mHiding || centralSurfacesImpl.mKeyguardUpdateMonitor.mKeyguardGoingAway) {
                return;
            }
            int i = centralSurfacesImpl.mState;
            if (i == 2) {
                statusBarKeyguardViewManager.reset(true, false);
                return;
            }
            if (i == 1 && !statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing() && statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
                if (!((Boolean) alternateBouncerInteractor.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) {
                    statusBarKeyguardViewManager.showPrimaryBouncer("CentralSurfacesImpl#showBouncerOrLockScreenIfKeyguard", true);
                    return;
                }
                Log.d("StatusBarKeyguardViewManager", "showBouncer:alternateBouncer.forceShow()");
                alternateBouncerInteractor.bouncerRepository.setAlternateVisible(true);
                statusBarKeyguardViewManager.updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
            }
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean isVisible() {
            return ((Boolean) ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) this.this$0.mStatusBarModeRepository.getDefaultDisplay())).isTransientShown.$$delegate_0.getValue()).booleanValue();
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public void onCancelled() {
            onFinished();
        }

        @Override // com.android.systemui.statusbar.phone.ScrimController.Callback
        public void onFinished() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mKeyguardFadingAway) {
                centralSurfacesImpl.mStatusBarKeyguardViewManager.onKeyguardFadedAway();
            }
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean shouldHideOnTouch() {
            return !this.this$0.mRemoteInputManager.isRemoteInputActive();
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public void synchronizeState() {
            this.this$0.checkBarModes$1();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 {
        public /* synthetic */ CentralSurfacesImpl this$0;

        public final void setWakeAndUnlocking(boolean z) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (centralSurfacesImpl.getNavigationBarView() != null) {
                NavigationBarView navigationBarView = centralSurfacesImpl.getNavigationBarView();
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) ((ViewGroup) navigationBarView.getParent()).getLayoutParams();
                if (layoutParams != null) {
                    boolean z2 = layoutParams.windowAnimations != 0;
                    if (!z2 && z) {
                        layoutParams.windowAnimations = R.style.Animation_NavigationBarFadeIn;
                    } else if (z2 && !z) {
                        layoutParams.windowAnimations = 0;
                    }
                    WindowManagerUtils.getWindowManager(navigationBarView.getContext()).updateViewLayout((View) navigationBarView.getParent(), layoutParams);
                }
                navigationBarView.mWakeAndUnlocking = z;
                navigationBarView.updateLayoutTransitionsEnabled();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 extends BroadcastReceiver {
        public AnonymousClass8() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            PhoneStatusBarTransitions phoneStatusBarTransitions;
            Trace.beginSection("CentralSurfaces#onReceive");
            String action = intent.getAction();
            String stringExtra = intent.getStringExtra("reason");
            int i = 0;
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                CentralSurfacesImpl.this.mRemoteInputManager.closeRemoteInputs();
                if (((NotificationLockscreenUserManagerImpl) CentralSurfacesImpl.this.mLockscreenUserManager).isCurrentProfile(getSendingUserId())) {
                    CentralSurfacesImpl.this.mShadeLogger.d("ACTION_CLOSE_SYSTEM_DIALOGS intent: closing shade");
                    if (stringExtra != null) {
                        i = stringExtra.equals("recentapps") ? 2 : 0;
                        i = (stringExtra.equals(BcSmartspaceDataPlugin.UI_SURFACE_DREAM) && CentralSurfacesImpl.this.mScreenOffAnimationController.shouldExpandNotifications()) ? i | 4 : i;
                    }
                    CentralSurfacesImpl.this.mShadeController.animateCollapseShade(i);
                } else {
                    CentralSurfacesImpl.this.mShadeLogger.d("ACTION_CLOSE_SYSTEM_DIALOGS intent: non-matching user ID");
                }
            } else if ("android.intent.action.SCREEN_OFF".equals(action)) {
                NotificationShadeWindowController notificationShadeWindowController = CentralSurfacesImpl.this.mNotificationShadeWindowController;
                if (notificationShadeWindowController != null) {
                    NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
                    NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                    notificationShadeWindowState.getClass();
                    notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                }
                CentralSurfacesImpl centralSurfacesImpl = CentralSurfacesImpl.this;
                if (!StatusBarConnectedDisplays.FLAG.isTrue() && (phoneStatusBarTransitions = centralSurfacesImpl.mStatusBarTransitions) != null) {
                    BarTransitions.BarBackgroundDrawable barBackgroundDrawable = phoneStatusBarTransitions.mBarBackground;
                    if (barBackgroundDrawable.mAnimating) {
                        barBackgroundDrawable.mAnimating = false;
                        barBackgroundDrawable.invalidateSelf();
                    }
                }
                centralSurfacesImpl.mNavigationBarController.finishBarAnimations(centralSurfacesImpl.mDisplayId);
                CentralSurfacesImpl.this.mNotificationsController.resetUserExpandedStates();
            } else if ("lineageos.intent.action.SCREEN_CAMERA_GESTURE".equals(action)) {
                if (Settings.Secure.getInt(CentralSurfacesImpl.this.mContext.getContentResolver(), "user_setup_complete", 0) == 0) {
                    return;
                }
                DelayableExecutor delayableExecutor = CentralSurfacesImpl.this.mMainExecutor;
                CentralSurfacesImpl$$ExternalSyntheticLambda24 centralSurfacesImpl$$ExternalSyntheticLambda24 = new CentralSurfacesImpl$$ExternalSyntheticLambda24(i);
                centralSurfacesImpl$$ExternalSyntheticLambda24.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$$ExternalSyntheticLambda24);
            }
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            DelayableExecutor delayableExecutor = centralSurfacesImpl.mMainExecutor;
            int i = 0;
            ((CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get()).mKeyguardBypassController.launchingAffordance = false;
            centralSurfacesImpl.releaseGestureWakeLock();
            centralSurfacesImpl.mLaunchCameraWhenFinishedWaking = false;
            centralSurfacesImpl.mLaunchWalletWhenFinishedWaking = false;
            centralSurfacesImpl.mDeviceInteractive = false;
            centralSurfacesImpl.updateNotificationPanelTouchState();
            centralSurfacesImpl.getNotificationShadeWindowViewController().cancelCurrentTouch();
            if (centralSurfacesImpl.mLaunchCameraOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchCameraOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$9$$ExternalSyntheticLambda0 centralSurfacesImpl$9$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$9$$ExternalSyntheticLambda0(i);
                centralSurfacesImpl$9$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$9$$ExternalSyntheticLambda0);
            }
            if (centralSurfacesImpl.mLaunchWalletOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchWalletOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$9$$ExternalSyntheticLambda0 centralSurfacesImpl$9$$ExternalSyntheticLambda02 = new CentralSurfacesImpl$9$$ExternalSyntheticLambda0(1);
                centralSurfacesImpl$9$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$9$$ExternalSyntheticLambda02);
            }
            if (centralSurfacesImpl.mLaunchEmergencyActionOnFinishedGoingToSleep) {
                centralSurfacesImpl.mLaunchEmergencyActionOnFinishedGoingToSleep = false;
                CentralSurfacesImpl$9$$ExternalSyntheticLambda0 centralSurfacesImpl$9$$ExternalSyntheticLambda03 = new CentralSurfacesImpl$9$$ExternalSyntheticLambda0(2);
                centralSurfacesImpl$9$$ExternalSyntheticLambda03.f$0 = this;
                VarHandle.storeStoreFence();
                ((ExecutorImpl) delayableExecutor).execute(centralSurfacesImpl$9$$ExternalSyntheticLambda03);
            }
            centralSurfacesImpl.updateIsKeyguard(false);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            UserHandle userHandle;
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            if (centralSurfacesImpl.mShouldDelayLockscreenTransitionFromAod) {
                NotificationShadeWindowController notificationShadeWindowController = centralSurfacesImpl.mNotificationShadeWindowController;
                CentralSurfacesImpl$9$$ExternalSyntheticLambda0 centralSurfacesImpl$9$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$9$$ExternalSyntheticLambda0(4);
                centralSurfacesImpl$9$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).batchApplyWindowLayoutParams(centralSurfacesImpl$9$$ExternalSyntheticLambda0);
            }
            NotificationWakeUpCoordinator notificationWakeUpCoordinator = centralSurfacesImpl.mWakeUpCoordinator;
            notificationWakeUpCoordinator.fullyAwake = true;
            notificationWakeUpCoordinator.setWakingUp(false);
            if (((KeyguardStateControllerImpl) centralSurfacesImpl.mKeyguardStateController).mOccluded && !centralSurfacesImpl.mDozeParameters.canControlUnlockedScreenOff()) {
                ((NotificationLockscreenUserManagerImpl) centralSurfacesImpl.mLockscreenUserManager).updatePublicMode();
                centralSurfacesImpl.mStackScrollerController.updateSensitivenessWithAnimation(false);
            }
            if (centralSurfacesImpl.mLaunchCameraWhenFinishedWaking) {
                centralSurfacesImpl.mMessageRouter.sendMessageDelayed(1003, 5000L);
                CameraLauncher cameraLauncher = (CameraLauncher) centralSurfacesImpl.mCameraLauncherLazy.get();
                int i = centralSurfacesImpl.mLastCameraLaunchSource;
                if (!centralSurfacesImpl.mShadeSurface.isFullyCollapsed()) {
                    cameraLauncher.mKeyguardBypassController.launchingAffordance = true;
                }
                cameraLauncher.mCameraGestureHelper.launchCamera(i);
                centralSurfacesImpl.mLaunchCameraWhenFinishedWaking = false;
            }
            if (centralSurfacesImpl.mLaunchWalletWhenFinishedWaking) {
                centralSurfacesImpl.mLaunchWalletWhenFinishedWaking = false;
                centralSurfacesImpl.mWalletController.startGestureUiIntent(centralSurfacesImpl.mActivityStarter);
            }
            if (centralSurfacesImpl.mLaunchEmergencyActionWhenFinishedWaking) {
                centralSurfacesImpl.mLaunchEmergencyActionWhenFinishedWaking = false;
                Intent intentInvoke = centralSurfacesImpl.mEmergencyGestureIntentFactory.invoke();
                if (intentInvoke != null) {
                    Context context = centralSurfacesImpl.mContext;
                    for (String str : context.getResources().getStringArray(R.array.system_ui_packages)) {
                        if (intentInvoke.getComponent() == null) {
                            break;
                        }
                        if (str.equals(intentInvoke.getComponent().getPackageName())) {
                            userHandle = new UserHandle(UserHandle.myUserId());
                            break;
                        }
                    }
                    userHandle = ((UserTrackerImpl) centralSurfacesImpl.mUserTracker).getUserHandle();
                    context.startActivityAsUser(intentInvoke, userHandle);
                }
            }
            centralSurfacesImpl.updateScrimController();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            DejankUtils.startDetectingBlockingIpcs("CentralSurfaces#onStartedGoingToSleep");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            StatusBarKeyguardViewManager.AnonymousClass6 anonymousClass6 = centralSurfacesImpl.mLaunchTransitionCancelRunnable;
            if (anonymousClass6 != null) {
                anonymousClass6.run();
            }
            centralSurfacesImpl.mLaunchTransitionEndRunnable = null;
            centralSurfacesImpl.mLaunchTransitionCancelRunnable = null;
            centralSurfacesImpl.updateNotificationPanelTouchState();
            CentralSurfacesImpl.m2580$$Nest$mmaybeEscalateHeadsUp(centralSurfacesImpl);
            VolumeDialogComponent volumeDialogComponent = centralSurfacesImpl.mVolumeComponent;
            if (volumeDialogComponent != null) {
                volumeDialogComponent.mController.mCallbacks.onDismissRequested(2);
            }
            centralSurfacesImpl.mWakeUpCoordinator.fullyAwake = false;
            centralSurfacesImpl.mKeyguardBypassController.pendingUnlock = null;
            centralSurfacesImpl.mShadeTouchableRegionManager.updateTouchableRegion();
            if (centralSurfacesImpl.mDozeParameters.shouldShowLightRevealScrim()) {
                centralSurfacesImpl.mShadeController.makeExpandedVisible(true);
            }
            DejankUtils.stopDetectingBlockingIpcs("CentralSurfaces#onStartedGoingToSleep");
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            DejankUtils.startDetectingBlockingIpcs("CentralSurfaces#onStartedWakingUp");
            NotificationShadeWindowController notificationShadeWindowController = this.this$0.mNotificationShadeWindowController;
            CentralSurfacesImpl$9$$ExternalSyntheticLambda0 centralSurfacesImpl$9$$ExternalSyntheticLambda0 = new CentralSurfacesImpl$9$$ExternalSyntheticLambda0(3);
            centralSurfacesImpl$9$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).batchApplyWindowLayoutParams(centralSurfacesImpl$9$$ExternalSyntheticLambda0);
            DejankUtils.stopDetectingBlockingIpcs("CentralSurfaces#onStartedWakingUp");
        }

        public final void startLockscreenTransitionFromAod() {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            DozeServiceHost dozeServiceHost = centralSurfacesImpl.mDozeServiceHost;
            if (dozeServiceHost.mDozingRequested) {
                dozeServiceHost.mDozingRequested = false;
                dozeServiceHost.updateDozing();
                DozeLog dozeLog = dozeServiceHost.mDozeLog;
                boolean z = dozeServiceHost.mStatusBarStateController.mIsDozing;
                LogBuffer logBuffer = dozeLog.mLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("DozeLog", LogLevel.INFO, new DozeLogger$$ExternalSyntheticLambda0(9), null);
                ((LogMessageImpl) logMessageObtain).bool1 = z;
                logBuffer.commit(logMessageObtain);
                dozeLog.mPulsing = false;
            }
            centralSurfacesImpl.updateNotificationPanelTouchState();
            centralSurfacesImpl.mShadeTouchableRegionManager.updateTouchableRegion();
            List list = centralSurfacesImpl.mScreenOffAnimationController.animations;
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ScreenOffAnimation) it.next()).shouldHideScrimOnWakeUp()) {
                        centralSurfacesImpl.mShadeController.makeExpandedInvisible();
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class AnimateExpandSettingsPanelMessage {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum StatusBarUiEvent implements UiEventLogger.UiEventEnum {
        /* JADX INFO: Fake field, exist only in values array */
        LOCKSCREEN_OPEN_SECURE(405),
        /* JADX INFO: Fake field, exist only in values array */
        LOCKSCREEN_OPEN_INSECURE(406),
        /* JADX INFO: Fake field, exist only in values array */
        LOCKSCREEN_CLOSE_SECURE(407),
        /* JADX INFO: Fake field, exist only in values array */
        LOCKSCREEN_CLOSE_INSECURE(408),
        /* JADX INFO: Fake field, exist only in values array */
        BOUNCER_OPEN_SECURE(409),
        /* JADX INFO: Fake field, exist only in values array */
        BOUNCER_OPEN_INSECURE(410),
        /* JADX INFO: Fake field, exist only in values array */
        BOUNCER_CLOSE_SECURE(411),
        /* JADX INFO: Fake field, exist only in values array */
        BOUNCER_CLOSE_INSECURE(412);

        private final int mId;

        StatusBarUiEvent(int i) {
            this.mId = i;
        }

        public final int getId() {
            return this.mId;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mmaybeEscalateHeadsUp, reason: not valid java name */
    public static void m2580$$Nest$mmaybeEscalateHeadsUp(CentralSurfacesImpl centralSurfacesImpl) {
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) centralSurfacesImpl.mHeadsUpManager;
        Stream allEntries = headsUpManagerImpl.getAllEntries();
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(7);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = centralSurfacesImpl;
        VarHandle.storeStoreFence();
        allEntries.forEach(centralSurfacesImpl$$ExternalSyntheticLambda1);
        headsUpManagerImpl.releaseAllImmediately();
    }

    public CentralSurfacesImpl(Context context, NotificationsController notificationsController, FragmentService fragmentService, LightBarControllerImpl lightBarControllerImpl, AutoHideController autoHideController, StatusBarInitializer statusBarInitializer, StatusBarWindowControllerStore statusBarWindowControllerStore, PerDisplayRepository perDisplayRepository, StatusBarModeRepositoryStore statusBarModeRepositoryStore, KeyguardUpdateMonitor keyguardUpdateMonitor, PulseExpansionHandler pulseExpansionHandler, NotificationWakeUpCoordinator notificationWakeUpCoordinator, KeyguardBypassController keyguardBypassController, KeyguardStateController keyguardStateController, HeadsUpManager headsUpManager, FalsingManager falsingManager, FalsingCollector falsingCollector, BroadcastDispatcher broadcastDispatcher, NotificationGutsManager notificationGutsManager, ShadeExpansionStateManager shadeExpansionStateManager, KeyguardViewMediator keyguardViewMediator, DisplayMetrics displayMetrics, MetricsLogger metricsLogger, ShadeLogger shadeLogger, JavaAdapter javaAdapter, Executor executor, ShadeSurface shadeSurface, NotificationMediaManager notificationMediaManager, NotificationLockscreenUserManager notificationLockscreenUserManager, NotificationRemoteInputManager notificationRemoteInputManager, QuickSettingsController quickSettingsController, BatteryController batteryController, SysuiColorExtractor sysuiColorExtractor, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle, PowerInteractor powerInteractor, CommunalInteractor communalInteractor, StatusBarStateControllerImpl statusBarStateControllerImpl, Optional optional, Lazy lazy, DeviceProvisionedController deviceProvisionedController, NavigationBarControllerImpl navigationBarControllerImpl, AccessibilityFloatingMenuController accessibilityFloatingMenuController, Lazy lazy2, ConfigurationController configurationController, NotificationShadeWindowController notificationShadeWindowController, Lazy lazy3, TopUiController topUiController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, Lazy lazy4, Lazy lazy5, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider, DozeParameters dozeParameters, Lazy lazy6, Lazy lazy7, AuthRippleController authRippleController, DozeServiceHost dozeServiceHost, PowerManager powerManager, DozeScrimController dozeScrimController, VolumeDialogComponent volumeDialogComponent, CommandQueue commandQueue, Lazy lazy8, PluginManager pluginManager, ShadeController shadeController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, StatusBarKeyguardViewManager statusBarKeyguardViewManager, KeyguardViewMediator.AnonymousClass5 anonymousClass5, InitController initController, Handler handler, PluginDependencyProvider pluginDependencyProvider, ExtensionControllerImpl extensionControllerImpl, UserInfoControllerImpl userInfoControllerImpl, PhoneStatusBarPolicy phoneStatusBarPolicy, KeyguardIndicationController keyguardIndicationController, DemoModeController demoModeController, Lazy lazy9, ShadeTouchableRegionManager shadeTouchableRegionManager, BrightnessSliderController.BrightnessSliderControllerFactory brightnessSliderControllerFactory, ScreenOffAnimationController screenOffAnimationController, WallpaperController wallpaperController, StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager, LockscreenShadeTransitionController lockscreenShadeTransitionController, FeatureFlags featureFlags, KeyguardUnlockAnimationController keyguardUnlockAnimationController, DelayableExecutor delayableExecutor, MessageRouterImpl messageRouterImpl, WallpaperManager wallpaperManager, Optional optional2, ActivityTransitionAnimator activityTransitionAnimator, DeviceStateManager deviceStateManager, WiredChargingRippleController wiredChargingRippleController, IDreamManager iDreamManager, Lazy lazy10, LightRevealScrim lightRevealScrim, AlternateBouncerInteractor alternateBouncerInteractor, UserTracker userTracker, ActivityStarter activityStarter, BrightnessMirrorShowingRepository brightnessMirrorShowingRepository, GlanceableHubContainerController glanceableHubContainerController, EmergencyGestureModule$emergencyGestureIntentFactory$1 emergencyGestureModule$emergencyGestureIntentFactory$1, QuickAccessWalletController quickAccessWalletController, WindowManager windowManager, WindowManagerProvider windowManagerProvider) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateControllerCallback = anonymousClass1;
        this.mCurrentDisplaySize = new Point();
        this.mStatusBarWindowState = 0;
        this.mShouldDelayLockscreenTransitionFromAod = false;
        this.mQueueLock = new Object();
        this.mUserSetup = false;
        this.mLifecycle = new LifecycleRegistry(this, true);
        this.mIsIdleOnCommunal = false;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(8);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIdleOnCommunalConsumer = centralSurfacesImpl$$ExternalSyntheticLambda1;
        CentralSurfacesImpl$$ExternalSyntheticLambda3 centralSurfacesImpl$$ExternalSyntheticLambda3 = new CentralSurfacesImpl$$ExternalSyntheticLambda3();
        centralSurfacesImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnColorsChangedListener = centralSurfacesImpl$$ExternalSyntheticLambda3;
        CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4(0);
        centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCheckBarModes = centralSurfacesImpl$$ExternalSyntheticLambda4;
        this.mBroadcastReceiver = new AnonymousClass8();
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass9;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = anonymousClass10;
        AnonymousClass12 anonymousClass12 = new AnonymousClass12();
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass12;
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        this.mFalsingBeliefListener = anonymousClass13;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUnlockScrimCallback = anonymousClass4;
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserSetupObserver = anonymousClass15;
        AnonymousClass16 anonymousClass16 = new AnonymousClass16();
        anonymousClass16.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass16;
        AnonymousClass17 anonymousClass17 = new AnonymousClass17();
        anonymousClass17.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = anonymousClass17;
        AnonymousClass18 anonymousClass18 = new AnonymousClass18();
        anonymousClass18.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBatteryStateChangeCallback = anonymousClass18;
        AnonymousClass4 anonymousClass42 = new AnonymousClass4();
        anonymousClass42.this$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityTransitionAnimatorCallback = anonymousClass42;
        AnonymousClass20 anonymousClass20 = new AnonymousClass20();
        anonymousClass20.this$0 = this;
        VarHandle.storeStoreFence();
        this.mActivityTransitionAnimatorListener = anonymousClass20;
        AnonymousClass21 anonymousClass21 = new AnonymousClass21();
        anonymousClass21.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDemoModeCallback = anonymousClass21;
        this.mContext = context;
        this.mNotificationsController = notificationsController;
        this.mFragmentService = fragmentService;
        this.mLightBarController = lightBarControllerImpl;
        this.mAutoHideController = autoHideController;
        this.mStatusBarInitializer = statusBarInitializer;
        this.mStatusBarWindowControllerStore = statusBarWindowControllerStore;
        this.mStatusBarModeRepository = statusBarModeRepositoryStore;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mKeyguardStateController = keyguardStateController;
        this.mHeadsUpManager = headsUpManager;
        this.mKeyguardIndicationController = keyguardIndicationController;
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mFalsingCollector = falsingCollector;
        this.mFalsingManager = falsingManager;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mGutsManager = notificationGutsManager;
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mKeyguardViewMediator = keyguardViewMediator;
        this.mDisplayMetrics = displayMetrics;
        this.mMetricsLogger = metricsLogger;
        this.mShadeLogger = shadeLogger;
        this.mJavaAdapter = javaAdapter;
        this.mUiBgExecutor = executor;
        this.mShadeSurface = shadeSurface;
        this.mMediaManager = notificationMediaManager;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.mQsController = quickSettingsController;
        this.mBatteryController = batteryController;
        this.mColorExtractor = sysuiColorExtractor;
        this.mScreenLifecycle = screenLifecycle;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mPowerInteractor = powerInteractor;
        this.mCommunalInteractor = communalInteractor;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        this.mBubblesOptional = optional;
        this.mNoteTaskControllerLazy = lazy;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mNavigationBarController = navigationBarControllerImpl;
        this.mAccessibilityFloatingMenuController = accessibilityFloatingMenuController;
        this.mAssistManagerLazy = lazy2;
        this.mConfigurationController = configurationController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mTopUiController = topUiController;
        this.mNotificationShadeWindowViewControllerLazy = lazy3;
        this.mStackScrollerController = notificationStackScrollLayoutController;
        this.mStackScroller = notificationStackScrollLayoutController.mView;
        this.mNotifListContainer = notificationStackScrollLayoutController.mNotificationListContainer;
        this.mPresenterLazy = lazy4;
        this.mNotificationActivityStarterLazy = lazy5;
        this.mNotificationAnimationProvider = notificationLaunchAnimatorControllerProvider;
        this.mDozeServiceHost = dozeServiceHost;
        this.mPowerManager = powerManager;
        this.mDozeParameters = dozeParameters;
        this.mScrimController = (ScrimController) lazy6.get();
        this.mDozeScrimController = dozeScrimController;
        this.mBiometricUnlockControllerLazy = lazy7;
        this.mNotificationShadeDepthControllerLazy = lazy9;
        this.mVolumeComponent = volumeDialogComponent;
        this.mCommandQueue = commandQueue;
        this.mCommandQueueCallbacksLazy = lazy8;
        this.mPluginManager = pluginManager;
        this.mShadeController = shadeController;
        this.mWindowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mKeyguardViewMediatorCallback = anonymousClass5;
        this.mInitController = initController;
        this.mPluginDependencyProvider = pluginDependencyProvider;
        this.mExtensionController = extensionControllerImpl;
        this.mUserInfoControllerImpl = userInfoControllerImpl;
        this.mIconPolicy = phoneStatusBarPolicy;
        this.mDemoModeController = demoModeController;
        this.mBrightnessSliderFactory = brightnessSliderControllerFactory;
        this.mWallpaperController = wallpaperController;
        this.mStatusBarHideIconsForBouncerManager = statusBarHideIconsForBouncerManager;
        this.mFeatureFlags = featureFlags;
        this.mKeyguardUnlockAnimationController = keyguardUnlockAnimationController;
        this.mMainExecutor = delayableExecutor;
        this.mMessageRouter = messageRouterImpl;
        this.mWallpaperManager = wallpaperManager;
        this.mCameraLauncherLazy = lazy10;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        this.mUserTracker = userTracker;
        this.mActivityStarter = activityStarter;
        this.mBrightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        this.mGlanceableHubContainerController = glanceableHubContainerController;
        this.mEmergencyGestureIntentFactory = emergencyGestureModule$emergencyGestureIntentFactory$1;
        this.mWalletController = quickAccessWalletController;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mStartingSurfaceOptional = optional2;
        this.mDreamManager = iDreamManager;
        lockscreenShadeTransitionController.centralSurfaces = this;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            StatusBarWindowStateController statusBarWindowStateController = ((ReferenceSysUIDisplaySubcomponent) perDisplayRepository.get(0)).getStatusBarWindowStateController();
            CentralSurfacesImpl$$ExternalSyntheticLambda5 centralSurfacesImpl$$ExternalSyntheticLambda5 = new CentralSurfacesImpl$$ExternalSyntheticLambda5();
            centralSurfacesImpl$$ExternalSyntheticLambda5.f$0 = this;
            VarHandle.storeStoreFence();
            statusBarWindowStateController.listeners.add(centralSurfacesImpl$$ExternalSyntheticLambda5);
        }
        this.mScreenOffAnimationController = screenOffAnimationController;
        CentralSurfacesImpl$$ExternalSyntheticLambda6 centralSurfacesImpl$$ExternalSyntheticLambda6 = new CentralSurfacesImpl$$ExternalSyntheticLambda6();
        centralSurfacesImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        centralSurfacesImpl$$ExternalSyntheticLambda6.onPanelExpansionChanged(shadeExpansionStateManager.addExpansionListener(centralSurfacesImpl$$ExternalSyntheticLambda6));
        context.getPackageManager();
        this.mActivityTransitionAnimator = activityTransitionAnimator;
        DateTimeView.setReceiverHandler(handler);
        CentralSurfacesImpl$$ExternalSyntheticLambda7 centralSurfacesImpl$$ExternalSyntheticLambda7 = new CentralSurfacesImpl$$ExternalSyntheticLambda7();
        centralSurfacesImpl$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        synchronized (messageRouterImpl.mDataMessageListenerMap) {
            ((HashMap) messageRouterImpl.mDataMessageListenerMap).putIfAbsent(AnimateExpandSettingsPanelMessage.class, new ArrayList());
            ((List) messageRouterImpl.mDataMessageListenerMap.get(AnimateExpandSettingsPanelMessage.class)).add(centralSurfacesImpl$$ExternalSyntheticLambda7);
        }
        CentralSurfacesImpl$$ExternalSyntheticLambda8 centralSurfacesImpl$$ExternalSyntheticLambda8 = new CentralSurfacesImpl$$ExternalSyntheticLambda8();
        centralSurfacesImpl$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        synchronized (messageRouterImpl.mSimpleMessageListenerMap) {
            ((HashMap) messageRouterImpl.mSimpleMessageListenerMap).putIfAbsent(1003, new ArrayList());
            ((List) messageRouterImpl.mSimpleMessageListenerMap.get(1003)).add(centralSurfacesImpl$$ExternalSyntheticLambda8);
        }
        this.mDeviceStateManager = deviceStateManager;
        wiredChargingRippleController.getClass();
        WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1 = new WiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1();
        wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1.this$0 = wiredChargingRippleController;
        VarHandle.storeStoreFence();
        ((BatteryControllerImpl) wiredChargingRippleController.batteryController).addCallback(wiredChargingRippleController$registerCallbacks$batteryStateChangeCallback$1);
        WiredChargingRippleController$registerCallbacks$configurationChangedListener$1 wiredChargingRippleController$registerCallbacks$configurationChangedListener$1 = new WiredChargingRippleController$registerCallbacks$configurationChangedListener$1();
        wiredChargingRippleController$registerCallbacks$configurationChangedListener$1.this$0 = wiredChargingRippleController;
        VarHandle.storeStoreFence();
        wiredChargingRippleController.configurationController.addCallback(wiredChargingRippleController$registerCallbacks$configurationChangedListener$1);
        this.mLightRevealScrim = lightRevealScrim;
        this.mWindowManager = windowManager;
        this.mWindowManagerProvider = windowManagerProvider;
    }

    public final void awakenDreams() {
        Executor executor = this.mUiBgExecutor;
        CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4(2);
        centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(centralSurfacesImpl$$ExternalSyntheticLambda4);
    }

    public final void checkBarModes$1() {
        if (this.mDemoModeController.isInDemoMode) {
            return;
        }
        if (!StatusBarConnectedDisplays.FLAG.isTrue() && this.mStatusBarTransitions != null) {
            this.mStatusBarTransitions.transitionTo(((StatusBarMode) ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) this.mStatusBarModeRepository.getDefaultDisplay())).statusBarMode.$$delegate_0.getValue()).toTransitionModeInt(), (this.mNoAnimationOnNextBarModeChange || !this.mDeviceInteractive || this.mStatusBarWindowState == 2) ? false : true);
            this.mNoAnimationOnNextBarModeChange = false;
        }
        this.mNavigationBarController.checkNavBarModes(this.mDisplayId);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        synchronized (this.mQueueLock) {
            printWriterAsIndenting.println("Current Status Bar state:");
            printWriterAsIndenting.println("  mExpandedVisible=" + this.mShadeController.isExpandedVisible());
            printWriterAsIndenting.println("  mDisplayMetrics=" + this.mDisplayMetrics);
            printWriterAsIndenting.print("  mStackScroller: ".concat(CentralSurfaces.viewInfo(this.mStackScroller)));
            printWriterAsIndenting.print(" scroll " + this.mStackScroller.getScrollX() + "," + this.mStackScroller.getScrollY());
            StringBuilder sb = new StringBuilder(" translationX ");
            sb.append(this.mStackScroller.getTranslationX());
            printWriterAsIndenting.println(sb.toString());
        }
        printWriterAsIndenting.print("  mInteractingWindows=");
        printWriterAsIndenting.println(this.mInteractingWindows);
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!desktopExperienceFlag.isTrue()) {
            printWriterAsIndenting.print("  mStatusBarWindowState=");
            printWriterAsIndenting.println(StatusBarManager.windowStateToString(this.mStatusBarWindowState));
        }
        printWriterAsIndenting.print("  mDozing=");
        printWriterAsIndenting.println(this.mDozing);
        printWriterAsIndenting.print("  mWallpaperSupported= ");
        printWriterAsIndenting.println(this.mWallpaperSupported);
        if (!desktopExperienceFlag.isTrue()) {
            CentralSurfaces.dumpBarTransitions(printWriterAsIndenting, "PhoneStatusBarTransitions", this.mStatusBarTransitions);
        }
        printWriterAsIndenting.println("  mMediaManager: ");
        NotificationMediaManager notificationMediaManager = this.mMediaManager;
        if (notificationMediaManager != null) {
            notificationMediaManager.dump(printWriterAsIndenting, strArr);
        }
        printWriterAsIndenting.println("  Panels: ");
        printWriterAsIndenting.println("  mStackScroller: " + this.mStackScroller + " (dump moved)");
        printWriterAsIndenting.println("  Theme:");
        printWriterAsIndenting.println("    dark theme: " + (this.mUiModeManager == null ? "null" : this.mUiModeManager.getNightMode() + "") + " (auto: 0, yes: 2, no: 1)");
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("    light wallpaper theme: ", this.mContext.getThemeResId() == 2132018795, printWriterAsIndenting);
        KeyguardIndicationController keyguardIndicationController = this.mKeyguardIndicationController;
        if (keyguardIndicationController != null) {
            printWriterAsIndenting.println("KeyguardIndicationController:");
            printWriterAsIndenting.println("  mInitialTextColorState: " + keyguardIndicationController.mInitialTextColorState);
            printWriterAsIndenting.println("  mPowerPluggedInWired: " + keyguardIndicationController.mPowerPluggedInWired);
            printWriterAsIndenting.println("  mPowerPluggedIn: " + keyguardIndicationController.mPowerPluggedIn);
            printWriterAsIndenting.println("  mPowerCharged: " + keyguardIndicationController.mPowerCharged);
            printWriterAsIndenting.println("  mChargingSpeed: " + keyguardIndicationController.mChargingSpeed);
            printWriterAsIndenting.println("  mChargingWattage: " + keyguardIndicationController.mChargingWattage);
            printWriterAsIndenting.println("  mChargingStatus: " + keyguardIndicationController.mChargingStatus);
            printWriterAsIndenting.println("  mMessageToShowOnScreenOn: " + keyguardIndicationController.mBiometricErrorMessageToShowOnScreenOn);
            printWriterAsIndenting.println("  mDozing: " + keyguardIndicationController.mDozing);
            printWriterAsIndenting.println("  mTransientIndication: " + ((Object) keyguardIndicationController.mTransientIndication));
            printWriterAsIndenting.println("  mBiometricMessage: " + ((Object) keyguardIndicationController.mBiometricMessage));
            printWriterAsIndenting.println("  mBiometricMessageFollowUp: " + ((Object) keyguardIndicationController.mBiometricMessageFollowUp));
            printWriterAsIndenting.println("  mBatteryLevel: " + keyguardIndicationController.mBatteryLevel);
            printWriterAsIndenting.println("  mBatteryPresent: " + keyguardIndicationController.mBatteryPresent);
            StringBuilder sb2 = new StringBuilder("  AOD text: ");
            KeyguardIndicationTextView keyguardIndicationTextView = keyguardIndicationController.mTopIndicationView;
            sb2.append((Object) (keyguardIndicationTextView == null ? null : keyguardIndicationTextView.getText()));
            printWriterAsIndenting.println(sb2.toString());
            printWriterAsIndenting.println("  computePowerIndication(): " + keyguardIndicationController.computePowerIndication());
            printWriterAsIndenting.println("  trustGrantedIndication: " + keyguardIndicationController.getTrustGrantedIndication());
            printWriterAsIndenting.println("    mCoExFaceHelpMsgIdsToShow=" + keyguardIndicationController.mCoExFaceAcquisitionMsgIdsToShow);
            keyguardIndicationController.mRotateTextViewController.dump(printWriterAsIndenting, strArr);
        }
        ScrimController scrimController = this.mScrimController;
        if (scrimController != null) {
            scrimController.dump(printWriterAsIndenting, strArr);
        }
        if (this.mLightRevealScrim != null) {
            printWriterAsIndenting.println("mLightRevealScrim.getRevealEffect(): " + this.mLightRevealScrim.revealEffect);
            printWriterAsIndenting.println("mLightRevealScrim.getRevealAmount(): " + this.mLightRevealScrim.revealAmount);
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null) {
            printWriterAsIndenting.println("StatusBarKeyguardViewManager:");
            printWriterAsIndenting.println("  mRemoteInputActive: " + statusBarKeyguardViewManager.mRemoteInputActive);
            printWriterAsIndenting.println("  mDozing: " + statusBarKeyguardViewManager.mDozing);
            printWriterAsIndenting.println("  mAfterKeyguardGoneAction: " + statusBarKeyguardViewManager.mAfterKeyguardGoneAction);
            printWriterAsIndenting.println("  mAfterKeyguardGoneRunnables: " + statusBarKeyguardViewManager.mAfterKeyguardGoneRunnables);
            printWriterAsIndenting.println("  mPendingWakeupAction: " + statusBarKeyguardViewManager.mPendingWakeupAction);
            printWriterAsIndenting.println("  isBouncerShowing(): " + statusBarKeyguardViewManager.isBouncerShowing());
            printWriterAsIndenting.println("  bouncerIsOrWillBeShowing(): " + statusBarKeyguardViewManager.primaryBouncerIsOrWillBeShowing());
            printWriterAsIndenting.println("  Registered KeyguardViewManagerCallbacks:");
            printWriterAsIndenting.println(" SceneContainerFlag enabled:false");
            Iterator it = ((HashSet) statusBarKeyguardViewManager.mCallbacks).iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    throw new ClassCastException();
                }
                printWriterAsIndenting.println("      null");
            }
        }
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if (headsUpManager != null) {
            ((HeadsUpManagerImpl) headsUpManager).dump(printWriterAsIndenting, strArr);
        } else {
            printWriterAsIndenting.println("  mHeadsUpManager: null");
        }
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.mShadeTouchableRegionManager;
        if (shadeTouchableRegionManager != null) {
            shadeTouchableRegionManager.dump(printWriterAsIndenting, strArr);
        } else {
            printWriterAsIndenting.println("  mShadeTouchableRegionManager: null");
        }
        LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
        if (lightBarControllerImpl != null) {
            lightBarControllerImpl.dump(printWriterAsIndenting, strArr);
        }
        printWriterAsIndenting.println("SharedPreferences:");
        for (Map.Entry<String, ?> entry : Prefs.get(this.mContext).getAll().entrySet()) {
            printWriterAsIndenting.print("  ");
            printWriterAsIndenting.print(entry.getKey());
            printWriterAsIndenting.print("=");
            printWriterAsIndenting.println(entry.getValue());
        }
        printWriterAsIndenting.println("Camera gesture intents:");
        StringBuilder sb3 = new StringBuilder("   Insecure camera: ");
        Context context = this.mContext;
        int userId = ((UserTrackerImpl) this.mUserTracker).getUserId();
        Intent intent = new Intent("android.media.action.STILL_IMAGE_CAMERA");
        String overrideCameraPackage = CameraIntents$Companion.getOverrideCameraPackage(userId, context);
        if (overrideCameraPackage != null) {
            intent.setPackage(overrideCameraPackage);
        }
        sb3.append(intent);
        printWriterAsIndenting.println(sb3.toString());
        StringBuilder sb4 = new StringBuilder("   Secure camera: ");
        Context context2 = this.mContext;
        int userId2 = ((UserTrackerImpl) this.mUserTracker).getUserId();
        Intent intent2 = new Intent("android.media.action.STILL_IMAGE_CAMERA_SECURE");
        String overrideCameraPackage2 = CameraIntents$Companion.getOverrideCameraPackage(userId2, context2);
        if (overrideCameraPackage2 != null) {
            intent2.setPackage(overrideCameraPackage2);
        }
        sb4.append(intent2.addFlags(8388608));
        printWriterAsIndenting.println(sb4.toString());
        printWriterAsIndenting.println("   Override package: " + CameraIntents$Companion.getOverrideCameraPackage(((UserTrackerImpl) this.mUserTracker).getUserId(), this.mContext));
    }

    public final void finishKeyguardFadingAway() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.notifyKeyguardGoingAway(false);
        if (keyguardStateControllerImpl.mKeyguardFadingAway) {
            TrackTracer.instantForGroup(0, "keyguard", "FadingAway");
            keyguardStateControllerImpl.mKeyguardFadingAway = false;
            keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(0));
        }
        this.mScrimController.mExpansionAffectsAlpha = true;
        this.mKeyguardViewMediator.maybeHandlePendingLock();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.mLifecycle;
    }

    public final NavigationBarView getNavigationBarView() {
        return this.mNavigationBarController.getNavigationBarView(this.mDisplayId);
    }

    public final NotificationShadeWindowViewController getNotificationShadeWindowViewController() {
        return (NotificationShadeWindowViewController) this.mNotificationShadeWindowViewControllerLazy.get();
    }

    @Deprecated
    public void initShadeVisibilityListener() {
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeController.setVisibilityListener(anonymousClass4);
    }

    public final boolean isGoingToSleep() {
        return this.mWakefulnessLifecycle.mWakefulness == 3;
    }

    public final void logStateToEventlog() {
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        boolean z = keyguardStateControllerImpl.mShowing;
        boolean z2 = keyguardStateControllerImpl.mOccluded;
        boolean zIsBouncerShowing = this.mStatusBarKeyguardViewManager.isBouncerShowing();
        boolean z3 = keyguardStateControllerImpl.mSecure;
        boolean z4 = keyguardStateControllerImpl.mCanDismissLockScreen;
        int i = (this.mState & 255) | ((z ? 1 : 0) << 8) | ((z2 ? 1 : 0) << 9) | ((zIsBouncerShowing ? 1 : 0) << 10) | ((z3 ? 1 : 0) << 11) | ((z4 ? 1 : 0) << 12);
        if (i != this.mLastLoggedStateFingerprint) {
            if (this.mStatusBarStateLog == null) {
                this.mStatusBarStateLog = new LogMaker(0);
            }
            this.mMetricsLogger.write(this.mStatusBarStateLog.setCategory(zIsBouncerShowing ? 197 : 196).setType(z ? 1 : 2).setSubtype(z3 ? 1 : 0));
            EventLog.writeEvent(36004, Integer.valueOf(this.mState), Integer.valueOf(z ? 1 : 0), Integer.valueOf(z2 ? 1 : 0), Integer.valueOf(zIsBouncerShowing ? 1 : 0), Integer.valueOf(z3 ? 1 : 0), Integer.valueOf(z4 ? 1 : 0));
            this.mLastLoggedStateFingerprint = i;
            StringBuilder sb = new StringBuilder();
            sb.append(zIsBouncerShowing ? "BOUNCER" : "LOCKSCREEN");
            sb.append(z ? "_OPEN" : "_CLOSE");
            sb.append(z3 ? "_SECURE" : "_INSECURE");
            sUiEventLogger.log(StatusBarUiEvent.valueOf(sb.toString()));
        }
    }

    public final void notifyBiometricAuthModeChanged() {
        if (this.mBiometricUnlockController.isWakeAndUnlock()) {
            updateIsKeyguard(false);
        }
        this.mDozeServiceHost.updateDozing();
        if (this.mBiometricUnlockController.mMode == 7) {
            return;
        }
        updateScrimController();
    }

    public final void onLaunchTransitionFadingEnded() {
        this.mShadeSurface.resetAlpha();
        ((CameraLauncher) this.mCameraLauncherLazy.get()).mKeyguardBypassController.launchingAffordance = false;
        releaseGestureWakeLock();
        this.mLaunchTransitionCancelRunnable = null;
        StatusBarKeyguardViewManager.AnonymousClass6 anonymousClass6 = this.mLaunchTransitionEndRunnable;
        if (anonymousClass6 != null) {
            this.mLaunchTransitionEndRunnable = null;
            anonymousClass6.run();
        }
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
        keyguardStateControllerImpl.mLaunchTransitionFadingAway = false;
        keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(6));
    }

    public void registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("lineageos.intent.action.SCREEN_CAMERA_GESTURE");
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter, null, UserHandle.ALL);
    }

    public void registerCallbacks() {
        DeviceStateManager deviceStateManager = this.mDeviceStateManager;
        Context context = this.mContext;
        CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = new CentralSurfacesImpl$$ExternalSyntheticLambda17();
        centralSurfacesImpl$$ExternalSyntheticLambda17.f$0 = this;
        VarHandle.storeStoreFence();
        FoldStateListener foldStateListener = new FoldStateListener();
        foldStateListener.listener = centralSurfacesImpl$$ExternalSyntheticLambda17;
        context.getResources().getIntArray(android.R.array.config_healthConnectRestoreKnownSigners);
        context.getResources().getIntArray(android.R.array.config_displayCompositionColorSpaces);
        VarHandle.storeStoreFence();
        deviceStateManager.registerCallback(this.mMainExecutor, foldStateListener);
        ReadonlyStateFlow readonlyStateFlow = this.mCommunalInteractor.isIdleOnCommunal;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = this.mIdleOnCommunalConsumer;
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, centralSurfacesImpl$$ExternalSyntheticLambda1);
        ReadonlyStateFlow readonlyStateFlow2 = this.mBrightnessMirrorShowingRepository.isShowing;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda12 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(0);
        centralSurfacesImpl$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(readonlyStateFlow2, centralSurfacesImpl$$ExternalSyntheticLambda12);
    }

    public final void releaseGestureWakeLock() {
        if (this.mGestureWakeLock.isHeld()) {
            this.mGestureWakeLock.release();
        }
    }

    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    public void setBarStateForTest(int i) {
        this.mState = i;
    }

    public final void setBouncerShowingForStatusBarComponents(boolean z) {
        PhoneStatusBarViewController phoneStatusBarViewController;
        if (!StatusBarConnectedDisplays.FLAG.isTrue() && (phoneStatusBarViewController = this.mPhoneStatusBarViewController) != null) {
            ((PhoneStatusBarView) phoneStatusBarViewController.mView).setImportantForAccessibility(z ? 4 : 0);
        }
        int i = z ? 4 : 2;
        ShadeSurface shadeSurface = this.mShadeSurface;
        shadeSurface.setImportantForAccessibility(i);
        shadeSurface.setBouncerShowing(z);
    }

    public final void setInteracting(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.mInteractingWindows;
        } else {
            i2 = (~i) & this.mInteractingWindows;
        }
        this.mInteractingWindows = i2;
        AutoHideController autoHideController = this.mAutoHideController;
        if (i2 != 0) {
            AutoHideControllerImpl autoHideControllerImpl = (AutoHideControllerImpl) autoHideController;
            Handler handler = autoHideControllerImpl.mHandler;
            handler.removeCallbacks(autoHideControllerImpl.mAutoHide);
            Runnable checkBarModesRunnable = autoHideControllerImpl.getCheckBarModesRunnable();
            if (checkBarModesRunnable != null) {
                handler.removeCallbacks(checkBarModesRunnable);
            }
            autoHideControllerImpl.mAutoHideSuspended = autoHideControllerImpl.isAnyTransientBarShown();
        } else {
            AutoHideControllerImpl autoHideControllerImpl2 = (AutoHideControllerImpl) autoHideController;
            Handler handler2 = autoHideControllerImpl2.mHandler;
            if (autoHideControllerImpl2.mAutoHideSuspended) {
                autoHideControllerImpl2.mAutoHideSuspended = false;
                AutoHideControllerImpl$$ExternalSyntheticLambda0 autoHideControllerImpl$$ExternalSyntheticLambda0 = autoHideControllerImpl2.mAutoHide;
                handler2.removeCallbacks(autoHideControllerImpl$$ExternalSyntheticLambda0);
                handler2.postDelayed(autoHideControllerImpl$$ExternalSyntheticLambda0, autoHideControllerImpl2.mAccessibilityManager.getRecommendedTimeoutMillis(2250, 4));
                Runnable checkBarModesRunnable2 = autoHideControllerImpl2.getCheckBarModesRunnable();
                if (checkBarModesRunnable2 != null) {
                    handler2.postDelayed(checkBarModesRunnable2, 500L);
                }
            }
        }
        checkBarModes$1();
    }

    public final void setIsLaunchingActivityOverLockscreen(boolean z, boolean z2) {
        this.mIsLaunchingActivityOverLockscreen = z;
        this.mDismissingShadeForActivityLaunch = z2;
        this.mKeyguardViewMediator.mKeyguardTransitions.setLaunchingActivityOverLockscreen(z);
    }

    public final void setPrimaryBouncerHiddenFraction(float f) {
        ScrimController scrimController = this.mScrimController;
        if (scrimController.mBouncerHiddenFraction == f) {
            return;
        }
        scrimController.mBouncerHiddenFraction = f;
        ScrimState scrimState = scrimController.mState;
        if (scrimState == ScrimState.DREAMING || scrimState == ScrimState.GLANCEABLE_HUB || scrimState == ScrimState.GLANCEABLE_HUB_OVER_DREAM) {
            scrimController.applyAndDispatchState();
        }
    }

    public final boolean shouldIgnoreTouch() {
        if (this.mStatusBarStateController.mIsDozing && this.mDozeServiceHost.mIgnoreTouchWhilePulsing) {
            return true;
        }
        List list = this.mScreenOffAnimationController.animations;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((ScreenOffAnimation) it.next()).isAnimationPlaying()) {
                return true;
            }
        }
        return false;
    }

    public final void showKeyguard() {
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        statusBarStateControllerImpl.mKeyguardRequested = true;
        statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide = false;
        updateIsKeyguard(false);
        AssistManager assistManager = (AssistManager) this.mAssistManagerLazy.get();
        assistManager.getClass();
        AssistManager.AnonymousClass6 anonymousClass6 = new AssistManager.AnonymousClass6();
        anonymousClass6.this$0 = assistManager;
        VarHandle.storeStoreFence();
        AsyncTask.execute(anonymousClass6);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        RegisterStatusBarResult registerStatusBarResultRegisterStatusBar;
        RegisterStatusBarResult registerStatusBarResult;
        boolean z;
        this.mScreenLifecycle.addObserver(this.mScreenObserver);
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        this.mUiModeManager = (UiModeManager) this.mContext.getSystemService(UiModeManager.class);
        Optional optional = this.mBubblesOptional;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda1 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(1);
        centralSurfacesImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(centralSurfacesImpl$$ExternalSyntheticLambda1);
        KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
        CoroutineTracingKt.launchTraced$default(keyguardBypassController.applicationScope, "listenForQsExpandedChange", null, null, new KeyguardBypassController$listenForQsExpandedChange$1(keyguardBypassController, null), 6);
        this.mKeyguardIndicationController.init();
        this.mColorExtractor.addOnColorsChangedListener(this.mOnColorsChangedListener);
        Display display = this.mContext.getDisplay();
        this.mDisplay = display;
        this.mDisplayId = display.getDisplayId();
        this.mDisplay.getMetrics(this.mDisplayMetrics);
        this.mDisplay.getSize(this.mCurrentDisplaySize);
        StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.mStatusBarHideIconsForBouncerManager;
        int i = this.mDisplayId;
        StatusBarHideIconsForBouncerManager.AnonymousClass1 anonymousClass1 = statusBarHideIconsForBouncerManager.statusBarWindowStateListener;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (desktopExperienceFlag.isTrue()) {
            StatusBarWindowStateController statusBarWindowStateController = statusBarHideIconsForBouncerManager.statusBarWindowStateController;
            if (statusBarWindowStateController != null) {
                statusBarWindowStateController.listeners.remove(anonymousClass1);
            }
            ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) statusBarHideIconsForBouncerManager.perDisplaySubcomponentRepository.get(i);
            StatusBarWindowStateController statusBarWindowStateController2 = referenceSysUIDisplaySubcomponent != null ? referenceSysUIDisplaySubcomponent.getStatusBarWindowStateController() : null;
            statusBarHideIconsForBouncerManager.statusBarWindowStateController = statusBarWindowStateController2;
            if (statusBarWindowStateController2 != null) {
                statusBarWindowStateController2.listeners.add(anonymousClass1);
            }
        }
        statusBarHideIconsForBouncerManager.displayId = i;
        initShadeVisibilityListener();
        WindowManagerGlobal.getWindowManagerService();
        this.mKeyguardUpdateMonitor.mKeyguardBypassController = this.mKeyguardBypassController;
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
        this.mWallpaperSupported = this.mWallpaperManager.isWallpaperSupported();
        if (desktopExperienceFlag.isTrue()) {
            registerStatusBarResultRegisterStatusBar = null;
        } else {
            try {
                registerStatusBarResultRegisterStatusBar = this.mBarService.registerStatusBar(this.mCommandQueue);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
                registerStatusBarResultRegisterStatusBar = null;
            }
        }
        AnonymousClass15 anonymousClass15 = this.mUserSetupObserver;
        FragmentService fragmentService = this.mFragmentService;
        PluginDependencyProvider pluginDependencyProvider = this.mPluginDependencyProvider;
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.mWakeUpCoordinator;
        StatusBarModeRepositoryStore statusBarModeRepositoryStore = this.mStatusBarModeRepository;
        JavaAdapter javaAdapter = this.mJavaAdapter;
        ShadeSurface shadeSurface = this.mShadeSurface;
        this.mDisplay.getMetrics(this.mDisplayMetrics);
        this.mDisplay.getSize(this.mCurrentDisplaySize);
        updateResources();
        updateTheme();
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
        NotificationShadeWindowModel notificationShadeWindowModel = notificationShadeWindowControllerImpl.mNotificationShadeWindowModel;
        WindowRootView windowRootView = ((DaggerReferenceGlobalRootComponent.WindowRootViewComponentImpl) notificationShadeWindowControllerImpl.mWindowRootViewComponentFactory.create()).getWindowRootView();
        notificationShadeWindowControllerImpl.mWindowRootView = windowRootView;
        Lazy lazy = notificationShadeWindowControllerImpl.mShadeInteractorLazy;
        StateFlow stateFlowIsAnyExpanded = ((ShadeInteractorImpl) ((ShadeInteractor) lazy.get())).baseShadeInteractor.isAnyExpanded();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(0);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView, stateFlowIsAnyExpanded, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda3);
        WindowRootView windowRootView2 = notificationShadeWindowControllerImpl.mWindowRootView;
        StateFlow stateFlowIsQsExpanded = ((ShadeInteractorImpl) ((ShadeInteractor) lazy.get())).baseShadeInteractor.isQsExpanded();
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(1);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView2, stateFlowIsQsExpanded, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda32);
        WindowRootView windowRootView3 = notificationShadeWindowControllerImpl.mWindowRootView;
        ReadonlyStateFlow readonlyStateFlow = ((CommunalInteractor) notificationShadeWindowControllerImpl.mCommunalInteractor.get()).isCommunalVisible;
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(2);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView3, readonlyStateFlow, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda33);
        int i2 = 3;
        if (notificationShadeWindowControllerImpl.mContext.getResources().getBoolean(android.R.bool.config_allowTheaterModeWakeFromUnplug)) {
            WindowRootView windowRootView4 = notificationShadeWindowControllerImpl.mWindowRootView;
            Flow flow = notificationShadeWindowModel.isOnOrGoingToDream;
            NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(i2);
            notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34.f$0 = notificationShadeWindowControllerImpl;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow(windowRootView4, flow, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda34);
        }
        WindowRootView windowRootView5 = notificationShadeWindowControllerImpl.mWindowRootView;
        Flow flow2 = notificationShadeWindowModel.isKeyguardOccluded;
        NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3 notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35 = new NotificationShadeWindowControllerImpl$$ExternalSyntheticLambda3(4);
        notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35.f$0 = notificationShadeWindowControllerImpl;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(windowRootView5, flow2, notificationShadeWindowControllerImpl$$ExternalSyntheticLambda35);
        NotificationShadeWindowViewController notificationShadeWindowViewController = getNotificationShadeWindowViewController();
        NotificationShadeWindowView notificationShadeWindowView = notificationShadeWindowViewController.mView;
        notificationShadeWindowViewController.mStackScrollLayout = (NotificationStackScrollLayout) notificationShadeWindowView.findViewById(R.id.notification_stack_scroller);
        notificationShadeWindowViewController.mPulsingWakeupGestureHandler = new GestureDetector(notificationShadeWindowView.getContext(), notificationShadeWindowViewController.mPulsingGestureListener);
        notificationShadeWindowViewController.mQQSGestureHandler = new GestureDetector(notificationShadeWindowView.getContext(), notificationShadeWindowViewController.mQQSGestureListener);
        notificationShadeWindowView.layoutInsetsController = notificationShadeWindowViewController.mNotificationInsetsController;
        notificationShadeWindowView.windowRootViewKeyEventHandler = notificationShadeWindowViewController.mWindowRootViewKeyEventHandler;
        NotificationShadeWindowViewController.AnonymousClass1 anonymousClass12 = new NotificationShadeWindowViewController.AnonymousClass1();
        anonymousClass12.this$0 = notificationShadeWindowViewController;
        anonymousClass12.mLastInterceptWasDragDownHelper = false;
        VarHandle.storeStoreFence();
        notificationShadeWindowView.mInteractionEventHandler = anonymousClass12;
        NotificationShadeWindowViewController.AnonymousClass2 anonymousClass2 = new NotificationShadeWindowViewController.AnonymousClass2();
        anonymousClass2.this$0 = notificationShadeWindowViewController;
        VarHandle.storeStoreFence();
        notificationShadeWindowView.setOnHierarchyChangeListener(anonymousClass2);
        notificationShadeWindowViewController.setDragDownHelper(notificationShadeWindowViewController.mLockscreenShadeTransitionController.touchHelper);
        NotificationShadeDepthController notificationShadeDepthController = notificationShadeWindowViewController.mDepthController;
        notificationShadeDepthController.root = notificationShadeWindowView;
        notificationShadeDepthController.onPanelExpansionChanged(notificationShadeWindowViewController.mShadeExpansionStateManager.addExpansionListener(notificationShadeDepthController));
        NotificationShadeWindowViewController notificationShadeWindowViewController2 = getNotificationShadeWindowViewController();
        NotificationShadeWindowView notificationShadeWindowView2 = notificationShadeWindowViewController2.mView;
        CommunalInteractor communalInteractor = notificationShadeWindowViewController2.mGlanceableHubContainerController.communalInteractor;
        Flow flowAny = BooleanFlowOperators.any(ArraysKt.asIterable(new Flow[]{communalInteractor.isCommunalAvailable, communalInteractor.editModeOpen}));
        NotificationShadeWindowViewController$$ExternalSyntheticLambda6 notificationShadeWindowViewController$$ExternalSyntheticLambda6 = new NotificationShadeWindowViewController$$ExternalSyntheticLambda6(1);
        notificationShadeWindowViewController$$ExternalSyntheticLambda6.f$0 = notificationShadeWindowViewController2;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationShadeWindowView2, flowAny, notificationShadeWindowViewController$$ExternalSyntheticLambda6);
        NotificationShadeWindowView notificationShadeWindowView3 = getNotificationShadeWindowViewController().mView;
        CentralSurfacesImpl$$ExternalSyntheticLambda29 centralSurfacesImpl$$ExternalSyntheticLambda29 = new CentralSurfacesImpl$$ExternalSyntheticLambda29();
        centralSurfacesImpl$$ExternalSyntheticLambda29.f$0 = this;
        VarHandle.storeStoreFence();
        notificationShadeWindowView3.setOnTouchListener(centralSurfacesImpl$$ExternalSyntheticLambda29);
        WallpaperController wallpaperController = this.mWallpaperController;
        NotificationShadeWindowView notificationShadeWindowView4 = getNotificationShadeWindowViewController().mView;
        wallpaperController.rootView = notificationShadeWindowView4;
        wallpaperController.wallpaperRepository.rootView = notificationShadeWindowView4;
        this.mDemoModeController.addCallback((DemoMode) this.mDemoModeCallback);
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag2 = StatusBarConnectedDisplays.FLAG;
        if (!desktopExperienceFlag2.isTrue()) {
            ReadonlyStateFlow readonlyStateFlow2 = ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) statusBarModeRepositoryStore.getDefaultDisplay())).isTransientShown;
            CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda12 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(3);
            centralSurfacesImpl$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            javaAdapter.alwaysCollectFlow(readonlyStateFlow2, centralSurfacesImpl$$ExternalSyntheticLambda12);
            ReadonlyStateFlow readonlyStateFlow3 = ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) statusBarModeRepositoryStore.getDefaultDisplay())).statusBarMode;
            CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda13 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(4);
            centralSurfacesImpl$$ExternalSyntheticLambda13.f$0 = this;
            VarHandle.storeStoreFence();
            javaAdapter.alwaysCollectFlow(readonlyStateFlow3, centralSurfacesImpl$$ExternalSyntheticLambda13);
        }
        CentralSurfacesCommandQueueCallbacks centralSurfacesCommandQueueCallbacks = (CentralSurfacesCommandQueueCallbacks) this.mCommandQueueCallbacksLazy.get();
        this.mCommandQueueCallbacks = centralSurfacesCommandQueueCallbacks;
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) centralSurfacesCommandQueueCallbacks);
        notificationWakeUpCoordinator.onPanelExpansionChanged(this.mShadeExpansionStateManager.addExpansionListener(notificationWakeUpCoordinator));
        if (!desktopExperienceFlag2.isTrue()) {
            pluginDependencyProvider.allowPluginDependency(DarkIconDispatcher.class);
            pluginDependencyProvider.allowPluginDependency(StatusBarStateController.class);
            StatusBarInitializer statusBarInitializer = this.mStatusBarInitializer;
            CentralSurfacesImpl$$ExternalSyntheticLambda17 centralSurfacesImpl$$ExternalSyntheticLambda17 = new CentralSurfacesImpl$$ExternalSyntheticLambda17();
            centralSurfacesImpl$$ExternalSyntheticLambda17.f$0 = this;
            VarHandle.storeStoreFence();
            StatusBarInitializerImpl statusBarInitializerImpl = (StatusBarInitializerImpl) statusBarInitializer;
            statusBarInitializerImpl.statusBarViewUpdatedListener = centralSurfacesImpl$$ExternalSyntheticLambda17;
            HomeStatusBarComponent homeStatusBarComponent = statusBarInitializerImpl.component;
            if (homeStatusBarComponent != null) {
                centralSurfacesImpl$$ExternalSyntheticLambda17.onStatusBarViewUpdated(homeStatusBarComponent.getPhoneStatusBarViewController(), homeStatusBarComponent.getPhoneStatusBarTransitions());
            }
        }
        ShadeTouchableRegionManager shadeTouchableRegionManager = this.mShadeTouchableRegionManager;
        NotificationShadeWindowView notificationShadeWindowView5 = getNotificationShadeWindowViewController().mView;
        shadeTouchableRegionManager.mNotificationShadeWindowView = notificationShadeWindowView5;
        shadeTouchableRegionManager.mNotificationPanelView = notificationShadeWindowView5.findViewById(R.id.notification_panel);
        if (!desktopExperienceFlag2.isTrue()) {
            StatusBarConnectedDisplays.assertInLegacyMode();
            this.mNavigationBarController.createNavigationBars(registerStatusBarResultRegisterStatusBar);
        }
        this.mAmbientIndicationContainer = getNotificationShadeWindowViewController().mView.findViewById(R.id.ambient_indication_container);
        if (!desktopExperienceFlag2.isTrue()) {
            AutoHideController autoHideController = this.mAutoHideController;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            ((AutoHideControllerImpl) autoHideController).mStatusBar = anonymousClass4;
        }
        ScrimView scrimView = (ScrimView) getNotificationShadeWindowViewController().mView.findViewById(R.id.scrim_behind);
        ScrimView scrimView2 = (ScrimView) getNotificationShadeWindowViewController().mView.findViewById(R.id.scrim_notifications);
        ScrimView scrimView3 = (ScrimView) getNotificationShadeWindowViewController().mView.findViewById(R.id.scrim_in_front);
        ScrimController scrimController = this.mScrimController;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda14 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(5);
        centralSurfacesImpl$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        scrimController.mScrimVisibleListener = centralSurfacesImpl$$ExternalSyntheticLambda14;
        scrimController.mNotificationsScrim = scrimView2;
        scrimController.mScrimBehind = scrimView;
        scrimController.mScrimInFront = scrimView3;
        scrimController.updateThemeColors();
        ScrimView scrimView4 = scrimController.mNotificationsScrim;
        scrimView4.mScrimName = scrimController.getScrimName(scrimView4);
        ScrimView scrimView5 = scrimController.mScrimBehind;
        scrimView5.mScrimName = scrimController.getScrimName(scrimView5);
        ScrimView scrimView6 = scrimController.mScrimInFront;
        scrimView6.mScrimName = scrimController.getScrimName(scrimView6);
        Drawable drawable = scrimView.mDrawable;
        if (drawable instanceof ScrimDrawable) {
            ScrimDrawable scrimDrawable = (ScrimDrawable) drawable;
            scrimDrawable.mConcaveInfo = null;
            scrimDrawable.invalidateSelf();
        }
        Drawable drawable2 = scrimController.mNotificationsScrim.mDrawable;
        if (drawable2 instanceof ScrimDrawable) {
            ScrimDrawable scrimDrawable2 = (ScrimDrawable) drawable2;
            if (!scrimDrawable2.mCornerRadiusEnabled) {
                scrimDrawable2.mCornerRadiusEnabled = true;
                scrimDrawable2.invalidateSelf();
            }
        }
        ScrimState[] scrimStateArrValues = ScrimState.values();
        int length = scrimStateArrValues.length;
        int i3 = 0;
        while (i3 < length) {
            ScrimState scrimState = scrimStateArrValues[i3];
            ScrimView scrimView7 = scrimController.mScrimInFront;
            ScrimView scrimView8 = scrimView2;
            ScrimView scrimView9 = scrimController.mScrimBehind;
            ScrimState[] scrimStateArr = scrimStateArrValues;
            DozeParameters dozeParameters = scrimController.mDozeParameters;
            int i4 = length;
            DockManager dockManager = scrimController.mDockManager;
            scrimState.getClass();
            scrimState.mBackgroundColor = scrimView9.getContext().getColor(R.color.shade_scrim_background_dark);
            scrimState.mScrimInFront = scrimView7;
            scrimState.mScrimBehind = scrimView9;
            scrimState.mDozeParameters = dozeParameters;
            scrimState.mDockManager = dockManager;
            scrimState.mDisplayRequiresBlanking = dozeParameters.getDisplayNeedsBlanking();
            scrimState.mScrimBehindAlphaKeyguard = scrimController.mScrimBehindAlphaKeyguard;
            scrimState.setDefaultScrimAlpha(scrimController.getDefaultScrimAlpha());
            i3++;
            scrimView2 = scrimView8;
            scrimStateArrValues = scrimStateArr;
            length = i4;
            registerStatusBarResultRegisterStatusBar = registerStatusBarResultRegisterStatusBar;
        }
        RegisterStatusBarResult registerStatusBarResult2 = registerStatusBarResultRegisterStatusBar;
        scrimController.mTransparentScrimBackground = scrimView2.getResources().getBoolean(R.bool.notification_scrim_transparent);
        scrimController.updateScrims();
        scrimController.mKeyguardUpdateMonitor.registerCallback(scrimController.mKeyguardVisibilityCallback);
        for (ScrimState scrimState2 : ScrimState.values()) {
            scrimState2.prepare(scrimState2);
        }
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda3 = new ScrimController$$ExternalSyntheticLambda3(5);
        scrimController$$ExternalSyntheticLambda3.f$0 = scrimController;
        VarHandle.storeStoreFence();
        scrimController.mBouncerToGoneTransition = scrimController$$ExternalSyntheticLambda3;
        KeyguardTransitionInteractor keyguardTransitionInteractor = scrimController.mKeyguardTransitionInteractor;
        Edge.Companion companion = Edge.Companion;
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        Edge.Companion.m2319create((ContentKey) Scenes.Dream, keyguardState);
        Edge.StateToState stateToState = new Edge.StateToState(keyguardState, KeyguardState.DREAMING);
        keyguardTransitionInteractor.getClass();
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor.transition(stateToState), scrimController.mBouncerToDreamTransition, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mPrimaryBouncerToDreamingTransitionViewModel.scrimAlpha, scrimController.mDreamBehindScrimAlphaConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor2 = scrimController.mKeyguardTransitionInteractor;
        KeyguardState keyguardState2 = KeyguardState.GONE;
        Edge.StateToState stateToState2 = new Edge.StateToState(keyguardState, keyguardState2);
        keyguardTransitionInteractor2.getClass();
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor2.transition(stateToState2), scrimController.mBouncerToGoneTransition, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mPrimaryBouncerToGoneTransitionViewModel.scrimAlpha, scrimController.mBouncerToGoneScrimAlphaConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor3 = scrimController.mKeyguardTransitionInteractor;
        KeyguardState keyguardState3 = KeyguardState.ALTERNATE_BOUNCER;
        Edge.Companion.m2319create((ContentKey) Scenes.Gone, keyguardState3);
        Edge.StateToState stateToState3 = new Edge.StateToState(keyguardState3, keyguardState2);
        keyguardTransitionInteractor3.getClass();
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor3.transition(stateToState3), scrimController.mBouncerToGoneTransition, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mAlternateBouncerToGoneTransitionViewModel.scrimAlpha, scrimController.mBouncerToGoneScrimAlphaConsumer, scrimController.mMainDispatcher);
        JavaAdapterKt.collectFlow(scrimView, scrimController.mLockscreenToDreamingTransitionViewModel.scrimAlpha, scrimController.mDreamBehindScrimAlphaConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor4 = scrimController.mKeyguardTransitionInteractor;
        KeyguardState keyguardState4 = KeyguardState.LOCKSCREEN;
        SceneKey sceneKey = Scenes.Communal;
        Edge.Companion.m2319create((ContentKey) sceneKey, keyguardState4);
        KeyguardState keyguardState5 = KeyguardState.GLANCEABLE_HUB;
        Edge.StateToState stateToState4 = new Edge.StateToState(keyguardState4, keyguardState5);
        keyguardTransitionInteractor4.getClass();
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor4.transition(stateToState4), scrimController.mGlanceableHubConsumer, scrimController.mMainDispatcher);
        KeyguardTransitionInteractor keyguardTransitionInteractor5 = scrimController.mKeyguardTransitionInteractor;
        Edge.Companion.create((ContentKey) sceneKey, keyguardState4);
        Edge.StateToState stateToState5 = new Edge.StateToState(keyguardState5, keyguardState4);
        keyguardTransitionInteractor5.getClass();
        JavaAdapterKt.collectFlow(scrimView, keyguardTransitionInteractor5.transition(stateToState5), scrimController.mGlanceableHubConsumer, scrimController.mMainDispatcher);
        StateFlow stateFlow = ((WindowRootViewBlurInteractor) scrimController.mWindowRootViewBlurInteractor.get()).isBlurCurrentlySupported;
        ScrimController$$ExternalSyntheticLambda3 scrimController$$ExternalSyntheticLambda32 = new ScrimController$$ExternalSyntheticLambda3(1);
        scrimController$$ExternalSyntheticLambda32.f$0 = scrimController;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(scrimView, stateFlow, scrimController$$ExternalSyntheticLambda32);
        LightRevealScrim lightRevealScrim = this.mLightRevealScrim;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda15 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(6);
        centralSurfacesImpl$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        lightRevealScrim.isScrimOpaqueChangedListener = centralSurfacesImpl$$ExternalSyntheticLambda15;
        ScreenOffAnimationController screenOffAnimationController = this.mScreenOffAnimationController;
        Iterator it = screenOffAnimationController.animations.iterator();
        while (it.hasNext()) {
            ((ScreenOffAnimation) it.next()).initialize(this, shadeSurface, lightRevealScrim);
        }
        screenOffAnimationController.wakefulnessLifecycle.mObservers.add(screenOffAnimationController);
        ShadeController shadeController = this.mShadeController;
        Objects.requireNonNull(shadeController);
        CentralSurfacesImpl$$ExternalSyntheticLambda24 centralSurfacesImpl$$ExternalSyntheticLambda24 = new CentralSurfacesImpl$$ExternalSyntheticLambda24(0);
        centralSurfacesImpl$$ExternalSyntheticLambda24.f$0 = shadeController;
        VarHandle.storeStoreFence();
        shadeSurface.initDependencies(this, centralSurfacesImpl$$ExternalSyntheticLambda24, this.mHeadsUpManager);
        View viewFindViewById = getNotificationShadeWindowViewController().mView.findViewById(R.id.qs_frame);
        if (viewFindViewById != null) {
            FragmentHostManager fragmentHostManager = fragmentService.getFragmentHostManager(viewFindViewById);
            ExtensionControllerImpl.ExtensionBuilder extensionBuilderNewExtension$1 = this.mExtensionController.newExtension$1();
            extensionBuilderNewExtension$1.withPlugin(QS.class);
            CentralSurfacesImpl$$ExternalSyntheticLambda25 centralSurfacesImpl$$ExternalSyntheticLambda25 = new CentralSurfacesImpl$$ExternalSyntheticLambda25();
            centralSurfacesImpl$$ExternalSyntheticLambda25.f$0 = this;
            VarHandle.storeStoreFence();
            extensionBuilderNewExtension$1.withDefault(centralSurfacesImpl$$ExternalSyntheticLambda25);
            ExtensionControllerImpl.ExtensionImpl extensionImplBuild = extensionBuilderNewExtension$1.build();
            ExtensionFragmentListener extensionFragmentListener = new ExtensionFragmentListener();
            FragmentHostManager fragmentHostManager2 = fragmentService.getFragmentHostManager(viewFindViewById);
            extensionFragmentListener.mFragmentHostManager = fragmentHostManager2;
            extensionFragmentListener.mExtension = extensionImplBuild;
            fragmentHostManager2.mFragments.getFragmentManager().beginTransaction().replace(R.id.qs_frame, (Fragment) extensionImplBuild.mItem, QS.TAG).commit();
            extensionImplBuild.mItem = null;
            VarHandle.storeStoreFence();
            extensionImplBuild.mCallbacks.add(extensionFragmentListener);
            NotificationShadeWindowView notificationShadeWindowView6 = getNotificationShadeWindowViewController().mView;
            NotificationShadeDepthController notificationShadeDepthController2 = (NotificationShadeDepthController) this.mNotificationShadeDepthControllerLazy.get();
            BrightnessSliderController.BrightnessSliderControllerFactory brightnessSliderControllerFactory = this.mBrightnessSliderFactory;
            CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda16 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(0);
            centralSurfacesImpl$$ExternalSyntheticLambda16.f$0 = this;
            VarHandle.storeStoreFence();
            BrightnessMirrorController brightnessMirrorController = new BrightnessMirrorController();
            brightnessMirrorController.mBrightnessMirrorListeners = new ArraySet();
            brightnessMirrorController.mInt2Cache = new int[2];
            brightnessMirrorController.mLastBrightnessSliderWidth = -1;
            brightnessMirrorController.mStatusBarWindow = notificationShadeWindowView6;
            brightnessMirrorController.mToggleSliderFactory = brightnessSliderControllerFactory;
            FrameLayout frameLayout = (FrameLayout) notificationShadeWindowView6.findViewById(R.id.brightness_mirror_container);
            brightnessMirrorController.mBrightnessMirror = frameLayout;
            BrightnessSliderController brightnessSliderControllerCreate = brightnessSliderControllerFactory.create(frameLayout.getContext(), brightnessMirrorController.mBrightnessMirror);
            brightnessSliderControllerCreate.init();
            brightnessMirrorController.mBrightnessMirror.addView(brightnessSliderControllerCreate.mView, -1, -2);
            brightnessMirrorController.mToggleSliderController = brightnessSliderControllerCreate;
            brightnessMirrorController.mNotificationPanel = shadeSurface;
            brightnessMirrorController.mDepthController = notificationShadeDepthController2;
            BrightnessMirrorController$$ExternalSyntheticLambda0 brightnessMirrorController$$ExternalSyntheticLambda0 = new BrightnessMirrorController$$ExternalSyntheticLambda0();
            brightnessMirrorController$$ExternalSyntheticLambda0.f$0 = brightnessMirrorController;
            VarHandle.storeStoreFence();
            shadeSurface.setAlphaChangeAnimationEndAction(brightnessMirrorController$$ExternalSyntheticLambda0);
            brightnessMirrorController.mVisibilityCallback = centralSurfacesImpl$$ExternalSyntheticLambda16;
            brightnessMirrorController.updateResources();
            VarHandle.storeStoreFence();
            this.mBrightnessMirrorController = brightnessMirrorController;
            CentralSurfacesImpl$$ExternalSyntheticLambda26 centralSurfacesImpl$$ExternalSyntheticLambda26 = new CentralSurfacesImpl$$ExternalSyntheticLambda26();
            centralSurfacesImpl$$ExternalSyntheticLambda26.f$0 = this;
            VarHandle.storeStoreFence();
            fragmentHostManager.addTagListener(QS.TAG, centralSurfacesImpl$$ExternalSyntheticLambda26);
        }
        View viewFindViewById2 = getNotificationShadeWindowViewController().mView.findViewById(R.id.report_rejected_touch);
        this.mReportRejectedTouch = viewFindViewById2;
        if (viewFindViewById2 != null) {
            updateReportRejectedTouchVisibility();
            View view = this.mReportRejectedTouch;
            CentralSurfacesImpl$$ExternalSyntheticLambda27 centralSurfacesImpl$$ExternalSyntheticLambda27 = new CentralSurfacesImpl$$ExternalSyntheticLambda27();
            centralSurfacesImpl$$ExternalSyntheticLambda27.f$0 = this;
            VarHandle.storeStoreFence();
            view.setOnClickListener(centralSurfacesImpl$$ExternalSyntheticLambda27);
        }
        if (!this.mPowerManager.isInteractive()) {
            this.mBroadcastReceiver.onReceive(this.mContext, new Intent("android.intent.action.SCREEN_OFF"));
        }
        this.mGestureWakeLock = this.mPowerManager.newWakeLock(10, "sysui:GestureWakeLock");
        registerBroadcastReceiver();
        ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).addCallback(anonymousClass15);
        anonymousClass15.onUserSetupChanged();
        ThreadedRenderer.overrideProperty("disableProfileBars", "true");
        ThreadedRenderer.overrideProperty("ambientRatio", String.valueOf(1.5f));
        notificationShadeWindowControllerImpl.mLp = notificationShadeWindowControllerImpl.mShadeWindowLayoutParams;
        WindowContext context = notificationShadeWindowControllerImpl.mWindowRootView.getContext();
        WindowContext windowContext = context instanceof WindowContext ? context : null;
        if (windowContext != null) {
            windowContext.attachWindow(notificationShadeWindowControllerImpl.mWindowRootView);
        }
        notificationShadeWindowControllerImpl.mWindowManager.addView(notificationShadeWindowControllerImpl.mWindowRootView, notificationShadeWindowControllerImpl.mLp);
        if (windowContext != null) {
            windowContext.setFallbackWindowType(1003);
        }
        if (notificationShadeWindowControllerImpl.mWindowRootView.getWindowInsetsController() != null) {
            notificationShadeWindowControllerImpl.mWindowRootView.getWindowInsetsController().setSystemBarsBehavior(2);
        }
        notificationShadeWindowControllerImpl.mLpChanged.copyFrom(notificationShadeWindowControllerImpl.mLp);
        NotificationShadeWindowControllerImpl.SettingsObserver settingsObserver = notificationShadeWindowControllerImpl.new SettingsObserver(new Handler());
        Context context2 = notificationShadeWindowControllerImpl.mContext;
        context2.getContentResolver().registerContentObserver(Settings.System.getUriFor("accelerometer_rotation"), false, settingsObserver);
        context2.getContentResolver().registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "lockscreen_rotation"), false, settingsObserver);
        notificationShadeWindowControllerImpl.onThemeChanged();
        KeyguardViewMediator keyguardViewMediator = notificationShadeWindowControllerImpl.mKeyguardViewMediator;
        if (keyguardViewMediator.mShowing && !keyguardViewMediator.mOccluded) {
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.keyguardShowing = true;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        }
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag3 = StatusBarConnectedDisplays.FLAG;
        if (!desktopExperienceFlag3.isTrue()) {
            ((StatusBarWindowControllerImpl) ((StatusBarWindowController) this.mStatusBarWindowControllerStore.getDefaultDisplay())).attach();
        }
        ActivityTransitionAnimator activityTransitionAnimator = this.mActivityTransitionAnimator;
        activityTransitionAnimator.callback = this.mActivityTransitionAnimatorCallback;
        activityTransitionAnimator.listeners.add(this.mActivityTransitionAnimatorListener);
        NotificationRemoteInputManager notificationRemoteInputManager = this.mRemoteInputManager;
        NotificationShadeWindowController notificationShadeWindowController = this.mNotificationShadeWindowController;
        RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
        if (remoteInputController != null) {
            Objects.requireNonNull(notificationShadeWindowController);
            remoteInputController.mCallbacks.add(notificationShadeWindowController);
        } else {
            notificationRemoteInputManager.mControllerCallbacks.add(notificationShadeWindowController);
        }
        NotificationGutsManager notificationGutsManager = this.mGutsManager;
        Lazy lazy2 = this.mNotificationActivityStarterLazy;
        notificationGutsManager.mNotificationActivityStarter = (NotificationActivityStarter) lazy2.get();
        ShadeController shadeController2 = this.mShadeController;
        Lazy lazy3 = this.mPresenterLazy;
        ((BaseShadeControllerImpl) shadeController2).notifPresenter = (StatusBarNotificationPresenter) lazy3.get();
        this.mNotificationsController.initialize((StatusBarNotificationPresenter) lazy3.get(), this.mNotifListContainer, (NotificationActivityStarter) lazy2.get());
        this.mWindowRootViewVisibilityInteractor.notificationPresenter = (StatusBarNotificationPresenter) lazy3.get();
        if (desktopExperienceFlag3.isTrue()) {
            registerStatusBarResult = registerStatusBarResult2;
        } else {
            registerStatusBarResult = registerStatusBarResult2;
            if ((registerStatusBarResult.mTransientBarTypes & WindowInsets.Type.statusBars()) != 0) {
                StateFlowImpl stateFlowImpl = ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) this.mStatusBarModeRepository.getDefaultDisplay()))._isTransientShown;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
            }
            this.mCommandQueueCallbacks.getClass();
            this.mCommandQueueCallbacks.getClass();
            int size = registerStatusBarResult.mIcons.size();
            for (int i5 = 0; i5 < size; i5++) {
                this.mCommandQueue.setIcon((String) registerStatusBarResult.mIcons.keyAt(i5), (StatusBarIcon) registerStatusBarResult.mIcons.valueAt(i5));
            }
        }
        if (this.mWallpaperSupported) {
            try {
                IWallpaperManager.Stub.asInterface(ServiceManager.getService("wallpaper")).setInAmbientMode(false, 0L);
            } catch (RemoteException unused) {
            }
        }
        PhoneStatusBarPolicy phoneStatusBarPolicy = this.mIconPolicy;
        phoneStatusBarPolicy.getClass();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.HEADSET_PLUG");
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.telecom.action.CURRENT_TTY_MODE_CHANGED");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
        intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
        intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
        intentFilter.addAction("android.intent.action.PROFILE_ACCESSIBLE");
        intentFilter.addAction("android.intent.action.PROFILE_INACCESSIBLE");
        phoneStatusBarPolicy.mBroadcastDispatcher.registerReceiverWithHandler(phoneStatusBarPolicy.mIntentReceiver, intentFilter, phoneStatusBarPolicy.mHandler);
        PhoneStatusBarPolicy$$ExternalSyntheticLambda3 phoneStatusBarPolicy$$ExternalSyntheticLambda3 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda3();
        phoneStatusBarPolicy$$ExternalSyntheticLambda3.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        phoneStatusBarPolicy.mRingerModeTracker.ringerMode.observeForever(phoneStatusBarPolicy$$ExternalSyntheticLambda3);
        phoneStatusBarPolicy.mRingerModeTracker.ringerModeInternal.observeForever(phoneStatusBarPolicy$$ExternalSyntheticLambda3);
        ((UserTrackerImpl) phoneStatusBarPolicy.mUserTracker).addCallback(phoneStatusBarPolicy.mUserSwitchListener, phoneStatusBarPolicy.mMainExecutor);
        TelecomManager telecomManager = phoneStatusBarPolicy.mTelecomManager;
        if (telecomManager == null) {
            phoneStatusBarPolicy.updateTTY(0);
        } else {
            phoneStatusBarPolicy.updateTTY(telecomManager.getCurrentTtyMode());
        }
        phoneStatusBarPolicy.updateBluetooth();
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(null, phoneStatusBarPolicy.mSlotAlarmClock, R.drawable.stat_sys_alarm);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotAlarmClock, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(null, phoneStatusBarPolicy.mSlotZen, R.drawable.stat_sys_dnd);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotZen, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_ringer_vibrate), phoneStatusBarPolicy.mSlotVibrate, R.drawable.stat_sys_ringer_vibrate);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotVibrate, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_ringer_silent), phoneStatusBarPolicy.mSlotMute, R.drawable.stat_sys_ringer_silent);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotMute, false);
        phoneStatusBarPolicy.updateVolumeZen();
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.connected_display_icon_desc), phoneStatusBarPolicy.mSlotConnectedDisplay, R.drawable.stat_sys_connected_display);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotConnectedDisplay, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_status_bar_hotspot), phoneStatusBarPolicy.mSlotHotspot, R.drawable.stat_sys_hotspot);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotHotspot, phoneStatusBarPolicy.mHotspot.isHotspotEnabled());
        phoneStatusBarPolicy.updateProfileIcon();
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_data_saver_on), phoneStatusBarPolicy.mSlotDataSaver, R.drawable.stat_sys_data_saver);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotDataSaver, false);
        Resources resources = phoneStatusBarPolicy.mResources;
        PrivacyType privacyType = PrivacyType.TYPE_MICROPHONE;
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.ongoing_privacy_chip_content_multiple_apps, resources.getString(privacyType.getNameId())), phoneStatusBarPolicy.mSlotMicrophone, privacyType.getIconId());
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotMicrophone, false);
        Resources resources2 = phoneStatusBarPolicy.mResources;
        PrivacyType privacyType2 = PrivacyType.TYPE_CAMERA;
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.ongoing_privacy_chip_content_multiple_apps, resources2.getString(privacyType2.getNameId())), phoneStatusBarPolicy.mSlotCamera, privacyType2.getIconId());
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotCamera, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_location_active), phoneStatusBarPolicy.mSlotLocation, PhoneStatusBarPolicy.LOCATION_STATUS_ICON_ID);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotLocation, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(phoneStatusBarPolicy.mResources.getString(R.string.accessibility_sensors_off_active), phoneStatusBarPolicy.mSlotSensorsOff, R.drawable.stat_sys_sensors_off);
        StatusBarIconController statusBarIconController = phoneStatusBarPolicy.mIconController;
        String str = phoneStatusBarPolicy.mSlotSensorsOff;
        SensorPrivacyControllerImpl sensorPrivacyControllerImpl = phoneStatusBarPolicy.mSensorPrivacyController;
        synchronized (sensorPrivacyControllerImpl.mLock) {
            z = sensorPrivacyControllerImpl.mSensorPrivacyEnabled;
        }
        ((StatusBarIconControllerImpl) statusBarIconController).setIconVisibility(str, z);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(null, phoneStatusBarPolicy.mSlotScreenRecord, R.drawable.stat_sys_screen_record);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotScreenRecord, false);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIcon(null, phoneStatusBarPolicy.mSlotFirewall, R.drawable.stat_sys_firewall);
        ((StatusBarIconControllerImpl) phoneStatusBarPolicy.mIconController).setIconVisibility(phoneStatusBarPolicy.mSlotFirewall, phoneStatusBarPolicy.mFirewallVisible);
        ((RotationLockControllerImpl) phoneStatusBarPolicy.mRotationLockController).addCallback(phoneStatusBarPolicy);
        phoneStatusBarPolicy.mBluetooth.addCallback(phoneStatusBarPolicy);
        ((DeviceProvisionedControllerImpl) phoneStatusBarPolicy.mProvisionedController).addCallback(phoneStatusBarPolicy);
        phoneStatusBarPolicy.mCurrentUserSetup = ((DeviceProvisionedControllerImpl) phoneStatusBarPolicy.mProvisionedController).isCurrentUserSetup();
        JavaAdapter javaAdapter2 = phoneStatusBarPolicy.mJavaAdapter;
        Flow flow3 = phoneStatusBarPolicy.mZenModeInteractor.mainActiveMode;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda4 phoneStatusBarPolicy$$ExternalSyntheticLambda4 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda4(0);
        phoneStatusBarPolicy$$ExternalSyntheticLambda4.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        javaAdapter2.alwaysCollectFlow(flow3, phoneStatusBarPolicy$$ExternalSyntheticLambda4);
        ((ZenModeControllerImpl) phoneStatusBarPolicy.mZenController).addCallback(phoneStatusBarPolicy.mZenControllerCallback);
        phoneStatusBarPolicy.mHotspot.addCallback(phoneStatusBarPolicy.mHotspotCallback);
        phoneStatusBarPolicy.mNextAlarmController.addCallback(phoneStatusBarPolicy.mNextAlarmCallback);
        phoneStatusBarPolicy.mDataSaver.addCallback(phoneStatusBarPolicy);
        ((KeyguardStateControllerImpl) phoneStatusBarPolicy.mKeyguardStateController).addCallback(phoneStatusBarPolicy);
        phoneStatusBarPolicy.mPrivacyItemController.addCallback(phoneStatusBarPolicy);
        phoneStatusBarPolicy.mSensorPrivacyController.addCallback(phoneStatusBarPolicy.mSensorPrivacyListener);
        ((LocationControllerImpl) phoneStatusBarPolicy.mLocationController).addCallback(phoneStatusBarPolicy);
        JavaAdapter javaAdapter3 = phoneStatusBarPolicy.mJavaAdapter;
        Flow flow4 = phoneStatusBarPolicy.mConnectedDisplayInteractor.connectedDisplayState;
        PhoneStatusBarPolicy$$ExternalSyntheticLambda4 phoneStatusBarPolicy$$ExternalSyntheticLambda42 = new PhoneStatusBarPolicy$$ExternalSyntheticLambda4(1);
        phoneStatusBarPolicy$$ExternalSyntheticLambda42.f$0 = phoneStatusBarPolicy;
        VarHandle.storeStoreFence();
        javaAdapter3.alwaysCollectFlow(flow4, phoneStatusBarPolicy$$ExternalSyntheticLambda42);
        phoneStatusBarPolicy.mCommandQueue.addCallback((CommandQueue.Callbacks) phoneStatusBarPolicy);
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2();
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(anonymousClass22);
        Trace.beginSection("CentralSurfaces#startKeyguard");
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        AnonymousClass17 anonymousClass17 = this.mStateListener;
        synchronized (statusBarStateControllerImpl.mListeners) {
            statusBarStateControllerImpl.addListenerInternalLocked(anonymousClass17, 0);
        }
        BiometricUnlockController biometricUnlockController = (BiometricUnlockController) this.mBiometricUnlockControllerLazy.get();
        this.mBiometricUnlockController = biometricUnlockController;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        biometricUnlockController.mBiometricUnlockEventsListeners.add(anonymousClass6);
        KeyguardViewMediator keyguardViewMediator2 = this.mKeyguardViewMediator;
        ShadeSurface shadeSurface2 = this.mShadeSurface;
        ShadeExpansionStateManager shadeExpansionStateManager = this.mShadeExpansionStateManager;
        BiometricUnlockController biometricUnlockController2 = this.mBiometricUnlockController;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mStackScroller;
        keyguardViewMediator2.mCentralSurfaces = this;
        Lazy lazy4 = keyguardViewMediator2.mKeyguardViewControllerLazy;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) lazy4.get();
        statusBarKeyguardViewManager.mCentralSurfaces = this;
        statusBarKeyguardViewManager.mBiometricUnlockController = biometricUnlockController2;
        PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor = statusBarKeyguardViewManager.mPrimaryBouncerCallbackInteractor;
        StatusBarKeyguardViewManager.AnonymousClass1 anonymousClass13 = statusBarKeyguardViewManager.mExpansionCallback;
        if (!primaryBouncerCallbackInteractor.expansionCallbacks.contains(anonymousClass13)) {
            primaryBouncerCallbackInteractor.expansionCallbacks.add(anonymousClass13);
        }
        statusBarKeyguardViewManager.mShadeLockscreenInteractor = shadeSurface2;
        if (shadeExpansionStateManager != null) {
            statusBarKeyguardViewManager.onPanelExpansionChanged(shadeExpansionStateManager.addExpansionListener(statusBarKeyguardViewManager));
        }
        statusBarKeyguardViewManager.mNotificationContainer = notificationStackScrollLayout;
        statusBarKeyguardViewManager.mCentralSurfacesRegistered = true;
        Lazy lazy5 = statusBarKeyguardViewManager.mSecureLockDeviceInteractor;
        JavaAdapter javaAdapter4 = statusBarKeyguardViewManager.mJavaAdapter;
        statusBarKeyguardViewManager.mKeyguardUpdateManager.registerCallback(statusBarKeyguardViewManager.mUpdateMonitorCallback);
        statusBarKeyguardViewManager.mStatusBarStateController.addCallback((StatusBarStateController.StateListener) statusBarKeyguardViewManager);
        statusBarKeyguardViewManager.mConfigurationController.addCallback(statusBarKeyguardViewManager);
        statusBarKeyguardViewManager.mGesturalNav = QuickStepContract.isGesturalMode(statusBarKeyguardViewManager.mNavigationModeController.addListener(statusBarKeyguardViewManager));
        FoldAodAnimationController foldAodAnimationController = statusBarKeyguardViewManager.mFoldAodAnimationController;
        if (foldAodAnimationController != null) {
            foldAodAnimationController.statusListeners.add(statusBarKeyguardViewManager);
        }
        Job job = statusBarKeyguardViewManager.mListenForCanShowAlternateBouncer;
        if (job != null) {
            job.cancel(null);
        }
        statusBarKeyguardViewManager.mListenForCanShowAlternateBouncer = null;
        ReadonlyStateFlow readonlyStateFlow4 = statusBarKeyguardViewManager.mAlternateBouncerInteractor.canShowAlternateBouncer;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 statusBarKeyguardViewManager$$ExternalSyntheticLambda3 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda3(0);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda3.f$0 = statusBarKeyguardViewManager;
        VarHandle.storeStoreFence();
        statusBarKeyguardViewManager.mListenForCanShowAlternateBouncer = JavaAdapter.alwaysCollectFlow(javaAdapter4.applicationScope, readonlyStateFlow4, statusBarKeyguardViewManager$$ExternalSyntheticLambda3);
        ReadonlyStateFlow readonlyStateFlow5 = ((SecureLockDeviceInteractor) lazy5.get()).isSecureLockDeviceEnabled;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 statusBarKeyguardViewManager$$ExternalSyntheticLambda32 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda3(1);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda32.f$0 = statusBarKeyguardViewManager;
        VarHandle.storeStoreFence();
        javaAdapter4.alwaysCollectFlow(readonlyStateFlow5, statusBarKeyguardViewManager$$ExternalSyntheticLambda32);
        ReadonlyStateFlow readonlyStateFlow6 = ((SecureLockDeviceInteractor) lazy5.get()).isFullyUnlockedAndReadyToDismiss;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 statusBarKeyguardViewManager$$ExternalSyntheticLambda33 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda3(2);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda33.f$0 = statusBarKeyguardViewManager;
        VarHandle.storeStoreFence();
        javaAdapter4.alwaysCollectFlow(readonlyStateFlow6, statusBarKeyguardViewManager$$ExternalSyntheticLambda33);
        ReadonlyStateFlow readonlyStateFlow7 = ((SecureLockDeviceInteractor) lazy5.get()).isBiometricAuthVisible;
        StatusBarKeyguardViewManager$$ExternalSyntheticLambda3 statusBarKeyguardViewManager$$ExternalSyntheticLambda34 = new StatusBarKeyguardViewManager$$ExternalSyntheticLambda3(3);
        statusBarKeyguardViewManager$$ExternalSyntheticLambda34.f$0 = statusBarKeyguardViewManager;
        VarHandle.storeStoreFence();
        javaAdapter4.alwaysCollectFlow(readonlyStateFlow7, statusBarKeyguardViewManager$$ExternalSyntheticLambda34);
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardStateControllerCallback);
        KeyguardIndicationController keyguardIndicationController = this.mKeyguardIndicationController;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager2 = this.mStatusBarKeyguardViewManager;
        keyguardIndicationController.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager2;
        this.mBiometricUnlockController.mKeyguardViewController = statusBarKeyguardViewManager2;
        NotificationRemoteInputManager notificationRemoteInputManager2 = this.mRemoteInputManager;
        RemoteInputController remoteInputController2 = notificationRemoteInputManager2.mRemoteInputController;
        if (remoteInputController2 != null) {
            Objects.requireNonNull(statusBarKeyguardViewManager2);
            remoteInputController2.mCallbacks.add(statusBarKeyguardViewManager2);
        } else {
            notificationRemoteInputManager2.mControllerCallbacks.add(statusBarKeyguardViewManager2);
        }
        Trace.endSection();
        this.mKeyguardUpdateMonitor.registerCallback(this.mUpdateCallback);
        DozeServiceHost dozeServiceHost = this.mDozeServiceHost;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager3 = this.mStatusBarKeyguardViewManager;
        NotificationShadeWindowViewController notificationShadeWindowViewController3 = getNotificationShadeWindowViewController();
        View view2 = this.mAmbientIndicationContainer;
        dozeServiceHost.mCentralSurfaces = this;
        dozeServiceHost.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager3;
        dozeServiceHost.mNotificationShadeWindowViewController = notificationShadeWindowViewController3;
        dozeServiceHost.mAmbientIndicationContainer = view2;
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mBatteryController.observe(this.mLifecycle, this.mBatteryStateChangeCallback);
        this.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
        this.mAccessibilityFloatingMenuController.init();
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            int i6 = registerStatusBarResult.mDisabledFlags1;
            int i7 = registerStatusBarResult.mDisabledFlags2;
            InitController initController = this.mInitController;
            CentralSurfacesImpl$$ExternalSyntheticLambda13 centralSurfacesImpl$$ExternalSyntheticLambda132 = new CentralSurfacesImpl$$ExternalSyntheticLambda13();
            centralSurfacesImpl$$ExternalSyntheticLambda132.f$0 = this;
            centralSurfacesImpl$$ExternalSyntheticLambda132.f$1 = i6;
            centralSurfacesImpl$$ExternalSyntheticLambda132.f$2 = i7;
            VarHandle.storeStoreFence();
            initController.addPostInitTask(centralSurfacesImpl$$ExternalSyntheticLambda132);
        }
        registerCallbacks();
        this.mFalsingManager.addFalsingBeliefListener(this.mFalsingBeliefListener);
        PluginManager pluginManager = this.mPluginManager;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.mOverlays = new ArraySet();
        VarHandle.storeStoreFence();
        pluginManager.addPluginListener(anonymousClass3, OverlayPlugin.class, true);
        Optional optional2 = this.mStartingSurfaceOptional;
        CentralSurfacesImpl$$ExternalSyntheticLambda1 centralSurfacesImpl$$ExternalSyntheticLambda18 = new CentralSurfacesImpl$$ExternalSyntheticLambda1(2);
        centralSurfacesImpl$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(centralSurfacesImpl$$ExternalSyntheticLambda18);
    }

    public final void updateBubblesVisibility() {
        StatusBarMode statusBarMode = (StatusBarMode) ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) this.mStatusBarModeRepository.getDefaultDisplay())).statusBarMode.$$delegate_0.getValue();
        Optional optional = this.mBubblesOptional;
        CentralSurfacesImpl$$ExternalSyntheticLambda15 centralSurfacesImpl$$ExternalSyntheticLambda15 = new CentralSurfacesImpl$$ExternalSyntheticLambda15();
        centralSurfacesImpl$$ExternalSyntheticLambda15.f$0 = this;
        centralSurfacesImpl$$ExternalSyntheticLambda15.f$1 = statusBarMode;
        VarHandle.storeStoreFence();
        optional.ifPresent(centralSurfacesImpl$$ExternalSyntheticLambda15);
    }

    public final void updateDozingState() {
        boolean z = false;
        if (Trace.isTagEnabled(4096L)) {
            Trace.asyncTraceForTrackEnd(4096L, "Dozing", 0);
            Trace.asyncTraceForTrackBegin(4096L, "Dozing", String.valueOf(this.mDozing), 0);
        }
        Trace.beginSection("CentralSurfaces#updateDozingState");
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        keyguardStateController.getClass();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        boolean z2 = keyguardStateControllerImpl.mShowing;
        DozeParameters dozeParameters = this.mDozeParameters;
        boolean z3 = (z2 && !keyguardStateControllerImpl.mOccluded) || (this.mDozing && dozeParameters.mScreenOffAnimationController.shouldDelayKeyguardShow());
        boolean z4 = this.mDozing;
        if ((!z4 && this.mDozeServiceHost.mAnimateWakeup && this.mBiometricUnlockController.mMode != 1) || (z4 && dozeParameters.mControlScreenOffAnimation && z3)) {
            z = true;
        }
        this.mShadeSurface.setDozing(z4, z);
        Trace.endSection();
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean updateIsKeyguard(boolean r17) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.updateIsKeyguard(boolean):boolean");
    }

    public final void updateNotificationPanelTouchState() {
        boolean zIsGoingToSleep = isGoingToSleep();
        DozeParameters dozeParameters = this.mDozeParameters;
        boolean z = !(this.mDeviceInteractive || this.mDozeServiceHost.mPulsing) || (zIsGoingToSleep && !dozeParameters.mControlScreenOffAnimation);
        boolean zIsGoingToSleep2 = isGoingToSleep();
        boolean z2 = !dozeParameters.mControlScreenOffAnimation;
        boolean z3 = !this.mDeviceInteractive;
        boolean z4 = true ^ this.mDozeServiceHost.mPulsing;
        LogBuffer logBuffer = this.mShadeLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = zIsGoingToSleep2;
        logMessageImpl.bool3 = z2;
        logMessageImpl.bool4 = z3;
        logMessageImpl.str1 = String.valueOf(z4);
        logBuffer.commit(logMessageObtain);
        this.mShadeSurface.setTouchAndAnimationDisabled(z);
    }

    public final void updatePanelExpansionForKeyguard() {
        if (this.mState != 1 || this.mBiometricUnlockController.mMode == 1 || this.mBouncerShowing) {
            return;
        }
        this.mShadeController.instantExpandShade();
    }

    public final void updateReportRejectedTouchVisibility() {
        View view = this.mReportRejectedTouch;
        if (view == null) {
            return;
        }
        if (this.mState == 1 && !this.mDozing) {
            this.mFalsingCollector.getClass();
        }
        view.setVisibility(4);
    }

    public final void updateResources() {
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            QSPanelController qSPanelController = this.mQSPanelController;
            if (qSPanelController != null) {
                ((QSPanel) qSPanelController.mView).updateResources();
            }
            ShadeSurface shadeSurface = this.mShadeSurface;
            if (shadeSurface != null) {
                shadeSurface.updateResources();
            }
        }
        BrightnessMirrorController brightnessMirrorController = this.mBrightnessMirrorController;
        if (brightnessMirrorController != null) {
            brightnessMirrorController.updateResources();
        }
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null) {
            StateFlowImpl stateFlowImpl = statusBarKeyguardViewManager.mPrimaryBouncerInteractor.repository._resourceUpdateRequests;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
        }
        this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @Override // com.android.systemui.statusbar.phone.CentralSurfaces
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateScrimController() {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.updateScrimController():void");
    }

    public final void updateTheme() {
        Executor executor = this.mUiBgExecutor;
        CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4 = new CentralSurfacesImpl$$ExternalSyntheticLambda4(4);
        centralSurfacesImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(centralSurfacesImpl$$ExternalSyntheticLambda4);
        int i = this.mColorExtractor.mNeutralColorsLock.supportsDarkText() ? R.style.Theme_SystemUI_LightWallpaper : R.style.Theme_SystemUI;
        if (this.mContext.getThemeResId() != i) {
            this.mContext.setTheme(i);
            this.mConfigurationController.notifyThemeChanged();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onUnlockedChanged() {
            this.this$0.logStateToEventlog();
        }

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardGoingAwayChanged() {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$20, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass20 implements ActivityTransitionAnimator.Listener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationEnd() {
            ((NotificationShadeDepthController) this.this$0.mNotificationShadeDepthControllerLazy.get()).setBlursDisabledForAppLaunch(false);
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationProgress(float f) {
            NotificationShadeDepthController notificationShadeDepthController = (NotificationShadeDepthController) this.this$0.mNotificationShadeDepthControllerLazy.get();
            if (f < 0.98f) {
                notificationShadeDepthController.getClass();
            } else if (notificationShadeDepthController.shadeAnimation.radius > 0.0f) {
                notificationShadeDepthController.setBlursDisabledForAppLaunch(true);
            }
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Listener
        public final void onTransitionAnimationStart() {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$17, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass17 implements StatusBarStateController.StateListener {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozingChanged(boolean z) {
            Trace.beginSection("CentralSurfaces#updateDozing");
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mDozing = z;
            centralSurfacesImpl.mShadeSurface.resetViews((centralSurfacesImpl.mDozeServiceHost.mDozingRequested && centralSurfacesImpl.mDozeParameters.mControlScreenOffAnimation) && z);
            KeyguardViewMediator keyguardViewMediator = centralSurfacesImpl.mKeyguardViewMediator;
            boolean z2 = centralSurfacesImpl.mDozing;
            if (z2 != keyguardViewMediator.mDozing) {
                keyguardViewMediator.mDozing = z2;
                if (!z2) {
                    keyguardViewMediator.mAnimatingScreenOff = false;
                }
                if (keyguardViewMediator.mShowing || !keyguardViewMediator.mPendingLock || !keyguardViewMediator.mDozeParameters.canControlUnlockedScreenOff()) {
                    keyguardViewMediator.setShowingLocked(keyguardViewMediator.mShowing, "setDozing", false);
                }
            }
            centralSurfacesImpl.updateDozingState();
            centralSurfacesImpl.mDozeServiceHost.updateDozing();
            centralSurfacesImpl.updateScrimController();
            centralSurfacesImpl.updateReportRejectedTouchVisibility();
            Trace.endSection();
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            CentralSurfacesImpl centralSurfacesImpl = this.this$0;
            centralSurfacesImpl.mState = i;
            centralSurfacesImpl.updateReportRejectedTouchVisibility();
            centralSurfacesImpl.mDozeServiceHost.updateDozing();
            centralSurfacesImpl.updateTheme();
            centralSurfacesImpl.mNavigationBarController.touchAutoDim(centralSurfacesImpl.mDisplayId);
            Trace.beginSection("CentralSurfaces#updateKeyguardState");
            if (centralSurfacesImpl.mState == 1) {
                centralSurfacesImpl.mShadeSurface.cancelPendingCollapse();
            }
            centralSurfacesImpl.updateDozingState();
            centralSurfacesImpl.checkBarModes$1();
            centralSurfacesImpl.updateScrimController();
            Trace.endSection();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onStatePreChange(int r2, int r3) {
            /*
                r1 = this;
                com.android.systemui.statusbar.phone.CentralSurfacesImpl r1 = r1.this$0
                com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor r2 = r1.mWindowRootViewVisibilityInteractor
                kotlinx.coroutines.flow.ReadonlyStateFlow r2 = r2.isLockscreenOrShadeVisible
                kotlinx.coroutines.flow.StateFlow r2 = r2.$$delegate_0
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L26
                r2 = 2
                if (r3 == r2) goto L21
                com.android.systemui.statusbar.StatusBarStateControllerImpl r2 = r1.mStatusBarStateController
                int r0 = r2.mState
                if (r0 != 0) goto L26
                boolean r2 = r2.mLeaveOpenOnKeyguardHide
                if (r2 == 0) goto L26
            L21:
                com.android.internal.statusbar.IStatusBarService r2 = r1.mBarService     // Catch: android.os.RemoteException -> L26
                r2.clearNotificationEffects()     // Catch: android.os.RemoteException -> L26
            L26:
                r2 = 1
                if (r3 != r2) goto L31
                com.android.systemui.statusbar.NotificationRemoteInputManager r2 = r1.mRemoteInputManager
                r2.onPanelCollapsed()
                com.android.systemui.statusbar.phone.CentralSurfacesImpl.m2580$$Nest$mmaybeEscalateHeadsUp(r1)
            L31:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesImpl.AnonymousClass17.onStatePreChange(int, int):void");
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.CentralSurfacesImpl$21, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass21 implements DemoMode {
        public /* synthetic */ CentralSurfacesImpl this$0;

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void onDemoModeFinished() {
            this.this$0.checkBarModes$1();
        }

        @Override // com.android.systemui.demomode.DemoModeCommandReceiver
        public final void dispatchDemoCommand(Bundle bundle, String str) {
        }
    }
}
