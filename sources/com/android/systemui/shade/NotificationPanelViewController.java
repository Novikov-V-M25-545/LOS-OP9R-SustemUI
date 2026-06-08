package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.WallpaperManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.PowerManager;
import android.os.Trace;
import android.provider.Settings;
import android.util.Log;
import android.util.MathUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.window.DesktopExperienceFlags;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.app.tracing.TrackGroupUtils;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.ActiveUnlockConfig;
import com.android.keyguard.ClockEventController;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.deviceentry.ui.view.UdfpsAccessibilityOverlayOverlappingTouchHandlingView;
import com.android.systemui.doze.DozeLog;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.domain.interactor.KeyguardClockInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1;
import com.android.systemui.keyguard.ui.binder.KeyguardTouchViewBinder;
import com.android.systemui.keyguard.ui.transitions.BlurConfig;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.KeyguardMediaController;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.model.StateChange;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.settings.brightness.data.repository.BrightnessMirrorShowingRepository;
import com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor;
import com.android.systemui.shade.NPVCDownEventState;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.ShadeControllerImpl;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.KeyguardIndicationController;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.QsFrameTranslateImpl;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.notification.AnimatableProperty;
import com.android.systemui.statusbar.notification.ConversationNotificationManager;
import com.android.systemui.statusbar.notification.ConversationNotificationManager$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.ConversationNotificationManager$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.ConversationNotificationManager$onNotificationPanelExpandStateChanged$1;
import com.android.systemui.statusbar.notification.DynamicPrivacyController;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator;
import com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator$setStackScroller$1;
import com.android.systemui.statusbar.notification.PropertyAnimator;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGutsManager;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.domain.interactor.SharedNotificationContainerInteractor;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda24;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardClockPositionAlgorithm;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.systemui.statusbar.phone.LockscreenGestureLogger;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.TapAgainViewController;
import com.android.systemui.statusbar.phone.UnlockedScreenOffAnimationController;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.BrightnessMirrorController$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.Utils;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FlingAnimationUtils;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import javax.inject.Provider;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.FilteringSequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationPanelViewController implements ShadeSurface, Dumpable, BrightnessMirrorShowingInteractor {
    public final ShadeAccessibilityDelegate mAccessibilityDelegate;
    public final AccessibilityManager mAccessibilityManager;
    public final ActiveNotificationsInteractor mActiveNotificationsInteractor;
    public final ActivityStarter mActivityStarter;
    public boolean mAllowExpandForSmallExpansion;
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final AmbientState mAmbientState;
    public boolean mAnimateAfterExpanding;
    public boolean mAnimateNextPositionUpdate;
    public boolean mAnimatingOnDown;
    public int mBarState;
    public boolean mBlockingExpansionForCurrentTouch;
    public final BlurConfig mBlurConfig;
    public RenderEffect mBlurRenderEffect;
    public boolean mBouncerShowing;
    public final BrightnessMirrorShowingRepository mBrightnessMirrorShowingRepository;
    public CentralSurfacesImpl mCentralSurfaces;
    KeyguardClockPositionAlgorithm mClockPositionAlgorithm;
    public final KeyguardClockPositionAlgorithm.Result mClockPositionResult;
    public boolean mCollapsedAndHeadsUpOnDown;
    public boolean mCollapsedOnDown;
    public final CommandQueue mCommandQueue;
    public final ConfigurationController mConfigurationController;
    public final ConfigurationListener mConfigurationListener;
    public final ContentResolver mContentResolver;
    public final ConversationNotificationManager mConversationNotificationManager;
    public int mCurrentPanelState;
    public final NotificationShadeDepthController mDepthController;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public final int mDisplayId;
    public int mDisplayLeftInset;
    public int mDisplayRightInset;
    public int mDisplayTopInset;
    public final GestureDetector mDoubleTapGesture;
    public boolean mDoubleTapToSleepEnabled;
    public final AnonymousClass4 mDoubleTapToSleepObserver;
    public long mDownTime;
    public float mDownX;
    public float mDownY;
    public final DozeLog mDozeLog;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public boolean mDozingOnDown;
    public final DreamingToLockscreenTransitionViewModel mDreamingToLockscreenTransitionViewModel;
    public boolean mExpandLatencyTracking;
    public float mExpandedFraction;
    public float mExpandedHeight;
    public boolean mExpanding;
    public boolean mExpandingFromHeadsUp;
    public float mExpansionDragDownAmountPx;
    public boolean mExpectingSynthesizedDown;
    public final FalsingCollector mFalsingCollector;
    public final FalsingManager mFalsingManager;
    public final NotificationPanelViewController$$ExternalSyntheticLambda10 mFalsingTapListener;
    public int mFixedDuration;
    public FlingAnimationUtils mFlingAnimationUtils;
    public final Provider mFlingAnimationUtilsBuilder;
    public final FlingAnimationUtils mFlingAnimationUtilsClosing;
    public final FlingAnimationUtils mFlingAnimationUtilsDismissing;
    public final NotificationPanelViewController$$ExternalSyntheticLambda27 mFlingCollapseRunnable;
    public final FragmentService mFragmentService;
    public boolean mGestureWaitForTouchSlop;
    public final NotificationGutsManager mGutsManager;
    public boolean mHandlingPointerUp;
    public boolean mHasLayoutedSinceDown;
    public boolean mHasVibratedOnOpen;
    public boolean mHeadsUpAnimatingAway;
    public HeadsUpAppearanceController mHeadsUpAppearanceController;
    public final NotificationPanelViewController$$ExternalSyntheticLambda27 mHeadsUpExistenceChangedRunnable;
    public int mHeadsUpInset;
    public HeadsUpManager mHeadsUpManager;
    public boolean mHeadsUpPinnedMode;
    public int mHeadsUpStartHeight;
    public HeadsUpTouchHelper mHeadsUpTouchHelper;
    public ValueAnimator mHeightAnimator;
    public CentralSurfacesImpl$$ExternalSyntheticLambda24 mHideExpandedRunnable;
    public float mHintDistance;
    public boolean mIgnoreXTouchSlop;
    public float mInitialExpandX;
    public float mInitialExpandY;
    public float mInitialOffsetOnTouch;
    public boolean mInitialTouchFromKeyguard;
    public boolean mInstantExpanding;
    public float mInterpolatedDarkAmount;
    public final StateFlowImpl mIsBrightnessMirrorShowing;
    public boolean mIsExpandingOrCollapsing;
    public boolean mIsFlinging;
    public boolean mIsFullWidth;
    public boolean mIsGestureNavigation;
    public boolean mIsPanelCollapseOnQQS;
    public boolean mIsSpringBackAnimation;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardClockInteractor mKeyguardClockInteractor;
    public final KeyguardIndicationController mKeyguardIndicationController;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardMediaController mKeyguardMediaController;
    public final KeyguardStateControllerImpl mKeyguardStateController;
    public final DaggerReferenceGlobalRootComponent.KeyguardStatusBarViewComponentFactory mKeyguardStatusBarViewComponentFactory;
    public KeyguardStatusBarViewController mKeyguardStatusBarViewController;
    public final KeyguardTransitionInteractor mKeyguardTransitionInteractor;
    public final Optional mKeyguardUnfoldTransition;
    public final NPVCDownEventState.Buffer mLastDownEvents;
    public boolean mLastEventSynthesizedDown;
    public float mLastGesturedOverExpansion;
    public final LatencyTracker mLatencyTracker;
    public float mLinearDarkAmount;
    public boolean mListenForHeadsUp;
    public final LockscreenGestureLogger mLockscreenGestureLogger;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public final MSDLPlayer mMSDLPlayer;
    public final CoroutineDispatcher mMainDispatcher;
    public int mMaxOverscrollAmountForPulse;
    public final NotificationPanelViewController$$ExternalSyntheticLambda27 mMaybeHideExpandedRunnable;
    public final MediaDataManager mMediaDataManager;
    public final MediaHierarchyManager mMediaHierarchyManager;
    public final MetricsLogger mMetricsLogger;
    public float mMinFraction;
    public boolean mMotionAborted;
    public int mNavigationBarBottomHeight;
    public final NavigationBarControllerImpl mNavigationBarController;
    public float mNextCollapseSpeedUpFactor;
    public NotificationsQuickSettingsContainer mNotificationContainerParent;
    public final NotificationListContainer mNotificationListContainer;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public final boolean mNotificationsDragEnabled;
    public final NotificationsQSContainerController mNotificationsQSContainerController;
    public int mOldLayoutDirection;
    public final NotificationPanelViewController$$ExternalSyntheticLambda0 mOnEmptySpaceClickListener;
    public final ShadeHeadsUpChangedListener mOnHeadsUpChangedListener;
    public ShadeControllerImpl.AnonymousClass2 mOpenCloseListener;
    public float mOverExpansion;
    public float mOverStretchAmount;
    public int mPanelAlpha;
    public final AnimatableProperty.AnonymousClass6 mPanelAlphaAnimator;
    public BrightnessMirrorController$$ExternalSyntheticLambda0 mPanelAlphaEndAction;
    public final AnimationProperties mPanelAlphaInPropertiesAnimator;
    public final AnimationProperties mPanelAlphaOutPropertiesAnimator;
    public boolean mPanelClosedOnDown;
    public float mPanelFlingOvershootAmount;
    public boolean mPanelUpdateWhenAnimatorEnds;
    public final PowerInteractor mPowerInteractor;
    public final PowerManager mPowerManager;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public boolean mPulsing;
    public final QuickSettingsControllerImpl mQsController;
    public final Resources mResources;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final ScrimController mScrimController;
    public final ShadeAnimationInteractor mShadeAnimationInteractor;
    public final Lazy mShadeDisplaysRepository;
    public final ShadeExpansionStateManager mShadeExpansionStateManager;
    public final ShadeFoldAnimatorImpl mShadeFoldAnimator;
    public final ShadeHeaderController mShadeHeaderController;
    public final AnonymousClass11 mShadeHeadsUpTracker;
    public final ShadeLogger mShadeLog;
    public final ShadeRepository mShadeRepository;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public final AnonymousClass11 mShadeViewStateProvider;
    public final SharedNotificationContainerInteractor mSharedNotificationContainerInteractor;
    public boolean mShowIconsWhenExpanded;
    public float mSlopMultiplier;
    public boolean mSplitShadeEnabled;
    public int mSplitShadeFullTransitionDistance;
    public int mSplitShadeScrimTransitionDistance;
    public final SplitShadeStateControllerImpl mSplitShadeStateController;
    public int mStackScrollerMeasuringPass;
    public int mStatusBarHeaderHeightKeyguard;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public long mStatusBarLongPressDowntime;
    public int mStatusBarMinHeight;
    public final IStatusBarService mStatusBarService;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public final StatusBarStateListener mStatusBarStateListener;
    public final SysUIStateDisplaysInteractor mSysUIStateDisplaysInteractor;
    public final SysUiState mSysUiState;
    public final SystemClock mSystemClock;
    public final TapAgainViewController mTapAgainViewController;
    Set mTestSetOfAnimatorsUsed;
    public boolean mTouchAboveFalsingThreshold;
    public boolean mTouchDisabled;
    public final TouchHandler mTouchHandler;
    public int mTouchSlop;
    public boolean mTouchSlopExceeded;
    public boolean mTouchSlopExceededBeforeDown;
    public boolean mTouchStartedInEmptyArea;
    public ExpandableNotificationRow mTrackedHeadsUpNotification;
    public final ArrayList mTrackingHeadsUpListeners;
    public int mTrackingPointer;
    public ShadeControllerImpl$$ExternalSyntheticLambda4 mTrackingStartedListener;
    public final UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public boolean mUpdateFlingOnLayout;
    public float mUpdateFlingVelocity;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    public boolean mUpwardsWhenThresholdReached;
    public boolean mUseExternalTouch;
    public final VelocityTracker mVelocityTracker;
    public final boolean mVibrateOnOpening;
    public final NotificationPanelView mView;
    public String mViewName;
    public final NotificationWakeUpCoordinator mWakeUpCoordinator;
    public final WindowRootViewBlurInteractor mWindowRootViewBlurInteractor;
    public static final boolean DEBUG_LOGCAT = Log.isLoggable("NotificationPanelView", 3);
    public static final int PANEL_ALPHA_OUT_DURATION = 120;
    public static final int PANEL_ALPHA_IN_DURATION = 140;
    public static final Rect M_DUMMY_DIRTY_RECT = new Rect(0, 0, 1, 1);
    public static final Rect EMPTY_RECT = new Rect();
    public static final boolean DISABLE_LONG_PRESS_EXPAND = Build.HARDWARE.equals("cutf_cvm");

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardFadingAwayChanged() {
            this.this$0.updateExpandedHeightToMaxHeight();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends ContentObserver {
        public AnonymousClass4(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            NotificationPanelViewController notificationPanelViewController = NotificationPanelViewController.this;
            ContentResolver contentResolver = notificationPanelViewController.mContentResolver;
            boolean z2 = notificationPanelViewController.mResources.getBoolean(1057161226);
            Uri uri = LineageSettings.System.CONTENT_URI;
            notificationPanelViewController.mDoubleTapToSleepEnabled = LineageSettings.System.getIntForUser(contentResolver, "double_tap_sleep_gesture", z2 ? 1 : 0, contentResolver.getUserId()) != 0;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 {
        public /* synthetic */ NotificationPanelViewController this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements NotificationWakeUpCoordinator.WakeUpListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.notification.NotificationWakeUpCoordinator.WakeUpListener
        public final void onFullyHiddenChanged(boolean z) {
            this.this$0.mKeyguardStatusBarViewController.updateForHeadsUp(true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 implements ViewTreeObserver.OnGlobalLayoutListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (!notificationPanelViewController.mInstantExpanding) {
                notificationPanelViewController.mView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                return;
            }
            if (((NotificationShadeWindowControllerImpl) notificationPanelViewController.mNotificationShadeWindowController).mWindowRootView.isVisibleToUser()) {
                this.this$0.mView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                if (notificationPanelViewController2.mAnimateAfterExpanding) {
                    notificationPanelViewController2.notifyExpandingStarted();
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    notificationPanelViewController3.mQsController.beginJankMonitoring(notificationPanelViewController3.isFullyCollapsed());
                    this.this$0.fling(0.0f, 1.0f, true, false);
                } else {
                    notificationPanelViewController2.setExpandedFraction(1.0f);
                }
                this.this$0.mInstantExpanding = false;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ConfigurationListener implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            if (ShadeWindowGoesAround.FLAG.isTrue()) {
                this.this$0.updateResources();
            }
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.debugLog("onDensityOrFontScaleChanged", new Object[0]);
            notificationPanelViewController.reInflateViews();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.debugLog("onThemeChanged", new Object[0]);
            notificationPanelViewController.reInflateViews();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShadeAccessibilityDelegate extends View.AccessibilityDelegate {
        public ShadeAccessibilityDelegate() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD.getId() && i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP.getId()) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            NotificationPanelViewController.this.mStatusBarKeyguardViewManager.showPrimaryBouncer("NotificationPanelViewController#performAccessibilityAction", true);
            return true;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShadeFoldAnimatorImpl implements ShadeFoldAnimator {
        public /* synthetic */ NotificationPanelViewController this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShadeHeadsUpChangedListener implements OnHeadsUpChangedListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinned(NotificationEntry notificationEntry) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (notificationPanelViewController.isKeyguardShowing$1()) {
                return;
            }
            notificationPanelViewController.mNotificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, true);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationPanelViewController.mNotificationStackScrollLayoutController;
            NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = notificationPanelViewController.mHeadsUpExistenceChangedRunnable;
            if (z) {
                notificationPanelViewController$$ExternalSyntheticLambda27.run();
            } else {
                notificationPanelViewController.mHeadsUpAnimatingAway = true;
                notificationStackScrollLayoutController.mView.setHeadsUpAnimatingAway(true);
                notificationPanelViewController.updateVisibility$3();
                notificationStackScrollLayoutController.mView.mAnimationFinishedRunnables.add(notificationPanelViewController$$ExternalSyntheticLambda27);
            }
            notificationPanelViewController.updateGestureExclusionRect();
            notificationPanelViewController.mHeadsUpPinnedMode = z;
            notificationPanelViewController.updateVisibility$3();
            notificationPanelViewController.mKeyguardStatusBarViewController.updateForHeadsUp(true);
        }

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
            ExpandableNotificationRow expandableNotificationRow;
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            if (!notificationPanelViewController.isFullyCollapsed() || (expandableNotificationRow = notificationEntry.row) == null || !expandableNotificationRow.mIsHeadsUp || notificationPanelViewController.isKeyguardShowing$1()) {
                return;
            }
            notificationPanelViewController.mNotificationStackScrollLayoutController.generateHeadsUpAnimation(notificationEntry, false);
            ExpandableNotificationRow expandableNotificationRow2 = notificationEntry.row;
            if (expandableNotificationRow2 != null) {
                expandableNotificationRow2.markHeadsUpSeen();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShadeLayoutChangeListener implements View.OnLayoutChangeListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            DejankUtils.startDetectingBlockingIpcs("NVP#onLayout");
            this.this$0.updateExpandedHeightToMaxHeight();
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            int i9 = 1;
            notificationPanelViewController.mHasLayoutedSinceDown = true;
            int i10 = 0;
            if (notificationPanelViewController.mUpdateFlingOnLayout) {
                notificationPanelViewController.cancelHeightAnimator();
                notificationPanelViewController.mView.removeCallbacks(notificationPanelViewController.mFlingCollapseRunnable);
                NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                notificationPanelViewController2.fling(notificationPanelViewController2.mUpdateFlingVelocity, 1.0f, true, false);
                this.this$0.mUpdateFlingOnLayout = false;
            }
            NotificationPanelViewController notificationPanelViewController3 = this.this$0;
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = notificationPanelViewController3.mNotificationStackScrollLayoutController;
            boolean z = ((float) notificationStackScrollLayoutController.mView.getWidth()) == ((float) this.this$0.mView.getWidth());
            notificationPanelViewController3.mIsFullWidth = z;
            notificationPanelViewController3.mScrimController.getClass();
            notificationStackScrollLayoutController.mView.mAmbientState.mIsSmallScreen = z;
            QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController3.mQsController;
            quickSettingsControllerImpl.mIsFullWidth = z;
            QS qs = quickSettingsControllerImpl.mQs;
            if (qs != null) {
                qs.setIsNotificationPanelFullWidth(z);
            }
            int iUpdateHeightsOnShadeLayoutChange = this.this$0.mQsController.updateHeightsOnShadeLayoutChange();
            this.this$0.positionClockAndNotifications(false);
            QuickSettingsControllerImpl quickSettingsControllerImpl2 = this.this$0.mQsController;
            if (quickSettingsControllerImpl2.getExpanded() && quickSettingsControllerImpl2.mFullyExpanded) {
                quickSettingsControllerImpl2.mExpansionHeight = quickSettingsControllerImpl2.mMaxExpansionHeight;
                NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = quickSettingsControllerImpl2.mExpansionHeightSetToMaxListener;
                if (notificationPanelViewController$$ExternalSyntheticLambda0 != null) {
                    NotificationPanelViewController notificationPanelViewController4 = notificationPanelViewController$$ExternalSyntheticLambda0.f$0;
                    notificationPanelViewController4.requestScrollerTopPaddingUpdate();
                    notificationPanelViewController4.updateExpandedHeightToMaxHeight();
                }
                int i11 = quickSettingsControllerImpl2.mMaxExpansionHeight;
                if (i11 != iUpdateHeightsOnShadeLayoutChange) {
                    ValueAnimator valueAnimator = quickSettingsControllerImpl2.mSizeChangeAnimator;
                    if (valueAnimator != null) {
                        iUpdateHeightsOnShadeLayoutChange = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        quickSettingsControllerImpl2.mSizeChangeAnimator.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iUpdateHeightsOnShadeLayoutChange, i11);
                    quickSettingsControllerImpl2.mSizeChangeAnimator = valueAnimatorOfInt;
                    valueAnimatorOfInt.setDuration(300L);
                    quickSettingsControllerImpl2.mSizeChangeAnimator.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
                    ValueAnimator valueAnimator2 = quickSettingsControllerImpl2.mSizeChangeAnimator;
                    QuickSettingsControllerImpl$$ExternalSyntheticLambda5 quickSettingsControllerImpl$$ExternalSyntheticLambda5 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda5(i9);
                    quickSettingsControllerImpl$$ExternalSyntheticLambda5.f$0 = quickSettingsControllerImpl2;
                    VarHandle.storeStoreFence();
                    valueAnimator2.addUpdateListener(quickSettingsControllerImpl$$ExternalSyntheticLambda5);
                    quickSettingsControllerImpl2.mSizeChangeAnimator.addListener(new QuickSettingsControllerImpl.AnonymousClass3(quickSettingsControllerImpl2, i10));
                    quickSettingsControllerImpl2.mSizeChangeAnimator.start();
                }
            } else if (quickSettingsControllerImpl2.getExpanded() || quickSettingsControllerImpl2.mExpansionAnimator != null) {
                quickSettingsControllerImpl2.mShadeLog.v("onLayoutChange: qs expansion not set");
            } else {
                quickSettingsControllerImpl2.setExpansionHeight(quickSettingsControllerImpl2.mMinExpansionHeight + quickSettingsControllerImpl2.mLastOverscroll);
            }
            NotificationPanelViewController notificationPanelViewController5 = this.this$0;
            notificationPanelViewController5.updateExpandedHeight(notificationPanelViewController5.mExpandedHeight);
            NotificationPanelViewController notificationPanelViewController6 = this.this$0;
            if (notificationPanelViewController6.mBarState == 1) {
                notificationPanelViewController6.mKeyguardStatusBarViewController.updateViewState();
            }
            notificationPanelViewController6.mQsController.updateExpansion();
            QuickSettingsControllerImpl quickSettingsControllerImpl3 = this.this$0.mQsController;
            if (quickSettingsControllerImpl3.mSizeChangeAnimator != null && quickSettingsControllerImpl3.isQsFragmentCreated()) {
                QS qs2 = quickSettingsControllerImpl3.mQs;
                qs2.setHeightOverride(qs2.getDesiredHeight());
            }
            this.this$0.updateMaxHeadsUpTranslation();
            this.this$0.updateGestureExclusionRect();
            DejankUtils.stopDetectingBlockingIpcs("NVP#onLayout");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StatusBarStateListener implements StatusBarStateController.StateListener {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onDozeAmountChanged(float f, float f2) {
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            notificationPanelViewController.mInterpolatedDarkAmount = f2;
            notificationPanelViewController.mLinearDarkAmount = f;
            notificationPanelViewController.positionClockAndNotifications(false);
        }

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            onStateChanged(i, false);
        }

        public final void onStateChanged(int i, boolean z) {
            QS qs;
            long j;
            long j2;
            NotificationPanelViewController notificationPanelViewController = this.this$0;
            QuickSettingsControllerImpl quickSettingsControllerImpl = notificationPanelViewController.mQsController;
            StatusBarStateControllerImpl statusBarStateControllerImpl = notificationPanelViewController.mStatusBarStateController;
            boolean z2 = statusBarStateControllerImpl.mState == 0 && statusBarStateControllerImpl.mLeaveOpenOnKeyguardHide;
            int i2 = notificationPanelViewController.mBarState;
            boolean z3 = i == 1;
            notificationPanelViewController.mBarState = i;
            quickSettingsControllerImpl.mBarState = i;
            boolean z4 = i == 1 && (i2 == 0 || i2 == 2);
            if (notificationPanelViewController.mSplitShadeEnabled && z4) {
                quickSettingsControllerImpl.closeQs();
            }
            if (i2 == 1 && (z2 || i == 2)) {
                KeyguardStateControllerImpl keyguardStateControllerImpl = notificationPanelViewController.mKeyguardStateController;
                if (keyguardStateControllerImpl.mKeyguardFadingAway) {
                    j = keyguardStateControllerImpl.mKeyguardFadingAwayDelay;
                    keyguardStateControllerImpl.getClass();
                    j2 = keyguardStateControllerImpl.mKeyguardFadingAwayDuration / 2;
                } else {
                    j = 0;
                    j2 = 360;
                }
                KeyguardStatusBarViewController keyguardStatusBarViewController = notificationPanelViewController.mKeyguardStatusBarViewController;
                keyguardStatusBarViewController.mLogger.buffer.log("KeyguardStatusBarViewController", LogLevel.DEBUG, "animating status bar out", null);
                androidx.core.animation.ValueAnimator valueAnimatorOfFloat = androidx.core.animation.ValueAnimator.ofFloat(((KeyguardStatusBarView) keyguardStatusBarViewController.mView).getAlpha(), 0.0f);
                valueAnimatorOfFloat.addUpdateListener(keyguardStatusBarViewController.mAnimatorUpdateListener);
                valueAnimatorOfFloat.setStartDelay(j);
                valueAnimatorOfFloat.setDuration(j2);
                valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.LINEAR_OUT_SLOW_IN);
                KeyguardStatusBarViewController.AnonymousClass7 anonymousClass7 = new KeyguardStatusBarViewController.AnonymousClass7();
                anonymousClass7.this$0 = keyguardStatusBarViewController;
                VarHandle.storeStoreFence();
                valueAnimatorOfFloat.addListener(anonymousClass7);
                valueAnimatorOfFloat.start(false);
                quickSettingsControllerImpl.updateMinHeight();
            } else if (i2 == 2 && i == 1) {
                notificationPanelViewController.mKeyguardStatusBarViewController.animateKeyguardStatusBarIn();
                NotificationStackScrollLayout notificationStackScrollLayout = notificationPanelViewController.mNotificationStackScrollLayoutController.mView;
                notificationStackScrollLayout.mScroller.delegate.abortAnimation();
                notificationStackScrollLayout.setOwnScrollY(0);
            } else {
                if (i2 != 0 || i != 1 || !notificationPanelViewController.mScreenOffAnimationController.isKeyguardShowDelayed() || z) {
                    ShadeLogger shadeLogger = notificationPanelViewController.mShadeLog;
                    boolean z5 = notificationPanelViewController.mDozing && notificationPanelViewController.mDozeParameters.getAlwaysOn();
                    LogBuffer logBuffer = shadeLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(3), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.bool1 = z3;
                    logMessageImpl.bool2 = z5;
                    logMessageImpl.bool3 = z;
                    logMessageImpl.int1 = i2;
                    logMessageImpl.int2 = i;
                    logBuffer.commit(logMessageObtain);
                    KeyguardStatusBarViewController keyguardStatusBarViewController2 = notificationPanelViewController.mKeyguardStatusBarViewController;
                    int i3 = keyguardStatusBarViewController2.mDisableStateTracker.isDisabled ? 4 : z3 ? 0 : 4;
                    ((KeyguardStatusBarView) keyguardStatusBarViewController2.mView).setAlpha(1.0f);
                    ((KeyguardStatusBarView) keyguardStatusBarViewController2.mView).setVisibility(i3);
                }
                if (z3 && i2 != notificationPanelViewController.mBarState && (qs = quickSettingsControllerImpl.mQs) != null) {
                    qs.hideImmediately();
                }
            }
            notificationPanelViewController.mKeyguardStatusBarViewController.updateForHeadsUp(true);
            if (z3) {
                StateFlowImpl stateFlowImpl = notificationPanelViewController.mKeyguardInteractor.repository._animateBottomAreaDozingTransitions;
                Boolean bool = Boolean.FALSE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
            }
            quickSettingsControllerImpl.updateQsState$1();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TouchHandler implements View.OnTouchListener, Gefingerpoken {
        public long mLastTouchDownTime;
        public /* synthetic */ NotificationPanelViewController this$0;

        /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onInterceptTouchEvent(android.view.MotionEvent r21) {
            /*
                Method dump skipped, instruction units count: 1111
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.TouchHandler.onInterceptTouchEvent(android.view.MotionEvent):boolean");
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return onTouchEvent(motionEvent);
        }

        /* JADX WARN: Removed duplicated region for block: B:185:0x036d  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x043d  */
        /* JADX WARN: Removed duplicated region for block: B:258:0x04a2  */
        /* JADX WARN: Removed duplicated region for block: B:357:0x0635  */
        /* JADX WARN: Removed duplicated region for block: B:453:0x07f1  */
        @Override // com.android.systemui.Gefingerpoken
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onTouchEvent(android.view.MotionEvent r27) {
            /*
                Method dump skipped, instruction units count: 2390
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.TouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
        }
    }

    /* JADX INFO: renamed from: -$$Nest$maddMovement, reason: not valid java name */
    public static void m2560$$Nest$maddMovement(NotificationPanelViewController notificationPanelViewController, MotionEvent motionEvent) {
        float rawX = motionEvent.getRawX() - motionEvent.getX();
        float rawY = motionEvent.getRawY() - motionEvent.getY();
        motionEvent.offsetLocation(rawX, rawY);
        notificationPanelViewController.mVelocityTracker.addMovement(motionEvent);
        motionEvent.offsetLocation(-rawX, -rawY);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX INFO: renamed from: -$$Nest$mendMotionEvent, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2561$$Nest$mendMotionEvent(com.android.systemui.shade.NotificationPanelViewController r20, android.view.MotionEvent r21, float r22, float r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.m2561$$Nest$mendMotionEvent(com.android.systemui.shade.NotificationPanelViewController, android.view.MotionEvent, float, float, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /* JADX INFO: renamed from: -$$Nest$minitDownStates, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2562$$Nest$minitDownStates(com.android.systemui.shade.NotificationPanelViewController r11, android.view.MotionEvent r12) {
        /*
            com.android.systemui.shade.QuickSettingsControllerImpl r0 = r11.mQsController
            int r1 = r12.getActionMasked()
            r2 = 0
            if (r1 != 0) goto Lba
            boolean r1 = r11.mDozing
            r11.mDozingOnDown = r1
            float r1 = r12.getX()
            r11.mDownX = r1
            float r1 = r12.getY()
            r11.mDownY = r1
            boolean r1 = r11.isFullyCollapsed()
            r11.mCollapsedOnDown = r1
            r0.mCollapsedOnDown = r1
            float r3 = r11.mDownX
            float r4 = r11.mDownY
            r5 = 1
            if (r1 != 0) goto L65
            int r1 = r0.mBarState
            if (r1 == r5) goto L65
            boolean r1 = r0.getExpanded()
            if (r1 == 0) goto L33
            goto L65
        L33:
            com.android.systemui.plugins.qs.QS r1 = r0.mQs
            if (r1 != 0) goto L3e
            com.android.systemui.statusbar.phone.KeyguardStatusBarView r1 = r0.mKeyguardStatusBar
            int r1 = r1.getBottom()
            goto L42
        L3e:
            int r1 = r1.getHeaderBottom()
        L42:
            android.widget.FrameLayout r6 = r0.mQsFrame
            float r6 = r6.getX()
            int r6 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r6 < 0) goto L65
            android.widget.FrameLayout r6 = r0.mQsFrame
            float r6 = r6.getX()
            android.widget.FrameLayout r7 = r0.mQsFrame
            int r7 = r7.getWidth()
            float r7 = (float) r7
            float r6 = r6 + r7
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 > 0) goto L65
            float r1 = (float) r1
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 > 0) goto L65
            r1 = r5
            goto L66
        L65:
            r1 = r2
        L66:
            r11.mIsPanelCollapseOnQQS = r1
            boolean r1 = r11.mCollapsedOnDown
            if (r1 == 0) goto L75
            com.android.systemui.statusbar.notification.headsup.HeadsUpManager r1 = r11.mHeadsUpManager
            com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl r1 = (com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl) r1
            boolean r1 = r1.mHasPinnedNotification
            if (r1 == 0) goto L75
            r2 = r5
        L75:
            r11.mListenForHeadsUp = r2
            boolean r1 = r11.mExpectingSynthesizedDown
            r11.mAllowExpandForSmallExpansion = r1
            r11.mTouchSlopExceededBeforeDown = r1
            r11.mLastEventSynthesizedDown = r1
            com.android.systemui.shade.NPVCDownEventState$Buffer r1 = r11.mLastDownEvents
            long r2 = r12.getEventTime()
            float r12 = r11.mDownX
            float r4 = r11.mDownY
            boolean r5 = r0.mFullyExpanded
            r0.mTouchAboveFalsingThreshold = r5
            boolean r0 = r11.mDozingOnDown
            boolean r6 = r11.mCollapsedOnDown
            boolean r7 = r11.mIsPanelCollapseOnQQS
            boolean r8 = r11.mListenForHeadsUp
            boolean r9 = r11.mAllowExpandForSmallExpansion
            boolean r10 = r11.mTouchSlopExceededBeforeDown
            boolean r11 = r11.mLastEventSynthesizedDown
            com.android.systemui.common.buffer.RingBuffer r1 = r1.buffer
            java.lang.Object r1 = r1.advance()
            com.android.systemui.shade.NPVCDownEventState r1 = (com.android.systemui.shade.NPVCDownEventState) r1
            r1.timeStamp = r2
            r1.x = r12
            r1.y = r4
            r1.qsTouchAboveFalsingThreshold = r5
            r1.dozing = r0
            r1.collapsed = r6
            r1.canCollapseOnQQS = r7
            r1.listenForHeadsUp = r8
            r1.allowExpandForSmallExpansion = r9
            r1.touchSlopExceededBeforeDown = r10
            r1.lastEventSynthesized = r11
            return
        Lba:
            r11.mLastEventSynthesizedDown = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.m2562$$Nest$minitDownStates(com.android.systemui.shade.NotificationPanelViewController, android.view.MotionEvent):void");
    }

    /* JADX INFO: renamed from: -$$Nest$mstartExpandMotion, reason: not valid java name */
    public static void m2563$$Nest$mstartExpandMotion(NotificationPanelViewController notificationPanelViewController, float f, float f2, boolean z, float f3) {
        notificationPanelViewController.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
        if (!notificationPanelViewController.mHandlingPointerUp && !notificationPanelViewController.mStatusBarStateController.mIsDozing) {
            notificationPanelViewController.mQsController.beginJankMonitoring(notificationPanelViewController.isFullyCollapsed());
        }
        notificationPanelViewController.mInitialOffsetOnTouch = f3;
        if (!notificationPanelViewController.isTracking() || notificationPanelViewController.isFullyCollapsed()) {
            notificationPanelViewController.mInitialExpandY = f2;
            notificationPanelViewController.mInitialExpandX = f;
        } else {
            notificationPanelViewController.mShadeLog.d("not setting mInitialExpandY in startExpandMotion");
        }
        notificationPanelViewController.mInitialTouchFromKeyguard = notificationPanelViewController.mKeyguardStateController.mShowing;
        if (z) {
            notificationPanelViewController.mTouchSlopExceeded = true;
            notificationPanelViewController.setExpandedHeight(notificationPanelViewController.mInitialOffsetOnTouch);
            notificationPanelViewController.onTrackingStarted();
        }
    }

    public NotificationPanelViewController(NotificationPanelView notificationPanelView, Handler handler, NotificationWakeUpCoordinator notificationWakeUpCoordinator, PulseExpansionHandler pulseExpansionHandler, DynamicPrivacyController dynamicPrivacyController, KeyguardBypassController keyguardBypassController, FalsingManager falsingManager, FalsingCollector falsingCollector, KeyguardStateController keyguardStateController, StatusBarStateController statusBarStateController, NotificationShadeWindowController notificationShadeWindowController, DozeLog dozeLog, DozeParameters dozeParameters, CommandQueue commandQueue, VibratorHelper vibratorHelper, LatencyTracker latencyTracker, PowerManager powerManager, AccessibilityManager accessibilityManager, int i, KeyguardUpdateMonitor keyguardUpdateMonitor, MetricsLogger metricsLogger, ShadeLogger shadeLogger, ConfigurationController configurationController, dagger.internal.Provider provider, ShadeTouchableRegionManager shadeTouchableRegionManager, ConversationNotificationManager conversationNotificationManager, MediaHierarchyManager mediaHierarchyManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, NotificationGutsManager notificationGutsManager, NotificationsQSContainerController notificationsQSContainerController, NotificationStackScrollLayoutController notificationStackScrollLayoutController, DaggerReferenceGlobalRootComponent.KeyguardStatusBarViewComponentFactory keyguardStatusBarViewComponentFactory, LockscreenShadeTransitionController lockscreenShadeTransitionController, ScrimController scrimController, MediaDataManager mediaDataManager, NotificationShadeDepthController notificationShadeDepthController, AmbientState ambientState, KeyguardMediaController keyguardMediaController, TapAgainViewController tapAgainViewController, NavigationModeController navigationModeController, NavigationBarControllerImpl navigationBarControllerImpl, QuickSettingsControllerImpl quickSettingsControllerImpl, FragmentService fragmentService, IStatusBarService iStatusBarService, ContentResolver contentResolver, ShadeHeaderController shadeHeaderController, ScreenOffAnimationController screenOffAnimationController, LockscreenGestureLogger lockscreenGestureLogger, ShadeExpansionStateManager shadeExpansionStateManager, ShadeRepository shadeRepository, Optional optional, SysUiState sysUiState, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor, KeyguardUnlockAnimationController keyguardUnlockAnimationController, KeyguardIndicationController keyguardIndicationController, NotificationListContainer notificationListContainer, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, SystemClock systemClock, KeyguardClockInteractor keyguardClockInteractor, AlternateBouncerInteractor alternateBouncerInteractor, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, CoroutineDispatcher coroutineDispatcher, KeyguardTransitionInteractor keyguardTransitionInteractor, DumpManager dumpManager, KeyguardTouchHandlingViewModel.Factory factory, KeyguardInteractor keyguardInteractor, ActivityStarter activityStarter, SharedNotificationContainerInteractor sharedNotificationContainerInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, ShadeAnimationInteractor shadeAnimationInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, SplitShadeStateControllerImpl splitShadeStateControllerImpl, PowerInteractor powerInteractor, KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm, MSDLPlayer mSDLPlayer, BrightnessMirrorShowingRepository brightnessMirrorShowingRepository, BlurConfig blurConfig, Lazy lazy, WindowRootViewBlurInteractor windowRootViewBlurInteractor, Context context) {
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnEmptySpaceClickListener = notificationPanelViewController$$ExternalSyntheticLambda0;
        ShadeHeadsUpChangedListener shadeHeadsUpChangedListener = new ShadeHeadsUpChangedListener();
        shadeHeadsUpChangedListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnHeadsUpChangedListener = shadeHeadsUpChangedListener;
        ConfigurationListener configurationListener = new ConfigurationListener();
        configurationListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = configurationListener;
        StatusBarStateListener statusBarStateListener = new StatusBarStateListener();
        statusBarStateListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = statusBarStateListener;
        this.mVelocityTracker = VelocityTracker.obtain();
        NotificationPanelViewController$$ExternalSyntheticLambda10 notificationPanelViewController$$ExternalSyntheticLambda10 = new NotificationPanelViewController$$ExternalSyntheticLambda10();
        notificationPanelViewController$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFalsingTapListener = notificationPanelViewController$$ExternalSyntheticLambda10;
        this.mAccessibilityDelegate = new ShadeAccessibilityDelegate();
        TouchHandler touchHandler = new TouchHandler();
        touchHandler.this$0 = this;
        touchHandler.mLastTouchDownTime = -1L;
        VarHandle.storeStoreFence();
        this.mTouchHandler = touchHandler;
        this.mStatusBarLongPressDowntime = -1L;
        this.mExpandedHeight = 0.0f;
        int i2 = 0;
        this.mDisplayTopInset = 0;
        this.mDisplayRightInset = 0;
        this.mDisplayLeftInset = 0;
        this.mClockPositionResult = new KeyguardClockPositionAlgorithm.Result();
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeHeadsUpTracker = anonymousClass11;
        ShadeFoldAnimatorImpl shadeFoldAnimatorImpl = new ShadeFoldAnimatorImpl();
        shadeFoldAnimatorImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeFoldAnimator = shadeFoldAnimatorImpl;
        this.mTrackingHeadsUpListeners = new ArrayList();
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.mIsBrightnessMirrorShowing = stateFlowImplMutableStateFlow;
        NotificationPanelViewController$$ExternalSyntheticLambda11 notificationPanelViewController$$ExternalSyntheticLambda11 = new NotificationPanelViewController$$ExternalSyntheticLambda11();
        notificationPanelViewController$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        int i3 = 1;
        NotificationPanelViewController$$ExternalSyntheticLambda8 notificationPanelViewController$$ExternalSyntheticLambda8 = new NotificationPanelViewController$$ExternalSyntheticLambda8(i3);
        int i4 = AnimatableProperty.$r8$clinit;
        AnimatableProperty.AnonymousClass5 anonymousClass5 = new AnimatableProperty.AnonymousClass5("panelAlpha", notificationPanelViewController$$ExternalSyntheticLambda8, notificationPanelViewController$$ExternalSyntheticLambda11);
        AnimatableProperty.AnonymousClass6 anonymousClass6 = new AnimatableProperty.AnonymousClass6();
        anonymousClass6.val$startValueTag = R.id.panel_alpha_animator_start_tag;
        anonymousClass6.val$endValueTag = R.id.panel_alpha_animator_end_tag;
        anonymousClass6.val$animatorTag = R.id.panel_alpha_animator_tag;
        anonymousClass6.val$property = anonymousClass5;
        VarHandle.storeStoreFence();
        this.mPanelAlphaAnimator = anonymousClass6;
        AnimationProperties animationProperties = new AnimationProperties();
        animationProperties.duration = PANEL_ALPHA_OUT_DURATION;
        animationProperties.setCustomInterpolator(anonymousClass5, Interpolators.ALPHA_OUT);
        this.mPanelAlphaOutPropertiesAnimator = animationProperties;
        AnimationProperties animationProperties2 = new AnimationProperties();
        animationProperties2.duration = PANEL_ALPHA_IN_DURATION;
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda13 = new NotificationPanelViewController$$ExternalSyntheticLambda13(i2);
        notificationPanelViewController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        animationProperties2.mAnimationEndAction = notificationPanelViewController$$ExternalSyntheticLambda13;
        animationProperties2.setCustomInterpolator(anonymousClass5, Interpolators.ALPHA_IN);
        this.mPanelAlphaInPropertiesAnimator = animationProperties2;
        this.mCurrentPanelState = 0;
        this.mHasVibratedOnOpen = false;
        this.mFixedDuration = -1;
        this.mLastGesturedOverExpansion = -1.0f;
        this.mExpandedFraction = 0.0f;
        this.mExpansionDragDownAmountPx = 0.0f;
        this.mNextCollapseSpeedUpFactor = 1.0f;
        this.mUseExternalTouch = false;
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(i3);
        notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        this.mFlingCollapseRunnable = notificationPanelViewController$$ExternalSyntheticLambda27;
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda272 = new NotificationPanelViewController$$ExternalSyntheticLambda27(2);
        notificationPanelViewController$$ExternalSyntheticLambda272.f$0 = this;
        VarHandle.storeStoreFence();
        this.mHeadsUpExistenceChangedRunnable = notificationPanelViewController$$ExternalSyntheticLambda272;
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda273 = new NotificationPanelViewController$$ExternalSyntheticLambda27(3);
        notificationPanelViewController$$ExternalSyntheticLambda273.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMaybeHideExpandedRunnable = notificationPanelViewController$$ExternalSyntheticLambda273;
        this.mBlurRenderEffect = null;
        AnonymousClass11 anonymousClass112 = new AnonymousClass11();
        anonymousClass112.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShadeViewStateProvider = anonymousClass112;
        this.mBlurConfig = blurConfig;
        this.mWindowRootViewBlurInteractor = windowRootViewBlurInteractor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.addCallback(anonymousClass1);
        this.mAmbientState = ambientState;
        this.mView = notificationPanelView;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mLockscreenGestureLogger = lockscreenGestureLogger;
        this.mShadeExpansionStateManager = shadeExpansionStateManager;
        this.mShadeRepository = shadeRepository;
        this.mShadeAnimationInteractor = shadeAnimationInteractor;
        this.mShadeLog = shadeLogger;
        this.mGutsManager = notificationGutsManager;
        this.mDreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.mKeyguardTransitionInteractor = keyguardTransitionInteractor;
        this.mSharedNotificationContainerInteractor = sharedNotificationContainerInteractor;
        this.mActiveNotificationsInteractor = activeNotificationsInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mPowerInteractor = powerInteractor;
        this.mClockPositionAlgorithm = keyguardClockPositionAlgorithm;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(i2);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnAttachStateChangeListener(anonymousClass2);
        ShadeLayoutChangeListener shadeLayoutChangeListener = new ShadeLayoutChangeListener();
        shadeLayoutChangeListener.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnLayoutChangeListener(shadeLayoutChangeListener);
        TouchHandler touchHandler2 = getTouchHandler();
        notificationPanelView.setOnTouchListener(touchHandler2);
        notificationPanelView.mTouchHandler = touchHandler2;
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda02 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.mOnConfigurationChangedListener = notificationPanelViewController$$ExternalSyntheticLambda02;
        Resources resources = notificationPanelView.getResources();
        this.mResources = resources;
        this.mKeyguardStateController = keyguardStateControllerImpl;
        this.mQsController = quickSettingsControllerImpl;
        this.mKeyguardIndicationController = keyguardIndicationController;
        this.mStatusBarStateController = (StatusBarStateControllerImpl) statusBarStateController;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        FlingAnimationUtils.Builder builder = (FlingAnimationUtils.Builder) provider.get();
        builder.reset();
        builder.mMaxLengthSeconds = 0.6f;
        builder.mSpeedUpFactor = 0.6f;
        this.mFlingAnimationUtils = builder.build();
        builder.reset();
        builder.mMaxLengthSeconds = 0.6f;
        builder.mSpeedUpFactor = 0.6f;
        this.mFlingAnimationUtilsClosing = builder.build();
        builder.reset();
        builder.mMaxLengthSeconds = 0.5f;
        builder.mSpeedUpFactor = 0.6f;
        builder.mX2 = 0.6f;
        builder.mY2 = 0.84f;
        this.mFlingAnimationUtilsDismissing = builder.build();
        this.mLatencyTracker = latencyTracker;
        this.mFalsingManager = falsingManager;
        this.mDozeLog = dozeLog;
        this.mNotificationsDragEnabled = resources.getBoolean(R.bool.config_enableNotificationShadeDrag);
        this.mMSDLPlayer = mSDLPlayer;
        this.mVibrateOnOpening = resources.getBoolean(R.bool.config_vibrateOnIconAnimation);
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mSystemClock = systemClock;
        this.mKeyguardMediaController = keyguardMediaController;
        this.mMetricsLogger = metricsLogger;
        this.mConfigurationController = configurationController;
        this.mFlingAnimationUtilsBuilder = provider;
        this.mMediaHierarchyManager = mediaHierarchyManager;
        this.mNotificationsQSContainerController = notificationsQSContainerController;
        this.mNotificationListContainer = notificationListContainer;
        this.mNavigationBarController = navigationBarControllerImpl;
        notificationsQSContainerController.init();
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mKeyguardStatusBarViewComponentFactory = keyguardStatusBarViewComponentFactory;
        this.mDepthController = notificationShadeDepthController;
        this.mContentResolver = contentResolver;
        this.mFragmentService = fragmentService;
        this.mStatusBarService = iStatusBarService;
        this.mSplitShadeStateController = splitShadeStateControllerImpl;
        this.mSplitShadeEnabled = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(resources);
        notificationPanelView.setWillNotDraw(true);
        this.mShadeHeaderController = shadeHeaderController;
        this.mFalsingCollector = falsingCollector;
        this.mPowerManager = powerManager;
        this.mWakeUpCoordinator = notificationWakeUpCoordinator;
        this.mMainDispatcher = coroutineDispatcher;
        this.mAccessibilityManager = accessibilityManager;
        notificationPanelView.getRootView().setAccessibilityPaneTitle(determineAccessibilityPaneTitle());
        setAlpha(255, false);
        this.mCommandQueue = commandQueue;
        this.mDisplayId = i;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        this.mDozeParameters = dozeParameters;
        this.mScrimController = scrimController;
        this.mMediaDataManager = mediaDataManager;
        this.mTapAgainViewController = tapAgainViewController;
        this.mSysUiState = sysUiState;
        this.mSysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
        this.mShadeDisplaysRepository = lazy;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        NotificationPanelViewController$$ExternalSyntheticLambda18 notificationPanelViewController$$ExternalSyntheticLambda18 = new NotificationPanelViewController$$ExternalSyntheticLambda18();
        notificationPanelViewController$$ExternalSyntheticLambda18.f$0 = this;
        VarHandle.storeStoreFence();
        dynamicPrivacyController.mListeners.add(notificationPanelViewController$$ExternalSyntheticLambda18);
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda03 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.mExpansionHeightListener = notificationPanelViewController$$ExternalSyntheticLambda03;
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda04 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.mApplyClippingImmediatelyListener = notificationPanelViewController$$ExternalSyntheticLambda04;
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda05 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.mFlingQsWithoutClickListener = notificationPanelViewController$$ExternalSyntheticLambda05;
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda06 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        quickSettingsControllerImpl.mExpansionHeightSetToMaxListener = notificationPanelViewController$$ExternalSyntheticLambda06;
        NotificationPanelViewController$$ExternalSyntheticLambda5 notificationPanelViewController$$ExternalSyntheticLambda5 = new NotificationPanelViewController$$ExternalSyntheticLambda5();
        notificationPanelViewController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        shadeExpansionStateManager.stateListeners.add(notificationPanelViewController$$ExternalSyntheticLambda5);
        this.mDoubleTapGesture = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.android.systemui.shade.NotificationPanelViewController.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                PowerManager powerManager2 = NotificationPanelViewController.this.mPowerManager;
                if (powerManager2 == null) {
                    return true;
                }
                powerManager2.goToSleep(motionEvent.getEventTime());
                return true;
            }
        });
        this.mDoubleTapToSleepObserver = new AnonymousClass4(handler);
        this.mConversationNotificationManager = conversationNotificationManager;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        NPVCDownEventState.Buffer buffer = new NPVCDownEventState.Buffer();
        buffer.buffer = new RingBuffer(50, new NPVCDownEventState$Buffer$$ExternalSyntheticLambda0());
        VarHandle.storeStoreFence();
        this.mLastDownEvents = buffer;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        NotificationPanelViewController$$ExternalSyntheticLambda6 notificationPanelViewController$$ExternalSyntheticLambda6 = new NotificationPanelViewController$$ExternalSyntheticLambda6();
        notificationPanelViewController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mIsGestureNavigation = QuickStepContract.isGesturalMode(navigationModeController.addListener(notificationPanelViewController$$ExternalSyntheticLambda6));
        notificationPanelView.setBackgroundColor(0);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(i3);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.addOnAttachStateChangeListener(anonymousClass22);
        if (notificationPanelView.isAttachedToWindow()) {
            anonymousClass22.onViewAttachedToWindow(notificationPanelView);
        }
        NotificationPanelViewController$$ExternalSyntheticLambda7 notificationPanelViewController$$ExternalSyntheticLambda7 = new NotificationPanelViewController$$ExternalSyntheticLambda7();
        notificationPanelViewController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.setOnApplyWindowInsetsListener(notificationPanelViewController$$ExternalSyntheticLambda7);
        this.mKeyguardUnfoldTransition = optional.map(new NotificationPanelViewController$$ExternalSyntheticLambda8(i2));
        this.mKeyguardClockInteractor = keyguardClockInteractor;
        UdfpsAccessibilityOverlayOverlappingTouchHandlingView udfpsAccessibilityOverlayOverlappingTouchHandlingView = (UdfpsAccessibilityOverlayOverlappingTouchHandlingView) notificationPanelView.requireViewById(R.id.keyguard_long_press);
        NotificationPanelViewController$$ExternalSyntheticLambda9 notificationPanelViewController$$ExternalSyntheticLambda9 = new NotificationPanelViewController$$ExternalSyntheticLambda9();
        notificationPanelViewController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardTouchViewBinder.bind(udfpsAccessibilityOverlayOverlappingTouchHandlingView, factory, notificationPanelViewController$$ExternalSyntheticLambda9, falsingManager);
        this.mActivityStarter = activityStarter;
        this.mBrightnessMirrorShowingRepository = brightnessMirrorShowingRepository;
        stateFlowImplMutableStateFlow.setValue((Boolean) brightnessMirrorShowingRepository.isShowing.$$delegate_0.getValue());
        onFinishInflate();
        AnonymousClass5 anonymousClass52 = new AnonymousClass5();
        anonymousClass52.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardUnlockAnimationController.listeners.add(anonymousClass52);
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        dumpManager.registerDumpable(this);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void animateCollapseQs(boolean z) {
        if (this.mSplitShadeEnabled) {
            collapse(1.0f, true, false);
            return;
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        ValueAnimator valueAnimator = quickSettingsControllerImpl.mExpansionAnimator;
        if (valueAnimator != null) {
            if (!quickSettingsControllerImpl.mAnimatorExpand) {
                return;
            }
            float f = quickSettingsControllerImpl.mExpansionHeight;
            valueAnimator.cancel();
            quickSettingsControllerImpl.setExpansionHeight(f);
        }
        quickSettingsControllerImpl.flingQs(0.0f, z ? 2 : 1, null, false);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void blockExpansionForCurrentTouch() {
        this.mBlockingExpansionForCurrentTouch = isTracking();
    }

    public final int calculatePanelHeightShade() {
        int i = this.mBarState;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (i == 1 && this.mKeyguardBypassController.getBypassEnabled()) {
            return notificationStackScrollLayoutController.mView.getHeight();
        }
        int height = notificationStackScrollLayoutController.mView.getHeight() - notificationStackScrollLayoutController.mView.getEmptyBottomMarginInternal();
        return this.mBarState == 1 ? Math.max(height, (int) notificationStackScrollLayoutController.mView.mIntrinsicContentHeight) : height;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final boolean canBeCollapsed() {
        return (isFullyCollapsed() || isTracking() || isClosing()) ? false : true;
    }

    public boolean canCollapsePanelOnTouch() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded() || this.mBarState != 1) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView.mScrollAdapter.this$0;
            if (notificationStackScrollLayout.getOwnScrollY() >= notificationStackScrollLayout.getScrollRange$1()) {
                return true;
            }
            if (this.mSplitShadeEnabled) {
                return false;
            }
            if (!quickSettingsControllerImpl.getExpanded() && !this.mIsPanelCollapseOnQQS) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelAnimation() {
        this.mView.animate().cancel();
    }

    public void cancelHeightAnimator() {
        ValueAnimator valueAnimator = this.mHeightAnimator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.mPanelUpdateWhenAnimatorEnds = false;
            }
            this.mHeightAnimator.cancel();
        }
        endClosing();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void cancelInputFocusTransfer() {
        if (this.mCommandQueue.panelsEnabled() && this.mExpectingSynthesizedDown) {
            this.mExpectingSynthesizedDown = false;
            collapse(1.0f, false);
            onTrackingStopped(false);
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void cancelPendingCollapse() {
        this.mView.removeCallbacks(this.mMaybeHideExpandedRunnable);
    }

    public final void closeQsIfPossible() {
        boolean z = isShadeFullyExpanded() || isExpandingOrCollapsing();
        if (this.mSplitShadeEnabled && z) {
            return;
        }
        this.mQsController.closeQs();
    }

    public final void collapse(float f, boolean z, boolean z2) {
        if (z && !isFullyCollapsed()) {
            collapse(f, z2);
            return;
        }
        resetViews(false);
        setExpandedFraction(0.0f);
        ShadeExpansionStateManager shadeExpansionStateManager = this.mShadeExpansionStateManager;
        ShadeExpansionStateManagerKt.panelStateToString(shadeExpansionStateManager.state);
        ShadeExpansionStateManagerKt.panelStateToString(0);
        if (shadeExpansionStateManager.state != 0) {
            shadeExpansionStateManager.updateStateInternal(0);
        }
    }

    public final void debugLog(String str, Object... objArr) {
        if (DEBUG_LOGCAT) {
            Log.d("NotificationPanelView", (this.mViewName != null ? MediaType$$ExternalSyntheticOutline0.m(new StringBuilder(), this.mViewName, ": ") : "").concat(String.format(str, objArr)));
        }
    }

    public final String determineAccessibilityPaneTitle() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        return (quickSettingsControllerImpl == null || !quickSettingsControllerImpl.isCustomizing()) ? (quickSettingsControllerImpl == null || quickSettingsControllerImpl.mExpansionHeight == 0.0f || !quickSettingsControllerImpl.mFullyExpanded) ? this.mBarState == 1 ? this.mResources.getString(R.string.accessibility_desc_lock_screen) : this.mResources.getString(R.string.accessibility_desc_notification_shade) : this.mSplitShadeEnabled ? this.mResources.getString(R.string.accessibility_desc_qs_notification_shade) : this.mResources.getString(R.string.accessibility_desc_quick_settings) : this.mResources.getString(R.string.accessibility_desc_quick_settings_edit);
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("NotificationPanelView:");
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.increaseIndent();
        printWriterAsIndenting.print("gestureExclusionRect=");
        Region regionCalculateTouchableRegion = this.mShadeTouchableRegionManager.calculateTouchableRegion();
        Rect bounds = (!isFullyCollapsed() || regionCalculateTouchableRegion == null) ? null : regionCalculateTouchableRegion.getBounds();
        if (bounds == null) {
            bounds = EMPTY_RECT;
        }
        printWriterAsIndenting.println(bounds);
        printWriterAsIndenting.print("isClosing()=");
        printWriterAsIndenting.println(isClosing());
        printWriterAsIndenting.print("isPanelExpanded()=");
        printWriterAsIndenting.println(isPanelExpanded());
        printWriterAsIndenting.print("isTracking()=");
        printWriterAsIndenting.println(isTracking());
        printWriterAsIndenting.print("mAllowExpandForSmallExpansion=");
        printWriterAsIndenting.println(this.mAllowExpandForSmallExpansion);
        printWriterAsIndenting.print("mAnimateAfterExpanding=");
        printWriterAsIndenting.println(this.mAnimateAfterExpanding);
        printWriterAsIndenting.print("mAnimateNextPositionUpdate=");
        printWriterAsIndenting.println(this.mAnimateNextPositionUpdate);
        printWriterAsIndenting.print("mAnimatingOnDown=");
        printWriterAsIndenting.println(this.mAnimatingOnDown);
        printWriterAsIndenting.print("mBarState=");
        printWriterAsIndenting.println(this.mBarState);
        printWriterAsIndenting.print("mBlockingExpansionForCurrentTouch=");
        printWriterAsIndenting.println(this.mBlockingExpansionForCurrentTouch);
        printWriterAsIndenting.print("mBouncerShowing=");
        printWriterAsIndenting.println(this.mBouncerShowing);
        printWriterAsIndenting.print("mCollapsedAndHeadsUpOnDown=");
        printWriterAsIndenting.println(this.mCollapsedAndHeadsUpOnDown);
        printWriterAsIndenting.print("mCollapsedOnDown=");
        printWriterAsIndenting.println(this.mCollapsedOnDown);
        printWriterAsIndenting.print("mDisplayLeftInset=");
        printWriterAsIndenting.println(this.mDisplayLeftInset);
        printWriterAsIndenting.print("mDisplayRightInset=");
        printWriterAsIndenting.println(this.mDisplayRightInset);
        printWriterAsIndenting.print("mDisplayTopInset=");
        printWriterAsIndenting.println(this.mDisplayTopInset);
        printWriterAsIndenting.print("mDownTime=");
        printWriterAsIndenting.println(this.mDownTime);
        printWriterAsIndenting.print("mDownX=");
        printWriterAsIndenting.println(this.mDownX);
        printWriterAsIndenting.print("mDownY=");
        printWriterAsIndenting.println(this.mDownY);
        printWriterAsIndenting.print("mExpandLatencyTracking=");
        printWriterAsIndenting.println(this.mExpandLatencyTracking);
        printWriterAsIndenting.print("mExpandedFraction=");
        printWriterAsIndenting.println(this.mExpandedFraction);
        printWriterAsIndenting.print("mExpandedHeight=");
        printWriterAsIndenting.println(this.mExpandedHeight);
        printWriterAsIndenting.print("mExpansionDragDownAmountPx=");
        printWriterAsIndenting.println(this.mExpansionDragDownAmountPx);
        printWriterAsIndenting.print("mExpanding=");
        printWriterAsIndenting.println(this.mExpanding);
        printWriterAsIndenting.print("mExpandingFromHeadsUp=");
        printWriterAsIndenting.println(this.mExpandingFromHeadsUp);
        printWriterAsIndenting.print("mExpectingSynthesizedDown=");
        printWriterAsIndenting.println(this.mExpectingSynthesizedDown);
        printWriterAsIndenting.print("mFixedDuration=");
        printWriterAsIndenting.println(this.mFixedDuration);
        printWriterAsIndenting.print("mGestureWaitForTouchSlop=");
        printWriterAsIndenting.println(this.mGestureWaitForTouchSlop);
        printWriterAsIndenting.print("mHasLayoutedSinceDown=");
        printWriterAsIndenting.println(this.mHasLayoutedSinceDown);
        printWriterAsIndenting.print("mHasVibratedOnOpen=");
        printWriterAsIndenting.println(this.mHasVibratedOnOpen);
        printWriterAsIndenting.print("mHeadsUpAnimatingAway=");
        printWriterAsIndenting.println(this.mHeadsUpAnimatingAway);
        printWriterAsIndenting.print("mHeadsUpInset=");
        printWriterAsIndenting.println(this.mHeadsUpInset);
        printWriterAsIndenting.print("mHeadsUpPinnedMode=");
        printWriterAsIndenting.println(this.mHeadsUpPinnedMode);
        printWriterAsIndenting.print("mHintDistance=");
        printWriterAsIndenting.println(this.mHintDistance);
        printWriterAsIndenting.print("mIgnoreXTouchSlop=");
        printWriterAsIndenting.println(this.mIgnoreXTouchSlop);
        printWriterAsIndenting.print("mInitialExpandX=");
        printWriterAsIndenting.println(this.mInitialExpandX);
        printWriterAsIndenting.print("mInitialExpandY=");
        printWriterAsIndenting.println(this.mInitialExpandY);
        printWriterAsIndenting.print("mInitialOffsetOnTouch=");
        printWriterAsIndenting.println(this.mInitialOffsetOnTouch);
        printWriterAsIndenting.print("mInitialTouchFromKeyguard=");
        printWriterAsIndenting.println(this.mInitialTouchFromKeyguard);
        printWriterAsIndenting.print("mInterpolatedDarkAmount=");
        printWriterAsIndenting.println(this.mInterpolatedDarkAmount);
        printWriterAsIndenting.print("mIsExpandingOrCollapsing=");
        printWriterAsIndenting.println(this.mIsExpandingOrCollapsing);
        printWriterAsIndenting.print("mIsFlinging=");
        printWriterAsIndenting.println(this.mIsFlinging);
        printWriterAsIndenting.print("mIsFullWidth=");
        printWriterAsIndenting.println(this.mIsFullWidth);
        printWriterAsIndenting.print("mIsLaunchAnimationRunning=");
        printWriterAsIndenting.println(isLaunchingActivity$1());
        printWriterAsIndenting.print("mIsPanelCollapseOnQQS=");
        printWriterAsIndenting.println(this.mIsPanelCollapseOnQQS);
        printWriterAsIndenting.print("mIsSpringBackAnimation=");
        printWriterAsIndenting.println(this.mIsSpringBackAnimation);
        printWriterAsIndenting.print("mIsGestureNavigation=");
        printWriterAsIndenting.println(this.mIsGestureNavigation);
        printWriterAsIndenting.print("mLastEventSynthesizedDown=");
        printWriterAsIndenting.println(this.mLastEventSynthesizedDown);
        printWriterAsIndenting.print("mLastGesturedOverExpansion=");
        printWriterAsIndenting.println(this.mLastGesturedOverExpansion);
        printWriterAsIndenting.print("mLinearDarkAmount=");
        printWriterAsIndenting.println(this.mLinearDarkAmount);
        printWriterAsIndenting.print("mListenForHeadsUp=");
        printWriterAsIndenting.println(this.mListenForHeadsUp);
        printWriterAsIndenting.print("mMinFraction=");
        printWriterAsIndenting.println(this.mMinFraction);
        printWriterAsIndenting.print("mNavigationBarBottomHeight=");
        printWriterAsIndenting.println(this.mNavigationBarBottomHeight);
        printWriterAsIndenting.print("mMotionAborted=");
        printWriterAsIndenting.println(this.mMotionAborted);
        printWriterAsIndenting.print("mOldLayoutDirection=");
        printWriterAsIndenting.println(this.mOldLayoutDirection);
        printWriterAsIndenting.print("mOverExpansion=");
        printWriterAsIndenting.println(this.mOverExpansion);
        printWriterAsIndenting.print("mOverStretchAmount=");
        printWriterAsIndenting.println(this.mOverStretchAmount);
        printWriterAsIndenting.print("mPanelAlpha=");
        printWriterAsIndenting.println(this.mPanelAlpha);
        printWriterAsIndenting.print("mPanelClosedOnDown=");
        printWriterAsIndenting.println(this.mPanelClosedOnDown);
        printWriterAsIndenting.print("mPanelFlingOvershootAmount=");
        printWriterAsIndenting.println(this.mPanelFlingOvershootAmount);
        printWriterAsIndenting.print("mPanelUpdateWhenAnimatorEnds=");
        printWriterAsIndenting.println(this.mPanelUpdateWhenAnimatorEnds);
        printWriterAsIndenting.print("mPulsing=");
        printWriterAsIndenting.println(this.mPulsing);
        printWriterAsIndenting.print("mShowIconsWhenExpanded=");
        printWriterAsIndenting.println(this.mShowIconsWhenExpanded);
        printWriterAsIndenting.print("mSlopMultiplier=");
        printWriterAsIndenting.println(this.mSlopMultiplier);
        printWriterAsIndenting.print("mStackScrollerMeasuringPass=");
        printWriterAsIndenting.println(this.mStackScrollerMeasuringPass);
        printWriterAsIndenting.print("mStatusBarHeaderHeightKeyguard=");
        printWriterAsIndenting.println(this.mStatusBarHeaderHeightKeyguard);
        printWriterAsIndenting.print("mStatusBarMinHeight=");
        printWriterAsIndenting.println(this.mStatusBarMinHeight);
        printWriterAsIndenting.print("mTouchAboveFalsingThreshold=");
        printWriterAsIndenting.println(this.mTouchAboveFalsingThreshold);
        printWriterAsIndenting.print("mTouchDisabled=");
        printWriterAsIndenting.println(this.mTouchDisabled);
        printWriterAsIndenting.print("mTouchSlop=");
        printWriterAsIndenting.println(this.mTouchSlop);
        printWriterAsIndenting.print("mTouchSlopExceededBeforeDown=");
        printWriterAsIndenting.println(this.mTouchSlopExceededBeforeDown);
        printWriterAsIndenting.print("mTouchStartedInEmptyArea=");
        printWriterAsIndenting.println(this.mTouchStartedInEmptyArea);
        printWriterAsIndenting.print("mTrackingPointer=");
        printWriterAsIndenting.println(this.mTrackingPointer);
        printWriterAsIndenting.print("mUpdateFlingOnLayout=");
        printWriterAsIndenting.println(this.mUpdateFlingOnLayout);
        printWriterAsIndenting.print("mUpdateFlingVelocity=");
        printWriterAsIndenting.println(this.mUpdateFlingVelocity);
        printWriterAsIndenting.print("mUpwardsWhenThresholdReached=");
        printWriterAsIndenting.println(this.mUpwardsWhenThresholdReached);
        printWriterAsIndenting.print("mUseExternalTouch=");
        printWriterAsIndenting.println(this.mUseExternalTouch);
        printWriterAsIndenting.print("mViewName=");
        printWriterAsIndenting.println(this.mViewName);
        printWriterAsIndenting.print("mSplitShadeFullTransitionDistance=");
        printWriterAsIndenting.println(this.mSplitShadeFullTransitionDistance);
        printWriterAsIndenting.print("mSplitShadeScrimTransitionDistance=");
        printWriterAsIndenting.println(this.mSplitShadeScrimTransitionDistance);
        printWriterAsIndenting.print("mMinExpandHeight=");
        printWriterAsIndenting.println(0.0f);
        Trace.beginSection("Table<DownEvents>");
        List list = NPVCDownEventState.TABLE_HEADERS;
        RingBuffer ringBuffer = this.mLastDownEvents.buffer;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(ringBuffer, 10));
        Iterator it = ringBuffer.iterator();
        while (true) {
            RingBuffer.AnonymousClass1 anonymousClass1 = (RingBuffer.AnonymousClass1) it;
            if (!anonymousClass1.hasNext()) {
                new DumpsysTableLogger("NotificationPanelView", list, arrayList).printTableData(printWriterAsIndenting);
                Trace.endSection();
                return;
            }
            arrayList.add((List) ((NPVCDownEventState) anonymousClass1.next()).asStringList$delegate.getValue());
        }
    }

    public final void endClosing() {
        if (isClosing()) {
            setClosing(false);
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(false);
            ShadeControllerImpl.AnonymousClass2 anonymousClass2 = this.mOpenCloseListener;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.onClosingFinished();
            }
            this.mNotificationStackScrollLayoutController.mView.mForceNoOverlappingRendering = false;
            MediaCarouselController mediaCarouselController = this.mMediaHierarchyManager.mediaCarouselController;
            PathInterpolator pathInterpolator = MediaCarouselController.TRANSFORM_BEZIER;
            mediaCarouselController.getClass();
            MediaCarouselController.closeGuts(true);
        }
    }

    public final void expand(boolean z) {
        if (isFullyCollapsed() || isCollapsing()) {
            this.mInstantExpanding = true;
            this.mAnimateAfterExpanding = z;
            this.mUpdateFlingOnLayout = false;
            cancelHeightAnimator();
            NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = this.mFlingCollapseRunnable;
            NotificationPanelView notificationPanelView = this.mView;
            notificationPanelView.removeCallbacks(notificationPanelViewController$$ExternalSyntheticLambda27);
            if (isTracking()) {
                onTrackingStopped(true);
            }
            if (this.mExpanding) {
                notifyExpandingFinished();
            }
            updateExpansionAndVisibility();
            ViewTreeObserver viewTreeObserver = notificationPanelView.getViewTreeObserver();
            AnonymousClass9 anonymousClass9 = new AnonymousClass9();
            anonymousClass9.this$0 = this;
            VarHandle.storeStoreFence();
            viewTreeObserver.addOnGlobalLayoutListener(anonymousClass9);
            notificationPanelView.requestLayout();
        }
        setListening$1(true);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void expandToNotifications() {
        if (this.mSplitShadeEnabled && (isShadeFullyExpanded() || isExpandingOrCollapsing())) {
            return;
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded()) {
            quickSettingsControllerImpl.flingQs(0.0f, 1, null, false);
        } else {
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
            expand(true);
        }
    }

    public final void expandToQs() {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.isExpansionEnabled()) {
            quickSettingsControllerImpl.setExpandImmediate(true);
            setShowShelfOnly(true);
        }
        if (this.mSplitShadeEnabled && isKeyguardShowing$1()) {
            this.mLockscreenShadeTransitionController.goToLockedShade(null, true);
        } else if (isFullyCollapsed()) {
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(true);
            expand(true);
        } else {
            quickSettingsControllerImpl.traceQsJank(true, false);
            quickSettingsControllerImpl.flingQs(0.0f, 0, null, false);
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void fadeOut(CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4) {
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.animate().cancel();
        notificationPanelView.animate().alpha(0.0f).setStartDelay(100L).setDuration(300L).setInterpolator(Interpolators.ALPHA_OUT).withLayer().withEndAction(centralSurfacesImpl$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void finishInputFocusTransfer(float f) {
        if (this.mCommandQueue.panelsEnabled() && this.mExpectingSynthesizedDown) {
            maybeVibrateOnOpening(false);
            fling(f > 1.0f ? f * 1000.0f : 0.0f, 1.0f, true, false);
            onTrackingStopped(false);
        }
    }

    public final void fling(float f, float f2, boolean z, boolean z2) {
        float maxPanelTransitionDistance = z ? getMaxPanelTransitionDistance() : 0.0f;
        if (!z) {
            setClosing(true);
        }
        flingToHeight(f, z, maxPanelTransitionDistance, f2, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void flingToHeight(float r20, boolean r21, float r22, float r23, boolean r24) {
        /*
            Method dump skipped, instruction units count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.flingToHeight(float, boolean, float, float, boolean):void");
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final int getBarState() {
        return this.mBarState;
    }

    public final float getDisplayDensity() {
        return ShadeWindowGoesAround.FLAG.isTrue() ? this.mView.getContext().getResources().getConfiguration().densityDpi : this.mCentralSurfaces.mDisplayMetrics.density;
    }

    public final int getMaxPanelHeight() {
        int iMax = this.mStatusBarMinHeight;
        int i = this.mBarState;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (i != 1 && this.mNotificationStackScrollLayoutController.getNotGoneChildCount() == 0) {
            iMax = Math.max(iMax, quickSettingsControllerImpl.mMinExpansionHeight);
        }
        boolean zIsExpandImmediate = quickSettingsControllerImpl.isExpandImmediate();
        KeyguardClockPositionAlgorithm.Result result = this.mClockPositionResult;
        int iMax2 = Math.max(iMax, (zIsExpandImmediate || quickSettingsControllerImpl.getExpanded() || (this.mIsExpandingOrCollapsing && quickSettingsControllerImpl.mExpandedWhenExpandingStarted) || this.mPulsing || this.mSplitShadeEnabled) ? quickSettingsControllerImpl.calculatePanelHeightExpanded(result.stackScrollerPadding) : calculatePanelHeightShade());
        if (iMax2 == 0) {
            Log.wtf("NotificationPanelView", "maxPanelHeight is invalid. mOverExpansion: " + this.mOverExpansion + ", calculatePanelHeightQsExpanded: " + quickSettingsControllerImpl.calculatePanelHeightExpanded(result.stackScrollerPadding) + ", calculatePanelHeightShade: " + calculatePanelHeightShade() + ", mStatusBarMinHeight = " + this.mStatusBarMinHeight + ", mQsMinExpansionHeight = " + quickSettingsControllerImpl.mMinExpansionHeight);
        }
        return iMax2;
    }

    public int getMaxPanelTransitionDistance() {
        if (!this.mSplitShadeEnabled || this.mBarState != 0) {
            return getMaxPanelHeight();
        }
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if ((headsUpManager == null || !((Boolean) ((HeadsUpManagerImpl) headsUpManager).mTrackingHeadsUp.getValue()).booleanValue()) && !this.mExpandingFromHeadsUp) {
            return this.mSplitShadeFullTransitionDistance;
        }
        return (int) Math.min(getMaxPanelHeight(), Math.max(this.mSplitShadeFullTransitionDistance, ((double) this.mHeadsUpStartHeight) * 2.5d));
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final ShadeFoldAnimator getShadeFoldAnimator$1() {
        return this.mShadeFoldAnimator;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final ShadeHeadsUpTracker getShadeHeadsUpTracker$1() {
        return this.mShadeHeadsUpTracker;
    }

    public StatusBarStateController getStatusBarStateController() {
        return this.mStatusBarStateController;
    }

    public StatusBarStateController.StateListener getStatusBarStateListener() {
        return this.mStatusBarStateListener;
    }

    public TouchHandler getTouchHandler() {
        return this.mTouchHandler;
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final boolean handleExternalInterceptTouch(MotionEvent motionEvent) {
        try {
            this.mUseExternalTouch = true;
            return this.mTouchHandler.onInterceptTouchEvent(motionEvent);
        } finally {
            this.mUseExternalTouch = false;
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final boolean handleExternalTouch(MotionEvent motionEvent) {
        try {
            this.mUseExternalTouch = true;
            return this.mTouchHandler.onTouchEvent(motionEvent);
        } finally {
            this.mUseExternalTouch = false;
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void initDependencies(CentralSurfacesImpl centralSurfacesImpl, CentralSurfacesImpl$$ExternalSyntheticLambda24 centralSurfacesImpl$$ExternalSyntheticLambda24, HeadsUpManager headsUpManager) {
        this.mHeadsUpManager = headsUpManager;
        ((HeadsUpManagerImpl) headsUpManager).addListener(this.mOnHeadsUpChangedListener);
        IStatusBarService iStatusBarService = this.mStatusBarService;
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mNotificationStackScrollLayoutController.mView.mHeadsUpCallback;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        HeadsUpTouchHelper headsUpTouchHelper = new HeadsUpTouchHelper();
        headsUpTouchHelper.mHeadsUpManager = headsUpManager;
        headsUpTouchHelper.mStatusBarService = iStatusBarService;
        headsUpTouchHelper.mCallback = anonymousClass6;
        headsUpTouchHelper.mPanel = anonymousClass11;
        headsUpTouchHelper.mTouchSlop = ViewConfiguration.get(((ViewGroup) anonymousClass6.this$0).mContext).getScaledTouchSlop();
        VarHandle.storeStoreFence();
        this.mHeadsUpTouchHelper = headsUpTouchHelper;
        this.mCentralSurfaces = centralSurfacesImpl;
        this.mHideExpandedRunnable = centralSurfacesImpl$$ExternalSyntheticLambda24;
    }

    public final void instantCollapse() {
        cancelHeightAnimator();
        this.mView.removeCallbacks(this.mFlingCollapseRunnable);
        setExpandedFraction(0.0f);
        if (this.mExpanding) {
            notifyExpandingFinished();
        }
        if (this.mInstantExpanding) {
            this.mInstantExpanding = false;
            updateExpansionAndVisibility();
        }
    }

    public boolean isClosing() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyIsClosing.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isCollapsing() {
        return isClosing() || isLaunchingActivity$1();
    }

    public final boolean isDirectionUpwards(float f, float f2) {
        float f3 = f - this.mInitialExpandX;
        float f4 = f2 - this.mInitialExpandY;
        return f4 < 0.0f && Math.abs(f4) >= Math.abs(f3);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final boolean isExpanded() {
        if (isExpandedWithoutHeadsUp()) {
            return true;
        }
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        return ((headsUpManager != null && ((HeadsUpManagerImpl) headsUpManager).mHasPinnedNotification) || this.mHeadsUpAnimatingAway) && this.mBarState == 0;
    }

    public final boolean isExpandedWithoutHeadsUp() {
        if (this.mExpandedFraction > 0.0f || this.mInstantExpanding || isTracking() || this.mHeightAnimator != null) {
            return true;
        }
        return this.mUnlockedScreenOffAnimationController.lightRevealAnimationPlaying && !this.mIsSpringBackAnimation;
    }

    public final boolean isExpandingOrCollapsing() {
        float lockscreenShadeDragProgress = this.mQsController.getLockscreenShadeDragProgress();
        if (this.mIsExpandingOrCollapsing) {
            return true;
        }
        return 0.0f < lockscreenShadeDragProgress && lockscreenShadeDragProgress < 1.0f;
    }

    public final boolean isFalseTouch(int i, float f, float f2) {
        FalsingManager falsingManager = this.mFalsingManager;
        if (falsingManager.isClassifierEnabled()) {
            return falsingManager.isFalseTouch(i);
        }
        if (!this.mTouchAboveFalsingThreshold) {
            return true;
        }
        if (this.mUpwardsWhenThresholdReached) {
            return false;
        }
        return !isDirectionUpwards(f, f2);
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyCollapsed() {
        return this.mExpandedFraction <= 0.0f;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isFullyExpanded() {
        return this.mExpandedHeight >= ((float) getMaxPanelTransitionDistance());
    }

    public final boolean isKeyguardShowing$1() {
        return this.mBarState == 1;
    }

    public final boolean isLaunchingActivity$1() {
        return ((Boolean) this.mShadeAnimationInteractor.isLaunchingActivity.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isPanelExpanded() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyExpandedOrAwaitingInputTransfer.$$delegate_0.getValue()).booleanValue();
    }

    public final boolean isShadeFullyExpanded() {
        int i = this.mBarState;
        return i == 0 ? isFullyExpanded() : i == 2 || this.mQsController.computeExpansionFraction() == 1.0f;
    }

    @Override // com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public final StateFlow isShowing() {
        return this.mIsBrightnessMirrorShowing;
    }

    @Override // com.android.systemui.shade.domain.interactor.PanelExpansionInteractor
    public final boolean isTracking() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyShadeTracking.$$delegate_0.getValue()).booleanValue();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final boolean isViewEnabled() {
        return this.mView.isEnabled();
    }

    public void loadDimens() {
        NotificationPanelView notificationPanelView = this.mView;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(notificationPanelView.getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        this.mHintDistance = this.mResources.getDimension(R.dimen.hint_move_distance);
        this.mPanelFlingOvershootAmount = this.mResources.getDimension(R.dimen.panel_overshoot_amount);
        FlingAnimationUtils.Builder builder = (FlingAnimationUtils.Builder) this.mFlingAnimationUtilsBuilder.get();
        builder.mMaxLengthSeconds = 0.4f;
        this.mFlingAnimationUtils = builder.build();
        this.mStatusBarMinHeight = SystemBarUtils.getStatusBarHeight(notificationPanelView.getContext());
        this.mStatusBarHeaderHeightKeyguard = Utils.getStatusBarHeaderHeightKeyguard(notificationPanelView.getContext());
        KeyguardClockPositionAlgorithm keyguardClockPositionAlgorithm = this.mClockPositionAlgorithm;
        Context context = notificationPanelView.getContext();
        Resources resources = this.mResources;
        keyguardClockPositionAlgorithm.getClass();
        keyguardClockPositionAlgorithm.mSplitShadeTopNotificationsMargin = Math.max(context.getResources().getDimensionPixelSize(R.dimen.large_screen_shade_header_height), SystemBarUtils.getStatusBarHeight(context));
        keyguardClockPositionAlgorithm.mSplitShadeTargetTopMargin = resources.getDimensionPixelSize(R.dimen.keyguard_split_shade_top_margin);
        this.mHeadsUpInset = this.mResources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + SystemBarUtils.getStatusBarHeight(notificationPanelView.getContext());
        this.mMaxOverscrollAmountForPulse = this.mResources.getDimensionPixelSize(R.dimen.pulse_expansion_max_top_overshoot);
        this.mSplitShadeScrimTransitionDistance = this.mResources.getDimensionPixelSize(R.dimen.split_shade_scrim_transition_distance);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        NotificationPanelView notificationPanelView2 = quickSettingsControllerImpl.mPanelView;
        ViewConfiguration viewConfiguration2 = ViewConfiguration.get(notificationPanelView2.getContext());
        quickSettingsControllerImpl.mTouchSlop = viewConfiguration2.getScaledTouchSlop();
        quickSettingsControllerImpl.mSlopMultiplier = viewConfiguration2.getScaledAmbiguousGestureMultiplier();
        quickSettingsControllerImpl.mStatusBarMinHeight = SystemBarUtils.getStatusBarHeight(notificationPanelView2.getContext());
        quickSettingsControllerImpl.mScrimCornerRadius = quickSettingsControllerImpl.mResources.getDimensionPixelSize(R.dimen.notification_scrim_corner_radius);
        quickSettingsControllerImpl.mScreenCornerRadius = (int) ScreenDecorationsUtils.getWindowCornerRadius(notificationPanelView2.getContext());
        quickSettingsControllerImpl.mFalsingThreshold = quickSettingsControllerImpl.mResources.getDimensionPixelSize(R.dimen.qs_falsing_threshold);
        quickSettingsControllerImpl.mLockscreenNotificationPadding = quickSettingsControllerImpl.mResources.getDimensionPixelSize(R.dimen.notification_side_paddings);
        quickSettingsControllerImpl.mDistanceForFullShadeTransition = quickSettingsControllerImpl.mResources.getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
    }

    public final void maybeVibrateOnOpening(boolean z) {
        int i;
        if (!this.mVibrateOnOpening || (i = this.mBarState) == 1 || i == 2) {
            return;
        }
        if (z && this.mHasVibratedOnOpen) {
            return;
        }
        performHapticFeedback(12);
        this.mHasVibratedOnOpen = true;
        this.mShadeLog.v("Vibrating on opening, mHasVibratedOnOpen=true");
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void notifyExpandingFinished() {
        endClosing();
        if (this.mExpanding) {
            int i = 0;
            this.mExpanding = false;
            this.mWindowRootViewBlurInteractor.setTrackingShadeMotion(false);
            NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
            notificationStackScrollLayout.mCheckForLeavebehind = false;
            notificationStackScrollLayout.mIsExpansionChanging = false;
            notificationStackScrollLayout.mAmbientState.mExpansionChanging = false;
            if (!notificationStackScrollLayout.mIsExpanded) {
                notificationStackScrollLayout.mScroller.delegate.abortAnimation();
                notificationStackScrollLayout.setOwnScrollY(0);
                notificationStackScrollLayout.mResetUserExpandedStatesRunnable.run();
                notificationStackScrollLayout.clearTemporaryViewsInGroup(notificationStackScrollLayout, "clearTemporaryViews");
                for (int i2 = 0; i2 < notificationStackScrollLayout.getChildCount(); i2++) {
                    ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i2);
                    if (expandableView instanceof ExpandableNotificationRow) {
                        notificationStackScrollLayout.clearTemporaryViewsInGroup(((ExpandableNotificationRow) expandableView).mChildrenContainer, "clearTemporaryViewsInGroup(row.getChildrenContainer())");
                    }
                }
                for (int i3 = 0; i3 < notificationStackScrollLayout.getChildCount(); i3++) {
                    ExpandableView expandableView2 = (ExpandableView) notificationStackScrollLayout.getChildAt(i3);
                    if (expandableView2 instanceof ExpandableNotificationRow) {
                        ((ExpandableNotificationRow) expandableView2).setUserLocked(false);
                    }
                }
                notificationStackScrollLayout.resetAllSwipeState();
            }
            HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) this.mHeadsUpManager;
            if (headsUpManagerImpl.mReleaseOnExpandFinish) {
                headsUpManagerImpl.releaseAllImmediately();
                headsUpManagerImpl.mReleaseOnExpandFinish = false;
            } else {
                Iterator it = headsUpManagerImpl.getAllEntries().toList().iterator();
                while (it.hasNext()) {
                    ((NotificationEntry) it.next()).isSeenInShade = true;
                }
                for (NotificationEntry notificationEntry : headsUpManagerImpl.mEntriesToRemoveAfterExpand) {
                    if (headsUpManagerImpl.isHeadsUpEntry(notificationEntry.key)) {
                        headsUpManagerImpl.removeEntry(notificationEntry.key, "onExpandingFinished");
                    }
                }
            }
            headsUpManagerImpl.mEntriesToRemoveAfterExpand.clear();
            boolean zIsFullyCollapsed = isFullyCollapsed();
            ConversationNotificationManager conversationNotificationManager = this.mConversationNotificationManager;
            conversationNotificationManager.notifPanelCollapsed = zIsFullyCollapsed;
            if (!zIsFullyCollapsed) {
                CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(conversationNotificationManager.states.entrySet());
                ConversationNotificationManager$$ExternalSyntheticLambda0 conversationNotificationManager$$ExternalSyntheticLambda0 = new ConversationNotificationManager$$ExternalSyntheticLambda0(i);
                conversationNotificationManager$$ExternalSyntheticLambda0.f$0 = conversationNotificationManager;
                VarHandle.storeStoreFence();
                FilteringSequence filteringSequenceMapNotNull = SequencesKt.mapNotNull(collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence, conversationNotificationManager$$ExternalSyntheticLambda0);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it2 = filteringSequenceMapNotNull.iterator();
                while (true) {
                    FilteringSequence.AnonymousClass1 anonymousClass1 = (FilteringSequence.AnonymousClass1) it2;
                    if (!anonymousClass1.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) anonymousClass1.next();
                    linkedHashMap.put(pair.component1(), pair.component2());
                }
                Map mapOptimizeReadOnlyMap = MapsKt.optimizeReadOnlyMap(linkedHashMap);
                ConcurrentHashMap concurrentHashMap = conversationNotificationManager.states;
                ConversationNotificationManager$onNotificationPanelExpandStateChanged$1 conversationNotificationManager$onNotificationPanelExpandStateChanged$1 = new ConversationNotificationManager$onNotificationPanelExpandStateChanged$1();
                conversationNotificationManager$onNotificationPanelExpandStateChanged$1.$expanded = mapOptimizeReadOnlyMap;
                VarHandle.storeStoreFence();
                concurrentHashMap.replaceAll(conversationNotificationManager$onNotificationPanelExpandStateChanged$1);
                Iterator it3 = SequencesKt.mapNotNull(CollectionsKt.asSequence(mapOptimizeReadOnlyMap.values()), new ConversationNotificationManager$$ExternalSyntheticLambda1(i)).iterator();
                while (true) {
                    FilteringSequence.AnonymousClass1 anonymousClass12 = (FilteringSequence.AnonymousClass1) it3;
                    if (!anonymousClass12.hasNext()) {
                        break;
                    } else {
                        ConversationNotificationManager.resetBadgeUi((ExpandableNotificationRow) anonymousClass12.next());
                    }
                }
            }
            this.mIsExpandingOrCollapsing = false;
            MediaHierarchyManager mediaHierarchyManager = this.mMediaHierarchyManager;
            if (mediaHierarchyManager.collapsingShadeFromQS) {
                mediaHierarchyManager.collapsingShadeFromQS = false;
                MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, true, 2);
            }
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            mediaHierarchyManager.setQsExpanded(quickSettingsControllerImpl.getExpanded());
            if (isFullyCollapsed()) {
                NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(5);
                notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
                VarHandle.storeStoreFence();
                DejankUtils.postAfterTraversal(notificationPanelViewController$$ExternalSyntheticLambda27);
                NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda272 = new NotificationPanelViewController$$ExternalSyntheticLambda27(6);
                notificationPanelViewController$$ExternalSyntheticLambda272.f$0 = this;
                VarHandle.storeStoreFence();
                this.mView.postOnAnimation(notificationPanelViewController$$ExternalSyntheticLambda272);
            } else {
                setListening$1(true);
            }
            if (this.mBarState != 0) {
                ShadeLogger shadeLogger = this.mShadeLog;
                shadeLogger.d("onExpandingFinished called");
                if (this.mSplitShadeEnabled && !quickSettingsControllerImpl.getExpanded()) {
                    shadeLogger.d("onExpandingFinished called before QS got expanded");
                }
                quickSettingsControllerImpl.setExpandImmediate(false);
            }
            setShowShelfOnly(false);
            quickSettingsControllerImpl.mTwoFingerExpandPossible = false;
            NotificationPanelViewController notificationPanelViewController = this.mShadeHeadsUpTracker.this$0;
            notificationPanelViewController.mTrackedHeadsUpNotification = null;
            for (int i4 = 0; i4 < notificationPanelViewController.mTrackingHeadsUpListeners.size(); i4++) {
                ((Consumer) notificationPanelViewController.mTrackingHeadsUpListeners.get(i4)).accept(null);
            }
            this.mExpandingFromHeadsUp = false;
            setPanelScrimMinFraction(0.0f);
            setKeyguardStatusBarAlpha(-1.0f);
        }
    }

    public void notifyExpandingStarted() {
        if (this.mExpanding) {
            return;
        }
        DejankUtils.notifyRendererOfExpensiveFrame(this.mView, "notifyExpandingStarted");
        this.mExpanding = true;
        this.mIsExpandingOrCollapsing = true;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean z = quickSettingsControllerImpl.mFullyExpanded;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = quickSettingsControllerImpl.mNotificationStackScrollLayoutController;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mIsExpansionChanging = true;
        notificationStackScrollLayout.mAmbientState.mExpansionChanging = true;
        notificationStackScrollLayoutController.checkSnoozeLeavebehind();
        quickSettingsControllerImpl.mExpandedWhenExpandingStarted = z;
        MediaHierarchyManager mediaHierarchyManager = quickSettingsControllerImpl.mMediaHierarchyManager;
        boolean z2 = z && !quickSettingsControllerImpl.mAnimating;
        if (mediaHierarchyManager.collapsingShadeFromQS != z2) {
            mediaHierarchyManager.collapsingShadeFromQS = z2;
            MediaHierarchyManager.updateDesiredLocation$default(mediaHierarchyManager, true, 2);
        }
        if (quickSettingsControllerImpl.getExpanded()) {
            quickSettingsControllerImpl.onExpansionStarted();
        }
        QS qs = quickSettingsControllerImpl.mQs;
        if (qs == null) {
            return;
        }
        qs.setHeaderListening(true);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor
    public final void onBackPressed() {
        closeQsIfPossible();
    }

    public final void onEmptySpaceClick(float f, float f2) {
        ClockController clockController;
        int i = this.mBarState;
        if (i != 1) {
            if (i == 2 && !this.mQsController.getExpanded()) {
                this.mStatusBarStateController.setState(1, false);
                return;
            }
            return;
        }
        if (this.mDozingOnDown) {
            return;
        }
        this.mShadeLog.v("onMiddleClicked on Keyguard, mDozingOnDown: false");
        DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor = this.mDeviceEntryFaceAuthInteractor;
        deviceEntryFaceAuthInteractor.onNotificationPanelClicked();
        if (deviceEntryFaceAuthInteractor.canFaceAuthRun()) {
            this.mUpdateMonitor.requestActiveUnlock(ActiveUnlockConfig.ActiveUnlockRequestOrigin.UNLOCK_INTENT_LEGACY, "lockScreenEmptySpaceTap");
            return;
        }
        this.mLockscreenGestureLogger.write(188, 0, 0);
        new UiEventLoggerImpl().log(LockscreenGestureLogger.LockscreenUiEvent.LOCKSCREEN_LOCK_SHOW_HINT);
        this.mKeyguardIndicationController.showActionToUnlock();
        KeyguardClockInteractor keyguardClockInteractor = this.mKeyguardClockInteractor;
        WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor = keyguardClockInteractor.wallpaperFocalAreaInteractor;
        if (!((Boolean) wallpaperFocalAreaInteractor.hasFocalArea.getValue()).booleanValue()) {
            ClockEventController clockEventController = keyguardClockInteractor.clockEventController;
            if (clockEventController.isPreview || (clockController = clockEventController.clock) == null) {
                return;
            }
            clockController.getSmallClock().getAnimations().onFidgetTap(f, f2);
            clockController.getLargeClock().getAnimations().onFidgetTap(f, f2);
            return;
        }
        String str = WallpaperFocalAreaInteractor.TAG;
        float f3 = wallpaperFocalAreaInteractor.context.getResources().getFloat(Resources.getSystem().getIdentifier("config_wallpaperMaxScale", "dimen", "android"));
        if (f3 == 0.0f) {
            f3 = 1.0f;
        }
        float f4 = wallpaperFocalAreaInteractor.context.getResources().getDisplayMetrics().widthPixels / 2.0f;
        float f5 = ((f - f4) / f3) + f4;
        float f6 = wallpaperFocalAreaInteractor.context.getResources().getDisplayMetrics().heightPixels / 2.0f;
        float f7 = ((f2 - f6) / f3) + f6;
        WallpaperInteractor wallpaperInteractor = wallpaperFocalAreaInteractor.wallpaperInteractor;
        PointF pointF = new PointF(f5, f7);
        WallpaperRepositoryImpl wallpaperRepositoryImpl = wallpaperInteractor.wallpaperRepository;
        if (WallpaperRepositoryImpl.DEBUG) {
            wallpaperRepositoryImpl.getClass();
            Log.d(WallpaperRepositoryImpl.TAG, "sendTapCommand " + pointF);
        }
        WallpaperManager wallpaperManager = wallpaperRepositoryImpl.wallpaperManager;
        NotificationShadeWindowView notificationShadeWindowView = wallpaperRepositoryImpl.rootView;
        wallpaperManager.sendWallpaperCommand(notificationShadeWindowView != null ? notificationShadeWindowView.getWindowToken() : null, "android.wallpaper.lockscreen_tap", (int) pointF.x, (int) pointF.y, 0, new Bundle());
    }

    public void onFinishInflate() {
        loadDimens();
        NotificationPanelView notificationPanelView = this.mView;
        KeyguardStatusBarViewController keyguardStatusBarViewController = ((DaggerReferenceGlobalRootComponent.KeyguardStatusBarViewComponentImpl) this.mKeyguardStatusBarViewComponentFactory.build((KeyguardStatusBarView) notificationPanelView.findViewById(R.id.keyguard_header), this.mShadeViewStateProvider)).getKeyguardStatusBarViewController();
        this.mKeyguardStatusBarViewController = keyguardStatusBarViewController;
        keyguardStatusBarViewController.init();
        this.mNotificationContainerParent = (NotificationsQuickSettingsContainer) notificationPanelView.findViewById(R.id.notification_container_parent);
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mOnHeightChangedListener = anonymousClass11;
        notificationStackScrollLayout.mOnEmptySpaceClickListener = this.mOnEmptySpaceClickListener;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController2 = quickSettingsControllerImpl.mNotificationStackScrollLayoutController;
        QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = new QuickSettingsControllerImpl.NsslOverscrollTopChangedListener();
        nsslOverscrollTopChangedListener.this$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayout notificationStackScrollLayout2 = notificationStackScrollLayoutController2.mView;
        notificationStackScrollLayout2.mOverscrollTopChangedListener = nsslOverscrollTopChangedListener;
        int i = 2;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda6 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6(i);
        quickSettingsControllerImpl$$ExternalSyntheticLambda6.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout2.mOnStackYChanged = quickSettingsControllerImpl$$ExternalSyntheticLambda6;
        int i2 = 3;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda62 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6(i2);
        quickSettingsControllerImpl$$ExternalSyntheticLambda62.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout2.mScrollListener = quickSettingsControllerImpl$$ExternalSyntheticLambda62;
        JavaAdapter javaAdapter = quickSettingsControllerImpl.mJavaAdapter;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = ((ShadeInteractorImpl) quickSettingsControllerImpl.mShadeInteractor).isExpandToQsEnabled;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda63 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6(0);
        quickSettingsControllerImpl$$ExternalSyntheticLambda63.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, quickSettingsControllerImpl$$ExternalSyntheticLambda63);
        ReadonlyStateFlow readonlyStateFlow = ((CommunalTransitionViewModel) quickSettingsControllerImpl.mCommunalTransitionViewModelLazy.get()).isUmoOnCommunal;
        int i3 = 1;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda64 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6(i3);
        quickSettingsControllerImpl$$ExternalSyntheticLambda64.f$0 = quickSettingsControllerImpl;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, quickSettingsControllerImpl$$ExternalSyntheticLambda64);
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda13 = new NotificationPanelViewController$$ExternalSyntheticLambda13(6);
        notificationPanelViewController$$ExternalSyntheticLambda13.f$0 = notificationStackScrollLayoutController;
        VarHandle.storeStoreFence();
        this.mShadeHeadsUpTracker.addTrackingHeadsUpListener(notificationPanelViewController$$ExternalSyntheticLambda13);
        NotificationWakeUpCoordinator notificationWakeUpCoordinator = this.mWakeUpCoordinator;
        notificationWakeUpCoordinator.stackScrollerController = notificationStackScrollLayoutController;
        NotificationStackScrollLayout notificationStackScrollLayout3 = notificationStackScrollLayoutController.mView;
        notificationWakeUpCoordinator.pulseExpanding = notificationStackScrollLayout3.mAmbientState.isPulseExpanding();
        NotificationWakeUpCoordinator$setStackScroller$1 notificationWakeUpCoordinator$setStackScroller$1 = new NotificationWakeUpCoordinator$setStackScroller$1();
        notificationWakeUpCoordinator$setStackScroller$1.this$0 = notificationWakeUpCoordinator;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout3.mAmbientState.mOnPulseHeightChangedListener = notificationWakeUpCoordinator$setStackScroller$1;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        notificationWakeUpCoordinator.wakeUpListeners.add(anonymousClass6);
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = new NotificationPanelViewController$$ExternalSyntheticLambda0();
        notificationPanelViewController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.mRtlChangeListener = notificationPanelViewController$$ExternalSyntheticLambda0;
        notificationPanelView.setAccessibilityDelegate(this.mAccessibilityDelegate);
        if (this.mSplitShadeEnabled) {
            updateResources();
        }
        this.mTapAgainViewController.init();
        ShadeHeaderController shadeHeaderController = this.mShadeHeaderController;
        shadeHeaderController.init();
        int i4 = 4;
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(i4);
        notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        shadeHeaderController.shadeCollapseAction = notificationPanelViewController$$ExternalSyntheticLambda27;
        KeyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1 = this.mDreamingToLockscreenTransitionViewModel.lockscreenAlpha;
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda132 = new NotificationPanelViewController$$ExternalSyntheticLambda13(5);
        notificationPanelViewController$$ExternalSyntheticLambda132.f$0 = this;
        VarHandle.storeStoreFence();
        CoroutineDispatcher coroutineDispatcher = this.mMainDispatcher;
        JavaAdapterKt.collectFlow(notificationPanelView, keyguardTransitionAnimationFlow$FlowBuilder$sharedFlow74qcysc$$inlined$mapNotNull$1, notificationPanelViewController$$ExternalSyntheticLambda132, coroutineDispatcher);
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = this.mKeyguardTransitionInteractor.transition(new Edge.StateToState(KeyguardState.AOD, KeyguardState.LOCKSCREEN));
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda133 = new NotificationPanelViewController$$ExternalSyntheticLambda13(i3);
        notificationPanelViewController$$ExternalSyntheticLambda133.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, flowTransition, notificationPanelViewController$$ExternalSyntheticLambda133, coroutineDispatcher);
        ReadonlyStateFlow readonlyStateFlow2 = this.mKeyguardInteractor.primaryBouncerShowing;
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda134 = new NotificationPanelViewController$$ExternalSyntheticLambda13(i);
        notificationPanelViewController$$ExternalSyntheticLambda134.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, readonlyStateFlow2, notificationPanelViewController$$ExternalSyntheticLambda134);
        ReadonlyStateFlow readonlyStateFlow3 = this.mShadeAnimationInteractor.isLaunchingActivity;
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda135 = new NotificationPanelViewController$$ExternalSyntheticLambda13(i2);
        notificationPanelViewController$$ExternalSyntheticLambda135.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, readonlyStateFlow3, notificationPanelViewController$$ExternalSyntheticLambda135, coroutineDispatcher);
        ReadonlyStateFlow readonlyStateFlow4 = this.mBrightnessMirrorShowingRepository.isShowing;
        NotificationPanelViewController$$ExternalSyntheticLambda13 notificationPanelViewController$$ExternalSyntheticLambda136 = new NotificationPanelViewController$$ExternalSyntheticLambda13(i4);
        notificationPanelViewController$$ExternalSyntheticLambda136.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(notificationPanelView, readonlyStateFlow4, notificationPanelViewController$$ExternalSyntheticLambda136);
    }

    public void onFlingEnd(boolean z) {
        this.mIsFlinging = false;
        this.mExpectingSynthesizedDown = false;
        this.mLastGesturedOverExpansion = -1.0f;
        setOverExpansion(0.0f);
        setAnimator(null);
        KeyguardStateControllerImpl keyguardStateControllerImpl = this.mKeyguardStateController;
        keyguardStateControllerImpl.mFlingingToDismissKeyguard = false;
        keyguardStateControllerImpl.mFlingingToDismissKeyguardDuringSwipeGesture = false;
        keyguardStateControllerImpl.mSnappingKeyguardBackAfterSwipe = false;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (z) {
            InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) quickSettingsControllerImpl.mInteractionJankMonitorLazy.get();
            if (interactionJankMonitor != null) {
                interactionJankMonitor.cancel(0);
            }
        } else {
            InteractionJankMonitor interactionJankMonitor2 = (InteractionJankMonitor) quickSettingsControllerImpl.mInteractionJankMonitorLazy.get();
            if (interactionJankMonitor2 != null) {
                interactionJankMonitor2.end(0);
            }
            notifyExpandingFinished();
        }
        updateExpansionAndVisibility();
        this.mNotificationStackScrollLayoutController.setPanelFlinging(false);
        this.mShadeLog.d("onFlingEnd called");
        quickSettingsControllerImpl.setExpandImmediate(false);
        ((ShadeRepositoryImpl) this.mShadeRepository).setCurrentFling(null);
    }

    public final void onPanelStateChanged$1(int i) {
        LogBuffer logBuffer = this.mShadeLog.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(17), null);
        ((LogMessageImpl) logMessageObtain).str1 = ShadeExpansionStateManagerKt.panelStateToString(i);
        logBuffer.commit(logMessageObtain);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        quickSettingsControllerImpl.updateExpansionEnabledAmbient();
        NotificationPanelView notificationPanelView = this.mView;
        if (i == 2 && this.mCurrentPanelState != i) {
            quickSettingsControllerImpl.setExpandImmediate(false);
            notificationPanelView.sendAccessibilityEvent(32);
        }
        if (i == 1) {
            if (this.mSplitShadeEnabled && !isKeyguardShowing$1()) {
                quickSettingsControllerImpl.setExpandImmediate(true);
            }
            ShadeControllerImpl.AnonymousClass2 anonymousClass2 = this.mOpenCloseListener;
            if (anonymousClass2 != null) {
                anonymousClass2.this$0.makeExpandedVisible(false);
            }
        }
        if (i == 0) {
            quickSettingsControllerImpl.setExpandImmediate(false);
            notificationPanelView.post(this.mMaybeHideExpandedRunnable);
        }
        this.mCurrentPanelState = i;
    }

    public void onQsSetExpansionHeightCalled(boolean z) {
        requestScrollerTopPaddingUpdate();
        this.mKeyguardStatusBarViewController.updateViewState();
        int i = this.mBarState;
        if (i == 2 || i == 1) {
            positionClockAndNotifications(false);
        }
        if (this.mAccessibilityManager.isEnabled()) {
            this.mView.getRootView().setAccessibilityPaneTitle(determineAccessibilityPaneTitle());
        }
        if (this.mFalsingManager.isUnlockingDisabled() || !z) {
            return;
        }
        this.mFalsingCollector.getClass();
    }

    public final void onSplitShadeEnabledChanged() {
        boolean z = this.mSplitShadeEnabled;
        LogBuffer logBuffer = this.mShadeLog.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(10), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        logBuffer.commit(logMessageObtain);
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        QS qs = quickSettingsControllerImpl.mQs;
        int i = 0;
        if (qs != null) {
            qs.setOverScrollAmount(0);
        }
        ScrimView scrimView = this.mScrimController.mNotificationsScrim;
        if (scrimView != null) {
            scrimView.setTranslationY(0);
        }
        if (!isKeyguardShowing$1() && isPanelExpanded()) {
            quickSettingsControllerImpl.setExpanded(this.mSplitShadeEnabled);
        }
        if (isKeyguardShowing$1() && quickSettingsControllerImpl.getExpanded() && this.mSplitShadeEnabled) {
            this.mStatusBarStateController.setState(2, false);
        }
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(i);
        notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        this.mView.post(notificationPanelViewController$$ExternalSyntheticLambda27);
        quickSettingsControllerImpl.updateQsState$1();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void onStatusBarLongPress(MotionEvent motionEvent) {
        Log.i("NotificationPanelView", "Status Bar was long pressed.");
        boolean z = this.mTouchDisabled;
        ShadeLogger shadeLogger = this.mShadeLog;
        if (z) {
            shadeLogger.d("Touch disabled. Long press expansion ignored.");
            return;
        }
        if (this.mBarState == 1) {
            shadeLogger.d("Lockscreen Status Bar was long pressed. Expansion not supported.");
            return;
        }
        if (DISABLE_LONG_PRESS_EXPAND) {
            Log.i("NotificationPanelView", "Ignoring status Bar long press on virtualized test device.");
            return;
        }
        this.mStatusBarLongPressDowntime = motionEvent.getDownTime();
        if (isTracking()) {
            onTrackingStopped(true);
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.getExpanded()) {
            return;
        }
        performHapticFeedback(12);
        if (!isExpanded() || this.mBarState == 1) {
            shadeLogger.d("Status Bar was long pressed. Expanding to Notifications.");
            expandToNotifications();
        } else {
            shadeLogger.d("Status Bar was long pressed. Expanding to QS.");
            quickSettingsControllerImpl.flingQs(0.0f, 0, null, false);
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void onThemeChanged() {
        this.mConfigurationListener.onThemeChanged();
    }

    public final void onTrackingStarted() {
        endClosing();
        ((ShadeRepositoryImpl) this.mShadeRepository).setLegacyShadeTracking(true);
        ShadeControllerImpl$$ExternalSyntheticLambda4 shadeControllerImpl$$ExternalSyntheticLambda4 = this.mTrackingStartedListener;
        if (shadeControllerImpl$$ExternalSyntheticLambda4 != null) {
            shadeControllerImpl$$ExternalSyntheticLambda4.f$0.runPostCollapseActions();
        }
        notifyExpandingStarted();
        updateExpansionAndVisibility();
        ScrimController scrimController = this.mScrimController;
        scrimController.mDarkenWhileDragging = !((KeyguardStateControllerImpl) scrimController.mKeyguardStateController).mCanDismissLockScreen;
        if (!scrimController.mKeyguardUnlockAnimationController.playingCannedUnlockAnimation) {
            scrimController.mAnimatingPanelExpansionOnUnlock = false;
        }
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (quickSettingsControllerImpl.mFullyExpanded) {
            quickSettingsControllerImpl.setExpandImmediate(true);
            setShowShelfOnly(true);
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mPanelTracking = true;
        notificationStackScrollLayout.mAmbientState.mPanelTracking = true;
        notificationStackScrollLayout.mSwipeHelper.resetExposedMenuView(true, true);
        cancelPendingCollapse();
    }

    public final void onTrackingStopped(boolean z) {
        ((ShadeRepositoryImpl) this.mShadeRepository).setLegacyShadeTracking(false);
        updateExpansionAndVisibility();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (z) {
            notificationStackScrollLayoutController.mView.setOverScrollAmount(0.0f, true, true, true);
        }
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mPanelTracking = false;
        notificationStackScrollLayout.mAmbientState.mPanelTracking = false;
        NotificationShadeDepthController notificationShadeDepthController = this.mDepthController;
        if (notificationShadeDepthController.blursDisabledForUnlock) {
            notificationShadeDepthController.blursDisabledForUnlock = false;
            notificationShadeDepthController.scheduleUpdate();
        }
    }

    public final void performHapticFeedback(int i) {
        MSDLToken mSDLToken = i != 12 ? i != 17 ? null : MSDLToken.FAILURE : MSDLToken.SWIPE_THRESHOLD_INDICATOR;
        if (mSDLToken != null) {
            this.mMSDLPlayer.playToken(mSDLToken, null);
        }
    }

    public final void positionClockAndNotifications(boolean z) {
        boolean zIsKeyguardShowing$1 = isKeyguardShowing$1();
        int i = 0;
        if (zIsKeyguardShowing$1 || z) {
            NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(i);
            notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
            VarHandle.storeStoreFence();
            this.mView.post(notificationPanelViewController$$ExternalSyntheticLambda27);
        }
        this.mNotificationStackScrollLayoutController.mView.mIntrinsicPadding = !zIsKeyguardShowing$1 ? this.mSplitShadeEnabled ? 0 : this.mQsController.getHeaderHeight() : this.mClockPositionResult.stackScrollerPaddingExpanded;
        this.mStackScrollerMeasuringPass++;
        requestScrollerTopPaddingUpdate();
        this.mStackScrollerMeasuringPass = 0;
        this.mAnimateNextPositionUpdate = false;
    }

    public void reInflateViews() {
        debugLog("reInflateViews", new Object[0]);
        updateResources();
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        float f = statusBarStateControllerImpl.mDozeAmount;
        this.mStatusBarStateListener.onDozeAmountChanged(f, statusBarStateControllerImpl.mDozeInterpolator.getInterpolation(f));
    }

    public final void requestScrollerTopPaddingUpdate() {
        int i;
        float fLerp;
        int iMax;
        KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
        boolean z = this.mIsExpandingOrCollapsing;
        float fMax = 0.0f;
        if (isKeyguardShowing$1()) {
            boolean bypassEnabled = keyguardBypassController.getBypassEnabled();
            KeyguardClockPositionAlgorithm.Result result = this.mClockPositionResult;
            if (bypassEnabled) {
                i = this.mHeadsUpInset;
                NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
                if (notificationStackScrollLayoutController.mView.mAmbientState.isPulseExpanding()) {
                    int i2 = result.stackScrollerPadding;
                    float f = notificationStackScrollLayoutController.mView.mAmbientState.mPulseHeight;
                    if (f == 100000.0f) {
                        f = 0.0f;
                    }
                    fLerp = MathUtils.lerp(i, i2, MathUtils.smoothStep(0.0f, r6.mIntrinsicPadding, f));
                    i = (int) fLerp;
                }
            } else if (this.mSplitShadeEnabled) {
                i = result.stackScrollerPadding;
            } else {
                fLerp = ((NotificationContainerBounds) ((StateFlow) this.mKeyguardInteractor.notificationContainerBounds$delegate.getValue()).getValue()).top;
                i = (int) fLerp;
            }
        } else {
            i = 0;
        }
        float f2 = this.mExpandedFraction;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean z2 = quickSettingsControllerImpl.mBarState == 1;
        if (!quickSettingsControllerImpl.mSplitShadeEnabled) {
            if (z2 && (quickSettingsControllerImpl.isExpandImmediate() || (z && quickSettingsControllerImpl.mExpandedWhenExpandingStarted))) {
                int iMax2 = quickSettingsControllerImpl.mMaxExpansionHeight;
                if (z2) {
                    iMax2 = Math.max(i, iMax2);
                }
                iMax = (int) MathUtils.lerp(quickSettingsControllerImpl.mMinExpansionHeight, iMax2, f2);
            } else {
                ValueAnimator valueAnimator = quickSettingsControllerImpl.mSizeChangeAnimator;
                if (valueAnimator != null) {
                    iMax = Math.max(((Integer) valueAnimator.getAnimatedValue()).intValue(), i);
                } else if (z2) {
                    fMax = MathUtils.lerp(i, quickSettingsControllerImpl.mMaxExpansionHeight, quickSettingsControllerImpl.computeExpansionFraction());
                } else {
                    QsFrameTranslateImpl qsFrameTranslateImpl = quickSettingsControllerImpl.mQsFrameTranslateController;
                    float f3 = quickSettingsControllerImpl.mExpansionHeight;
                    qsFrameTranslateImpl.getClass();
                    fMax = Math.max(f3, quickSettingsControllerImpl.mQuickQsHeaderHeight);
                }
            }
            fMax = iMax;
        } else if (z2) {
            fMax = i;
        }
        StateFlowImpl stateFlowImpl = this.mSharedNotificationContainerInteractor._topPosition;
        Float fValueOf = Float.valueOf(fMax);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, fValueOf);
        if (isKeyguardShowing$1() && keyguardBypassController.getBypassEnabled()) {
            quickSettingsControllerImpl.updateExpansion();
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetAlpha() {
        this.mView.setAlpha(1.0f);
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void resetTranslation() {
        this.mView.setTranslationX(0.0f);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViewGroupFade() {
        NotificationPanelView notificationPanelView = this.mView;
        Object tag = notificationPanelView.getTag(R.id.view_group_fade_helper_modified_views);
        if ((tag instanceof KMappedMarker) && !(tag instanceof KMutableSet)) {
            TypeIntrinsics.throwCce(tag, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            Set<View> set = (Set) tag;
            Animator animator = (Animator) notificationPanelView.getTag(R.id.view_group_fade_helper_animator);
            if (set == null || animator == null) {
                return;
            }
            animator.cancel();
            Float f = (Float) notificationPanelView.getTag(R.id.view_group_fade_helper_previous_value_tag);
            for (View view : set) {
                Float f2 = (Float) view.getTag(R.id.view_group_fade_helper_restore_tag);
                if (f2 != null) {
                    if (Intrinsics.areEqual(f, view.getAlpha())) {
                        view.setAlpha(f2.floatValue());
                    }
                    if (Intrinsics.areEqual((Boolean) view.getTag(R.id.view_group_fade_helper_hardware_layer), Boolean.TRUE)) {
                        view.setLayerType(0, null);
                        view.setTag(R.id.view_group_fade_helper_hardware_layer, null);
                    }
                    view.setTag(R.id.view_group_fade_helper_restore_tag, null);
                }
            }
            notificationPanelView.setTag(R.id.view_group_fade_helper_modified_views, null);
            notificationPanelView.setTag(R.id.view_group_fade_helper_previous_value_tag, null);
            notificationPanelView.setTag(R.id.view_group_fade_helper_animator, null);
        } catch (ClassCastException e) {
            Intrinsics.sanitizeStackTrace(TypeIntrinsics.class.getName(), e);
            throw e;
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void resetViews(boolean z) {
        this.mGutsManager.closeAndSaveGuts(true, true, true, true);
        if (!z || isFullyCollapsed()) {
            closeQsIfPossible();
        } else {
            animateCollapseQs(true);
        }
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        notificationStackScrollLayoutController.mView.setOverScrollAmount(0.0f, true, z, !z);
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mScroller.delegate.abortAnimation();
        notificationStackScrollLayout.setOwnScrollY(0);
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void setAlpha(int i, boolean z) {
        if (this.mPanelAlpha != i) {
            this.mPanelAlpha = i;
            PropertyAnimator.setProperty(this.mView, this.mPanelAlphaAnimator, i, i == 255 ? this.mPanelAlphaInPropertiesAnimator : this.mPanelAlphaOutPropertiesAnimator, z);
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void setAlphaChangeAnimationEndAction(BrightnessMirrorController$$ExternalSyntheticLambda0 brightnessMirrorController$$ExternalSyntheticLambda0) {
        this.mPanelAlphaEndAction = brightnessMirrorController$$ExternalSyntheticLambda0;
    }

    public final void setAnimator(ValueAnimator valueAnimator) {
        Set set = this.mTestSetOfAnimatorsUsed;
        if (set != null && valueAnimator != null) {
            set.add(valueAnimator);
        }
        this.mHeightAnimator = valueAnimator;
        if (valueAnimator == null && this.mPanelUpdateWhenAnimatorEnds) {
            this.mPanelUpdateWhenAnimatorEnds = false;
            updateExpandedHeightToMaxHeight();
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void setBouncerShowing(boolean z) {
        this.mBouncerShowing = z;
        updateVisibility$3();
    }

    public void setClosing(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, ((ShadeRepositoryImpl) this.mShadeRepository)._legacyIsClosing, null);
        this.mAmbientState.mIsClosing = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b6  */
    @Override // com.android.systemui.shade.ShadeSurface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDozing(boolean r6, boolean r7) {
        /*
            r5 = this;
            boolean r0 = r5.mDozing
            if (r6 != r0) goto L5
            return
        L5:
            com.android.systemui.shade.NotificationPanelView r0 = r5.mView
            r0.mDozing = r6
            r5.mDozing = r6
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r1 = r5.mNotificationStackScrollLayoutController
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r1 = r1.mView
            com.android.systemui.statusbar.notification.stack.AmbientState r2 = r1.mAmbientState
            boolean r3 = r2.mDozing
            if (r3 != r6) goto L16
            goto L21
        L16:
            r2.mDozing = r6
            r1.requestChildrenUpdate()
            com.android.systemui.statusbar.NotificationShelf r2 = r1.mShelf
            r3 = 0
            r1.notifyHeightChangeListener(r2, r3)
        L21:
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r1 = r5.mKeyguardInteractor
            com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r2 = r1.repository
            kotlinx.coroutines.flow.StateFlowImpl r2 = r2._animateBottomAreaDozingTransitions
            r3 = 0
            com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(r7, r2, r3)
            com.android.systemui.statusbar.phone.KeyguardStatusBarViewController r2 = r5.mKeyguardStatusBarViewController
            boolean r4 = r5.mDozing
            r2.mDozing = r4
            r2.updateViewState()
            com.android.systemui.shade.QuickSettingsControllerImpl r2 = r5.mQsController
            boolean r4 = r5.mDozing
            r2.mDozing = r4
            int r2 = r5.mBarState
            r4 = 1
            if (r2 == r4) goto L42
            r4 = 2
            if (r2 != r4) goto L54
        L42:
            com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl r1 = r1.repository
            kotlinx.coroutines.flow.StateFlowImpl r1 = r1._animateBottomAreaDozingTransitions
            com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(r7, r1, r3)
            boolean r1 = r5.mDozing
            if (r1 != 0) goto L54
            if (r7 == 0) goto L54
            com.android.systemui.statusbar.phone.KeyguardStatusBarViewController r1 = r5.mKeyguardStatusBarViewController
            r1.animateKeyguardStatusBarIn()
        L54:
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r6 == 0) goto L5b
            r6 = r2
            goto L5c
        L5b:
            r6 = r1
        L5c:
            com.android.systemui.statusbar.StatusBarStateControllerImpl r3 = r5.mStatusBarStateController
            android.animation.ValueAnimator r4 = r3.mDarkAnimator
            if (r4 == 0) goto L76
            boolean r4 = r4.isRunning()
            if (r4 == 0) goto L76
            if (r7 == 0) goto L71
            float r4 = r3.mDozeAmountTarget
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L71
            goto Lb9
        L71:
            android.animation.ValueAnimator r4 = r3.mDarkAnimator
            r4.cancel()
        L76:
            android.view.View r4 = r3.mView
            if (r4 == 0) goto L80
            boolean r4 = r4.isAttachedToWindow()
            if (r4 != 0) goto L88
        L80:
            boolean r4 = r0.isAttachedToWindow()
            if (r4 == 0) goto L88
            r3.mView = r0
        L88:
            r3.mDozeAmountTarget = r6
            if (r7 == 0) goto Lb6
            float r6 = r3.mDozeAmount
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 == 0) goto L96
            int r7 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r7 != 0) goto La1
        L96:
            boolean r7 = r3.mIsDozing
            if (r7 == 0) goto L9d
            android.view.animation.Interpolator r7 = com.android.app.animation.Interpolators.FAST_OUT_SLOW_IN
            goto L9f
        L9d:
            android.view.animation.Interpolator r7 = com.android.app.animation.Interpolators.TOUCH_RESPONSE_REVERSE
        L9f:
            r3.mDozeInterpolator = r7
        La1:
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto Laf
            boolean r6 = r3.mIsDozing
            if (r6 != 0) goto Laf
            r6 = 1065185444(0x3f7d70a4, float:0.99)
            r3.setDozeAmountInternal(r6)
        Laf:
            android.animation.ObjectAnimator r6 = r3.createDarkAnimator()
            r3.mDarkAnimator = r6
            goto Lb9
        Lb6:
            r3.setDozeAmountInternal(r6)
        Lb9:
            r5.updateKeyguardStatusViewAlignment()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.NotificationPanelViewController.setDozing(boolean, boolean):void");
    }

    public void setExpandedFraction(float f) {
        setExpandedHeight(getMaxPanelTransitionDistance() * f);
    }

    public void setExpandedHeight(float f) {
        debugLog("setExpandedHeight(%.1f)", Float.valueOf(f));
        setExpandedHeightInternal(f);
    }

    public final void setExpandedHeightInternal(float f) {
        if (Float.isNaN(f)) {
            Log.wtf("NotificationPanelView", "ExpandedHeight set to NaN");
        }
        NotificationPanelViewController$$ExternalSyntheticLambda26 notificationPanelViewController$$ExternalSyntheticLambda26 = new NotificationPanelViewController$$ExternalSyntheticLambda26();
        notificationPanelViewController$$ExternalSyntheticLambda26.f$0 = this;
        notificationPanelViewController$$ExternalSyntheticLambda26.f$1 = f;
        VarHandle.storeStoreFence();
        ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).batchApplyWindowLayoutParams(notificationPanelViewController$$ExternalSyntheticLambda26);
    }

    public void setHeadsUpDraggingStartingHeight(int i) {
        float maxPanelHeight;
        float f;
        int i2;
        this.mHeadsUpStartHeight = i;
        if (!this.mSplitShadeEnabled) {
            maxPanelHeight = getMaxPanelHeight();
            f = 0.0f;
            if (maxPanelHeight > 0.0f) {
                i2 = this.mHeadsUpStartHeight;
            }
            setPanelScrimMinFraction(f);
        }
        double d = ((double) i) * 2.5d;
        int maxPanelTransitionDistance = this.mSplitShadeFullTransitionDistance;
        if (d > maxPanelTransitionDistance) {
            maxPanelTransitionDistance = getMaxPanelTransitionDistance();
        }
        maxPanelHeight = maxPanelTransitionDistance;
        i2 = this.mHeadsUpStartHeight;
        f = i2 / maxPanelHeight;
        setPanelScrimMinFraction(f);
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void setImportantForAccessibility(int i) {
        this.mView.setImportantForAccessibility(i);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void setKeyguardStatusBarAlpha(float f) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.mKeyguardStatusBarViewController;
        keyguardStatusBarViewController.mExplicitAlpha = f;
        keyguardStatusBarViewController.updateViewState();
    }

    public final void setListening$1(boolean z) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.mKeyguardStatusBarViewController;
        KeyguardStatusBarViewController.AnonymousClass3 anonymousClass3 = keyguardStatusBarViewController.mBatteryStateChangeCallback;
        BatteryController batteryController = keyguardStatusBarViewController.mBatteryController;
        if (z != keyguardStatusBarViewController.mBatteryListening) {
            keyguardStatusBarViewController.mBatteryListening = z;
            if (z) {
                ((BatteryControllerImpl) batteryController).addCallback(anonymousClass3);
            } else {
                ((BatteryControllerImpl) batteryController).removeCallback(anonymousClass3);
            }
        }
        QS qs = this.mQsController.mQs;
        if (qs != null) {
            qs.setListening(z);
        }
    }

    @Override // com.android.systemui.settings.brightness.domain.interactor.BrightnessMirrorShowingInteractor
    public final void setMirrorShowing(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, this.mBrightnessMirrorShowingRepository._isShowing, null);
    }

    public void setOverExpansion(float f) {
        if (f == this.mOverExpansion) {
            return;
        }
        this.mOverExpansion = f;
        boolean z = this.mSplitShadeEnabled;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (z) {
            int i = (int) f;
            QS qs = quickSettingsControllerImpl.mQs;
            if (qs != null) {
                qs.setOverScrollAmount(i);
            }
            ScrimView scrimView = this.mScrimController.mNotificationsScrim;
            if (scrimView != null) {
                scrimView.setTranslationY(i);
            }
        } else {
            QsFrameTranslateImpl qsFrameTranslateImpl = quickSettingsControllerImpl.mQsFrameTranslateController;
            int i2 = ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).mNavigationBarBottomHeight;
            int i3 = quickSettingsControllerImpl.mAmbientState.mStackTopMargin;
            qsFrameTranslateImpl.getClass();
        }
        this.mNotificationStackScrollLayoutController.setOverExpansion(f);
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void setOverStretchAmount(float f) {
        float height = f / this.mView.getHeight();
        Interpolator interpolator = Interpolators.EMPHASIZED;
        float fExp = (float) (1.0d - Math.exp(height * (-4.0f)));
        if (0.0f > fExp) {
            fExp = 0.0f;
        }
        this.mOverStretchAmount = fExp * this.mMaxOverscrollAmountForPulse;
        positionClockAndNotifications(true);
    }

    public final void setPanelScrimMinFraction(float f) {
        this.mMinFraction = f;
        this.mDepthController.panelPullDownMinFraction = f;
        ScrimController scrimController = this.mScrimController;
        scrimController.getClass();
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("minFraction should not be NaN");
        }
        scrimController.mPanelScrimMinFraction = f;
        scrimController.calculateAndUpdatePanelExpansion();
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void setPulsing(boolean z) {
        this.mPulsing = z;
        DozeParameters dozeParameters = this.mDozeParameters;
        boolean z2 = !dozeParameters.getDisplayNeedsBlanking() && dozeParameters.getAlwaysOn();
        if (z2) {
            this.mAnimateNextPositionUpdate = true;
        }
        if (!this.mPulsing && !this.mDozing) {
            this.mAnimateNextPositionUpdate = false;
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        if (notificationStackScrollLayout.mPulsing || z) {
            notificationStackScrollLayout.mPulsing = z;
            notificationStackScrollLayout.mAmbientState.mPulsing = z;
            notificationStackScrollLayout.mSwipeHelper.mPulsing = z;
            notificationStackScrollLayout.updateNotificationAnimationStates();
            notificationStackScrollLayout.updateAlgorithmHeightAndPadding();
            notificationStackScrollLayout.updateContentHeight();
            notificationStackScrollLayout.requestChildrenUpdate();
            notificationStackScrollLayout.notifyHeightChangeListener(null, z2);
        }
        updateKeyguardStatusViewAlignment();
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void setQsScrimEnabled(boolean z) {
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        boolean z2 = quickSettingsControllerImpl.mScrimEnabled != z;
        quickSettingsControllerImpl.mScrimEnabled = z;
        if (z2) {
            quickSettingsControllerImpl.updateQsState$1();
        }
    }

    public final void setShowShelfOnly(boolean z) {
        boolean z2 = z && !this.mSplitShadeEnabled;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mShouldShowShelfOnly = z2;
        notificationStackScrollLayout.updateAlgorithmLayoutMinHeight();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.android.systemui.shade.ShadeSurface
    public final void setTouchAndAnimationDisabled(boolean z) {
        this.mTouchDisabled = z;
        if (z) {
            cancelHeightAnimator();
            if (isTracking()) {
                onTrackingStopped(true);
            }
            notifyExpandingFinished();
        }
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mAnimationsEnabled = !z;
        notificationStackScrollLayout.updateNotificationAnimationStates();
        if (z) {
            notificationStackScrollLayout.mSwipedOutViews.clear();
            notificationStackScrollLayout.mChildrenToRemoveAnimated.clear();
            notificationStackScrollLayout.clearTemporaryViewsInGroup(notificationStackScrollLayout, "setAnimationsEnabled");
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void showAodUi() {
        setDozing(true, false);
        StatusBarStateControllerImpl statusBarStateControllerImpl = this.mStatusBarStateController;
        statusBarStateControllerImpl.recordHistoricalState(1, statusBarStateControllerImpl.mState, true);
        statusBarStateControllerImpl.updateUpcomingState(1);
        statusBarStateControllerImpl.setState(1, false);
        this.mStatusBarStateListener.onDozeAmountChanged(1.0f, 1.0f);
        setExpandedFraction(1.0f);
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void startExpandLatencyTracking() {
        if (this.mLatencyTracker.isEnabled()) {
            this.mLatencyTracker.onActionStart(0);
            this.mExpandLatencyTracking = true;
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void startInputFocusTransfer() {
        if (this.mCommandQueue.panelsEnabled() && isFullyCollapsed()) {
            this.mExpectingSynthesizedDown = true;
            onTrackingStarted();
            updatePanelExpanded();
        }
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor
    public final void transitionToExpandedShade(long j) {
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        notificationStackScrollLayout.mGoToFullShadeNeedsAnimation = true;
        notificationStackScrollLayout.mGoToFullShadeDelay = j;
        notificationStackScrollLayout.mNeedsAnimation = true;
        notificationStackScrollLayout.requestChildrenUpdate();
        this.mView.requestLayout();
        this.mAnimateNextPositionUpdate = true;
    }

    public final void updateExpandedHeight(float f) {
        boolean zIsTracking = isTracking();
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        if (zIsTracking) {
            this.mVelocityTracker.computeCurrentVelocity(1000);
            notificationStackScrollLayoutController.mView.mAmbientState.mExpandingVelocity = this.mVelocityTracker.getYVelocity();
        }
        if (this.mKeyguardBypassController.getBypassEnabled() && isKeyguardShowing$1()) {
            f = getMaxPanelHeight();
        }
        notificationStackScrollLayoutController.mView.setExpandedHeight(f);
        float f2 = this.mExpandedHeight;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        StackScrollerDecorView stackScrollerDecorView = notificationStackScrollLayout.mEmptyShadeView;
        boolean z = f2 < ((stackScrollerDecorView == null || stackScrollerDecorView.getVisibility() == 8) ? (float) notificationStackScrollLayout.getMinExpansionHeight() : notificationStackScrollLayout.getAppearEndPosition());
        if (z && isKeyguardShowing$1()) {
            z = false;
        }
        if (z != this.mShowIconsWhenExpanded) {
            this.mShowIconsWhenExpanded = z;
            this.mCommandQueue.recomputeDisableFlags(this.mDisplayId, false);
        }
    }

    public final void updateExpandedHeightToMaxHeight() {
        float maxPanelHeight = getMaxPanelHeight();
        if (isFullyCollapsed() || maxPanelHeight == this.mExpandedHeight) {
            return;
        }
        if (isTracking() && !this.mBlockingExpansionForCurrentTouch) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            if (!quickSettingsControllerImpl.mConflictingExpansionGesture || !quickSettingsControllerImpl.getExpanded()) {
                return;
            }
        }
        if (this.mHeightAnimator == null || this.mIsSpringBackAnimation) {
            setExpandedHeight(maxPanelHeight);
        } else {
            this.mPanelUpdateWhenAnimatorEnds = true;
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void updateExpansionAndVisibility() {
        boolean z;
        boolean z2;
        boolean zIsExpanded = isExpanded();
        float f = this.mExpandedFraction;
        boolean zIsTracking = isTracking();
        ShadeExpansionStateManager shadeExpansionStateManager = this.mShadeExpansionStateManager;
        shadeExpansionStateManager.getClass();
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("fraction cannot be NaN");
        }
        int i = shadeExpansionStateManager.state;
        shadeExpansionStateManager.fraction = f;
        shadeExpansionStateManager.expanded = zIsExpanded;
        shadeExpansionStateManager.tracking = zIsTracking;
        if (zIsExpanded) {
            if (i == 0) {
                shadeExpansionStateManager.updateStateInternal(1);
            }
            z2 = f >= 1.0f;
            z = false;
        } else {
            z = true;
            z2 = false;
        }
        if (z2 && !zIsTracking) {
            shadeExpansionStateManager.updateStateInternal(2);
        } else if (z && !zIsTracking && shadeExpansionStateManager.state != 0) {
            shadeExpansionStateManager.updateStateInternal(0);
        }
        ShadeExpansionStateManagerKt.panelStateToString(i);
        ShadeExpansionStateManagerKt.panelStateToString(shadeExpansionStateManager.state);
        if (Trace.isTagEnabled(4096L)) {
            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "panel_expansion"), (int) (100 * f));
            shadeExpansionStateManager.stateLogger.log(ShadeExpansionStateManagerKt.panelStateToString(shadeExpansionStateManager.state));
        }
        ShadeExpansionChangeEvent shadeExpansionChangeEvent = new ShadeExpansionChangeEvent(f, zIsExpanded, zIsTracking);
        Iterator it = shadeExpansionStateManager.expansionListeners.iterator();
        while (it.hasNext()) {
            ((ShadeExpansionListener) it.next()).onPanelExpansionChanged(shadeExpansionChangeEvent);
        }
        boolean zIsExpandedWithoutHeadsUp = isExpandedWithoutHeadsUp();
        QS qs = this.mQsController.mQs;
        if (qs != null) {
            qs.setPanelExpanded(zIsExpandedWithoutHeadsUp);
        }
        updateVisibility$3();
    }

    public final void updateGestureExclusionRect() {
        Region regionCalculateTouchableRegion = this.mShadeTouchableRegionManager.calculateTouchableRegion();
        Rect bounds = (!isFullyCollapsed() || regionCalculateTouchableRegion == null) ? null : regionCalculateTouchableRegion.getBounds();
        if (bounds == null) {
            bounds = EMPTY_RECT;
        }
        this.mView.setSystemGestureExclusionRects(bounds.isEmpty() ? Collections.EMPTY_LIST : Collections.singletonList(bounds));
    }

    public final void updateKeyguardStatusViewAlignment() {
        boolean z = true;
        if (this.mSplitShadeEnabled && ((this.mActiveNotificationsInteractor.getAreAnyNotificationsPresentValue() || this.mMediaDataManager.hasActiveMedia()) && (((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.mNotificationListContainer).this$0.mView.mPulsing || !this.mDozing || !this.mDozeParameters.getAlwaysOn()))) {
            z = false;
        }
        Optional optional = this.mKeyguardUnfoldTransition;
        NotificationPanelViewController$$ExternalSyntheticLambda28 notificationPanelViewController$$ExternalSyntheticLambda28 = new NotificationPanelViewController$$ExternalSyntheticLambda28();
        notificationPanelViewController$$ExternalSyntheticLambda28.f$0 = z;
        VarHandle.storeStoreFence();
        optional.ifPresent(notificationPanelViewController$$ExternalSyntheticLambda28);
    }

    public final void updateMaxHeadsUpTranslation() {
        int height = this.mView.getHeight();
        int i = this.mNavigationBarBottomHeight;
        NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
        AmbientState ambientState = notificationStackScrollLayout.mAmbientState;
        ambientState.mMaxHeadsUpTranslation = height - i;
        HeadsUpAnimator headsUpAnimator = notificationStackScrollLayout.mHeadsUpAnimator;
        headsUpAnimator.headsUpAppearHeightBottom = height;
        headsUpAnimator.stackTopMargin = ambientState.mStackTopMargin;
        notificationStackScrollLayout.requestChildrenUpdate();
    }

    public final void updatePanelExpanded() {
        boolean z = !isFullyCollapsed() || this.mExpectingSynthesizedDown;
        if (isPanelExpanded() != z) {
            StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.mShadeRepository)._legacyExpandedOrAwaitingInputTransfer;
            Boolean boolValueOf = Boolean.valueOf(z);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, boolValueOf);
            updateSystemUiStateFlags();
            if (z) {
                return;
            }
            this.mQsController.closeQsCustomizer();
        }
    }

    @Override // com.android.systemui.shade.ShadeSurface
    public final void updateResources() {
        try {
            Trace.beginSection("NSSLC#updateResources");
            boolean zShouldUseSplitNotificationShade = this.mSplitShadeStateController.shouldUseSplitNotificationShade(this.mResources);
            boolean z = true;
            boolean z2 = this.mSplitShadeEnabled != zShouldUseSplitNotificationShade;
            this.mSplitShadeEnabled = zShouldUseSplitNotificationShade;
            this.mQsController.updateResources();
            this.mNotificationsQSContainerController.updateResources();
            updateKeyguardStatusViewAlignment();
            this.mKeyguardMediaController.refreshMediaPosition("NotificationPanelViewController.updateResources");
            if (z2) {
                HeadsUpManager headsUpManager = this.mHeadsUpManager;
                if (((headsUpManager == null || !((HeadsUpManagerImpl) headsUpManager).mHasPinnedNotification) && !this.mHeadsUpAnimatingAway) || this.mBarState != 0) {
                    z = false;
                }
                if (z) {
                    onPanelStateChanged$1(0);
                }
                onSplitShadeEnabledChanged();
            }
            this.mSplitShadeFullTransitionDistance = this.mResources.getDimensionPixelSize(R.dimen.split_shade_full_transition_distance);
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateSystemUiStateFlags() {
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
        boolean zIsTrue = desktopExperienceFlag.isTrue();
        boolean z = false;
        QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
        if (!zIsTrue) {
            SysUiState flag = this.mSysUiState.setFlag(1073741824L, isPanelExpanded() && !isCollapsing()).setFlag(4L, isFullyExpanded() && !quickSettingsControllerImpl.getExpanded());
            if (isFullyExpanded() && quickSettingsControllerImpl.getExpanded()) {
                z = true;
            }
            ((SysUiStateImpl) flag.setFlag(2048L, z)).commitUpdate();
            return;
        }
        int iIntValue = desktopExperienceFlag.isTrue() ? ((Integer) ((ShadeDisplaysRepositoryImpl) this.mShadeDisplaysRepository.get()).pendingDisplayId.$$delegate_0.getValue()).intValue() : 0;
        StateChange stateChange = new StateChange();
        stateChange.setFlag(1073741824L, isPanelExpanded() && !isCollapsing());
        stateChange.setFlag(4L, isFullyExpanded() && !quickSettingsControllerImpl.getExpanded());
        if (isFullyExpanded() && quickSettingsControllerImpl.getExpanded()) {
            z = true;
        }
        stateChange.setFlag(2048L, z);
        SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor = this.mSysUIStateDisplaysInteractor;
        sysUIStateDisplaysInteractor.getClass();
        sysUIStateDisplaysInteractor.setFlagsExclusivelyToDisplays(Collections.singleton(Integer.valueOf(iIntValue)), stateChange);
    }

    @Override // com.android.systemui.shade.ShadeViewController
    public final void updateTouchableRegion() {
        NotificationPanelView notificationPanelView = this.mView;
        notificationPanelView.requestLayout();
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
        notificationShadeWindowState.forceWindowCollapsed = true;
        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
        NotificationPanelViewController$$ExternalSyntheticLambda27 notificationPanelViewController$$ExternalSyntheticLambda27 = new NotificationPanelViewController$$ExternalSyntheticLambda27(9);
        notificationPanelViewController$$ExternalSyntheticLambda27.f$0 = this;
        VarHandle.storeStoreFence();
        notificationPanelView.post(notificationPanelViewController$$ExternalSyntheticLambda27);
    }

    public final void updateVisibility$3() {
        this.mView.setVisibility((this.mHeadsUpAnimatingAway || this.mHeadsUpPinnedMode || isExpanded() || this.mBouncerShowing) ? 0 : 4);
    }

    public final void collapse(float f, boolean z) {
        if (canBeCollapsed()) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.mQsController;
            if (quickSettingsControllerImpl.getExpanded()) {
                quickSettingsControllerImpl.setExpandImmediate(true);
                setShowShelfOnly(true);
            }
            debugLog("collapse: %s", this);
            if (canBeCollapsed()) {
                cancelHeightAnimator();
                notifyExpandingStarted();
                setClosing(true);
                this.mUpdateFlingOnLayout = false;
                if (z) {
                    this.mNextCollapseSpeedUpFactor = f;
                    this.mView.postDelayed(this.mFlingCollapseRunnable, 120L);
                    return;
                }
                fling(0.0f, f, false, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements ShadeViewStateProvider, ShadeHeadsUpTracker {
        public /* synthetic */ NotificationPanelViewController this$0;

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public void addTrackingHeadsUpListener(Consumer consumer) {
            this.this$0.mTrackingHeadsUpListeners.add(consumer);
        }

        @Override // com.android.systemui.shade.ShadeViewStateProvider
        public float getLockscreenShadeDragProgress() {
            return this.this$0.mQsController.getLockscreenShadeDragProgress();
        }

        @Override // com.android.systemui.shade.ShadeViewStateProvider
        public float getPanelViewExpandedHeight() {
            return this.this$0.mExpandedHeight;
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public ExpandableNotificationRow getTrackedHeadsUpNotification() {
            return this.this$0.mTrackedHeadsUpNotification;
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public void removeTrackingHeadsUpListener(HeadsUpAppearanceController$$ExternalSyntheticLambda0 headsUpAppearanceController$$ExternalSyntheticLambda0) {
            this.this$0.mTrackingHeadsUpListeners.remove(headsUpAppearanceController$$ExternalSyntheticLambda0);
        }

        @Override // com.android.systemui.shade.ShadeHeadsUpTracker
        public void setHeadsUpAppearanceController(HeadsUpAppearanceController headsUpAppearanceController) {
            this.this$0.mHeadsUpAppearanceController = headsUpAppearanceController;
        }

        @Override // com.android.systemui.shade.ShadeViewStateProvider
        public void shouldHeadsUpBeVisible() {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.NotificationPanelViewController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationPanelViewController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    NotificationPanelViewController notificationPanelViewController = this.this$0;
                    notificationPanelViewController.mViewName = notificationPanelViewController.mResources.getResourceName(notificationPanelViewController.mView.getId());
                    break;
                default:
                    NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                    FragmentHostManager fragmentHostManager = notificationPanelViewController2.mFragmentService.getFragmentHostManager(notificationPanelViewController2.mView);
                    QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0.mQsController;
                    quickSettingsControllerImpl.getClass();
                    QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = new QuickSettingsControllerImpl.QsFragmentListener();
                    qsFragmentListener.this$0 = quickSettingsControllerImpl;
                    qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange = 0;
                    VarHandle.storeStoreFence();
                    fragmentHostManager.addTagListener(QS.TAG, qsFragmentListener);
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    notificationPanelViewController3.mStatusBarStateController.addCallback((StatusBarStateController.StateListener) notificationPanelViewController3.mStatusBarStateListener);
                    NotificationPanelViewController notificationPanelViewController4 = this.this$0;
                    notificationPanelViewController4.mStatusBarStateListener.onStateChanged(notificationPanelViewController4.mStatusBarStateController.mState, true);
                    NotificationPanelViewController notificationPanelViewController5 = this.this$0;
                    notificationPanelViewController5.mConfigurationController.addCallback(notificationPanelViewController5.mConfigurationListener);
                    this.this$0.mContentResolver.registerContentObserver(Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "double_tap_sleep_gesture"), false, this.this$0.mDoubleTapToSleepObserver);
                    this.this$0.mDoubleTapToSleepObserver.onChange(true);
                    this.this$0.mConfigurationListener.onThemeChanged();
                    NotificationPanelViewController notificationPanelViewController6 = this.this$0;
                    notificationPanelViewController6.mFalsingManager.addTapListener(notificationPanelViewController6.mFalsingTapListener);
                    this.this$0.mKeyguardIndicationController.init();
                    break;
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            switch (this.$r8$classId) {
                case 0:
                    break;
                default:
                    NotificationPanelViewController notificationPanelViewController = this.this$0;
                    notificationPanelViewController.mContentResolver.unregisterContentObserver(notificationPanelViewController.mDoubleTapToSleepObserver);
                    NotificationPanelViewController notificationPanelViewController2 = this.this$0;
                    FragmentHostManager fragmentHostManager = notificationPanelViewController2.mFragmentService.getFragmentHostManager(notificationPanelViewController2.mView);
                    QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0.mQsController;
                    quickSettingsControllerImpl.getClass();
                    QuickSettingsControllerImpl.QsFragmentListener qsFragmentListener = new QuickSettingsControllerImpl.QsFragmentListener();
                    qsFragmentListener.this$0 = quickSettingsControllerImpl;
                    qsFragmentListener.mLastDisplayIdWithMediaVisibilityChange = 0;
                    VarHandle.storeStoreFence();
                    ArrayList arrayList = (ArrayList) fragmentHostManager.mListeners.get(QS.TAG);
                    if (arrayList != null && arrayList.remove(qsFragmentListener) && arrayList.size() == 0) {
                        fragmentHostManager.mListeners.remove(QS.TAG);
                    }
                    NotificationPanelViewController notificationPanelViewController3 = this.this$0;
                    notificationPanelViewController3.mStatusBarStateController.removeCallback((StatusBarStateController.StateListener) notificationPanelViewController3.mStatusBarStateListener);
                    NotificationPanelViewController notificationPanelViewController4 = this.this$0;
                    notificationPanelViewController4.mConfigurationController.removeCallback(notificationPanelViewController4.mConfigurationListener);
                    NotificationPanelViewController notificationPanelViewController5 = this.this$0;
                    notificationPanelViewController5.mFalsingManager.removeTapListener(notificationPanelViewController5.mFalsingTapListener);
                    break;
            }
        }

        private final void onViewDetachedFromWindow$com$android$systemui$shade$NotificationPanelViewController$2(View view) {
        }
    }
}
