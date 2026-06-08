package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.hardware.biometrics.BiometricSourceType;
import android.os.UserManager;
import android.util.MathUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ValueAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.keyguard.AlphaOptimizedLinearLayout;
import com.android.keyguard.CarrierTextController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.battery.BatteryMeterView;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.viewmodel.OccludedToLockscreenTransitionViewModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.ShadeViewStateProvider;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.disableflags.DisableStateTracker;
import com.android.systemui.statusbar.events.SystemStatusAnimationCallback;
import com.android.systemui.statusbar.events.SystemStatusAnimationSchedulerImpl;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.phone.domain.interactor.DarkIconInteractor$darkState$$inlined$map$1;
import com.android.systemui.statusbar.phone.fragment.StatusBarSystemEventDefaultAnimator;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl;
import com.android.systemui.statusbar.phone.ui.TintedIconManager;
import com.android.systemui.statusbar.pipeline.battery.ui.binder.UnifiedBatteryViewBinder;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SystemStatusIconsLayoutHelper;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserInfoControllerImpl;
import com.android.systemui.user.ui.binder.StatusBarUserChipViewBinder;
import com.android.systemui.user.ui.viewmodel.StatusBarUserChipViewModel;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.SecureSettings;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardStatusBarViewController extends ViewController {
    public static final AnimationProperties KEYGUARD_HUN_PROPERTIES;
    public AnonymousClass2 mAnimationCallback;
    public SystemStatusAnimationSchedulerImpl mAnimationScheduler;
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda7 mAnimatorUpdateListener;
    public Executor mBackgroundExecutor;
    public BatteryController mBatteryController;
    public boolean mBatteryListening;
    public AnonymousClass3 mBatteryStateChangeCallback;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 mBatteryViewModel;
    public BiometricUnlockController mBiometricUnlockController;
    public List mBlockedIcons;
    public CarrierTextController mCarrierTextController;
    public CommandQueue mCommandQueue;
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda1 mCommunalConsumer;
    public boolean mCommunalShowing;
    public ConfigurationController mConfigurationController;
    public AnonymousClass1 mConfigurationListener;
    public Context mContext;
    public CoroutineDispatcher mCoroutineDispatcher;
    public boolean mDelayShowingKeyguardStatusBar;
    public DisableStateTracker mDisableStateTracker;
    public boolean mDozing;
    public DreamViewModel mDreamViewModel;
    public float mExplicitAlpha;
    public float mExplicitAlphaByCommunal;
    public boolean mFirstBypassAttempt;
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda1 mFromGlanceableHubStatusBarAlphaConsumer;
    public AnimatableProperty.AnonymousClass6 mHeadsUpShowingAmountAnimation;
    public StatusBarContentInsetsProviderStore mInsetsProviderStore;
    public KeyguardBypassController mKeyguardBypassController;
    public float mKeyguardHeadsUpShowingAmount;
    public KeyguardInteractor mKeyguardInteractor;
    public KeyguardStateController mKeyguardStateController;
    public AnonymousClass6 mKeyguardStateControllerCallback;
    public float mKeyguardStatusBarAnimateAlpha;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public Object mLock;
    public KeyguardLogger mLogger;
    public Executor mMainExecutor;
    public int mNotificationsHeaderCollideDistance;
    public OccludedToLockscreenTransitionViewModel mOccludedToLockscreenTransitionViewModel;
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda6 mOnUserInfoChangedListener;
    public SecureSettings mSecureSettings;
    public ShadeViewStateProvider mShadeViewStateProvider;
    public boolean mShowingKeyguardHeadsUp;
    public StatusBarIconController mStatusBarIconController;
    public int mStatusBarState;
    public StatusBarStateControllerImpl mStatusBarStateController;
    public AnonymousClass5 mStatusBarStateListener;
    public StatusBarUserChipViewModel mStatusBarUserChipViewModel;
    public StatusOverlayHoverListenerFactory mStatusOverlayHoverListenerFactory;
    public StatusBarSystemEventDefaultAnimator mSystemEventAnimator;
    public float mSystemEventAnimatorAlpha;
    public ViewGroup mSystemIconsContainer;
    public TintedIconManager mTintedIconManager;
    public TintedIconManager.Factory mTintedIconManagerFactory;
    public KeyguardStatusBarViewController$$ExternalSyntheticLambda1 mToGlanceableHubStatusBarAlphaConsumer;
    public UserInfoControllerImpl mUserInfoController;
    public UserManager mUserManager;
    public AnonymousClass8 mVolumeSettingObserver;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.updateUserSwitcher();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).loadDimens();
            keyguardStatusBarViewController.mSystemEventAnimator = keyguardStatusBarViewController.getSystemEventAnimator(keyguardStatusBarViewController.mSystemEventAnimator.isAnimationRunning);
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            KeyguardStatusBarView keyguardStatusBarView = (KeyguardStatusBarView) keyguardStatusBarViewController.mView;
            keyguardStatusBarView.mCarrierLabel.setTextAppearance(R.style.TextAppearance_StatusBar_Default);
            BatteryMeterView batteryMeterView = keyguardStatusBarView.mBatteryView;
            if (batteryMeterView != null) {
                TextView textView = batteryMeterView.mBatteryPercentView;
                if (textView != null) {
                    batteryMeterView.removeView(textView);
                    batteryMeterView.mBatteryPercentView = null;
                }
                batteryMeterView.updateShowPercent();
            }
            TextView textView2 = (TextView) keyguardStatusBarView.mUserSwitcherContainer.findViewById(R.id.current_user_name);
            if (textView2 != null) {
                textView2.setTextAppearance(R.style.TextAppearance_StatusBar_UserChip);
            }
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).onThemeChanged(keyguardStatusBarViewController.mTintedIconManager);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements SystemStatusAnimationCallback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public final Animator onSystemEventAnimationBegin() {
            return this.this$0.mSystemEventAnimator.onSystemEventAnimationBegin();
        }

        @Override // com.android.systemui.statusbar.events.SystemStatusAnimationCallback
        public final Animator onSystemEventAnimationFinish(boolean z) {
            return this.this$0.mSystemEventAnimator.onSystemEventAnimationFinish(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements BatteryController.BatteryStateChangeCallback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
        public final void onBatteryLevelChanged(int i, boolean z, boolean z2) {
            KeyguardStatusBarView keyguardStatusBarView = (KeyguardStatusBarView) this.this$0.mView;
            if (keyguardStatusBarView.mBatteryCharging != z2) {
                keyguardStatusBarView.mBatteryCharging = z2;
                keyguardStatusBarView.updateVisibilities();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            if (keyguardStatusBarViewController.mFirstBypassAttempt && keyguardStatusBarViewController.mKeyguardUpdateMonitor.isUnlockingWithBiometricAllowed(z)) {
                keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = true;
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricRunningStateChanged(BiometricSourceType biometricSourceType, boolean z) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            int i = keyguardStatusBarViewController.mStatusBarState;
            boolean z2 = true;
            if (i != 1 && i != 2) {
                z2 = false;
            }
            if (z || !keyguardStatusBarViewController.mFirstBypassAttempt || !z2 || keyguardStatusBarViewController.mDozing || keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar) {
                return;
            }
            BiometricUnlockController biometricUnlockController = keyguardStatusBarViewController.mBiometricUnlockController;
            if (biometricUnlockController.isWakeAndUnlock() || biometricUnlockController.mMode == 5) {
                return;
            }
            keyguardStatusBarViewController.mFirstBypassAttempt = false;
            keyguardStatusBarViewController.animateKeyguardStatusBarIn();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onFinishedGoingToSleep(int i) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            keyguardStatusBarViewController.mFirstBypassAttempt = keyguardStatusBarViewController.mKeyguardBypassController.getBypassEnabled();
            keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = false;
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            if (z) {
                this.this$0.updateUserSwitcher();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mStatusBarState = i;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            if (((KeyguardStateControllerImpl) keyguardStatusBarViewController.mKeyguardStateController).mKeyguardFadingAway) {
                return;
            }
            keyguardStatusBarViewController.mFirstBypassAttempt = false;
            keyguardStatusBarViewController.mDelayShowingKeyguardStatusBar = false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.KeyguardStatusBarViewController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 extends AnimatorListenerAdapter {
        public /* synthetic */ KeyguardStatusBarViewController this$0;

        @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
        public final void onAnimationEnd$1(Animator animator) {
            KeyguardStatusBarViewController keyguardStatusBarViewController = this.this$0;
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setVisibility(4);
            ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setAlpha(1.0f);
            keyguardStatusBarViewController.mKeyguardStatusBarAnimateAlpha = 1.0f;
        }
    }

    static {
        AnimationProperties animationProperties = new AnimationProperties();
        animationProperties.duration = 360L;
        KEYGUARD_HUN_PROPERTIES = animationProperties;
    }

    public final void animateKeyguardStatusBarIn() {
        KeyguardLogger keyguardLogger = this.mLogger;
        keyguardLogger.buffer.log("KeyguardStatusBarViewController", LogLevel.DEBUG, "animating status bar in", null);
        if (this.mDisableStateTracker.isDisabled) {
            return;
        }
        ((KeyguardStatusBarView) this.mView).setVisibility(0);
        ((KeyguardStatusBarView) this.mView).setAlpha(0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(this.mAnimatorUpdateListener);
        valueAnimatorOfFloat.setDuration(360L);
        valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.LINEAR_OUT_SLOW_IN);
        valueAnimatorOfFloat.start(false);
    }

    public List getBlockedIcons() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mBlockedIcons);
        }
        return arrayList;
    }

    public final StatusBarSystemEventDefaultAnimator getSystemEventAnimator(boolean z) {
        Resources resources = this.mView.getResources();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda13 keyguardStatusBarViewController$$ExternalSyntheticLambda13 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda13(0);
        keyguardStatusBarViewController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStatusBarViewController$$ExternalSyntheticLambda13 keyguardStatusBarViewController$$ExternalSyntheticLambda132 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda13(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda132.f$0 = this;
        VarHandle.storeStoreFence();
        return new StatusBarSystemEventDefaultAnimator(resources, keyguardStatusBarViewController$$ExternalSyntheticLambda13, keyguardStatusBarViewController$$ExternalSyntheticLambda132, z);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        this.mCarrierTextController.init();
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        CoroutineDispatcher coroutineDispatcher = this.mCoroutineDispatcher;
        KeyguardStatusBarView keyguardStatusBarView = (KeyguardStatusBarView) this.mView;
        StatusBarUserChipViewBinder.bind(keyguardStatusBarView.mUserSwitcherContainer, this.mStatusBarUserChipViewModel);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        this.mAnimationScheduler.addCallback(this.mAnimationCallback);
        this.mUserInfoController.addCallback(this.mOnUserInfoChangedListener);
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) this.mStatusBarStateListener);
        this.mStatusBarState = statusBarStateControllerImpl.mState;
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        DisableStateTracker disableStateTracker = this.mDisableStateTracker;
        CommandQueue commandQueue = this.mCommandQueue;
        disableStateTracker.displayId = Integer.valueOf(((KeyguardStatusBarView) this.mView).getDisplay().getDisplayId());
        commandQueue.addCallback((CommandQueue.Callbacks) disableStateTracker);
        if (this.mTintedIconManager == null) {
            TintedIconManager tintedIconManagerCreate = this.mTintedIconManagerFactory.create((ViewGroup) ((KeyguardStatusBarView) this.mView).findViewById(R.id.statusIcons), StatusBarLocation.KEYGUARD);
            this.mTintedIconManager = tintedIconManagerCreate;
            tintedIconManagerCreate.setBlockList(getBlockedIcons());
            ((StatusBarIconControllerImpl) this.mStatusBarIconController).addIconGroup(this.mTintedIconManager);
        }
        ViewGroup viewGroup = (ViewGroup) ((KeyguardStatusBarView) this.mView).findViewById(R.id.system_icons);
        this.mSystemIconsContainer = viewGroup;
        this.mSystemIconsContainer.setOnHoverListener(this.mStatusOverlayHoverListenerFactory.createDarkAwareListener(viewGroup, new ReadonlyStateFlow(((KeyguardStatusBarView) this.mView).mDarkChange)));
        KeyguardStatusBarView keyguardStatusBarView2 = (KeyguardStatusBarView) this.mView;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda0 keyguardStatusBarViewController$$ExternalSyntheticLambda0 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda0();
        keyguardStatusBarViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardStatusBarView2.setOnApplyWindowInsetsListener(keyguardStatusBarViewController$$ExternalSyntheticLambda0);
        this.mSecureSettings.registerContentObserverForUserSync("status_bar_show_vibrate_icon", false, (ContentObserver) this.mVolumeSettingObserver, -1);
        updateUserSwitcher();
        ((KeyguardStatusBarView) this.mView).onThemeChanged(this.mTintedIconManager);
        View view = this.mView;
        SafeFlow safeFlow = this.mDreamViewModel.statusBarAlpha;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda1 keyguardStatusBarViewController$$ExternalSyntheticLambda1 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda1(0);
        keyguardStatusBarViewController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view, safeFlow, keyguardStatusBarViewController$$ExternalSyntheticLambda1, coroutineDispatcher);
        View view2 = this.mView;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = this.mOccludedToLockscreenTransitionViewModel.statusBarAlpha;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda1 keyguardStatusBarViewController$$ExternalSyntheticLambda12 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda1(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view2, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, keyguardStatusBarViewController$$ExternalSyntheticLambda12, coroutineDispatcher);
        View view3 = this.mView;
        ReadonlyStateFlow readonlyStateFlow = this.mKeyguardInteractor.primaryBouncerShowing;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda1 keyguardStatusBarViewController$$ExternalSyntheticLambda13 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda1(2);
        keyguardStatusBarViewController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(view3, readonlyStateFlow, keyguardStatusBarViewController$$ExternalSyntheticLambda13);
        ComposeView composeView = new ComposeView(this.mContext);
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass28 anonymousClass28 = this.mBatteryViewModel;
        ReadonlyStateFlow readonlyStateFlow2 = new ReadonlyStateFlow(((KeyguardStatusBarView) this.mView).mDarkChange);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$1 = new DarkIconInteractor$darkState$$inlined$map$1(1);
        darkIconInteractor$darkState$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(darkIconInteractor$darkState$$inlined$map$1);
        DarkIconInteractor$darkState$$inlined$map$1 darkIconInteractor$darkState$$inlined$map$12 = new DarkIconInteractor$darkState$$inlined$map$1(2);
        darkIconInteractor$darkState$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        UnifiedBatteryViewBinder.bind(composeView, anonymousClass28, FlowKt.distinctUntilChanged(FlowKt.buffer$default(darkIconInteractor$darkState$$inlined$map$12, -1, 2)));
        this.mSystemIconsContainer.addView(composeView, -1);
        SystemStatusIconsLayoutHelper.configurePaddingForNewStatusBarIcons((AlphaOptimizedLinearLayout) this.mSystemIconsContainer.findViewById(R.id.statusIcons));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mSystemIconsContainer.setOnHoverListener(null);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
        this.mAnimationScheduler.removeCallback(this.mAnimationCallback);
        this.mUserInfoController.removeCallback(this.mOnUserInfoChangedListener);
        this.mStatusBarStateController.removeCallback((StatusBarStateController.StateListener) this.mStatusBarStateListener);
        this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
        DisableStateTracker disableStateTracker = this.mDisableStateTracker;
        CommandQueue commandQueue = this.mCommandQueue;
        disableStateTracker.displayId = null;
        commandQueue.removeCallback((CommandQueue.Callbacks) disableStateTracker);
        this.mSecureSettings.unregisterContentObserverSync(this.mVolumeSettingObserver);
        TintedIconManager tintedIconManager = this.mTintedIconManager;
        if (tintedIconManager != null) {
            StatusBarIconControllerImpl statusBarIconControllerImpl = (StatusBarIconControllerImpl) this.mStatusBarIconController;
            statusBarIconControllerImpl.getClass();
            tintedIconManager.destroy();
            statusBarIconControllerImpl.mIconGroups.remove(tintedIconManager);
        }
    }

    public void updateBlockedIcons() {
        Resources resources = this.mView.getResources();
        SecureSettings secureSettings = this.mSecureSettings;
        List list = ArraysKt.toList(resources.getStringArray(R.array.config_collapsed_statusbar_icon_blocklist));
        String string = resources.getString(android.R.string.time_picker_decrement_minute_button);
        int i = 0;
        boolean z = secureSettings.getIntForUser(0, "status_bar_show_vibrate_icon", -2) == 0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((String) obj).equals(string) || z) {
                arrayList.add(obj);
            }
        }
        synchronized (this.mLock) {
            this.mBlockedIcons.clear();
            this.mBlockedIcons.addAll(arrayList);
        }
        Executor executor = this.mMainExecutor;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda11 keyguardStatusBarViewController$$ExternalSyntheticLambda11 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda11(i);
        keyguardStatusBarViewController$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda11);
    }

    public void updateCommunalAlphaTransition(float f) {
        if (!this.mCommunalShowing) {
            f = -1.0f;
        }
        this.mExplicitAlphaByCommunal = f;
        updateViewState();
    }

    public void updateCommunalShowing(boolean z) {
        this.mCommunalShowing = z;
        if (!z) {
            this.mExplicitAlphaByCommunal = -1.0f;
            updateViewState();
        }
        updateViewState();
    }

    public void updateForHeadsUp(boolean z) {
        AnimatableProperty.AnonymousClass6 anonymousClass6 = this.mHeadsUpShowingAmountAnimation;
        if (this.mStatusBarState == 1) {
            this.mShadeViewStateProvider.shouldHeadsUpBeVisible();
        }
        if (this.mShowingKeyguardHeadsUp) {
            this.mShowingKeyguardHeadsUp = false;
            if (this.mStatusBarState == 1) {
                PropertyAnimator.setProperty((KeyguardStatusBarView) this.mView, anonymousClass6, 0.0f, KEYGUARD_HUN_PROPERTIES, z);
                return;
            }
            KeyguardStatusBarView keyguardStatusBarView = (KeyguardStatusBarView) this.mView;
            android.animation.ValueAnimator valueAnimator = (android.animation.ValueAnimator) keyguardStatusBarView.getTag(anonymousClass6.val$animatorTag);
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            anonymousClass6.val$property.set(keyguardStatusBarView, Float.valueOf(0.0f));
        }
    }

    public final void updateUserSwitcher() {
        Executor executor = this.mBackgroundExecutor;
        KeyguardStatusBarViewController$$ExternalSyntheticLambda11 keyguardStatusBarViewController$$ExternalSyntheticLambda11 = new KeyguardStatusBarViewController$$ExternalSyntheticLambda11(1);
        keyguardStatusBarViewController$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardStatusBarViewController$$ExternalSyntheticLambda11);
    }

    public final void updateViewState() {
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor;
        float panelViewExpandedHeight;
        int height;
        DisableStateTracker disableStateTracker = this.mDisableStateTracker;
        ShadeViewStateProvider shadeViewStateProvider = this.mShadeViewStateProvider;
        boolean z = true;
        if (this.mStatusBarState == 1) {
            float fMin = 1.0f - Math.min(1.0f, shadeViewStateProvider.getLockscreenShadeDragProgress() * 2.0f);
            float fMin2 = this.mExplicitAlphaByCommunal;
            if (fMin2 == -1.0f) {
                fMin2 = this.mExplicitAlpha;
                if (fMin2 == -1.0f) {
                    if (this.mStatusBarState == 1) {
                        panelViewExpandedHeight = shadeViewStateProvider.getPanelViewExpandedHeight();
                        height = ((KeyguardStatusBarView) this.mView).getHeight() + this.mNotificationsHeaderCollideDistance;
                    } else {
                        panelViewExpandedHeight = shadeViewStateProvider.getPanelViewExpandedHeight();
                        height = ((KeyguardStatusBarView) this.mView).getHeight();
                    }
                    fMin2 = (1.0f - this.mKeyguardHeadsUpShowingAmount) * Math.min((float) Math.pow(MathUtils.saturate(panelViewExpandedHeight / height), 0.75d), fMin) * this.mKeyguardStatusBarAnimateAlpha;
                }
            }
            if (this.mSystemEventAnimator.isAnimationRunning) {
                fMin2 = Math.min(fMin2, this.mSystemEventAnimatorAlpha);
            } else {
                ((KeyguardStatusBarView) this.mView).setTranslationX(0.0f);
            }
            if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mPrimaryBouncerShowing) {
                fMin2 = 0.0f;
            }
            if ((!this.mFirstBypassAttempt || (systemUIDeviceEntryFaceAuthInteractor = this.mKeyguardUpdateMonitor.mFaceAuthInteractor) == null || !systemUIDeviceEntryFaceAuthInteractor.canFaceAuthRun()) && !this.mDelayShowingKeyguardStatusBar) {
                z = false;
            }
            int i = disableStateTracker.isDisabled ? 4 : (fMin2 == 0.0f || this.mDozing || z || disableStateTracker.isDisabled) ? 4 : 0;
            ((KeyguardStatusBarView) this.mView).setAlpha(fMin2);
            ((KeyguardStatusBarView) this.mView).setVisibility(i);
        }
    }
}
