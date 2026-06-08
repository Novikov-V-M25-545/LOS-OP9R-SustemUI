package com.android.systemui.statusbar.phone;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.util.Log;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.Utils;
import com.android.systemui.assist.AssistDisclosure;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.charging.WirelessChargingAnimation;
import com.android.systemui.charging.WirelessChargingLayout;
import com.android.systemui.doze.DozeHost$Callback;
import com.android.systemui.emergency.EmergencyGestureModule$emergencyGestureIntentFactory$1;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.recents.ScreenPinningRequest;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.BaseShadeControllerImpl;
import com.android.systemui.shade.QuickSettingsController;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputQuickSettingsDisabler;
import com.android.systemui.surfaceeffects.ripple.RippleShader;
import com.android.systemui.surfaceeffects.ripple.RippleView;
import com.android.systemui.topui.TopUiControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.MessageRouterImpl;
import com.android.systemui.util.concurrency.MessageRouterImpl$$ExternalSyntheticLambda0;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.systemui.wallet.controller.QuickAccessWalletController;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CentralSurfacesCommandQueueCallbacks implements CommandQueue.Callbacks {
    public static final VibrationAttributes HARDWARE_FEEDBACK_VIBRATION_ATTRIBUTES = VibrationAttributes.createForUsage(50);
    public ActivityStarter mActivityStarter;
    public AssistManager mAssistManager;
    public VibrationEffect mCameraLaunchGestureVibrationEffect;
    public Lazy mCameraLauncherLazy;
    public CentralSurfaces mCentralSurfaces;
    public CommandQueue mCommandQueue;
    public Context mContext;
    public DeviceProvisionedController mDeviceProvisionedController;
    public int mDisabled1;
    public int mDisabled2;
    public int mDisplayId;
    public DozeServiceHost mDozeServiceHost;
    public EmergencyGestureModule$emergencyGestureIntentFactory$1 mEmergencyGestureIntentFactory;
    public HeadsUpManager mHeadsUpManager;
    public KeyguardInteractor mKeyguardInteractor;
    public KeyguardStateController mKeyguardStateController;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public MetricsLogger mMetricsLogger;
    public NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public PowerManager mPowerManager;
    public QSHostAdapter mQSHost;
    public QuickSettingsController mQsController;
    public RemoteInputQuickSettingsDisabler mRemoteInputQuickSettingsDisabler;
    public ScreenPinningRequest mScreenPinningRequest;
    public ShadeController mShadeController;
    public ShadeHeaderController mShadeHeaderController;
    public Lazy mShadeInteractorLazy;
    public StatusBarHideIconsForBouncerManager mStatusBarHideIconsForBouncerManager;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public UserTracker mUserTracker;
    public boolean mVibrateOnOpening;
    public Optional mVibratorOptional;
    public WakefulnessLifecycle mWakefulnessLifecycle;
    public QuickAccessWalletController mWalletController;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class PowerButtonLaunchGestureTarget {
        public static final /* synthetic */ PowerButtonLaunchGestureTarget[] $VALUES;
        public static final PowerButtonLaunchGestureTarget LAUNCH_CAMERA_ON_GESTURE;
        public static final PowerButtonLaunchGestureTarget LAUNCH_WALLET_ON_GESTURE;

        static {
            PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget = new PowerButtonLaunchGestureTarget("LAUNCH_CAMERA_ON_GESTURE", 0);
            LAUNCH_CAMERA_ON_GESTURE = powerButtonLaunchGestureTarget;
            PowerButtonLaunchGestureTarget powerButtonLaunchGestureTarget2 = new PowerButtonLaunchGestureTarget("LAUNCH_WALLET_ON_GESTURE", 1);
            LAUNCH_WALLET_ON_GESTURE = powerButtonLaunchGestureTarget2;
            $VALUES = new PowerButtonLaunchGestureTarget[]{powerButtonLaunchGestureTarget, powerButtonLaunchGestureTarget2};
        }

        public static PowerButtonLaunchGestureTarget valueOf(String str) {
            return (PowerButtonLaunchGestureTarget) Enum.valueOf(PowerButtonLaunchGestureTarget.class, str);
        }

        public static PowerButtonLaunchGestureTarget[] values() {
            return (PowerButtonLaunchGestureTarget[]) $VALUES.clone();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void addQsTileToFrontOrEnd(ComponentName componentName, boolean z) {
        ((CurrentTilesInteractorImpl) this.mQSHost.interactor).addTile(new TileSpec.CustomTileSpec(componentName, CustomTile.toSpec(componentName)), z ? -1 : 0);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateCollapsePanels(int i, boolean z) {
        this.mShadeController.animateCollapseShade(i, z, false, 1.0f);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateExpandNotificationsPanel() {
        ((BaseShadeControllerImpl) this.mShadeController).animateExpandShade();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void animateExpandSettingsPanel(String str) {
        ((BaseShadeControllerImpl) this.mShadeController).animateExpandQs$1();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void clickTile(ComponentName componentName) {
        Object next;
        if (componentName != null) {
            QSHostAdapter qSHostAdapter = this.mQSHost;
            qSHostAdapter.getClass();
            TileSpec.CustomTileSpec customTileSpec = new TileSpec.CustomTileSpec(componentName, CustomTile.toSpec(componentName));
            Iterator it = ((Iterable) ((CurrentTilesInteractorImpl) qSHostAdapter.interactor).currentTiles.$$delegate_0.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((TileModel) next).spec, customTileSpec)) {
                        break;
                    }
                }
            }
            TileModel tileModel = (TileModel) next;
            if (tileModel != null) {
                tileModel.tile.click(null);
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        ShadeController shadeController = this.mShadeController;
        if (i != this.mDisplayId) {
            return;
        }
        int i4 = this.mDisabled1 ^ i2;
        this.mDisabled1 = i2;
        int iAdjustDisableFlags = this.mRemoteInputQuickSettingsDisabler.adjustDisableFlags(i3);
        int i5 = this.mDisabled2 ^ iAdjustDisableFlags;
        this.mDisabled2 = iAdjustDisableFlags;
        if ((i4 & 65536) != 0 && (65536 & i2) != 0) {
            shadeController.animateCollapseShade(0);
        }
        if ((i4 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0 && (i2 & LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT) != 0) {
            ((HeadsUpManagerImpl) this.mHeadsUpManager).releaseAllImmediately();
        }
        if ((i5 & 4) != 0 && (iAdjustDisableFlags & 4) != 0) {
            shadeController.animateCollapseShade(0);
        }
        ShadeHeaderController shadeHeaderController = this.mShadeHeaderController;
        shadeHeaderController.getClass();
        boolean z2 = (iAdjustDisableFlags & 1) != 0;
        if (z2 == shadeHeaderController.qsDisabled) {
            return;
        }
        shadeHeaderController.qsDisabled = z2;
        shadeHeaderController.updateVisibility$1();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void dismissKeyboardShortcutsMenu() {
        MessageRouterImpl messageRouterImpl = ((CentralSurfacesImpl) this.mCentralSurfaces).mMessageRouter;
        messageRouterImpl.cancelMessages(1027);
        messageRouterImpl.getClass();
        messageRouterImpl.sendMessageDelayed(1027, 0L);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleSystemKey(KeyEvent keyEvent) {
        ShadeController shadeController = this.mShadeController;
        if (this.mCommandQueue.panelsEnabled() && this.mKeyguardUpdateMonitor.mDeviceInteractive) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.mKeyguardStateController;
            if ((!keyguardStateControllerImpl.mShowing || keyguardStateControllerImpl.mOccluded) && ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isCurrentUserSetup()) {
                if (280 == keyEvent.getKeyCode()) {
                    this.mMetricsLogger.action(493);
                    shadeController.animateCollapseShade(0);
                    return;
                }
                if (281 == keyEvent.getKeyCode()) {
                    this.mMetricsLogger.action(494);
                    if (!this.mPanelExpansionInteractor.isFullyCollapsed()) {
                        if (this.mQsController.getExpanded() || shadeController.isExpandingOrCollapsing()) {
                            return;
                        }
                        ((BaseShadeControllerImpl) shadeController).animateExpandQs$1();
                        this.mMetricsLogger.count("panel_open_qs", 1);
                        return;
                    }
                    if (this.mVibrateOnOpening) {
                        vibrateOnNavigationKeyDown();
                    }
                    ((BaseShadeControllerImpl) shadeController).animateExpandShade();
                    this.mNotificationStackScrollLayoutController.mView.mWillExpand = true;
                    ((HeadsUpManagerImpl) this.mHeadsUpManager).unpinAll();
                    this.mMetricsLogger.count("panel_open", 1);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onCameraLaunchGestureDetected(int i) {
        onPowerButtonLaunchGestureTriggered(PowerButtonLaunchGestureTarget.LAUNCH_CAMERA_ON_GESTURE, i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onEmergencyActionLaunchGestureDetected() {
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = this.mStatusBarKeyguardViewManager;
        UserTracker userTracker = this.mUserTracker;
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        Intent intentInvoke = this.mEmergencyGestureIntentFactory.invoke();
        if (intentInvoke == null) {
            Log.wtf("CentralSurfaces", "Couldn't find an app to process the emergency intent.");
            return;
        }
        if (wakefulnessLifecycle.mWakefulness == 3) {
            ((CentralSurfacesImpl) centralSurfaces).mLaunchEmergencyActionOnFinishedGoingToSleep = true;
            return;
        }
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        if (!centralSurfacesImpl.mDeviceInteractive) {
            this.mPowerManager.wakeUp(SystemClock.uptimeMillis(), 4, "com.android.systemui:EMERGENCY_GESTURE");
        }
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            this.mActivityStarter.startActivityDismissingKeyguard(intentInvoke, false, true, true, null, 0, null, ((UserTrackerImpl) userTracker).getUserHandle());
            return;
        }
        if (!centralSurfacesImpl.mDeviceInteractive) {
            centralSurfacesImpl.mGestureWakeLock.acquire(6000L);
        }
        int i = wakefulnessLifecycle.mWakefulness;
        if (i != 2 && i != 1) {
            centralSurfacesImpl.mLaunchEmergencyActionWhenFinishedWaking = true;
            return;
        }
        if (statusBarKeyguardViewManager.isBouncerShowing()) {
            statusBarKeyguardViewManager.reset(true, false);
        }
        this.mContext.startActivityAsUser(intentInvoke, ((UserTrackerImpl) userTracker).getUserHandle());
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onPowerButtonLaunchGestureTriggered(com.android.systemui.statusbar.phone.CentralSurfacesCommandQueueCallbacks.PowerButtonLaunchGestureTarget r18, int r19) {
        /*
            Method dump skipped, instruction units count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.CentralSurfacesCommandQueueCallbacks.onPowerButtonLaunchGestureTriggered(com.android.systemui.statusbar.phone.CentralSurfacesCommandQueueCallbacks$PowerButtonLaunchGestureTarget, int):void");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRecentsAnimationStateChanged(boolean z) {
        ((CentralSurfacesImpl) this.mCentralSurfaces).setInteracting(2, z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onWalletLaunchGestureDetected() {
        onPowerButtonLaunchGestureTriggered(PowerButtonLaunchGestureTarget.LAUNCH_WALLET_ON_GESTURE, -1);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void remQsTile(ComponentName componentName) {
        ((CurrentTilesInteractorImpl) this.mQSHost.interactor).removeTiles(Collections.singletonList(new TileSpec.CustomTileSpec(componentName, CustomTile.toSpec(componentName))));
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setQsTiles(String[] strArr) {
        QSHostAdapter qSHostAdapter = this.mQSHost;
        qSHostAdapter.getSpecs();
        qSHostAdapter.changeTilesByUser(Arrays.stream(strArr).toList());
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setTopAppHidesStatusBar(boolean z) {
        StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.mStatusBarHideIconsForBouncerManager;
        statusBarHideIconsForBouncerManager.topAppHidesStatusBar = z;
        if (!z && statusBarHideIconsForBouncerManager.wereIconsJustHidden) {
            statusBarHideIconsForBouncerManager.wereIconsJustHidden = false;
            statusBarHideIconsForBouncerManager.commandQueue.recomputeDisableFlags(statusBarHideIconsForBouncerManager.displayId, true);
        }
        statusBarHideIconsForBouncerManager.updateHideIconsForBouncer(true);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showAssistDisclosure() {
        AssistDisclosure assistDisclosure = this.mAssistManager.mAssistDisclosure;
        Handler handler = assistDisclosure.mHandler;
        AssistDisclosure.AnonymousClass1 anonymousClass1 = assistDisclosure.mShowRunnable;
        handler.removeCallbacks(anonymousClass1);
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showScreenPinningRequest(int i) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            return;
        }
        this.mScreenPinningRequest.showPrompt(i, true);
    }

    /* JADX WARN: Type inference failed for: r1v20, types: [android.os.Handler, com.android.systemui.charging.WirelessChargingAnimation$WirelessChargingView$1] */
    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showWirelessChargingAnimation(int i) {
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) this.mCentralSurfaces;
        Context context = centralSurfacesImpl.mContext;
        CentralSurfacesImpl.AnonymousClass4 anonymousClass4 = new CentralSurfacesImpl.AnonymousClass4();
        anonymousClass4.this$0 = centralSurfacesImpl;
        VarHandle.storeStoreFence();
        RippleShader.RippleShape rippleShape = RippleShader.RippleShape.CIRCLE;
        UiEventLogger uiEventLogger = CentralSurfacesImpl.sUiEventLogger;
        WindowManager windowManager = centralSurfacesImpl.mWindowManager;
        WindowManagerProvider windowManagerProvider = centralSurfacesImpl.mWindowManagerProvider;
        final WirelessChargingAnimation.WirelessChargingView wirelessChargingView = new WirelessChargingAnimation.WirelessChargingView();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        wirelessChargingView.mParams = layoutParams;
        wirelessChargingView.mCallback = anonymousClass4;
        WirelessChargingLayout wirelessChargingLayout = new WirelessChargingLayout(context);
        FrameLayout.inflate(new ContextThemeWrapper(context, R.style.ChargingAnim_WallpaperBackground), R.layout.wireless_charging_layout, wirelessChargingLayout);
        TextView textView = (TextView) wirelessChargingLayout.findViewById(R.id.wireless_charging_percentage);
        if (i != -1) {
            textView.setText(NumberFormat.getPercentInstance().format(i / 100.0f));
            textView.setAlpha(0.0f);
        }
        long integer = context.getResources().getInteger(R.integer.wireless_charging_fade_offset);
        long integer2 = context.getResources().getInteger(R.integer.wireless_charging_fade_duration);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "textSize", context.getResources().getFloat(R.dimen.wireless_charging_anim_battery_level_text_size_start), context.getResources().getFloat(R.dimen.wireless_charging_anim_battery_level_text_size_end) * 1.0f);
        objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        objectAnimatorOfFloat.setDuration(context.getResources().getInteger(R.integer.wireless_charging_battery_level_text_scale_animation_duration));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
        Interpolator interpolator = Interpolators.LINEAR;
        objectAnimatorOfFloat2.setInterpolator(interpolator);
        objectAnimatorOfFloat2.setDuration(context.getResources().getInteger(R.integer.wireless_charging_battery_level_text_opacity_duration));
        objectAnimatorOfFloat2.setStartDelay(context.getResources().getInteger(R.integer.wireless_charging_anim_opacity_offset));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setDuration(integer2);
        objectAnimatorOfFloat3.setInterpolator(interpolator);
        objectAnimatorOfFloat3.setStartDelay(integer);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        if (!Utilities.isLargeScreen(context)) {
            ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(wirelessChargingLayout, "backgroundColor", 0, 1275068416);
            objectAnimatorOfArgb.setDuration(300L);
            objectAnimatorOfArgb.setInterpolator(interpolator);
            ObjectAnimator objectAnimatorOfArgb2 = ObjectAnimator.ofArgb(wirelessChargingLayout, "backgroundColor", 1275068416, 0);
            objectAnimatorOfArgb2.setDuration(300L);
            objectAnimatorOfArgb2.setInterpolator(interpolator);
            objectAnimatorOfArgb2.setStartDelay(1200L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(objectAnimatorOfArgb, objectAnimatorOfArgb2);
            animatorSet2.start();
        }
        RippleView rippleView = (RippleView) wirelessChargingLayout.findViewById(R.id.wireless_charging_ripple);
        wirelessChargingLayout.mRippleView = rippleView;
        rippleView.setupShader(rippleShape);
        int defaultColor = Utils.getColorAttr(android.R.attr.colorAccent, wirelessChargingLayout.mRippleView.getContext()).getDefaultColor();
        RippleView rippleView2 = wirelessChargingLayout.mRippleView;
        RippleShader.RippleShape rippleShape2 = rippleView2.rippleShape;
        if (rippleShape2 == null) {
            rippleShape2 = null;
        }
        if (rippleShape2 == RippleShader.RippleShape.ROUNDED_BOX) {
            rippleView2.duration = 3000L;
            RippleShader rippleShader = rippleView2.rippleShader;
            if (rippleShader == null) {
                rippleShader = null;
            }
            rippleShader.setFloatUniform("in_sparkle_strength", 0.22f);
            wirelessChargingLayout.mRippleView.setColor(defaultColor, 102);
            RippleShader rippleShader2 = wirelessChargingLayout.mRippleView.rippleShader;
            if (rippleShader2 == null) {
                rippleShader2 = null;
            }
            RippleShader.FadeParams fadeParams = rippleShader2.baseRingFadeParams;
            fadeParams.getClass();
            fadeParams.fadeInEnd = 0.0f;
            fadeParams.fadeOutStart = 0.2f;
            fadeParams.fadeOutEnd = 0.47f;
            RippleShader rippleShader3 = wirelessChargingLayout.mRippleView.rippleShader;
            if (rippleShader3 == null) {
                rippleShader3 = null;
            }
            RippleShader.FadeParams fadeParams2 = rippleShader3.sparkleRingFadeParams;
            fadeParams2.getClass();
            fadeParams2.fadeInEnd = 0.0f;
            fadeParams2.fadeOutStart = 0.2f;
            fadeParams2.fadeOutEnd = 1.0f;
            RippleShader rippleShader4 = wirelessChargingLayout.mRippleView.rippleShader;
            if (rippleShader4 == null) {
                rippleShader4 = null;
            }
            RippleShader.FadeParams fadeParams3 = rippleShader4.centerFillFadeParams;
            fadeParams3.getClass();
            fadeParams3.fadeInEnd = 0.0f;
            fadeParams3.fadeOutStart = 0.0f;
            fadeParams3.fadeOutEnd = 0.2f;
            RippleView rippleView3 = wirelessChargingLayout.mRippleView;
            RippleShader rippleShader5 = rippleView3.rippleShader;
            if (rippleShader5 == null) {
                rippleShader5 = null;
            }
            rippleShader5.getClass();
            RippleShader rippleShader6 = rippleView3.rippleShader;
            (rippleShader6 != null ? rippleShader6 : null).getClass();
        } else {
            rippleView2.duration = 1500L;
            rippleView2.setColor(defaultColor, 115);
        }
        WirelessChargingLayout.AnonymousClass1 anonymousClass1 = new WirelessChargingLayout.AnonymousClass1();
        anonymousClass1.this$0 = wirelessChargingLayout;
        VarHandle.storeStoreFence();
        wirelessChargingLayout.mRippleView.addOnAttachStateChangeListener(anonymousClass1);
        animatorSet.start();
        wirelessChargingView.mNextView = wirelessChargingLayout;
        wirelessChargingView.mUiEventLogger = uiEventLogger;
        wirelessChargingView.mWM = windowManager;
        wirelessChargingView.mWindowManagerProvider = windowManagerProvider;
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.format = -3;
        layoutParams.type = 2009;
        layoutParams.setTitle("Charging Animation");
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        final Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new RuntimeException("Can't display wireless animation on a thread that has not called Looper.prepare()");
        }
        ?? r1 = new Handler(looperMyLooper) { // from class: com.android.systemui.charging.WirelessChargingAnimation.WirelessChargingView.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                WirelessChargingView wirelessChargingView2 = WirelessChargingView.this;
                if (i2 != 0) {
                    if (i2 != 1) {
                        return;
                    }
                    wirelessChargingView2.handleHide();
                    wirelessChargingView2.mNextView = null;
                    return;
                }
                wirelessChargingView2.getClass();
                boolean z = WirelessChargingAnimation.DEBUG;
                if (z) {
                    Slog.d("WirelessChargingView", "HANDLE SHOW: " + wirelessChargingView2 + " mView=" + wirelessChargingView2.mView + " mNextView=" + wirelessChargingView2.mNextView);
                }
                if (wirelessChargingView2.mView != wirelessChargingView2.mNextView) {
                    wirelessChargingView2.handleHide();
                    WirelessChargingLayout wirelessChargingLayout2 = wirelessChargingView2.mNextView;
                    wirelessChargingView2.mView = wirelessChargingLayout2;
                    Context applicationContext = wirelessChargingLayout2.getContext().getApplicationContext();
                    String opPackageName = wirelessChargingView2.mView.getContext().getOpPackageName();
                    if (applicationContext == null) {
                        applicationContext = wirelessChargingView2.mView.getContext();
                    }
                    ((WindowManagerProviderImpl) wirelessChargingView2.mWindowManagerProvider).getClass();
                    wirelessChargingView2.mWM = WindowManagerUtils.getWindowManager(applicationContext);
                    WindowManager.LayoutParams layoutParams2 = wirelessChargingView2.mParams;
                    layoutParams2.packageName = opPackageName;
                    layoutParams2.hideTimeoutMilliseconds = 1500L;
                    if (wirelessChargingView2.mView.getParent() != null) {
                        if (z) {
                            Slog.d("WirelessChargingView", "REMOVE! " + wirelessChargingView2.mView + " in " + wirelessChargingView2);
                        }
                        wirelessChargingView2.mWM.removeView(wirelessChargingView2.mView);
                    }
                    if (z) {
                        Slog.d("WirelessChargingView", "ADD! " + wirelessChargingView2.mView + " in " + wirelessChargingView2);
                    }
                    try {
                        CentralSurfacesImpl.AnonymousClass4 anonymousClass42 = wirelessChargingView2.mCallback;
                        if (anonymousClass42 != null) {
                            ((TopUiControllerImpl) anonymousClass42.this$0.mTopUiController).setRequestTopUi("CentralSurfaces", true);
                        }
                        wirelessChargingView2.mWM.addView(wirelessChargingView2.mView, wirelessChargingView2.mParams);
                        wirelessChargingView2.mUiEventLogger.log(WirelessChargingRippleEvent.WIRELESS_RIPPLE_PLAYED);
                    } catch (WindowManager.BadTokenException e) {
                        Slog.d("WirelessChargingView", "Unable to add wireless charging view. " + e);
                    }
                }
            }
        };
        wirelessChargingView.mHandler = r1;
        VarHandle.storeStoreFence();
        if (wirelessChargingView.mNextView == null) {
            throw new RuntimeException("setView must have been called");
        }
        WirelessChargingAnimation.WirelessChargingView wirelessChargingView2 = WirelessChargingAnimation.mPreviousWirelessChargingView;
        if (wirelessChargingView2 != null) {
            wirelessChargingView2.hide(0L);
        }
        WirelessChargingAnimation.mPreviousWirelessChargingView = wirelessChargingView;
        if (WirelessChargingAnimation.DEBUG) {
            Slog.d("WirelessChargingView", "SHOW: " + wirelessChargingView);
        }
        r1.sendMessageDelayed(Message.obtain((Handler) r1, 0), 0L);
        wirelessChargingView.hide(1500L);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void startAssist(Bundle bundle) {
        this.mAssistManager.startAssist(bundle);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void suppressAmbientDisplay(boolean z) {
        DozeServiceHost dozeServiceHost = this.mDozeServiceHost;
        if (z == dozeServiceHost.mAlwaysOnSuppressed) {
            return;
        }
        dozeServiceHost.mAlwaysOnSuppressed = z;
        Assert.isMainThread();
        Iterator it = dozeServiceHost.mCallbacks.iterator();
        while (true) {
            ArrayIterator arrayIterator = (ArrayIterator) it;
            if (!arrayIterator.hasNext()) {
                return;
            } else {
                ((DozeHost$Callback) arrayIterator.next()).onAlwaysOnSuppressedChanged(z);
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleKeyboardShortcutsMenu(int i) {
        CentralSurfaces centralSurfaces = this.mCentralSurfaces;
        CentralSurfaces.KeyboardShortcutsMessage keyboardShortcutsMessage = new CentralSurfaces.KeyboardShortcutsMessage();
        VarHandle.storeStoreFence();
        CentralSurfacesImpl centralSurfacesImpl = (CentralSurfacesImpl) centralSurfaces;
        MessageRouterImpl messageRouterImpl = centralSurfacesImpl.mMessageRouter;
        synchronized (messageRouterImpl.mDataMessageCancelers) {
            try {
                if (messageRouterImpl.mDataMessageCancelers.containsKey(CentralSurfaces.KeyboardShortcutsMessage.class)) {
                    Iterator it = ((List) messageRouterImpl.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    messageRouterImpl.mDataMessageCancelers.remove(CentralSurfaces.KeyboardShortcutsMessage.class);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        MessageRouterImpl messageRouterImpl2 = centralSurfacesImpl.mMessageRouter;
        messageRouterImpl2.getClass();
        DelayableExecutor delayableExecutor = messageRouterImpl2.mDelayableExecutor;
        MessageRouterImpl$$ExternalSyntheticLambda0 messageRouterImpl$$ExternalSyntheticLambda0 = new MessageRouterImpl$$ExternalSyntheticLambda0();
        messageRouterImpl$$ExternalSyntheticLambda0.f$0 = messageRouterImpl2;
        messageRouterImpl$$ExternalSyntheticLambda0.f$1 = keyboardShortcutsMessage;
        VarHandle.storeStoreFence();
        ExecutorImpl.ExecutionToken executionTokenExecuteDelayed = delayableExecutor.executeDelayed(messageRouterImpl$$ExternalSyntheticLambda0, 0L);
        synchronized (messageRouterImpl2.mDataMessageCancelers) {
            ((HashMap) messageRouterImpl2.mDataMessageCancelers).putIfAbsent(CentralSurfaces.KeyboardShortcutsMessage.class, new ArrayList());
            ((List) messageRouterImpl2.mDataMessageCancelers.get(CentralSurfaces.KeyboardShortcutsMessage.class)).add(executionTokenExecuteDelayed);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleNotificationsPanel() {
        ShadeController shadeController = this.mShadeController;
        if (((Boolean) ((ShadeInteractorImpl) ((ShadeInteractor) this.mShadeInteractorLazy.get())).baseShadeInteractor.isAnyExpanded().getValue()).booleanValue()) {
            shadeController.animateCollapseShade(0);
        } else {
            ((BaseShadeControllerImpl) shadeController).animateExpandShade();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void toggleQuickSettingsPanel() {
        ShadeController shadeController = this.mShadeController;
        if (((Boolean) ((ShadeInteractorImpl) ((ShadeInteractor) this.mShadeInteractorLazy.get())).baseShadeInteractor.isQsExpanded().getValue()).booleanValue()) {
            shadeController.animateCollapseShade(0);
        } else {
            ((BaseShadeControllerImpl) shadeController).animateExpandQs$1();
        }
    }

    public void vibrateOnNavigationKeyDown() {
        this.mShadeController.performHapticFeedback(12);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionCancelled(int i) {
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void appTransitionFinished(int i) {
    }
}
