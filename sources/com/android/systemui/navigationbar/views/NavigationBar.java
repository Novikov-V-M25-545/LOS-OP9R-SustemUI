package com.android.systemui.navigationbar.views;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.util.Log;
import android.util.MathUtils;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.LetterboxDetails;
import com.android.internal.view.AppearanceRegion;
import com.android.internal.view.RotationPolicy;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.assist.AssistManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavBarHelper;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;
import com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle;
import com.android.systemui.navigationbar.views.NavigationBarTransitions;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.ButtonInterface;
import com.android.systemui.navigationbar.views.buttons.DeadZone;
import com.android.systemui.navigationbar.views.buttons.KeyButtonView;
import com.android.systemui.navigationbar.views.buttons.NavBarButtonClickLogger;
import com.android.systemui.navigationbar.views.buttons.NavBarButtonClickLogger$$ExternalSyntheticLambda0;
import com.android.systemui.navigationbar.views.buttons.NavbarOrientationTrackingLogger;
import com.android.systemui.navigationbar.views.buttons.NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0;
import com.android.systemui.navigationbar.views.buttons.NearestTouchFrame;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.shade.ShadeViewController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shared.recents.ILauncherProxy;
import com.android.systemui.shared.recents.utilities.Utilities;
import com.android.systemui.shared.rotation.FloatingRotationButton;
import com.android.systemui.shared.rotation.FloatingRotationButtonPositionCalculator;
import com.android.systemui.shared.rotation.RotationButtonController;
import com.android.systemui.shared.rotation.RotationButtonController$$ExternalSyntheticLambda0;
import com.android.systemui.shared.rotation.RotationPolicyUtil;
import com.android.systemui.shared.statusbar.phone.BarTransitions;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.shared.system.TaskStackChangeListener;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.AutoHideUiElement;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.data.repository.LightBarControllerStoreImpl;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerImpl;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.Utils;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NavigationBar extends ViewController implements CommandQueue.Callbacks {
    public AccessibilityManager mAccessibilityManager;
    public int mAppearance;
    public Lazy mAssistManagerLazy;
    public NavigationBar$$ExternalSyntheticLambda0 mAutoDim;
    public AutoHideController mAutoHideController;
    public AutoHideControllerStore mAutoHideControllerStore;
    public AnonymousClass1 mAutoHideUiElement;
    public Optional mBackAnimation;
    public int mBehavior;
    public Lazy mCentralSurfacesOptionalLazy;
    public CommandQueue mCommandQueue;
    public Context mContext;
    public MotionEvent mCurrentDownEvent;
    public int mCurrentRotation;
    public DeadZone mDeadZone;
    public AnonymousClass6 mDepthListener;
    public DeviceConfigProxy mDeviceConfigProxy;
    public int mDisabledFlags1;
    public int mDisabledFlags2;
    public int mDisplayId;
    public DisplayTracker mDisplayTracker;
    public EdgeBackGestureHandler mEdgeBackGestureHandler;
    public NavigationBar$$ExternalSyntheticLambda0 mEnableLayoutTransitions;
    public NavigationBarFrame mFrame;
    public Handler mHandler;
    public boolean mHomeBlockedThisTouch;
    public Optional mHomeButtonLongPressDurationMs;
    public boolean mHomeButtonLongPressHapticEnabled;
    public boolean mImeVisible;
    public InputMethodManager mInputMethodManager;
    public Binder mInsetsSourceOwner;
    public boolean mIsOnDefaultDisplay;
    public KeyguardStateController mKeyguardStateController;
    public long mLastLockToAppLongPress;
    public AnonymousClass3 mLauncherProxyListener;
    public LauncherProxyService mLauncherProxyService;
    public int mLayoutDirection;
    public LightBarControllerImpl mLightBarController;
    public LightBarControllerStoreImpl mLightBarControllerStore;
    public Locale mLocale;
    public boolean mLongPressHomeEnabled;
    public AnonymousClass11 mModeChangedListener;
    public NavBarButtonClickLogger mNavBarButtonClickLogger;
    public NavBarHelper mNavBarHelper;
    public int mNavBarMode;
    public int mNavColorSampleMargin;
    public int mNavbarFlags;
    public NavbarOrientationTrackingLogger mNavbarOrientationTrackingLogger;
    public AnonymousClass2 mNavbarTaskbarStateUpdater;
    public NavigationBarTransitions mNavigationBarTransitions;
    public int mNavigationBarWindowState;
    public NavigationModeController mNavigationModeController;
    public NotificationRemoteInputManager mNotificationRemoteInputManager;
    public NotificationShadeDepthController mNotificationShadeDepthController;
    public NavigationBar$$ExternalSyntheticLambda17 mOnComputeInternalInsetsListener;
    public AnonymousClass5 mOnPropertiesChangedListener;
    public NavigationBar$$ExternalSyntheticLambda0 mOnVariableDurationHomeLongClick;
    public QuickswitchOrientedNavHandle mOrientationHandle;
    public NavigationBar$$ExternalSyntheticLambda26 mOrientationHandleGlobalLayoutListener;
    public AnonymousClass4 mOrientationHandleIntensityListener;
    public WindowManager.LayoutParams mOrientationParams;
    public Rect mOrientedHandleSamplingRegion;
    public Optional mOverrideHomeButtonLongPressDurationMs;
    public Optional mOverrideHomeButtonLongPressSlopMultiplier;
    public PanelExpansionInteractor mPanelExpansionInteractor;
    public Optional mPipOptional;
    public Optional mRecentsOptional;
    public RegionSamplingHelper mRegionSamplingHelper;
    public Rect mSamplingBounds;
    public Bundle mSavedState;
    public boolean mScreenPinningActive;
    public ShadeViewController mShadeViewController;
    public boolean mShowOrientedHandleForImmersiveMode;
    public int mStartingQuickSwitchRotation;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public StatusBarStateController mStatusBarStateController;
    public SysUiState mSysUiFlagsContainer;
    public TaskStackChangeListeners mTaskStackChangeListeners;
    public AnonymousClass8 mTaskStackListener;
    public Optional mTelecomManagerOptional;
    public AnonymousClass12 mTouchHandler;
    public boolean mTransientShown;
    public boolean mTransientShownFromGestureOnSystemBar;
    public int mTransitionMode;
    public UiEventLogger mUiEventLogger;
    public UserTracker.Callback mUserChangedCallback;
    public UserContextProvider mUserContextProvider;
    public UserTracker mUserTracker;
    public WakefulnessLifecycle mWakefulnessLifecycle;
    public AnonymousClass7 mWakefulnessObserver;
    public WindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements AutoHideUiElement, RegionSamplingHelper.SamplingCallback {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
        public Rect getSampledRegion() {
            NavigationBar navigationBar = this.this$0;
            Rect rect = navigationBar.mOrientedHandleSamplingRegion;
            if (rect != null) {
                return rect;
            }
            int i = navigationBar.mNavColorSampleMargin;
            navigationBar.mSamplingBounds.setEmpty();
            View view = ((ButtonDispatcher) ((NavigationBarView) navigationBar.mView).mButtonDispatchers.get(R.id.home_handle)).mCurrentView;
            if (view != null) {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                Point point = new Point();
                view.getContext().getDisplay().getRealSize(point);
                int i2 = iArr[0] - i;
                int i3 = point.y;
                NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
                navigationBar.mSamplingBounds.set(new Rect(i2, i3 - (navigationBarView.mIsVertical ? navigationBarView.getResources().getDimensionPixelSize(android.R.dimen.notification_2025_conversation_icon_badge_padding) : navigationBarView.getResources().getDimensionPixelSize(android.R.dimen.notification_2025_content_margin_top)), view.getWidth() + iArr[0] + i, point.y));
            }
            return navigationBar.mSamplingBounds;
        }

        @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
        public boolean isSamplingEnabled() {
            NavigationBar navigationBar = this.this$0;
            return Utils.isGesturalModeOnDefaultDisplay(navigationBar.mView.getContext(), navigationBar.mDisplayTracker, navigationBar.mNavBarMode);
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean isVisible() {
            return this.this$0.mTransientShown;
        }

        @Override // com.android.wm.shell.shared.handles.RegionSamplingHelper.SamplingCallback
        public void onRegionDarknessChanged(boolean z) {
            this.this$0.mNavigationBarTransitions.mLightTransitionsController.setIconsDark(!z, true);
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public boolean shouldHideOnTouch() {
            return !this.this$0.mNotificationRemoteInputManager.isRemoteInputActive();
        }

        @Override // com.android.systemui.statusbar.AutoHideUiElement
        public void synchronizeState() {
            this.this$0.checkNavBarModes();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 implements UserTracker.Callback {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.updateAccessibilityStateFlags();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements NavigationModeController.ModeChangedListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
        public final void onNavigationModeChanged(int i) {
            NavigationBarTransitions navigationBarTransitions;
            NavigationBar navigationBar = this.this$0;
            navigationBar.mNavBarMode = i;
            if (!QuickStepContract.isGesturalMode(i) && (navigationBarTransitions = navigationBar.mNavigationBarTransitions) != null) {
                BarTransitions.BarBackgroundDrawable barBackgroundDrawable = navigationBarTransitions.mBarBackground;
                barBackgroundDrawable.mOverrideAlpha = 1.0f;
                barBackgroundDrawable.invalidateSelf();
            }
            navigationBar.setNavBarMode(i);
            navigationBar.repositionNavigationBar(navigationBar.mCurrentRotation);
            if (navigationBar.mNavBarMode != 2 || navigationBar.mOrientationHandle == null) {
                navigationBar.resetSecondaryHandle();
            }
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            navigationBarView.mShowSwipeUpUi = navigationBar.mLauncherProxyService.shouldShowSwipeUpUI();
            navigationBarView.updateStates();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$12, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass12 implements Gefingerpoken {
        public boolean mDeadZoneConsuming;
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            NavigationBar navigationBar = this.this$0;
            if (QuickStepContract.isGesturalMode(navigationBar.mNavBarMode) && navigationBar.mImeVisible && motionEvent.getAction() == 0) {
                SysUiStatsLog.write(304, (int) motionEvent.getX(), (int) motionEvent.getY());
            }
            return shouldDeadZoneConsumeTouchEvents(motionEvent);
        }

        @Override // com.android.systemui.Gefingerpoken
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            shouldDeadZoneConsumeTouchEvents(motionEvent);
            return false;
        }

        public final boolean shouldDeadZoneConsumeTouchEvents(MotionEvent motionEvent) {
            NavigationBar navigationBar = this.this$0;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.mDeadZoneConsuming = false;
            }
            if (!navigationBar.mDeadZone.onTouchEvent(motionEvent) && !this.mDeadZoneConsuming) {
                return false;
            }
            if (actionMasked == 0) {
                ((NavigationBarView) navigationBar.mView).setSlippery(true);
                this.mDeadZoneConsuming = true;
                return true;
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return true;
            }
            ((NavigationBarView) navigationBar.mView).updateSlippery();
            this.mDeadZoneConsuming = false;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements NavBarHelper.NavbarTaskbarStateUpdater {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAccessibilityServicesState() {
            this.this$0.updateAccessibilityStateFlags();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateAssistantAvailable(boolean z, boolean z2) {
            NavigationBar navigationBar = this.this$0;
            if (navigationBar.mView == null) {
                return;
            }
            navigationBar.mLongPressHomeEnabled = z2;
            ILauncherProxy iLauncherProxy = navigationBar.mLauncherProxyService.mLauncherProxy;
            if (iLauncherProxy != null) {
                try {
                    ((ILauncherProxy.Stub.Proxy) iLauncherProxy).onAssistantAvailable(z, z2);
                } catch (RemoteException unused) {
                    Log.w("NavigationBar", "Unable to send assistant availability data to launcher");
                }
            }
            navigationBar.reconfigureHomeLongClick();
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateRotationWatcherState(int i, Boolean bool) {
            View view;
            NavigationBar navigationBar = this.this$0;
            if (!navigationBar.mIsOnDefaultDisplay || (view = navigationBar.mView) == null) {
                return;
            }
            ((NavigationBarView) view).mRotationButtonController.onRotationWatcherChanged(i, bool);
            if (((NavigationBarView) navigationBar.mView).mCurrentRotation != i) {
                navigationBar.repositionNavigationBar(i);
            }
        }

        @Override // com.android.systemui.navigationbar.NavBarHelper.NavbarTaskbarStateUpdater
        public final void updateWallpaperVisibility(int i, boolean z) {
            NavigationBarTransitions navigationBarTransitions = this.this$0.mNavigationBarTransitions;
            navigationBarTransitions.mWallpaperVisible = z;
            navigationBarTransitions.applyLightsOut(true, false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void animateNavBarLongPress(boolean z, boolean z2, long j) {
            ButtonDispatcher buttonDispatcher = (ButtonDispatcher) ((NavigationBarView) this.this$0.mView).mButtonDispatchers.get(R.id.home_handle);
            for (int i = 0; i < buttonDispatcher.mViews.size(); i++) {
                if (buttonDispatcher.mViews.get(i) instanceof ButtonInterface) {
                    ((ButtonInterface) buttonDispatcher.mViews.get(i)).animateLongPress(z, z2, j);
                }
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onConnectionChanged(boolean z) {
            NavigationBar navigationBar = this.this$0;
            NavigationBarView navigationBarView = (NavigationBarView) navigationBar.mView;
            LauncherProxyService launcherProxyService = navigationBar.mLauncherProxyService;
            navigationBarView.mLauncherProxyEnabled = launcherProxyService.mIsEnabled;
            navigationBarView.mShowSwipeUpUi = launcherProxyService.shouldShowSwipeUpUI();
            navigationBarView.updateStates();
            navigationBar.updateScreenPinningGestures();
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onHomeRotationEnabled(boolean z) {
            RotationButtonController rotationButtonController = ((NavigationBarView) this.this$0.mView).mRotationButtonController;
            rotationButtonController.mHomeRotationEnabled = z;
            if (!rotationButtonController.mIsRecentsAnimationRunning || z) {
                return;
            }
            rotationButtonController.setRotateSuggestionButtonState(false, true);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onOverviewShown() {
            ((NavigationBarView) this.this$0.mView).mRotationButtonController.mSkipOverrideUserLockPrefsOnce = !r1.mIsRecentsAnimationRunning;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onPrioritizedRotation(int i) {
            NavigationBar navigationBar = this.this$0;
            navigationBar.mStartingQuickSwitchRotation = i;
            if (i == -1) {
                navigationBar.mShowOrientedHandleForImmersiveMode = false;
            }
            navigationBar.orientSecondaryHomeHandle();
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onTaskbarStatusUpdated$1(boolean z, boolean z2) {
            FloatingRotationButton floatingRotationButton = ((NavigationBarView) this.this$0.mView).mFloatingRotationButton;
            floatingRotationButton.mIsTaskbarVisible = z;
            floatingRotationButton.mIsTaskbarStashed = z2;
            if (floatingRotationButton.mIsShowing) {
                FloatingRotationButtonPositionCalculator.Position positionCalculatePosition = floatingRotationButton.mPositionCalculator.calculatePosition(floatingRotationButton.mDisplayRotation, z, z2);
                int i = positionCalculatePosition.translationX;
                FloatingRotationButtonPositionCalculator.Position position = floatingRotationButton.mPosition;
                if (i == position.translationX && positionCalculatePosition.translationY == position.translationY) {
                    return;
                }
                floatingRotationButton.updateTranslation(positionCalculatePosition, true);
                floatingRotationButton.mPosition = positionCalculatePosition;
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onToggleRecentApps() {
            ((NavigationBarView) this.this$0.mView).mRotationButtonController.mSkipOverrideUserLockPrefsOnce = !r1.mIsRecentsAnimationRunning;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void setAssistantOverridesRequested(int[] iArr) {
            ((AssistManager) this.this$0.mAssistManagerLazy.get()).mAssistOverrideInvocationTypes = iArr;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void setOverrideHomeButtonLongPress(float f, long j, boolean z) {
            Log.d("NavigationBar", "setOverrideHomeButtonLongPress receives: " + j + ";" + f + ";" + z);
            NavigationBar navigationBar = this.this$0;
            navigationBar.mOverrideHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(j)).filter(new NavigationBar$$ExternalSyntheticLambda3(1));
            navigationBar.mOverrideHomeButtonLongPressSlopMultiplier = Optional.of(Float.valueOf(f)).filter(new NavigationBar$$ExternalSyntheticLambda3(2));
            navigationBar.mHomeButtonLongPressHapticEnabled = z;
            navigationBar.mOverrideHomeButtonLongPressDurationMs.ifPresent(new NavigationBar$$ExternalSyntheticLambda13(2));
            navigationBar.mOverrideHomeButtonLongPressSlopMultiplier.ifPresent(new NavigationBar$$ExternalSyntheticLambda13(3));
            if (navigationBar.mView != null) {
                navigationBar.reconfigureHomeLongClick();
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void startAssistant(Bundle bundle) {
            ((AssistManager) this.this$0.mAssistManagerLazy.get()).startAssist(bundle);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements NavigationBarTransitions.DarkIntensityListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.navigationbar.views.NavigationBarTransitions.DarkIntensityListener
        public final void onDarkIntensity(float f) {
            this.this$0.mOrientationHandle.setDarkIntensity(f);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ NavigationBar this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("home_button_long_press_duration_ms")) {
                this.this$0.mHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(properties.getLong("home_button_long_press_duration_ms", 0L))).filter(new NavigationBar$$ExternalSyntheticLambda3(3));
                NavigationBar navigationBar = this.this$0;
                if (navigationBar.mView != null) {
                    navigationBar.reconfigureHomeLongClick();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 {
        public boolean mHasBlurs;
        public /* synthetic */ NavigationBar this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedGoingToSleep() {
            NavigationBar navigationBar = this.this$0;
            ((NavigationBarView) navigationBar.mView).updateNavButtonIcons();
            ((NavigationBarView) navigationBar.mView).mScreenOn = false;
            navigationBar.mRegionSamplingHelper.stop();
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            NavigationBar navigationBar = this.this$0;
            ((NavigationBarView) navigationBar.mView).updateNavButtonIcons();
            ((NavigationBarView) navigationBar.mView).mScreenOn = true;
            if (Utils.isGesturalModeOnDefaultDisplay(navigationBar.mView.getContext(), navigationBar.mDisplayTracker, navigationBar.mNavBarMode)) {
                navigationBar.mRegionSamplingHelper.start(navigationBar.mSamplingBounds);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.navigationbar.views.NavigationBar$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements TaskStackChangeListener {
        public /* synthetic */ NavigationBar this$0;

        @Override // com.android.systemui.shared.system.TaskStackChangeListener
        public final void onLockTaskModeChanged(int i) {
            NavigationBar navigationBar = this.this$0;
            boolean z = i == 2;
            navigationBar.mScreenPinningActive = z;
            ((SysUiStateImpl) navigationBar.mSysUiFlagsContainer.setFlag(1L, z)).commitUpdate();
            ((NavigationBarView) navigationBar.mView).mScreenPinningActive = navigationBar.mScreenPinningActive;
            navigationBar.updateScreenPinningGestures();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NavBarActionEvent implements UiEventLogger.UiEventEnum {
        public static final /* synthetic */ NavBarActionEvent[] $VALUES;
        private int mId;

        /* JADX INFO: Fake field, exist only in values array */
        NavBarActionEvent EF0;

        static {
            NavBarActionEvent navBarActionEvent = new NavBarActionEvent("NAVBAR_ASSIST_LONGPRESS", 0);
            navBarActionEvent.mId = 550;
            VarHandle.storeStoreFence();
            $VALUES = new NavBarActionEvent[]{navBarActionEvent};
        }

        public static NavBarActionEvent valueOf(String str) {
            return (NavBarActionEvent) Enum.valueOf(NavBarActionEvent.class, str);
        }

        public static NavBarActionEvent[] values() {
            return (NavBarActionEvent[]) $VALUES.clone();
        }

        public final int getId() {
            return this.mId;
        }
    }

    public static void updateButtonLocation(Region region, Map map, ButtonDispatcher buttonDispatcher, boolean z, boolean z2) {
        View view;
        if (buttonDispatcher == null || (view = buttonDispatcher.mCurrentView) == null || buttonDispatcher.getVisibility() != 0) {
            return;
        }
        if (z2 && map.containsKey(view)) {
            region.op((Rect) map.get(view), Region.Op.UNION);
        } else {
            updateButtonLocation(region, view, z);
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void abortTransient(int i, int i2) {
        if (i == this.mDisplayId && (WindowInsets.Type.navigationBars() & i2) != 0 && this.mTransientShown) {
            this.mTransientShown = false;
            this.mTransientShownFromGestureOnSystemBar = false;
            this.mEdgeBackGestureHandler.mIsNavBarShownTransiently = false;
            int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, false);
            if (this.mTransitionMode != iTransitionMode) {
                this.mTransitionMode = iTransitionMode;
                checkNavBarModes();
                AutoHideController autoHideController = this.mAutoHideController;
                if (autoHideController != null) {
                    ((AutoHideControllerImpl) autoHideController).touchAutoHide();
                }
                LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
                if (lightBarControllerImpl != null) {
                    lightBarControllerImpl.mHasLightNavigationBar = LightBarControllerImpl.isLight(lightBarControllerImpl.mAppearance, iTransitionMode, 16);
                }
            }
        }
    }

    public final void checkNavBarModes() {
        this.mNavigationBarTransitions.transitionTo(this.mTransitionMode, ((Boolean) ((Optional) this.mCentralSurfacesOptionalLazy.get()).map(new NavigationBar$$ExternalSyntheticLambda27()).orElse(Boolean.FALSE)).booleanValue() && this.mNavigationBarWindowState != 2);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void disable(int i, int i2, int i3, boolean z) {
        int i4;
        if (i != this.mDisplayId) {
            return;
        }
        int i5 = 56623104 & i2;
        if (i5 != this.mDisabledFlags1) {
            this.mDisabledFlags1 = i5;
            ((NavigationBarView) this.mView).setDisabledFlags(i2, this.mSysUiFlagsContainer);
            updateScreenPinningGestures();
        }
        if (!this.mIsOnDefaultDisplay || (i4 = i3 & 16) == this.mDisabledFlags2) {
            return;
        }
        this.mDisabledFlags2 = i4;
        RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).mRotationButtonController;
        boolean z2 = RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW;
        if ((i3 & 16) == 0) {
            rotationButtonController.getClass();
        } else {
            rotationButtonController.setRotateSuggestionButtonState(false, true);
            rotationButtonController.mMainThreadHandler.removeCallbacks(rotationButtonController.mRemoveRotationProposal);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.WindowManager.LayoutParams getBarLayoutParamsForRotation(int r19) {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.getBarLayoutParamsForRotation(int):android.view.WindowManager$LayoutParams");
    }

    public final Region getButtonLocations(boolean z, boolean z2) {
        if (z2 && !z) {
            z2 = false;
        }
        Region region = new Region();
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        NearestTouchFrame nearestTouchFrame = (NearestTouchFrame) (navigationBarView.mIsVertical ? navigationBarView.mNavigationInflaterView.mVertical : navigationBarView.mNavigationInflaterView.mHorizontal).findViewById(R.id.nav_buttons);
        nearestTouchFrame.getClass();
        HashMap map = new HashMap(nearestTouchFrame.mTouchableRegions.size());
        nearestTouchFrame.getLocationOnScreen(nearestTouchFrame.mTmpInt);
        for (Map.Entry entry : ((HashMap) nearestTouchFrame.mTouchableRegions).entrySet()) {
            View view = (View) entry.getKey();
            Rect rect = new Rect((Rect) entry.getValue());
            int[] iArr = nearestTouchFrame.mTmpInt;
            rect.offset(iArr[0], iArr[1]);
            map.put(view, rect);
        }
        updateButtonLocation(region, map, ((NavigationBarView) this.mView).getBackButton(), z, z2);
        updateButtonLocation(region, map, ((NavigationBarView) this.mView).getHomeButton(), z, z2);
        updateButtonLocation(region, map, ((NavigationBarView) this.mView).getRecentsButton(), z, z2);
        updateButtonLocation(region, map, (ButtonDispatcher) ((NavigationBarView) this.mView).mButtonDispatchers.get(R.id.ime_switcher), z, z2);
        updateButtonLocation(region, map, (ButtonDispatcher) ((NavigationBarView) this.mView).mButtonDispatchers.get(R.id.accessibility_button), z, z2);
        FloatingRotationButton floatingRotationButton = ((NavigationBarView) this.mView).mFloatingRotationButton;
        if (floatingRotationButton.mIsShowing) {
            updateButtonLocation(region, floatingRotationButton.mKeyButtonView, z);
        }
        return region;
    }

    public int getNavbarFlags() {
        return this.mNavbarFlags;
    }

    public final void logNavbarOrientation(String str) {
        View view = this.mView;
        boolean z = false;
        boolean z2 = view != null && ((NavigationBarView) view).getVisibility() == 0;
        QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = this.mOrientationHandle;
        if (quickswitchOrientedNavHandle != null && quickswitchOrientedNavHandle.getVisibility() == 0) {
            z = true;
        }
        NavbarOrientationTrackingLogger navbarOrientationTrackingLogger = this.mNavbarOrientationTrackingLogger;
        boolean z3 = this.mShowOrientedHandleForImmersiveMode;
        int i = this.mCurrentRotation;
        int i2 = this.mStartingQuickSwitchRotation;
        LogBuffer logBuffer = navbarOrientationTrackingLogger.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0 navbarOrientationTrackingLogger$$ExternalSyntheticLambda0 = new NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0();
        navbarOrientationTrackingLogger$$ExternalSyntheticLambda0.f$0 = navbarOrientationTrackingLogger;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("NavbarOrientationTracking", logLevel, navbarOrientationTrackingLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z2;
        logMessageImpl.bool2 = z3;
        logMessageImpl.bool3 = z;
        logMessageImpl.int1 = i2;
        logMessageImpl.int2 = i;
        logBuffer.commit(logMessageObtain);
    }

    public boolean onHomeLongClick(View view) {
        if (((NavigationBarView) this.mView).getRecentsButton().getVisibility() != 0 && this.mScreenPinningActive) {
            return onLongPressNavigationButtons(view, R.id.home);
        }
        KeyButtonView keyButtonView = (KeyButtonView) view;
        keyButtonView.sendEvent(0, 128);
        keyButtonView.sendAccessibilityEvent(2);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (r3 != 3) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onHomeTouch(android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.onHomeTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void onImeSwitcherClick(View view) {
        LogBuffer logBuffer = this.mNavBarButtonClickLogger.buffer;
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(1), null));
        this.mInputMethodManager.onImeSwitchButtonClickFromSystem(this.mDisplayId);
        this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_TAP);
    }

    public boolean onImeSwitcherLongClick(View view) {
        LogBuffer logBuffer = this.mNavBarButtonClickLogger.buffer;
        logBuffer.commit(logBuffer.obtain("NavBarButtonClick", LogLevel.DEBUG, new NavBarButtonClickLogger$$ExternalSyntheticLambda0(1), null));
        this.mInputMethodManager.showInputMethodPickerFromSystem(true, this.mDisplayId);
        this.mUiEventLogger.log(KeyButtonView.NavBarButtonEvent.NAVBAR_IME_SWITCHER_BUTTON_LONGPRESS);
        return true;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        DeviceConfigProxy deviceConfigProxy = this.mDeviceConfigProxy;
        CommandQueue commandQueue = this.mCommandQueue;
        NavBarHelper navBarHelper = this.mNavBarHelper;
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        NavigationBarTransitions navigationBarTransitions = this.mNavigationBarTransitions;
        navigationBarView.mBarTransitions = navigationBarTransitions;
        navigationBarView.mTouchHandler = this.mTouchHandler;
        setNavBarMode(this.mNavBarMode);
        EdgeBackGestureHandler edgeBackGestureHandler = this.mEdgeBackGestureHandler;
        NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView2);
        NavigationBar$$ExternalSyntheticLambda0 navigationBar$$ExternalSyntheticLambda0 = new NavigationBar$$ExternalSyntheticLambda0(0);
        navigationBar$$ExternalSyntheticLambda0.f$0 = navigationBarView2;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mStateChangeCallback = navigationBar$$ExternalSyntheticLambda0;
        NavigationBar$$ExternalSyntheticLambda1 navigationBar$$ExternalSyntheticLambda1 = new NavigationBar$$ExternalSyntheticLambda1(0);
        navigationBar$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        edgeBackGestureHandler.mButtonForcedVisibleCallback = navigationBar$$ExternalSyntheticLambda1;
        NavigationBar$$ExternalSyntheticLambda2 navigationBar$$ExternalSyntheticLambda2 = new NavigationBar$$ExternalSyntheticLambda2();
        navigationBar$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarTransitions.mListeners.add(navigationBar$$ExternalSyntheticLambda2);
        ((NavigationBarView) this.mView).updateRotationButton();
        ((NavigationBarView) this.mView).setVisibility(this.mStatusBarKeyguardViewManager.isNavBarVisible() ? 0 : 4);
        try {
            WindowManager windowManager = this.mWindowManager;
            NavigationBarFrame navigationBarFrame = this.mFrame;
            WindowManager.LayoutParams barLayoutParamsForRotation = getBarLayoutParamsForRotation(this.mContext.getResources().getConfiguration().windowConfiguration.getRotation());
            barLayoutParamsForRotation.paramsForRotation = new WindowManager.LayoutParams[4];
            for (int i = 0; i <= 3; i++) {
                barLayoutParamsForRotation.paramsForRotation[i] = getBarLayoutParamsForRotation(i);
            }
            windowManager.addView(navigationBarFrame, barLayoutParamsForRotation);
        } catch (WindowManager.InvalidDisplayException e) {
            Log.e("NavigationBar", "Unable to add view to WindowManager. Display with id " + this.mDisplayId + " does not exist anymore", e);
        }
        int displayId = this.mContext.getDisplayId();
        this.mDisplayId = displayId;
        this.mDisplayTracker.getClass();
        this.mIsOnDefaultDisplay = displayId == 0;
        int i2 = navBarHelper.mWindowStateDisplayId;
        int i3 = navBarHelper.mWindowState;
        if (i2 == this.mDisplayId) {
            this.mNavigationBarWindowState = i3;
        }
        commandQueue.addCallback((CommandQueue.Callbacks) this);
        deviceConfigProxy.getClass();
        this.mHomeButtonLongPressDurationMs = Optional.of(Long.valueOf(DeviceConfig.getLong("systemui", "home_button_long_press_duration_ms", 0L))).filter(new NavigationBar$$ExternalSyntheticLambda3(0));
        navBarHelper.registerNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater);
        Handler handler = this.mHandler;
        Objects.requireNonNull(handler);
        ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
        concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", concurrencyHelpers$$ExternalSyntheticLambda0, this.mOnPropertiesChangedListener);
        Bundle bundle = this.mSavedState;
        if (bundle != null) {
            this.mDisabledFlags1 = bundle.getInt("disabled_state", 0);
            this.mDisabledFlags2 = this.mSavedState.getInt("disabled2_state", 0);
            this.mAppearance = this.mSavedState.getInt("appearance", 0);
            this.mBehavior = this.mSavedState.getInt("behavior", 0);
            this.mTransientShown = this.mSavedState.getBoolean("transient_state", false);
        }
        commandQueue.recomputeDisableFlags(this.mDisplayId, false);
        this.mNotificationShadeDepthController.listeners.add(this.mDepthListener);
        this.mTaskStackChangeListeners.registerTaskStackListener(this.mTaskStackListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c A[Catch: RemoteException -> 0x0033, TRY_ENTER, TryCatch #0 {RemoteException -> 0x0033, blocks: (B:3:0x0001, B:10:0x0028, B:11:0x002d, B:42:0x008c, B:45:0x0099, B:32:0x006b, B:7:0x001a, B:15:0x0036, B:18:0x003e, B:22:0x0051, B:26:0x005c, B:21:0x0049, B:27:0x005f, B:34:0x0071, B:38:0x007a), top: B:48:0x0001, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onLongPressNavigationButtons(android.view.View r12, int r13) {
        /*
            r11 = this;
            r0 = 0
            android.app.IActivityTaskManager r1 = android.app.ActivityTaskManager.getService()     // Catch: android.os.RemoteException -> L33
            android.view.accessibility.AccessibilityManager r2 = r11.mAccessibilityManager     // Catch: android.os.RemoteException -> L33
            boolean r2 = r2.isTouchExplorationEnabled()     // Catch: android.os.RemoteException -> L33
            boolean r3 = r1.isInLockTaskMode()     // Catch: android.os.RemoteException -> L33
            r4 = 2131362060(0x7f0a010c, float:1.834389E38)
            r5 = 2131363538(0x7f0a06d2, float:1.8346888E38)
            r6 = 1
            if (r3 == 0) goto L5f
            if (r2 != 0) goto L5f
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L47
            long r7 = r11.mLastLockToAppLongPress     // Catch: java.lang.Throwable -> L47
            long r7 = r2 - r7
            r9 = 200(0xc8, double:9.9E-322)
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 >= 0) goto L36
            r1.stopSystemLockTaskMode()     // Catch: android.os.RemoteException -> L33
            android.view.View r11 = r11.mView     // Catch: android.os.RemoteException -> L33
        L2d:
            com.android.systemui.navigationbar.views.NavigationBarView r11 = (com.android.systemui.navigationbar.views.NavigationBarView) r11     // Catch: android.os.RemoteException -> L33
            r11.updateNavButtonIcons()     // Catch: android.os.RemoteException -> L33
            return r6
        L33:
            r11 = move-exception
            goto L9a
        L36:
            int r1 = r12.getId()     // Catch: java.lang.Throwable -> L47
            if (r1 != r4) goto L5b
            if (r13 != r5) goto L49
            android.view.View r13 = r11.mView     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.NavigationBarView r13 = (com.android.systemui.navigationbar.views.NavigationBarView) r13     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r13 = r13.getRecentsButton()     // Catch: java.lang.Throwable -> L47
            goto L51
        L47:
            r11 = move-exception
            goto L99
        L49:
            android.view.View r13 = r11.mView     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.NavigationBarView r13 = (com.android.systemui.navigationbar.views.NavigationBarView) r13     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r13 = r13.getHomeButton()     // Catch: java.lang.Throwable -> L47
        L51:
            android.view.View r13 = r13.mCurrentView     // Catch: java.lang.Throwable -> L47
            boolean r13 = r13.isPressed()     // Catch: java.lang.Throwable -> L47
            if (r13 != 0) goto L5b
            r13 = r6
            goto L5c
        L5b:
            r13 = r0
        L5c:
            r11.mLastLockToAppLongPress = r2     // Catch: java.lang.Throwable -> L47
            goto L8a
        L5f:
            int r7 = r12.getId()     // Catch: java.lang.Throwable -> L47
            if (r7 != r4) goto L67
            r13 = r6
            goto L8a
        L67:
            if (r2 == 0) goto L71
            if (r3 == 0) goto L71
            r1.stopSystemLockTaskMode()     // Catch: android.os.RemoteException -> L33
            android.view.View r11 = r11.mView     // Catch: android.os.RemoteException -> L33
            goto L2d
        L71:
            int r1 = r12.getId()     // Catch: java.lang.Throwable -> L47
            if (r1 != r13) goto L89
            if (r13 != r5) goto L7a
            goto L98
        L7a:
            android.view.View r12 = r11.mView     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.NavigationBarView r12 = (com.android.systemui.navigationbar.views.NavigationBarView) r12     // Catch: java.lang.Throwable -> L47
            com.android.systemui.navigationbar.views.buttons.ButtonDispatcher r12 = r12.getHomeButton()     // Catch: java.lang.Throwable -> L47
            android.view.View r12 = r12.mCurrentView     // Catch: java.lang.Throwable -> L47
            boolean r11 = r11.onHomeLongClick(r12)     // Catch: java.lang.Throwable -> L47
            return r11
        L89:
            r13 = r0
        L8a:
            if (r13 == 0) goto L98
            com.android.systemui.navigationbar.views.buttons.KeyButtonView r12 = (com.android.systemui.navigationbar.views.buttons.KeyButtonView) r12     // Catch: android.os.RemoteException -> L33
            r11 = 128(0x80, float:1.8E-43)
            r12.sendEvent(r0, r11)     // Catch: android.os.RemoteException -> L33
            r11 = 2
            r12.sendAccessibilityEvent(r11)     // Catch: android.os.RemoteException -> L33
            return r6
        L98:
            return r0
        L99:
            throw r11     // Catch: android.os.RemoteException -> L33
        L9a:
            java.lang.String r12 = "NavigationBar"
            java.lang.String r13 = "Unable to reach activity manager"
            android.util.Log.d(r12, r13, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.onLongPressNavigationButtons(android.view.View, int):boolean");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRecentsAnimationStateChanged(boolean z) {
        RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).mRotationButtonController;
        rotationButtonController.mIsRecentsAnimationRunning = z;
        if (!z || rotationButtonController.mHomeRotationEnabled) {
            return;
        }
        rotationButtonController.setRotateSuggestionButtonState(false, true);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onRotationProposal(int i, boolean z) {
        if (((NavigationBarView) this.mView).isAttachedToWindow()) {
            int i2 = this.mDisabledFlags2;
            boolean z2 = RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW;
            boolean z3 = false;
            boolean z4 = (i2 & 16) != 0;
            RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).mRotationButtonController;
            if (z4) {
                return;
            }
            Handler handler = rotationButtonController.mMainThreadHandler;
            RotationButtonController$$ExternalSyntheticLambda0 rotationButtonController$$ExternalSyntheticLambda0 = rotationButtonController.mCancelPendingRotationProposal;
            if (rotationButtonController.mRotationButton == null) {
                return;
            }
            if (Settings.Secure.getInt(rotationButtonController.mContext.getContentResolver(), "user_setup_complete", 0) == 0 && RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW) {
                return;
            }
            int iIntValue = ((Integer) rotationButtonController.mWindowRotationProvider.get()).intValue();
            if (rotationButtonController.mRotationButton.mKeyButtonView != null) {
                if (rotationButtonController.mHomeRotationEnabled || !rotationButtonController.mIsRecentsAnimationRunning) {
                    if (!z) {
                        rotationButtonController.setRotateSuggestionButtonState(false, false);
                        return;
                    }
                    if (i == iIntValue) {
                        handler.removeCallbacks(rotationButtonController.mRemoveRotationProposal);
                        rotationButtonController.setRotateSuggestionButtonState(false, false);
                        return;
                    }
                    Log.i("RotationButtonController", "onRotationProposal(rotation=" + i + ")");
                    rotationButtonController.mLastRotationSuggestion = i;
                    if ((iIntValue != 0 || i != 1) && ((iIntValue == 0 && i == 2) || ((iIntValue == 0 && i == 3) || ((iIntValue == 1 && i == 0) || ((iIntValue != 1 || i != 2) && ((iIntValue == 1 && i == 3) || ((iIntValue == 2 && i == 0) || ((iIntValue == 2 && i == 1) || ((iIntValue != 2 || i != 3) && ((iIntValue != 3 || i != 0) && ((iIntValue == 3 && i == 1) || (iIntValue == 3 && i == 2)))))))))))) {
                        z3 = true;
                    }
                    if (iIntValue == 0 || iIntValue == 2) {
                        rotationButtonController.mIconResId = z3 ? rotationButtonController.mIconCcwStart0ResId : rotationButtonController.mIconCwStart0ResId;
                    } else {
                        rotationButtonController.mIconResId = z3 ? rotationButtonController.mIconCcwStart90ResId : rotationButtonController.mIconCwStart90ResId;
                    }
                    rotationButtonController.mRotationButton.updateIcon(rotationButtonController.mLightIconColor, rotationButtonController.mDarkIconColor);
                    if (rotationButtonController.canShowRotationButton()) {
                        rotationButtonController.showAndLogRotationSuggestion();
                        return;
                    }
                    rotationButtonController.mPendingRotationSuggestion = true;
                    handler.removeCallbacks(rotationButtonController$$ExternalSyntheticLambda0);
                    handler.postDelayed(rotationButtonController$$ExternalSyntheticLambda0, 20000L);
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onSystemBarAttributesChanged(int i, int i2, AppearanceRegion[] appearanceRegionArr, boolean z, int i3, int i4, String str, LetterboxDetails[] letterboxDetailsArr) {
        if (i != this.mDisplayId) {
            return;
        }
        boolean z2 = false;
        if (this.mAppearance != i2) {
            this.mAppearance = i2;
            int iTransitionMode = NavBarHelper.transitionMode(i2, this.mTransientShown);
            if (this.mTransitionMode != iTransitionMode) {
                this.mTransitionMode = iTransitionMode;
                checkNavBarModes();
                AutoHideController autoHideController = this.mAutoHideController;
                if (autoHideController != null) {
                    ((AutoHideControllerImpl) autoHideController).touchAutoHide();
                }
                z2 = true;
            }
        }
        LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
        if (lightBarControllerImpl != null) {
            lightBarControllerImpl.onNavigationBarAppearanceChanged(i2, this.mTransitionMode, z2, z);
        }
        if (this.mBehavior != i3) {
            this.mBehavior = i3;
            NavigationBarView navigationBarView = (NavigationBarView) this.mView;
            RotationButtonController rotationButtonController = navigationBarView.mRotationButtonController;
            if (rotationButtonController != null) {
                navigationBarView.mDisplayTracker.getClass();
                if (rotationButtonController.mBehavior != i3) {
                    rotationButtonController.mBehavior = i3;
                    if (rotationButtonController.canShowRotationButton() && rotationButtonController.mPendingRotationSuggestion) {
                        rotationButtonController.showAndLogRotationSuggestion();
                    }
                }
            }
            updateSystemUiStateFlags();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ShadeViewController shadeViewController = this.mShadeViewController;
        NavigationBarTransitions navigationBarTransitions = this.mNavigationBarTransitions;
        Display display = ((NavigationBarView) this.mView).getDisplay();
        ((NavigationBarView) this.mView).mRecentsOptional = this.mRecentsOptional;
        Lazy lazy = this.mCentralSurfacesOptionalLazy;
        if (((Optional) lazy.get()).isPresent()) {
            NavigationBarView navigationBarView = (NavigationBarView) this.mView;
            PanelExpansionInteractor panelExpansionInteractor = this.mPanelExpansionInteractor;
            navigationBarView.getClass();
            navigationBarView.mPanelExpansionInteractor = panelExpansionInteractor;
            if (shadeViewController != null) {
                shadeViewController.updateSystemUiStateFlags();
            }
        }
        ((NavigationBarView) this.mView).setDisabledFlags(this.mDisabledFlags1, this.mSysUiFlagsContainer);
        NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda18 navigationBar$$ExternalSyntheticLambda18 = new NavigationBar$$ExternalSyntheticLambda18();
        navigationBar$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView2.mOnVerticalChangedListener = navigationBar$$ExternalSyntheticLambda18;
        boolean z = navigationBarView2.mIsVertical;
        int i = 1;
        if (((Optional) lazy.get()).isPresent()) {
            shadeViewController.setQsScrimEnabled(!z);
        }
        NavigationBarView navigationBarView3 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(i);
        navigationBar$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView3.setOnTouchListener(navigationBar$$ExternalSyntheticLambda5);
        Bundle bundle = this.mSavedState;
        if (bundle != null) {
            LightBarTransitionsController lightBarTransitionsController = navigationBarTransitions.mLightTransitionsController;
            lightBarTransitionsController.getClass();
            float f = bundle.getFloat("dark_intensity", 0.0f);
            lightBarTransitionsController.mDarkIntensity = f;
            lightBarTransitionsController.mApplier.applyDarkIntensity(MathUtils.lerp(f, 0.0f, lightBarTransitionsController.mDozeAmount));
            lightBarTransitionsController.mNextDarkIntensity = lightBarTransitionsController.mDarkIntensity;
        }
        int i2 = 0;
        boolean z2 = this.mNavigationBarWindowState == 0;
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        regionSamplingHelper.mWindowVisible = z2;
        regionSamplingHelper.updateSamplingListener();
        RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).mRotationButtonController;
        if (rotationButtonController != null && rotationButtonController.mIsNavigationBarShowing != z2) {
            rotationButtonController.mIsNavigationBarShowing = z2;
            if (rotationButtonController.canShowRotationButton() && rotationButtonController.mPendingRotationSuggestion) {
                rotationButtonController.showAndLogRotationSuggestion();
            }
        }
        NavigationBarView navigationBarView4 = (NavigationBarView) this.mView;
        int i3 = this.mBehavior;
        RotationButtonController rotationButtonController2 = navigationBarView4.mRotationButtonController;
        if (rotationButtonController2 != null) {
            navigationBarView4.mDisplayTracker.getClass();
            if (rotationButtonController2.mBehavior != i3) {
                rotationButtonController2.mBehavior = i3;
                if (rotationButtonController2.canShowRotationButton() && rotationButtonController2.mPendingRotationSuggestion) {
                    rotationButtonController2.showAndLogRotationSuggestion();
                }
            }
        }
        setNavBarMode(this.mNavBarMode);
        repositionNavigationBar(this.mCurrentRotation);
        NavigationBarView navigationBarView5 = (NavigationBarView) this.mView;
        NavigationBar$$ExternalSyntheticLambda18 navigationBar$$ExternalSyntheticLambda182 = new NavigationBar$$ExternalSyntheticLambda18();
        navigationBar$$ExternalSyntheticLambda182.f$0 = this;
        VarHandle.storeStoreFence();
        navigationBarView5.mUpdateActiveTouchRegionsCallback = navigationBar$$ExternalSyntheticLambda182;
        navigationBarView5.notifyActiveTouchRegions();
        ((NavigationBarView) this.mView).getViewTreeObserver().addOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
        Optional optional = this.mPipOptional;
        NavigationBarView navigationBarView6 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView6);
        NavigationBar$$ExternalSyntheticLambda21 navigationBar$$ExternalSyntheticLambda21 = new NavigationBar$$ExternalSyntheticLambda21(i2);
        navigationBar$$ExternalSyntheticLambda21.f$0 = navigationBarView6;
        VarHandle.storeStoreFence();
        optional.ifPresent(navigationBar$$ExternalSyntheticLambda21);
        Optional optional2 = this.mBackAnimation;
        NavigationBarView navigationBarView7 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView7);
        NavigationBar$$ExternalSyntheticLambda21 navigationBar$$ExternalSyntheticLambda212 = new NavigationBar$$ExternalSyntheticLambda21(i);
        navigationBar$$ExternalSyntheticLambda212.f$0 = navigationBarView7;
        VarHandle.storeStoreFence();
        optional2.ifPresent(navigationBar$$ExternalSyntheticLambda212);
        prepareNavigationBarView();
        checkNavBarModes();
        ((UserTrackerImpl) this.mUserTracker).addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
        ((NavigationBarView) this.mView).updateNavButtonIcons();
        this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this.mLauncherProxyListener);
        updateSystemUiStateFlags();
        if (this.mIsOnDefaultDisplay) {
            RotationButtonController rotationButtonController3 = ((NavigationBarView) this.mView).mRotationButtonController;
            Boolean boolIsRotationLocked = RotationPolicyUtil.isRotationLocked(this.mContext);
            if (display != null && boolIsRotationLocked.booleanValue()) {
                RotationPolicy.setRotationLockAtAngle(rotationButtonController3.mRotationPolicyWrapper.context, boolIsRotationLocked.booleanValue(), display.getRotation(), "NavigationBar#onViewAttached");
            }
        } else {
            this.mDisabledFlags2 |= 16;
        }
        int i4 = this.mDisabledFlags2;
        RotationButtonController rotationButtonController4 = ((NavigationBarView) this.mView).mRotationButtonController;
        boolean z3 = RotationButtonController.OEM_DISALLOW_ROTATION_IN_SUW;
        if ((i4 & 16) != 0) {
            rotationButtonController4.setRotateSuggestionButtonState(false, true);
            rotationButtonController4.mMainThreadHandler.removeCallbacks(rotationButtonController4.mRemoveRotationProposal);
        } else {
            rotationButtonController4.getClass();
        }
        if (this.mNavBarMode == 2) {
            QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = new QuickswitchOrientedNavHandle(this.mContext);
            this.mOrientationHandle = quickswitchOrientedNavHandle;
            quickswitchOrientedNavHandle.setId(R.id.secondary_home_handle);
            navigationBarTransitions.mDarkIntensityListeners.add(this.mOrientationHandleIntensityListener);
            float f2 = navigationBarTransitions.mLightTransitionsController.mDarkIntensity;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2024, 536871224, -3);
            this.mOrientationParams = layoutParams;
            layoutParams.setTitle("SecondaryHomeHandle" + this.mContext.getDisplayId());
            WindowManager.LayoutParams layoutParams2 = this.mOrientationParams;
            layoutParams2.privateFlags = layoutParams2.privateFlags | 4160;
            try {
                this.mWindowManager.addView(this.mOrientationHandle, layoutParams2);
            } catch (WindowManager.InvalidDisplayException e) {
                Log.e("NavigationBar", "Unable to add view to WindowManager. Display with id " + this.mDisplayId + " does not exist anymore", e);
            }
            this.mOrientationHandle.setVisibility(8);
            logNavbarOrientation("initSecondaryHomeHandleForRotation");
            this.mOrientationParams.setFitInsetsTypes(0);
            NavigationBar$$ExternalSyntheticLambda26 navigationBar$$ExternalSyntheticLambda26 = new NavigationBar$$ExternalSyntheticLambda26();
            navigationBar$$ExternalSyntheticLambda26.f$0 = this;
            VarHandle.storeStoreFence();
            this.mOrientationHandleGlobalLayoutListener = navigationBar$$ExternalSyntheticLambda26;
            this.mOrientationHandle.getViewTreeObserver().addOnGlobalLayoutListener(this.mOrientationHandleGlobalLayoutListener);
        }
        LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) this.mLightBarControllerStore.forDisplay(this.mDisplayId);
        this.mLightBarController = lightBarControllerImpl;
        if (lightBarControllerImpl != null) {
            lightBarControllerImpl.mNavigationBarController = navigationBarTransitions.mLightTransitionsController;
            lightBarControllerImpl.updateNavigation();
        }
        AutoHideController autoHideController = (AutoHideController) this.mAutoHideControllerStore.forDisplay(this.mDisplayId);
        this.mAutoHideController = autoHideController;
        if (autoHideController != null) {
            ((AutoHideControllerImpl) autoHideController).mNavigationBar = this.mAutoHideUiElement;
        }
        ((NavigationBarView) this.mView).mAutoHideController = autoHideController;
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, this.mTransientShown);
        this.mTransitionMode = iTransitionMode;
        checkNavBarModes();
        AutoHideController autoHideController2 = this.mAutoHideController;
        if (autoHideController2 != null) {
            ((AutoHideControllerImpl) autoHideController2).touchAutoHide();
        }
        LightBarControllerImpl lightBarControllerImpl2 = this.mLightBarController;
        if (lightBarControllerImpl2 != null) {
            lightBarControllerImpl2.onNavigationBarAppearanceChanged(this.mAppearance, iTransitionMode, true, false);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        Handler handler = this.mHandler;
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        navigationBarView.mUpdateActiveTouchRegionsCallback = null;
        navigationBarView.notifyActiveTouchRegions();
        NavigationBarTransitions navigationBarTransitions = this.mNavigationBarTransitions;
        LightBarTransitionsController lightBarTransitionsController = navigationBarTransitions.mLightTransitionsController;
        CommandQueue commandQueue = lightBarTransitionsController.mCommandQueue;
        LightBarTransitionsController.Callback callback = lightBarTransitionsController.mCallback;
        commandQueue.removeCallback((CommandQueue.Callbacks) callback);
        lightBarTransitionsController.mStatusBarStateController.removeCallback(callback);
        lightBarTransitionsController.mGestureNavigationSettingsObserver.unregister();
        this.mLauncherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this.mLauncherProxyListener);
        ((UserTrackerImpl) this.mUserTracker).removeCallback(this.mUserChangedCallback);
        WakefulnessLifecycle wakefulnessLifecycle = this.mWakefulnessLifecycle;
        wakefulnessLifecycle.mObservers.remove(this.mWakefulnessObserver);
        if (this.mOrientationHandle != null) {
            resetSecondaryHandle();
            navigationBarTransitions.mDarkIntensityListeners.remove(this.mOrientationHandleIntensityListener);
            try {
                this.mWindowManager.removeView(this.mOrientationHandle);
            } catch (IllegalArgumentException e) {
                Log.e("NavigationBar", "Trying to remove a View that is not attached", e);
            }
            this.mOrientationHandle.getViewTreeObserver().removeOnGlobalLayoutListener(this.mOrientationHandleGlobalLayoutListener);
        }
        ((NavigationBarView) this.mView).getViewTreeObserver().removeOnComputeInternalInsetsListener(this.mOnComputeInternalInsetsListener);
        handler.removeCallbacks(this.mAutoDim);
        handler.removeCallbacks(this.mOnVariableDurationHomeLongClick);
        handler.removeCallbacks(this.mEnableLayoutTransitions);
        this.mNavBarHelper.removeNavTaskStateUpdater(this.mNavbarTaskbarStateUpdater);
        Optional optional = this.mPipOptional;
        NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
        Objects.requireNonNull(navigationBarView2);
        NavigationBar$$ExternalSyntheticLambda21 navigationBar$$ExternalSyntheticLambda21 = new NavigationBar$$ExternalSyntheticLambda21(2);
        navigationBar$$ExternalSyntheticLambda21.f$0 = navigationBarView2;
        VarHandle.storeStoreFence();
        optional.ifPresent(navigationBar$$ExternalSyntheticLambda21);
        this.mFrame = null;
        this.mOrientationHandle = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void orientSecondaryHomeHandle() {
        /*
            r7 = this;
            int r0 = r7.mNavBarMode
            r1 = 2
            if (r0 != r1) goto La0
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r0 = r7.mOrientationHandle
            if (r0 == 0) goto La0
            int r0 = r7.mStartingQuickSwitchRotation
            r2 = -1
            if (r0 != r2) goto L12
            r7.resetSecondaryHandle()
            return
        L12:
            int r3 = r7.mCurrentRotation
            int r3 = r0 - r3
            if (r3 >= 0) goto L1a
            int r3 = r3 + 4
        L1a:
            if (r0 == r2) goto L1e
            if (r3 != r2) goto L38
        L1e:
            java.lang.String r0 = "secondary nav delta rotation: "
            java.lang.String r2 = " current: "
            java.lang.StringBuilder r0 = androidx.collection.MutableObjectList$$ExternalSyntheticOutline0.m(r3, r0, r2)
            int r2 = r7.mCurrentRotation
            r0.append(r2)
            java.lang.String r2 = " starting: "
            r0.append(r2)
            int r2 = r7.mStartingQuickSwitchRotation
            java.lang.String r4 = "NavigationBar"
            com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(r0, r2, r4)
        L38:
            android.view.WindowManager r0 = r7.mWindowManager
            android.view.WindowMetrics r0 = r0.getCurrentWindowMetrics()
            android.graphics.Rect r0 = r0.getBounds()
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r2 = r7.mOrientationHandle
            r2.mDeltaRotation = r3
            r2 = 3
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L61
            if (r3 == r4) goto L54
            if (r3 == r1) goto L61
            if (r3 == r2) goto L54
            r0 = r5
            r1 = r0
            goto L75
        L54:
            int r0 = r0.height()
            android.view.View r1 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r1 = (com.android.systemui.navigationbar.views.NavigationBarView) r1
            int r1 = r1.getHeight()
            goto L75
        L61:
            boolean r1 = r7.mShowOrientedHandleForImmersiveMode
            if (r1 != 0) goto L69
            r7.resetSecondaryHandle()
            return
        L69:
            int r1 = r0.width()
            android.view.View r0 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r0 = (com.android.systemui.navigationbar.views.NavigationBarView) r0
            int r0 = r0.getHeight()
        L75:
            android.view.WindowManager$LayoutParams r6 = r7.mOrientationParams
            if (r3 != 0) goto L7c
            r2 = 80
            goto L80
        L7c:
            if (r3 != r4) goto L7f
            goto L80
        L7f:
            r2 = 5
        L80:
            r6.gravity = r2
            r6.height = r0
            r6.width = r1
            android.view.WindowManager r0 = r7.mWindowManager
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r1 = r7.mOrientationHandle
            r0.updateViewLayout(r1, r6)
            android.view.View r0 = r7.mView
            com.android.systemui.navigationbar.views.NavigationBarView r0 = (com.android.systemui.navigationbar.views.NavigationBarView) r0
            r1 = 8
            r0.setVisibility(r1)
            com.android.systemui.navigationbar.gestural.QuickswitchOrientedNavHandle r0 = r7.mOrientationHandle
            r0.setVisibility(r5)
            java.lang.String r0 = "orientSecondaryHomeHandle"
            r7.logNavbarOrientation(r0)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.navigationbar.views.NavigationBar.orientSecondaryHomeHandle():void");
    }

    public final void prepareNavigationBarView() {
        ((NavigationBarView) this.mView).reorient();
        ButtonDispatcher recentsButton = ((NavigationBarView) this.mView).getRecentsButton();
        int i = 0;
        NavigationBar$$ExternalSyntheticLambda4 navigationBar$$ExternalSyntheticLambda4 = new NavigationBar$$ExternalSyntheticLambda4(i);
        navigationBar$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        recentsButton.setOnClickListener(navigationBar$$ExternalSyntheticLambda4);
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda5 = new NavigationBar$$ExternalSyntheticLambda5(i);
        navigationBar$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        recentsButton.mTouchListener = navigationBar$$ExternalSyntheticLambda5;
        int size = recentsButton.mViews.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((View) recentsButton.mViews.get(i2)).setOnTouchListener(recentsButton.mTouchListener);
        }
        ButtonDispatcher homeButton = ((NavigationBarView) this.mView).getHomeButton();
        int i3 = 2;
        NavigationBar$$ExternalSyntheticLambda5 navigationBar$$ExternalSyntheticLambda52 = new NavigationBar$$ExternalSyntheticLambda5(i3);
        navigationBar$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        homeButton.mTouchListener = navigationBar$$ExternalSyntheticLambda52;
        int size2 = homeButton.mViews.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((View) homeButton.mViews.get(i4)).setOnTouchListener(homeButton.mTouchListener);
        }
        NavBarButtonClickLogger navBarButtonClickLogger = this.mNavBarButtonClickLogger;
        if (navBarButtonClickLogger != null) {
            homeButton.mNavBarButtonClickLogger = navBarButtonClickLogger;
            int size3 = homeButton.mViews.size();
            for (int i5 = 0; i5 < size3; i5++) {
                homeButton.setNavBarButtonClickLoggerForViewChildren((View) homeButton.mViews.get(i5));
            }
        }
        ButtonDispatcher backButton = ((NavigationBarView) this.mView).getBackButton();
        if (navBarButtonClickLogger != null) {
            backButton.mNavBarButtonClickLogger = navBarButtonClickLogger;
            int size4 = backButton.mViews.size();
            for (int i6 = 0; i6 < size4; i6++) {
                backButton.setNavBarButtonClickLoggerForViewChildren((View) backButton.mViews.get(i6));
            }
        } else {
            backButton.getClass();
        }
        reconfigureHomeLongClick();
        ButtonDispatcher buttonDispatcher = (ButtonDispatcher) ((NavigationBarView) this.mView).mButtonDispatchers.get(R.id.accessibility_button);
        NavigationBar$$ExternalSyntheticLambda4 navigationBar$$ExternalSyntheticLambda42 = new NavigationBar$$ExternalSyntheticLambda4(1);
        navigationBar$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        buttonDispatcher.setOnClickListener(navigationBar$$ExternalSyntheticLambda42);
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8(0);
        navigationBar$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        buttonDispatcher.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda8);
        updateAccessibilityStateFlags();
        ButtonDispatcher buttonDispatcher2 = (ButtonDispatcher) ((NavigationBarView) this.mView).mButtonDispatchers.get(R.id.ime_switcher);
        NavigationBar$$ExternalSyntheticLambda4 navigationBar$$ExternalSyntheticLambda43 = new NavigationBar$$ExternalSyntheticLambda4(i3);
        navigationBar$$ExternalSyntheticLambda43.f$0 = this;
        VarHandle.storeStoreFence();
        buttonDispatcher2.setOnClickListener(navigationBar$$ExternalSyntheticLambda43);
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda82 = new NavigationBar$$ExternalSyntheticLambda8(1);
        navigationBar$$ExternalSyntheticLambda82.f$0 = this;
        VarHandle.storeStoreFence();
        buttonDispatcher2.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda82);
        updateScreenPinningGestures();
    }

    public final void reconfigureHomeLongClick() {
        if (((NavigationBarView) this.mView).getHomeButton().mCurrentView == null) {
            return;
        }
        if (this.mHomeButtonLongPressDurationMs.isPresent() || this.mOverrideHomeButtonLongPressDurationMs.isPresent() || this.mOverrideHomeButtonLongPressSlopMultiplier.isPresent() || !this.mLongPressHomeEnabled) {
            ((NavigationBarView) this.mView).getHomeButton().mCurrentView.setLongClickable(false);
            ((NavigationBarView) this.mView).getHomeButton().mCurrentView.setHapticFeedbackEnabled(false);
            ((NavigationBarView) this.mView).getHomeButton().setOnLongClickListener(null);
            return;
        }
        ((NavigationBarView) this.mView).getHomeButton().mCurrentView.setLongClickable(true);
        ((NavigationBarView) this.mView).getHomeButton().mCurrentView.setHapticFeedbackEnabled(this.mHomeButtonLongPressHapticEnabled);
        ButtonDispatcher homeButton = ((NavigationBarView) this.mView).getHomeButton();
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8(4);
        navigationBar$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        homeButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda8);
    }

    public final void repositionNavigationBar(int i) {
        View view = this.mView;
        if (view == null || !((NavigationBarView) view).isAttachedToWindow()) {
            return;
        }
        prepareNavigationBarView();
        WindowManager windowManager = this.mWindowManager;
        NavigationBarFrame navigationBarFrame = this.mFrame;
        WindowManager.LayoutParams barLayoutParamsForRotation = getBarLayoutParamsForRotation(i);
        barLayoutParamsForRotation.paramsForRotation = new WindowManager.LayoutParams[4];
        for (int i2 = 0; i2 <= 3; i2++) {
            barLayoutParamsForRotation.paramsForRotation[i2] = getBarLayoutParamsForRotation(i2);
        }
        windowManager.updateViewLayout(navigationBarFrame, barLayoutParamsForRotation);
    }

    public final void resetSecondaryHandle() {
        QuickswitchOrientedNavHandle quickswitchOrientedNavHandle = this.mOrientationHandle;
        if (quickswitchOrientedNavHandle != null) {
            quickswitchOrientedNavHandle.setVisibility(8);
        }
        ((NavigationBarView) this.mView).setVisibility(0);
        logNavbarOrientation("resetSecondaryHandle");
        this.mOrientedHandleSamplingRegion = null;
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        Rect sampledRegion = regionSamplingHelper.mCallback.getSampledRegion();
        if (regionSamplingHelper.mSamplingRequestBounds.equals(sampledRegion)) {
            return;
        }
        regionSamplingHelper.mSamplingRequestBounds.set(sampledRegion);
        regionSamplingHelper.updateSamplingListener();
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
        if (i != this.mDisplayId) {
            return;
        }
        int iUpdateNavbarFlagsFromIme = Utilities.updateNavbarFlagsFromIme(this.mNavbarFlags, i3, this.mNavBarHelper.isImeVisible(i2), z);
        int i4 = this.mNavbarFlags;
        if (iUpdateNavbarFlagsFromIme == i4) {
            return;
        }
        int i5 = 0;
        if (iUpdateNavbarFlagsFromIme != i4) {
            if (!Utilities.isLargeScreen(this.mContext)) {
                boolean z2 = (iUpdateNavbarFlagsFromIme & 1) != 0;
                if (z2 != ((this.mNavbarFlags & 1) != 0)) {
                    NavigationBarView navigationBarView = (NavigationBarView) this.mView;
                    if (z2) {
                        navigationBarView.getClass();
                    } else {
                        NavigationBarView.NavTransitionListener navTransitionListener = navigationBarView.mTransitionListener;
                        ButtonDispatcher backButton = navTransitionListener.this$0.getBackButton();
                        if (!navTransitionListener.mBackTransitioning && backButton.getVisibility() == 0 && navTransitionListener.mHomeAppearing && navTransitionListener.this$0.getHomeButton().getAlpha() == 0.0f) {
                            navTransitionListener.this$0.getBackButton().setAlpha(0.0f, true);
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(backButton, "alpha", 0.0f, 1.0f);
                            objectAnimatorOfFloat.setStartDelay(navTransitionListener.mStartDelay);
                            objectAnimatorOfFloat.setDuration(navTransitionListener.mDuration);
                            objectAnimatorOfFloat.setInterpolator(navTransitionListener.mInterpolator);
                            objectAnimatorOfFloat.start();
                        }
                    }
                }
                this.mImeVisible = (iUpdateNavbarFlagsFromIme & 2) != 0;
                NavigationBarView navigationBarView2 = (NavigationBarView) this.mView;
                if (iUpdateNavbarFlagsFromIme != navigationBarView2.mNavbarFlags) {
                    navigationBarView2.mNavbarFlags = iUpdateNavbarFlagsFromIme;
                    navigationBarView2.updateNavButtonIcons();
                }
            }
            this.mNavbarFlags = iUpdateNavbarFlagsFromIme;
        }
        if (this.mIsOnDefaultDisplay) {
            ((Optional) this.mCentralSurfacesOptionalLazy.get()).ifPresent(new NavigationBar$$ExternalSyntheticLambda13(i5));
        } else {
            checkNavBarModes();
        }
        updateSystemUiStateFlags();
    }

    public final void setNavBarMode(int i) {
        RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
        NavigationBarView navigationBarView = (NavigationBarView) this.mView;
        boolean z = this.mNavigationModeController.mCurrentUserContext.getResources().getBoolean(android.R.bool.config_keepDreamingWhenUnplugging);
        navigationBarView.mNavBarMode = i;
        navigationBarView.mImeDrawsImeNavBar = z;
        navigationBarView.mBarTransitions.mNavBarMode = i;
        navigationBarView.mEdgeBackGestureHandler.onNavigationModeChanged(i);
        RotationButtonController rotationButtonController = navigationBarView.mRotationButtonController;
        if (rotationButtonController != null) {
            rotationButtonController.mNavBarMode = navigationBarView.mNavBarMode;
        }
        navigationBarView.updateRotationButton();
        if (QuickStepContract.isGesturalMode(i)) {
            regionSamplingHelper.start(this.mSamplingBounds);
        } else {
            regionSamplingHelper.stop();
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setWindowState(int i, int i2, int i3) {
        if (i == this.mDisplayId && i2 == 2 && this.mNavigationBarWindowState != i3) {
            this.mNavigationBarWindowState = i3;
            updateSystemUiStateFlags();
            this.mShowOrientedHandleForImmersiveMode = i3 == 2;
            if (this.mOrientationHandle != null && this.mStartingQuickSwitchRotation != -1) {
                orientSecondaryHomeHandle();
            }
            boolean z = this.mNavigationBarWindowState == 0;
            RegionSamplingHelper regionSamplingHelper = this.mRegionSamplingHelper;
            regionSamplingHelper.mWindowVisible = z;
            regionSamplingHelper.updateSamplingListener();
            RotationButtonController rotationButtonController = ((NavigationBarView) this.mView).mRotationButtonController;
            if (rotationButtonController == null || rotationButtonController.mIsNavigationBarShowing == z) {
                return;
            }
            rotationButtonController.mIsNavigationBarShowing = z;
            if (rotationButtonController.canShowRotationButton() && rotationButtonController.mPendingRotationSuggestion) {
                rotationButtonController.showAndLogRotationSuggestion();
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showTransient(int i, int i2, boolean z) {
        if (i != this.mDisplayId || (WindowInsets.Type.navigationBars() & i2) == 0 || this.mTransientShown) {
            return;
        }
        this.mTransientShown = true;
        this.mTransientShownFromGestureOnSystemBar = z;
        this.mEdgeBackGestureHandler.mIsNavBarShownTransiently = true;
        int iTransitionMode = NavBarHelper.transitionMode(this.mAppearance, true);
        if (this.mTransitionMode != iTransitionMode) {
            this.mTransitionMode = iTransitionMode;
            checkNavBarModes();
            AutoHideController autoHideController = this.mAutoHideController;
            if (autoHideController != null) {
                ((AutoHideControllerImpl) autoHideController).touchAutoHide();
            }
            LightBarControllerImpl lightBarControllerImpl = this.mLightBarController;
            if (lightBarControllerImpl != null) {
                lightBarControllerImpl.mHasLightNavigationBar = LightBarControllerImpl.isLight(lightBarControllerImpl.mAppearance, iTransitionMode, 16);
            }
        }
    }

    public final void updateAccessibilityStateFlags() {
        NavBarHelper navBarHelper = this.mNavBarHelper;
        this.mLongPressHomeEnabled = navBarHelper.mLongPressHomeEnabled;
        View view = this.mView;
        if (view != null) {
            long j = navBarHelper.mA11yButtonState;
            boolean z = (16 & j) != 0;
            NavigationBarView navigationBarView = (NavigationBarView) view;
            ((ButtonDispatcher) navigationBarView.mButtonDispatchers.get(R.id.accessibility_button)).setLongClickable((j & 32) != 0);
            navigationBarView.mContextualButtonGroup.setButtonVisibility(R.id.accessibility_button, z);
        }
        updateSystemUiStateFlags();
    }

    public final void updateScreenPinningGestures() {
        NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda8;
        ButtonDispatcher backButton = ((NavigationBarView) this.mView).getBackButton();
        ButtonDispatcher recentsButton = ((NavigationBarView) this.mView).getRecentsButton();
        if (this.mScreenPinningActive) {
            if (((NavigationBarView) this.mView).getRecentsButton().getVisibility() == 0) {
                navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8(2);
                navigationBar$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
            } else {
                navigationBar$$ExternalSyntheticLambda8 = new NavigationBar$$ExternalSyntheticLambda8(3);
                navigationBar$$ExternalSyntheticLambda8.f$0 = this;
                VarHandle.storeStoreFence();
            }
            backButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda8);
            NavigationBar$$ExternalSyntheticLambda8 navigationBar$$ExternalSyntheticLambda82 = new NavigationBar$$ExternalSyntheticLambda8(2);
            navigationBar$$ExternalSyntheticLambda82.f$0 = this;
            VarHandle.storeStoreFence();
            recentsButton.setOnLongClickListener(navigationBar$$ExternalSyntheticLambda82);
        } else {
            backButton.setOnLongClickListener(null);
            recentsButton.setOnLongClickListener(null);
        }
        backButton.setLongClickable(this.mScreenPinningActive);
        recentsButton.setLongClickable(this.mScreenPinningActive);
    }

    public final void updateSystemUiStateFlags() {
        long j = this.mNavBarHelper.mA11yButtonState;
        this.mSysUiFlagsContainer.setFlag(16L, (j & 16) != 0).setFlag(32L, (j & 32) != 0).setFlag(2L, !(this.mNavigationBarWindowState == 0)).setFlag(262144L, (this.mNavbarFlags & 2) != 0).setFlag(1048576L, (this.mNavbarFlags & 4) != 0).setFlag(68719476736L, (this.mNavbarFlags & 1) != 0).setFlag(131072L, this.mBehavior != 2).commitUpdate();
    }

    public static void updateButtonLocation(Region region, View view, boolean z) {
        Rect rect = new Rect();
        if (z) {
            view.getBoundsOnScreen(rect);
        } else {
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i = iArr[0];
            rect.set(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
        }
        region.op(rect, Region.Op.UNION);
    }
}
