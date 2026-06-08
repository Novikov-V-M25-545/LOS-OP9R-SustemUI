package com.android.systemui.shade;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Fragment;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.provider.Settings;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.ui.controller.MediaHierarchyManager;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.shade.data.repository.ShadeRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.LockscreenShadeTransitionController;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.statusbar.PulseExpansionHandler;
import com.android.systemui.statusbar.QsFrameTranslateImpl;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.AmbientState;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.phone.LockscreenGestureLogger;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.ShadeTouchableRegionManager;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.CastControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import dagger.Lazy;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import javax.inject.Provider;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickSettingsControllerImpl implements QuickSettingsController, Dumpable {
    public final AccessibilityManager mAccessibilityManager;
    public final ActiveNotificationsInteractor mActiveNotificationsInteractor;
    public final AmbientState mAmbientState;
    public boolean mAnimateNextNotificationBounds;
    public boolean mAnimating;
    public boolean mAnimatingHiddenFromCollapsed;
    public boolean mAnimatorExpand;
    public NotificationPanelViewController$$ExternalSyntheticLambda0 mApplyClippingImmediatelyListener;
    public int mBarState;
    public Insets mCachedGestureInsets;
    public int mCachedWindowWidth;
    public final CastControllerImpl mCastController;
    public boolean mCollapsedOnDown;
    public final Lazy mCommunalTransitionViewModelLazy;
    public boolean mConflictingExpansionGesture;
    public final NotificationShadeDepthController mDepthController;
    public final DeviceEntryFaceAuthInteractor mDeviceEntryFaceAuthInteractor;
    public int mDistanceForFullShadeTransition;
    public boolean mDozing;
    public boolean mEnableClipping;
    public boolean mExpandedWhenExpandingStarted;
    public ValueAnimator mExpansionAnimator;
    public boolean mExpansionFromOverscroll;
    public float mExpansionHeight;
    public NotificationPanelViewController$$ExternalSyntheticLambda0 mExpansionHeightListener;
    public NotificationPanelViewController$$ExternalSyntheticLambda0 mExpansionHeightSetToMaxListener;
    public final FalsingManager mFalsingManager;
    public int mFalsingThreshold;
    public NotificationPanelViewController$$ExternalSyntheticLambda0 mFlingQsWithoutClickListener;
    public boolean mFullyExpanded;
    public float mInitialHeightOnTouch;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final Lazy mInteractionJankMonitorLazy;
    public boolean mIsFullWidth;
    public boolean mIsPulseExpansionResettingAnimator;
    public boolean mIsTranslationResettingAnimator;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardBypassController mKeyguardBypassController;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardStatusBarView mKeyguardStatusBar;
    public final Lazy mLargeScreenHeaderHelperLazy;
    public int mLargeScreenShadeHeaderHeight;
    public float mLastOverscroll;
    public boolean mLastShadeFlingWasExpanding;
    public final LightBarControllerImpl mLightBarController;
    public final LockscreenGestureLogger mLockscreenGestureLogger;
    public int mLockscreenNotificationPadding;
    public final LockscreenShadeTransitionController mLockscreenShadeTransitionController;
    public int mMaxExpansionHeight;
    public final MediaDataManager mMediaDataManager;
    public final MediaHierarchyManager mMediaHierarchyManager;
    public final MetricsLogger mMetricsLogger;
    public int mMinExpansionHeight;
    public long mNotificationBoundsAnimationDelay;
    public long mNotificationBoundsAnimationDuration;
    public final NotificationStackScrollLayoutController mNotificationStackScrollLayoutController;
    public int mOneFingerQuickSettingsIntercept;
    public final AnonymousClass2 mOneFingerQuickSettingsInterceptObserver;
    public final NotificationPanelView mPanelView;
    public final Lazy mPanelViewControllerLazy;
    public final PulseExpansionHandler mPulseExpansionHandler;
    public final AnonymousClass1 mQqsHeightListener;
    public QS mQs;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda2 mQsCollapseExpandAction;
    public final FrameLayout mQsFrame;
    public final QsFrameTranslateImpl mQsFrameTranslateController;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda1 mQsHeightListener;
    public final QuickSettingsControllerImpl$$ExternalSyntheticLambda3 mQsScrollListener;
    public VelocityTracker mQsVelocityTracker;
    public float mQuickQsHeaderHeight;
    public final ScreenRecordUxController mRecordingController;
    public final NotificationRemoteInputManager mRemoteInputManager;
    public final Resources mResources;
    public int mScreenCornerRadius;
    public final ScrimController mScrimController;
    public int mScrimCornerRadius;
    public float mShadeExpandedFraction;
    public final ShadeHeaderController mShadeHeaderController;
    public final ShadeInteractor mShadeInteractor;
    public final ShadeLogger mShadeLog;
    public final ShadeRepository mShadeRepository;
    public final ShadeTouchableRegionManager mShadeTouchableRegionManager;
    public ValueAnimator mSizeChangeAnimator;
    public float mSlopMultiplier;
    public boolean mSplitShadeEnabled;
    public int mSplitShadeNotificationsScrimMarginBottom;
    public final SplitShadeStateControllerImpl mSplitShadeStateController;
    public boolean mStackScrollerOverscrolling;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final Provider mStatusBarLongPressGestureDetector;
    public int mStatusBarMinHeight;
    public boolean mTouchAboveFalsingThreshold;
    public int mTouchSlop;
    public int mTrackingPointer;
    public int mTransitionToFullShadePosition;
    public float mTransitioningToFullShadeProgress;
    public float mTranslationForFullShadeTransition;
    public boolean mTwoFingerExpandPossible;
    public boolean mUseLargeScreenShadeHeader;
    public boolean mVisible;
    public final WindowManagerProvider mWindowManagerProvider;
    public boolean mScrimEnabled = true;
    public int mDisplayRightInset = 0;
    public int mDisplayLeftInset = 0;
    public float mShadeExpandedHeight = 0.0f;
    public boolean mExpansionEnabledPolicy = true;
    public boolean mExpansionEnabledAmbient = true;
    public boolean mLastMediaVisibility = false;
    public final Region mInterceptRegion = new Region();
    public final Rect mClippingAnimationEndBounds = new Rect();
    public final Rect mLastClipBounds = new Rect();
    public ValueAnimator mClippingAnimator = null;

    /* JADX INFO: renamed from: com.android.systemui.shade.QuickSettingsControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements QS.QqsHeightListener {
        public /* synthetic */ QuickSettingsControllerImpl this$0;

        @Override // com.android.systemui.plugins.qs.QS.QqsHeightListener
        public final void onQqsHeightChanged() {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            quickSettingsControllerImpl.updateHeightsOnShadeLayoutChange();
            ((NotificationPanelViewController) quickSettingsControllerImpl.mPanelViewControllerLazy.get()).positionClockAndNotifications(false);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.QuickSettingsControllerImpl$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends ContentObserver {
        public final /* synthetic */ SelectedUserInteractor val$selectedUserInteractor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SelectedUserInteractor selectedUserInteractor) {
            super(null);
            this.val$selectedUserInteractor = selectedUserInteractor;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = QuickSettingsControllerImpl.this;
            quickSettingsControllerImpl.mOneFingerQuickSettingsIntercept = LineageSettings.System.getIntForUser(quickSettingsControllerImpl.mPanelView.getContext().getContentResolver(), "qs_quick_pulldown", 0, this.val$selectedUserInteractor.getSelectedUserId());
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.QuickSettingsControllerImpl$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ QuickSettingsControllerImpl this$0;

        public /* synthetic */ AnonymousClass3(QuickSettingsControllerImpl quickSettingsControllerImpl, int i) {
            this.$r8$classId = i;
            this.this$0 = quickSettingsControllerImpl;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mSizeChangeAnimator = null;
                    break;
                default:
                    QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
                    quickSettingsControllerImpl.mClippingAnimator = null;
                    quickSettingsControllerImpl.mIsTranslationResettingAnimator = false;
                    quickSettingsControllerImpl.mIsPulseExpansionResettingAnimator = false;
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LockscreenShadeTransitionCallback {
        public /* synthetic */ QuickSettingsControllerImpl this$0;

        /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void setTransitionToFullShadeAmount(float r7, long r8, boolean r10) {
            /*
                r6 = this;
                com.android.systemui.shade.QuickSettingsControllerImpl r6 = r6.this$0
                com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController r0 = r6.mNotificationStackScrollLayoutController
                r1 = 0
                r2 = 1
                r3 = 0
                if (r10 == 0) goto L20
                boolean r10 = r6.mIsFullWidth
                if (r10 == 0) goto L20
                r6.mAnimateNextNotificationBounds = r2
                r4 = 448(0x1c0, double:2.213E-321)
                r6.mNotificationBoundsAnimationDuration = r4
                r6.mNotificationBoundsAnimationDelay = r8
                float r8 = r6.mTranslationForFullShadeTransition
                int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r8 <= 0) goto L1d
                r8 = r2
                goto L1e
            L1d:
                r8 = r1
            L1e:
                r6.mIsTranslationResettingAnimator = r8
            L20:
                int r8 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r8 <= 0) goto L91
                boolean r8 = r6.mSplitShadeEnabled
                if (r8 == 0) goto L39
                int r8 = r6.mMinExpansionHeight
                int r9 = r6.mMaxExpansionHeight
                com.android.systemui.statusbar.LockscreenShadeTransitionController r10 = r6.mLockscreenShadeTransitionController
                com.android.systemui.statusbar.LockscreenShadeQsTransitionController r10 = r10.qsTransitionController
                float r10 = r10.qsTransitionFraction
                float r8 = android.util.MathUtils.lerp(r8, r9, r10)
                r6.setExpansionHeight(r8)
            L39:
                com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor r8 = r6.mActiveNotificationsInteractor
                boolean r8 = r8.getAreAnyNotificationsPresentValue()
                if (r8 != 0) goto L62
                com.android.systemui.media.controls.domain.pipeline.MediaDataManager r8 = r6.mMediaDataManager
                boolean r8 = r8.hasActiveMedia()
                if (r8 != 0) goto L62
                boolean r8 = r6.isQsFragmentCreated()
                if (r8 == 0) goto L91
                float r8 = r6.getEdgePosition()
                com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r9 = r0.mView
                com.android.systemui.statusbar.notification.stack.AmbientState r9 = r9.mAmbientState
                int r9 = r9.mTopPadding
                float r9 = (float) r9
                float r8 = r8 - r9
                int r9 = r6.getHeaderHeight()
                float r9 = (float) r9
                float r8 = r8 + r9
                goto L92
            L62:
                float r8 = r6.getEdgePosition()
                com.android.systemui.media.controls.ui.controller.KeyguardMediaController r9 = r0.mKeyguardMediaController
                com.android.systemui.statusbar.notification.stack.MediaContainerView r9 = r9.singlePaneContainer
                if (r9 == 0) goto L86
                int r10 = r9.getHeight()
                if (r10 == 0) goto L86
                com.android.systemui.statusbar.StatusBarStateControllerImpl r10 = r0.mStatusBarStateController
                int r10 = r10.mState
                if (r10 == r2) goto L79
                goto L86
            L79:
                int r9 = r9.getHeight()
                com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r10 = r0.mView
                int r0 = r10.mGapHeight
                int r10 = r10.mPaddingBetweenElements
                int r0 = r0 + r10
                int r1 = r0 + r9
            L86:
                float r9 = (float) r1
                float r8 = r8 + r9
                int r9 = r6.mBarState
                if (r9 != r2) goto L92
                int r9 = r6.mLockscreenNotificationPadding
                float r9 = (float) r9
                float r8 = r8 - r9
                goto L92
            L91:
                r8 = r3
            L92:
                android.view.animation.Interpolator r9 = com.android.app.animation.Interpolators.FAST_OUT_SLOW_IN
                int r10 = r6.mDistanceForFullShadeTransition
                float r10 = (float) r10
                float r7 = r7 / r10
                float r7 = android.util.MathUtils.saturate(r7)
                android.view.animation.PathInterpolator r9 = (android.view.animation.PathInterpolator) r9
                float r7 = r9.getInterpolation(r7)
                r6.mTransitioningToFullShadeProgress = r7
                float r7 = android.util.MathUtils.lerp(r3, r8, r7)
                int r7 = (int) r7
                float r8 = r6.mTransitioningToFullShadeProgress
                int r8 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                if (r8 <= 0) goto Lb3
                int r7 = java.lang.Math.max(r2, r7)
            Lb3:
                r6.mTransitionToFullShadePosition = r7
                r6.updateExpansion()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.LockscreenShadeTransitionCallback.setTransitionToFullShadeAmount(float, long, boolean):void");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NsslOverscrollTopChangedListener {
        public /* synthetic */ QuickSettingsControllerImpl this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class QsFragmentListener implements FragmentHostManager.FragmentListener {
        public int mLastDisplayIdWithMediaVisibilityChange;
        public /* synthetic */ QuickSettingsControllerImpl this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
        public final void onFragmentViewCreated(Fragment fragment) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            QS qs = (QS) fragment;
            quickSettingsControllerImpl.mQs = qs;
            qs.setPanelView(quickSettingsControllerImpl.mQsHeightListener);
            quickSettingsControllerImpl.mQs.setCollapseExpandAction(quickSettingsControllerImpl.mQsCollapseExpandAction);
            quickSettingsControllerImpl.mQs.setHeaderClickable(quickSettingsControllerImpl.isExpansionEnabled());
            quickSettingsControllerImpl.mQs.setOverscrolling(quickSettingsControllerImpl.mStackScrollerOverscrolling);
            quickSettingsControllerImpl.mQs.setInSplitShade(quickSettingsControllerImpl.mSplitShadeEnabled);
            quickSettingsControllerImpl.mQs.setIsNotificationPanelFullWidth(quickSettingsControllerImpl.mIsFullWidth);
            quickSettingsControllerImpl.mQs.setQqsHeightListener(quickSettingsControllerImpl.mQqsHeightListener);
            View view = quickSettingsControllerImpl.mQs.getView();
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0();
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            view.addOnLayoutChangeListener(quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda0);
            QS qs2 = quickSettingsControllerImpl.mQs;
            QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda6 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda6(4);
            quickSettingsControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
            VarHandle.storeStoreFence();
            qs2.setCollapsedMediaVisibilityChangedListener(quickSettingsControllerImpl$$ExternalSyntheticLambda6);
            LockscreenShadeTransitionController lockscreenShadeTransitionController = quickSettingsControllerImpl.mLockscreenShadeTransitionController;
            QS qs3 = quickSettingsControllerImpl.mQs;
            lockscreenShadeTransitionController.qS = qs3;
            Objects.requireNonNull(qs3);
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2(0);
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2.f$0 = qs3;
            VarHandle.storeStoreFence();
            QS qs4 = quickSettingsControllerImpl.mQs;
            Objects.requireNonNull(qs4);
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2(1);
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22.f$0 = qs4;
            VarHandle.storeStoreFence();
            QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4 = new QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4();
            quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            QSHeaderBoundsProvider qSHeaderBoundsProvider = new QSHeaderBoundsProvider();
            qSHeaderBoundsProvider.leftProvider = quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2;
            qSHeaderBoundsProvider.heightProvider = quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda22;
            qSHeaderBoundsProvider.boundsOnScreenProvider = quickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda4;
            VarHandle.storeStoreFence();
            quickSettingsControllerImpl.mNotificationStackScrollLayoutController.mView.mQSHeaderBoundsProvider = qSHeaderBoundsProvider;
            quickSettingsControllerImpl.mQs.setScrollListener(quickSettingsControllerImpl.mQsScrollListener);
            ContentResolver contentResolver = quickSettingsControllerImpl.mPanelView.getContext().getContentResolver();
            Uri uriFor = Settings.NameValueTable.getUriFor(LineageSettings.System.CONTENT_URI, "qs_quick_pulldown");
            AnonymousClass2 anonymousClass2 = quickSettingsControllerImpl.mOneFingerQuickSettingsInterceptObserver;
            contentResolver.registerContentObserver(uriFor, false, anonymousClass2, -1);
            anonymousClass2.onChange(true);
            quickSettingsControllerImpl.updateExpansion();
        }

        @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
        public final void onFragmentViewDestroyed(Fragment fragment) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = this.this$0;
            quickSettingsControllerImpl.mPanelView.getContext().getContentResolver().unregisterContentObserver(quickSettingsControllerImpl.mOneFingerQuickSettingsInterceptObserver);
            if (fragment == quickSettingsControllerImpl.mQs) {
                quickSettingsControllerImpl.mNotificationStackScrollLayoutController.mView.mQSHeaderBoundsProvider = null;
                quickSettingsControllerImpl.mQs = null;
            }
        }
    }

    public QuickSettingsControllerImpl(Lazy lazy, NotificationPanelView notificationPanelView, QsFrameTranslateImpl qsFrameTranslateImpl, PulseExpansionHandler pulseExpansionHandler, NotificationRemoteInputManager notificationRemoteInputManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, LightBarControllerImpl lightBarControllerImpl, NotificationStackScrollLayoutController notificationStackScrollLayoutController, LockscreenShadeTransitionController lockscreenShadeTransitionController, NotificationShadeDepthController notificationShadeDepthController, ShadeHeaderController shadeHeaderController, ShadeTouchableRegionManager shadeTouchableRegionManager, dagger.internal.Provider provider, KeyguardStateController keyguardStateController, KeyguardBypassController keyguardBypassController, ScrimController scrimController, MediaDataManager mediaDataManager, MediaHierarchyManager mediaHierarchyManager, AmbientState ambientState, ScreenRecordUxController screenRecordUxController, FalsingManager falsingManager, AccessibilityManager accessibilityManager, LockscreenGestureLogger lockscreenGestureLogger, MetricsLogger metricsLogger, Lazy lazy2, ShadeLogger shadeLogger, DumpManager dumpManager, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, ShadeRepository shadeRepository, ShadeInteractor shadeInteractor, ActiveNotificationsInteractor activeNotificationsInteractor, JavaAdapter javaAdapter, CastControllerImpl castControllerImpl, SplitShadeStateControllerImpl splitShadeStateControllerImpl, Lazy lazy3, Lazy lazy4, WindowManagerProvider windowManagerProvider, SelectedUserInteractor selectedUserInteractor) {
        QuickSettingsControllerImpl$$ExternalSyntheticLambda1 quickSettingsControllerImpl$$ExternalSyntheticLambda1 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda1();
        quickSettingsControllerImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsHeightListener = quickSettingsControllerImpl$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mQqsHeightListener = anonymousClass1;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda2 quickSettingsControllerImpl$$ExternalSyntheticLambda2 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda2(0);
        quickSettingsControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsCollapseExpandAction = quickSettingsControllerImpl$$ExternalSyntheticLambda2;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda3 quickSettingsControllerImpl$$ExternalSyntheticLambda3 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda3();
        quickSettingsControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQsScrollListener = quickSettingsControllerImpl$$ExternalSyntheticLambda3;
        this.mPanelViewControllerLazy = lazy;
        this.mPanelView = notificationPanelView;
        this.mLargeScreenHeaderHelperLazy = lazy4;
        this.mQsFrame = (FrameLayout) notificationPanelView.findViewById(R.id.qs_frame);
        this.mKeyguardStatusBar = (KeyguardStatusBarView) notificationPanelView.findViewById(R.id.keyguard_header);
        Resources resources = notificationPanelView.getResources();
        this.mResources = resources;
        this.mSplitShadeStateController = splitShadeStateControllerImpl;
        this.mSplitShadeEnabled = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(resources);
        this.mQsFrameTranslateController = qsFrameTranslateImpl;
        this.mPulseExpansionHandler = pulseExpansionHandler;
        QuickSettingsControllerImpl$$ExternalSyntheticLambda2 quickSettingsControllerImpl$$ExternalSyntheticLambda22 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda2(1);
        quickSettingsControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        pulseExpansionHandler.pulseExpandAbortListener = quickSettingsControllerImpl$$ExternalSyntheticLambda22;
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mLightBarController = lightBarControllerImpl;
        this.mNotificationStackScrollLayoutController = notificationStackScrollLayoutController;
        this.mLockscreenShadeTransitionController = lockscreenShadeTransitionController;
        this.mDepthController = notificationShadeDepthController;
        this.mShadeHeaderController = shadeHeaderController;
        this.mShadeTouchableRegionManager = shadeTouchableRegionManager;
        this.mStatusBarLongPressGestureDetector = provider;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mScrimController = scrimController;
        this.mMediaDataManager = mediaDataManager;
        this.mMediaHierarchyManager = mediaHierarchyManager;
        this.mAmbientState = ambientState;
        this.mRecordingController = screenRecordUxController;
        this.mFalsingManager = falsingManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mLockscreenGestureLogger = lockscreenGestureLogger;
        this.mMetricsLogger = metricsLogger;
        this.mShadeLog = shadeLogger;
        this.mDeviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.mCastController = castControllerImpl;
        this.mInteractionJankMonitorLazy = lazy2;
        this.mShadeRepository = shadeRepository;
        this.mShadeInteractor = shadeInteractor;
        this.mActiveNotificationsInteractor = activeNotificationsInteractor;
        this.mCommunalTransitionViewModelLazy = lazy3;
        this.mJavaAdapter = javaAdapter;
        LockscreenShadeTransitionCallback lockscreenShadeTransitionCallback = new LockscreenShadeTransitionCallback();
        lockscreenShadeTransitionCallback.this$0 = this;
        VarHandle.storeStoreFence();
        if (!lockscreenShadeTransitionController.callbacks.contains(lockscreenShadeTransitionCallback)) {
            lockscreenShadeTransitionController.callbacks.add(lockscreenShadeTransitionCallback);
        }
        this.mOneFingerQuickSettingsInterceptObserver = new AnonymousClass2(selectedUserInteractor);
        dumpManager.registerDumpable(this);
        this.mWindowManagerProvider = windowManagerProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void applyClippingImmediately(boolean r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.applyClippingImmediately(boolean, int, int, int, int):void");
    }

    public final void beginJankMonitoring(boolean z) {
        InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) this.mInteractionJankMonitorLazy.get();
        if (interactionJankMonitor == null) {
            return;
        }
        interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withView(0, this.mPanelView).setTag(z ? "Expand" : "Collapse"));
    }

    public int calculateBottomCornerRadius(float f) {
        return (int) MathUtils.lerp(f, this.mScrimCornerRadius, Math.min(calculateBottomRadiusProgress(), 1.0f));
    }

    public final int calculateBottomPosition(float f) {
        if (this.mTransitioningToFullShadeProgress > 0.0f) {
            return this.mTransitionToFullShadePosition;
        }
        return (int) MathUtils.lerp(this.mQs.getQsMinExpansionHeight() + ((int) getHeaderTranslation$1()), this.mQs.getDesiredHeight() + (this.mUseLargeScreenShadeHeader ? this.mLargeScreenShadeHeaderHeight : 0), f);
    }

    public float calculateBottomRadiusProgress() {
        return (1.0f - this.mScrimController.mNotificationsScrim.getScaleY()) * 100.0f;
    }

    public final int calculatePanelHeightExpanded(int i) {
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        int height = notificationStackScrollLayoutController.mView.getHeight();
        NotificationStackScrollLayout notificationStackScrollLayout = notificationStackScrollLayoutController.mView;
        float emptyBottomMarginInternal = (height - notificationStackScrollLayout.getEmptyBottomMarginInternal()) - notificationStackScrollLayout.mAmbientState.mTopPadding;
        if (notificationStackScrollLayoutController.getNotGoneChildCount() == 0) {
            StackScrollerDecorView stackScrollerDecorView = notificationStackScrollLayout.mEmptyShadeView;
            if (stackScrollerDecorView == null ? false : stackScrollerDecorView.mIsVisible) {
                emptyBottomMarginInternal = stackScrollerDecorView.getHeight();
            }
        }
        int iIntValue = this.mMaxExpansionHeight;
        ValueAnimator valueAnimator = this.mSizeChangeAnimator;
        if (valueAnimator != null) {
            iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        }
        if (this.mBarState != 1) {
            i = 0;
        }
        float fMax = Math.max(iIntValue, i) + emptyBottomMarginInternal + notificationStackScrollLayout.mTopPaddingOverflow;
        if (fMax > notificationStackScrollLayout.getHeight()) {
            fMax = Math.max(notificationStackScrollLayout.getLayoutMinHeightInternal() + iIntValue, notificationStackScrollLayout.getHeight());
        }
        return (int) fMax;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQs() {
        if (this.mSplitShadeEnabled) {
            this.mShadeLog.d("Closing QS while in split shade");
        }
        ValueAnimator valueAnimator = this.mExpansionAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        setExpansionHeight(this.mMinExpansionHeight);
        setExpandImmediate(false);
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final void closeQsCustomizer() {
        QS qs = this.mQs;
        if (qs != null) {
            qs.closeCustomizer();
        }
    }

    public final float computeExpansionFraction() {
        if (this.mAnimatingHiddenFromCollapsed) {
            return 0.0f;
        }
        return Math.min(1.0f, (this.mExpansionHeight - this.mMinExpansionHeight) / (this.mMaxExpansionHeight - r1));
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("QuickSettingsController:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.print("getExpanded()=");
        indentingPrintWriterAsIndenting.println(getExpanded());
        indentingPrintWriterAsIndenting.print("isExpandImmediate()=");
        indentingPrintWriterAsIndenting.println(isExpandImmediate());
        indentingPrintWriterAsIndenting.print("mAnimateNextNotificationBounds=");
        indentingPrintWriterAsIndenting.println(this.mAnimateNextNotificationBounds);
        indentingPrintWriterAsIndenting.print("mAnimating=");
        indentingPrintWriterAsIndenting.println(this.mAnimating);
        indentingPrintWriterAsIndenting.print("mAnimatingHiddenFromCollapsed=");
        indentingPrintWriterAsIndenting.println(this.mAnimatingHiddenFromCollapsed);
        indentingPrintWriterAsIndenting.print("mAnimatorExpand=");
        indentingPrintWriterAsIndenting.println(this.mAnimatorExpand);
        indentingPrintWriterAsIndenting.print("mBarState=");
        indentingPrintWriterAsIndenting.println(this.mBarState);
        indentingPrintWriterAsIndenting.print("mCachedGestureInsets=");
        indentingPrintWriterAsIndenting.println(this.mCachedGestureInsets);
        indentingPrintWriterAsIndenting.print("mCachedWindowWidth=");
        indentingPrintWriterAsIndenting.println(this.mCachedWindowWidth);
        indentingPrintWriterAsIndenting.print("mClippingAnimationEndBounds=");
        indentingPrintWriterAsIndenting.println(this.mClippingAnimationEndBounds);
        indentingPrintWriterAsIndenting.print("mCollapsedOnDown=");
        indentingPrintWriterAsIndenting.println(this.mCollapsedOnDown);
        indentingPrintWriterAsIndenting.print("mConflictingExpansionGesture=");
        indentingPrintWriterAsIndenting.println(this.mConflictingExpansionGesture);
        indentingPrintWriterAsIndenting.print("mDistanceForFullShadeTransition=");
        indentingPrintWriterAsIndenting.println(this.mDistanceForFullShadeTransition);
        indentingPrintWriterAsIndenting.print("mDisplayLeftInset=");
        indentingPrintWriterAsIndenting.println(this.mDisplayLeftInset);
        indentingPrintWriterAsIndenting.print("mDisplayRightInset=");
        indentingPrintWriterAsIndenting.println(this.mDisplayRightInset);
        indentingPrintWriterAsIndenting.print("mDozing=");
        indentingPrintWriterAsIndenting.println(this.mDozing);
        indentingPrintWriterAsIndenting.print("mEnableClipping=");
        indentingPrintWriterAsIndenting.println(this.mEnableClipping);
        indentingPrintWriterAsIndenting.print("mExpandedWhenExpandingStarted=");
        indentingPrintWriterAsIndenting.println(this.mExpandedWhenExpandingStarted);
        indentingPrintWriterAsIndenting.print("mExpansionEnabledAmbient=");
        indentingPrintWriterAsIndenting.println(this.mExpansionEnabledAmbient);
        indentingPrintWriterAsIndenting.print("mExpansionEnabledPolicy=");
        indentingPrintWriterAsIndenting.println(this.mExpansionEnabledPolicy);
        indentingPrintWriterAsIndenting.print("mExpansionFromOverscroll=");
        indentingPrintWriterAsIndenting.println(this.mExpansionFromOverscroll);
        indentingPrintWriterAsIndenting.print("mExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mExpansionHeight);
        indentingPrintWriterAsIndenting.print("mFalsingThreshold=");
        indentingPrintWriterAsIndenting.println(this.mFalsingThreshold);
        indentingPrintWriterAsIndenting.print("mFullyExpanded=");
        indentingPrintWriterAsIndenting.println(this.mFullyExpanded);
        indentingPrintWriterAsIndenting.print("mInitialHeightOnTouch=");
        indentingPrintWriterAsIndenting.println(this.mInitialHeightOnTouch);
        indentingPrintWriterAsIndenting.print("mInitialTouchX=");
        indentingPrintWriterAsIndenting.println(this.mInitialTouchX);
        indentingPrintWriterAsIndenting.print("mInitialTouchY=");
        indentingPrintWriterAsIndenting.println(this.mInitialTouchY);
        indentingPrintWriterAsIndenting.print("mInterceptRegion=");
        indentingPrintWriterAsIndenting.println(this.mInterceptRegion);
        indentingPrintWriterAsIndenting.print("mIsFullWidth=");
        indentingPrintWriterAsIndenting.println(this.mIsFullWidth);
        indentingPrintWriterAsIndenting.print("mIsPulseExpansionResettingAnimator=");
        indentingPrintWriterAsIndenting.println(this.mIsPulseExpansionResettingAnimator);
        indentingPrintWriterAsIndenting.print("mIsTranslationResettingAnimator=");
        indentingPrintWriterAsIndenting.println(this.mIsTranslationResettingAnimator);
        indentingPrintWriterAsIndenting.print("mLargeScreenShadeHeaderHeight=");
        indentingPrintWriterAsIndenting.println(this.mLargeScreenShadeHeaderHeight);
        indentingPrintWriterAsIndenting.print("mLastClipBounds=");
        indentingPrintWriterAsIndenting.println(this.mLastClipBounds);
        indentingPrintWriterAsIndenting.print("mLastOverscroll=");
        indentingPrintWriterAsIndenting.println(this.mLastOverscroll);
        indentingPrintWriterAsIndenting.print("mLastShadeFlingWasExpanding=");
        indentingPrintWriterAsIndenting.println(this.mLastShadeFlingWasExpanding);
        indentingPrintWriterAsIndenting.print("mLockscreenNotificationPadding=");
        indentingPrintWriterAsIndenting.println(this.mLockscreenNotificationPadding);
        indentingPrintWriterAsIndenting.print("mMaxExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mMaxExpansionHeight);
        indentingPrintWriterAsIndenting.print("mMinExpansionHeight=");
        indentingPrintWriterAsIndenting.println(this.mMinExpansionHeight);
        indentingPrintWriterAsIndenting.print("mNotificationBoundsAnimationDelay=");
        indentingPrintWriterAsIndenting.println(this.mNotificationBoundsAnimationDelay);
        indentingPrintWriterAsIndenting.print("mNotificationBoundsAnimationDuration=");
        indentingPrintWriterAsIndenting.println(this.mNotificationBoundsAnimationDuration);
        indentingPrintWriterAsIndenting.print("mQuickQsHeaderHeight=");
        indentingPrintWriterAsIndenting.println(this.mQuickQsHeaderHeight);
        indentingPrintWriterAsIndenting.print("mScrimCornerRadius=");
        indentingPrintWriterAsIndenting.println(this.mScrimCornerRadius);
        indentingPrintWriterAsIndenting.print("mScrimEnabled=");
        indentingPrintWriterAsIndenting.println(this.mScrimEnabled);
        indentingPrintWriterAsIndenting.print("mScreenCornerRadius=");
        indentingPrintWriterAsIndenting.println(this.mScreenCornerRadius);
        indentingPrintWriterAsIndenting.print("mShadeExpandedFraction=");
        indentingPrintWriterAsIndenting.println(this.mShadeExpandedFraction);
        indentingPrintWriterAsIndenting.print("mShadeExpandedHeight=");
        indentingPrintWriterAsIndenting.println(this.mShadeExpandedHeight);
        indentingPrintWriterAsIndenting.print("mSlopMultiplier=");
        indentingPrintWriterAsIndenting.println(this.mSlopMultiplier);
        indentingPrintWriterAsIndenting.print("mSplitShadeEnabled=");
        indentingPrintWriterAsIndenting.println(this.mSplitShadeEnabled);
        indentingPrintWriterAsIndenting.print("mSplitShadeNotificationsScrimMarginBottom=");
        indentingPrintWriterAsIndenting.println(this.mSplitShadeNotificationsScrimMarginBottom);
        indentingPrintWriterAsIndenting.print("mStackScrollerOverscrolling=");
        indentingPrintWriterAsIndenting.println(this.mStackScrollerOverscrolling);
        indentingPrintWriterAsIndenting.print("mStatusBarMinHeight=");
        indentingPrintWriterAsIndenting.println(this.mStatusBarMinHeight);
        indentingPrintWriterAsIndenting.print("mTouchAboveFalsingThreshold=");
        indentingPrintWriterAsIndenting.println(this.mTouchAboveFalsingThreshold);
        indentingPrintWriterAsIndenting.print("mTouchSlop=");
        indentingPrintWriterAsIndenting.println(this.mTouchSlop);
        indentingPrintWriterAsIndenting.print("mTracking=");
        indentingPrintWriterAsIndenting.println(isTracking());
        indentingPrintWriterAsIndenting.print("mTrackingPointer=");
        indentingPrintWriterAsIndenting.println(this.mTrackingPointer);
        indentingPrintWriterAsIndenting.print("mTransitionToFullShadePosition=");
        indentingPrintWriterAsIndenting.println(this.mTransitionToFullShadePosition);
        indentingPrintWriterAsIndenting.print("mTransitioningToFullShadeProgress=");
        indentingPrintWriterAsIndenting.println(this.mTransitioningToFullShadeProgress);
        indentingPrintWriterAsIndenting.print("mTranslationForFullShadeTransition=");
        indentingPrintWriterAsIndenting.println(this.mTranslationForFullShadeTransition);
        indentingPrintWriterAsIndenting.print("mTwoFingerExpandPossible=");
        indentingPrintWriterAsIndenting.println(this.mTwoFingerExpandPossible);
        indentingPrintWriterAsIndenting.print("mUseLargeScreenShadeHeader=");
        indentingPrintWriterAsIndenting.println(this.mUseLargeScreenShadeHeader);
        indentingPrintWriterAsIndenting.print("mVisible=");
        indentingPrintWriterAsIndenting.println(this.mVisible);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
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
    public final void flingQs(float r12, int r13, final com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda2 r14, boolean r15) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.flingQs(float, int, com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda2, boolean):void");
    }

    public final float getEdgePosition() {
        float f = this.mQuickQsHeaderHeight;
        AmbientState ambientState = this.mAmbientState;
        float f2 = ambientState.mExpansionFraction;
        return Math.max(f * f2, ((ambientState.mStackTopMargin * f2) + ambientState.mStackY) - ambientState.mScrollY);
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean getExpanded() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyIsQsExpanded.$$delegate_0.getValue()).booleanValue();
    }

    public final int getHeaderHeight() {
        if (isQsFragmentCreated()) {
            return this.mQs.getHeaderHeight();
        }
        return 0;
    }

    public final float getHeaderTranslation$1() {
        KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
        if (this.mSplitShadeEnabled) {
            return 0.0f;
        }
        if (this.mBarState == 1 && !keyguardBypassController.getBypassEnabled()) {
            return -this.mQs.getQsMinExpansionHeight();
        }
        float f = this.mShadeExpandedHeight;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        float fCalculateAppearFraction = notificationStackScrollLayoutController.mView.calculateAppearFraction(f);
        float f2 = -this.mExpansionHeight;
        if (this.mBarState == 0) {
            f2 *= 0.175f;
        }
        if (keyguardBypassController.getBypassEnabled() && this.mBarState == 1) {
            float f3 = notificationStackScrollLayoutController.mView.mAmbientState.mPulseHeight;
            if (f3 == 100000.0f) {
                f3 = 0.0f;
            }
            fCalculateAppearFraction = MathUtils.smoothStep(0.0f, r0.mIntrinsicPadding, f3);
            f2 = -this.mQs.getQsMinExpansionHeight();
        }
        return Math.min(0.0f, MathUtils.lerp(f2, 0.0f, Math.min(1.0f, fCalculateAppearFraction)));
    }

    public final float getLockscreenShadeDragProgress() {
        return this.mTransitioningToFullShadeProgress > 0.0f ? this.mLockscreenShadeTransitionController.qsTransitionController.qsTransitionFraction : computeExpansionFraction();
    }

    public int getScrimCornerRadius() {
        return this.mScrimCornerRadius;
    }

    public float getShadeExpandedHeight() {
        return this.mShadeExpandedHeight;
    }

    public boolean isConflictingExpansionGesture() {
        return this.mConflictingExpansionGesture;
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean isCustomizing() {
        return isQsFragmentCreated() && this.mQs.isCustomizing();
    }

    public boolean isExpandImmediate() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyExpandImmediate.$$delegate_0.getValue()).booleanValue();
    }

    public final boolean isExpansionEnabled() {
        if (this.mExpansionEnabledPolicy && this.mExpansionEnabledAmbient) {
            return (this.mRemoteInputManager.isRemoteInputActive() && this.mPanelView.getRootWindowInsets().isVisible(WindowInsets.Type.ime())) ? false : true;
        }
        return false;
    }

    public boolean isOpenQsEvent(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        int actionMasked = motionEvent.getActionMasked();
        boolean z = actionMasked == 5 && pointerCount == 2;
        boolean z2 = actionMasked == 0 && (motionEvent.isButtonPressed(32) || motionEvent.isButtonPressed(64));
        boolean z3 = actionMasked == 0 && (motionEvent.isButtonPressed(2) || motionEvent.isButtonPressed(4));
        float measuredWidth = this.mQs.getView().getMeasuredWidth();
        float x = motionEvent.getX();
        float f = (1.0f * measuredWidth) / 4.0f;
        int i = this.mOneFingerQuickSettingsIntercept;
        return z || ((this.mBarState == 0) && (i == 1 ? !(!this.mQs.getView().isLayoutRtl() ? ((measuredWidth - f) > x ? 1 : ((measuredWidth - f) == x ? 0 : -1)) >= 0 : (x > f ? 1 : (x == f ? 0 : -1)) >= 0) : !(i != 2 || (!this.mQs.getView().isLayoutRtl() ? (x > f ? 1 : (x == f ? 0 : -1)) >= 0 : ((measuredWidth - f) > x ? 1 : ((measuredWidth - f) == x ? 0 : -1)) >= 0)))) || z2 || z3;
    }

    public final boolean isQsFragmentCreated() {
        return this.mQs != null;
    }

    public final boolean isSplitShadeAndTouchXOutsideQs(float f) {
        if (this.mSplitShadeEnabled) {
            return f < this.mQsFrame.getX() || f > this.mQsFrame.getX() + ((float) this.mQsFrame.getWidth());
        }
        return false;
    }

    public boolean isTracking() {
        return ((Boolean) ((ShadeRepositoryImpl) this.mShadeRepository).legacyQsTracking.$$delegate_0.getValue()).booleanValue();
    }

    public boolean isTwoFingerExpandPossible() {
        return this.mTwoFingerExpandPossible;
    }

    public final void onExpansionStarted() {
        ValueAnimator valueAnimator = this.mExpansionAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).cancelHeightAnimator();
        DejankUtils.notifyRendererOfExpensiveFrame(this.mPanelView, "onExpansionStarted");
        float f = this.mExpansionHeight;
        setExpansionHeight(f);
        this.mNotificationStackScrollLayoutController.checkSnoozeLeavebehind();
        if (f != 0.0f || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen) {
            return;
        }
        this.mDeviceEntryFaceAuthInteractor.onShadeExpansionStarted();
    }

    public void onHeightChanged() {
        this.mMaxExpansionHeight = isQsFragmentCreated() ? this.mQs.getDesiredHeight() : 0;
        if (getExpanded() && this.mFullyExpanded) {
            this.mExpansionHeight = this.mMaxExpansionHeight;
            NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = this.mExpansionHeightSetToMaxListener;
            if (notificationPanelViewController$$ExternalSyntheticLambda0 != null) {
                NotificationPanelViewController notificationPanelViewController = notificationPanelViewController$$ExternalSyntheticLambda0.f$0;
                notificationPanelViewController.requestScrollerTopPaddingUpdate();
                notificationPanelViewController.updateExpandedHeightToMaxHeight();
            }
        }
        if (this.mAccessibilityManager.isEnabled()) {
            this.mPanelView.getRootView().setAccessibilityPaneTitle(((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).determineAccessibilityPaneTitle());
        }
        this.mNotificationStackScrollLayoutController.mView.mMaxTopPadding = this.mMaxExpansionHeight;
    }

    public final void setClippingBounds() {
        int i;
        int iSaturate;
        int right;
        int i2;
        QuickSettingsControllerImpl quickSettingsControllerImpl;
        float fComputeExpansionFraction = computeExpansionFraction();
        int iCalculateBottomPosition = calculateBottomPosition(fComputeExpansionFraction);
        int i3 = 1;
        if (this.mSplitShadeEnabled) {
            iSaturate = Math.min(iCalculateBottomPosition, this.mLargeScreenShadeHeaderHeight);
        } else {
            if (this.mTransitioningToFullShadeProgress > 0.0f) {
                i = this.mTransitionToFullShadePosition;
            } else {
                float edgePosition = getEdgePosition();
                if (this.mBarState != 1) {
                    i = (int) edgePosition;
                } else if (this.mKeyguardBypassController.getBypassEnabled()) {
                    i = iCalculateBottomPosition;
                } else {
                    edgePosition = Math.min(iCalculateBottomPosition, edgePosition);
                    i = (int) edgePosition;
                }
            }
            Lazy lazy = this.mPanelViewControllerLazy;
            iSaturate = (int) (i + ((NotificationPanelViewController) lazy.get()).mOverStretchAmount);
            float f = ((NotificationPanelViewController) lazy.get()).mMinFraction;
            if (f > 0.0f && f < 1.0f) {
                iSaturate = (int) (MathUtils.saturate(((this.mShadeExpandedFraction - f) / (1.0f - f)) / f) * iSaturate);
            }
        }
        boolean z = this.mSplitShadeEnabled;
        boolean z2 = (!z && (fComputeExpansionFraction > 0.0f ? 1 : (fComputeExpansionFraction == 0.0f ? 0 : -1)) == 0 && iCalculateBottomPosition > 0) || ((fComputeExpansionFraction > 0.0f ? 1 : (fComputeExpansionFraction == 0.0f ? 0 : -1)) > 0);
        NotificationPanelView notificationPanelView = this.mPanelView;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = this.mNotificationStackScrollLayoutController;
        int height = z ? notificationStackScrollLayoutController.mView.getHeight() + iSaturate + this.mSplitShadeNotificationsScrimMarginBottom : notificationPanelView.getBottom();
        int left = this.mIsFullWidth ? 0 : notificationStackScrollLayoutController.mView.getLeft() + this.mDisplayLeftInset;
        if (this.mIsFullWidth) {
            right = notificationPanelView.getRight();
            i2 = this.mDisplayRightInset;
        } else {
            right = notificationStackScrollLayoutController.mView.getRight();
            i2 = this.mDisplayLeftInset;
        }
        int i4 = right + i2;
        int iMin = Math.min(iSaturate, height);
        if (this.mAnimateNextNotificationBounds && !this.mLastClipBounds.isEmpty()) {
            this.mClippingAnimationEndBounds.set(left, iMin, i4, height);
            Rect rect = this.mLastClipBounds;
            int i5 = rect.left;
            int i6 = rect.top;
            int i7 = rect.right;
            int i8 = rect.bottom;
            ValueAnimator valueAnimator = this.mClippingAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mClippingAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            this.mClippingAnimator.setDuration(this.mNotificationBoundsAnimationDuration);
            this.mClippingAnimator.setStartDelay(this.mNotificationBoundsAnimationDelay);
            ValueAnimator valueAnimator2 = this.mClippingAnimator;
            QuickSettingsControllerImpl$$ExternalSyntheticLambda0 quickSettingsControllerImpl$$ExternalSyntheticLambda0 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda0();
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$1 = i5;
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$2 = i6;
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$3 = i7;
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$4 = i8;
            quickSettingsControllerImpl$$ExternalSyntheticLambda0.f$5 = z2;
            VarHandle.storeStoreFence();
            valueAnimator2.addUpdateListener(quickSettingsControllerImpl$$ExternalSyntheticLambda0);
            this.mClippingAnimator.addListener(new AnonymousClass3(this, i3));
            this.mClippingAnimator.start();
        } else {
            if (this.mClippingAnimator == null) {
                quickSettingsControllerImpl = this;
                quickSettingsControllerImpl.applyClippingImmediately(z2, left, iMin, i4, height);
                quickSettingsControllerImpl.mAnimateNextNotificationBounds = false;
                quickSettingsControllerImpl.mNotificationBoundsAnimationDelay = 0L;
            }
            this.mClippingAnimationEndBounds.set(left, iMin, i4, height);
        }
        quickSettingsControllerImpl = this;
        quickSettingsControllerImpl.mAnimateNextNotificationBounds = false;
        quickSettingsControllerImpl.mNotificationBoundsAnimationDelay = 0L;
    }

    public final void setExpandImmediate(boolean z) {
        if (z != isExpandImmediate()) {
            LogBuffer logBuffer = this.mShadeLog.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(16), null);
            ((LogMessageImpl) logMessageObtain).bool1 = z;
            logBuffer.commit(logMessageObtain);
            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, ((ShadeRepositoryImpl) this.mShadeRepository)._legacyExpandImmediate, null);
        }
    }

    public void setExpanded(boolean z) {
        if (getExpanded() != z) {
            StateFlowImpl stateFlowImpl = ((ShadeRepositoryImpl) this.mShadeRepository)._legacyIsQsExpanded;
            Boolean boolValueOf = Boolean.valueOf(z);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, boolValueOf);
            updateQsState$1();
            NotificationPanelViewController notificationPanelViewController = (NotificationPanelViewController) this.mPanelViewControllerLazy.get();
            notificationPanelViewController.updateExpandedHeightToMaxHeight();
            notificationPanelViewController.updateSystemUiStateFlags();
            NavigationBarView navigationBarView = notificationPanelViewController.mNavigationBarController.getNavigationBarView(notificationPanelViewController.mDisplayId);
            if (navigationBarView != null) {
                navigationBarView.updateSlippery();
            }
            int i = this.mMinExpansionHeight;
            int i2 = this.mMaxExpansionHeight;
            boolean z2 = this.mStackScrollerOverscrolling;
            boolean z3 = this.mAnimatorExpand;
            boolean z4 = this.mAnimating;
            LogBuffer logBuffer = this.mShadeLog.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade", LogLevel.VERBOSE, new ShadeLogger$$ExternalSyntheticLambda0(15), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = "QS Expansion Changed.";
            logMessageImpl.bool1 = z;
            logMessageImpl.int1 = i;
            logMessageImpl.int2 = i2;
            logMessageImpl.bool2 = z2;
            logMessageImpl.bool3 = z3;
            logMessageImpl.long1 = Boolean.compare(z4, false);
            logBuffer.commit(logMessageObtain);
        }
    }

    public final void setExpansionHeight(float f) {
        if (this.mExpansionHeight == f) {
            return;
        }
        int i = this.mMaxExpansionHeight;
        float f2 = i;
        float fMin = Math.min(Math.max(f, this.mMinExpansionHeight), f2);
        this.mFullyExpanded = fMin == f2 && i != 0;
        boolean z = !this.mAnimatorExpand && this.mAnimating;
        if (fMin > this.mMinExpansionHeight && !getExpanded() && !this.mStackScrollerOverscrolling && !this.mDozing && !z) {
            setExpanded(true);
        } else if (fMin <= this.mMinExpansionHeight && getExpanded()) {
            setExpanded(false);
        }
        this.mExpansionHeight = fMin;
        updateExpansion();
        NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = this.mExpansionHeightListener;
        if (notificationPanelViewController$$ExternalSyntheticLambda0 != null) {
            notificationPanelViewController$$ExternalSyntheticLambda0.f$0.onQsSetExpansionHeightCalled(this.mFullyExpanded);
        }
    }

    public void setQs(QS qs) {
        this.mQs = qs;
    }

    public void setStatusBarMinHeight(int i) {
        this.mStatusBarMinHeight = i;
    }

    public final void setTracking(boolean z) {
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, ((ShadeRepositoryImpl) this.mShadeRepository)._legacyQsTracking, null);
    }

    @Override // com.android.systemui.shade.QuickSettingsController
    public final boolean shouldQuickSettingsIntercept(float f, float f2, float f3) {
        int bottom;
        int headerTop;
        QS qs;
        boolean z = this.mBarState == 1;
        if (isExpansionEnabled() && !this.mCollapsedOnDown && ((!z || !this.mKeyguardBypassController.getBypassEnabled()) && !this.mSplitShadeEnabled)) {
            if (z || (qs = this.mQs) == null) {
                KeyguardStatusBarView keyguardStatusBarView = this.mKeyguardStatusBar;
                int top = keyguardStatusBarView.getTop();
                bottom = keyguardStatusBarView.getBottom();
                headerTop = top;
            } else {
                headerTop = qs.getHeaderTop();
                bottom = this.mQs.getHeaderBottom();
            }
            int top2 = (z || this.mQs == null) ? 0 : this.mQsFrame.getTop();
            this.mInterceptRegion.set((int) this.mQsFrame.getX(), headerTop + top2, this.mQsFrame.getWidth() + ((int) this.mQsFrame.getX()), bottom + top2);
            this.mShadeTouchableRegionManager.updateRegionForNotch(this.mInterceptRegion);
            boolean zContains = this.mInterceptRegion.contains((int) f, (int) f2);
            if (!getExpanded()) {
                return zContains;
            }
            if (!zContains) {
                float f4 = 0.0f;
                if (f3 < 0.0f && !isSplitShadeAndTouchXOutsideQs(f)) {
                    if (((NotificationPanelViewController) this.mPanelViewControllerLazy.get()).mIsGestureNavigation && f2 > r11.mView.getHeight() - r11.mNavigationBarBottomHeight) {
                        return false;
                    }
                    NotificationStackScrollLayout notificationStackScrollLayout = this.mNotificationStackScrollLayoutController.mView;
                    int childCount = notificationStackScrollLayout.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i);
                        if (expandableView.getVisibility() != 8) {
                            float translationY = (expandableView.getTranslationY() + expandableView.mActualHeight) - Math.max(expandableView.mClipBottomAmount, expandableView.mBottomOverlap);
                            if (translationY > f4) {
                                f4 = translationY;
                            }
                        }
                    }
                    if (f2 <= f4 + notificationStackScrollLayout.mAmbientState.mStackTranslation || f2 <= this.mQs.getView().getY() + this.mQs.getView().getHeight()) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void traceQsJank(boolean z, boolean z2) {
        InteractionJankMonitor interactionJankMonitor = (InteractionJankMonitor) this.mInteractionJankMonitorLazy.get();
        if (interactionJankMonitor == null) {
            return;
        }
        if (z) {
            interactionJankMonitor.begin(this.mPanelView, 5);
        } else if (z2) {
            interactionJankMonitor.cancel(5);
        } else {
            interactionJankMonitor.end(5);
        }
    }

    public final void trackMovement(MotionEvent motionEvent) {
        VelocityTracker velocityTracker = this.mQsVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateExpansion() {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shade.QuickSettingsControllerImpl.updateExpansion():void");
    }

    public final void updateExpansionEnabledAmbient() {
        AmbientState ambientState = this.mAmbientState;
        this.mExpansionEnabledAmbient = this.mSplitShadeEnabled || ((float) ambientState.mScrollY) <= ((float) ambientState.mTopPadding) - this.mQuickQsHeaderHeight;
        QS qs = this.mQs;
        if (qs != null) {
            qs.setHeaderClickable(isExpansionEnabled());
        }
    }

    public final int updateHeightsOnShadeLayoutChange() {
        int i = this.mMaxExpansionHeight;
        if (isQsFragmentCreated()) {
            updateMinHeight();
            int desiredHeight = this.mQs.getDesiredHeight();
            this.mMaxExpansionHeight = desiredHeight;
            this.mNotificationStackScrollLayoutController.mView.mMaxTopPadding = desiredHeight;
            this.mMediaHierarchyManager.updateTargetState();
        }
        return i;
    }

    public final void updateMinHeight() {
        float f = this.mMinExpansionHeight;
        if (this.mBarState == 1 || this.mSplitShadeEnabled) {
            this.mMinExpansionHeight = 0;
        } else {
            this.mMinExpansionHeight = this.mQs.getQsMinExpansionHeight();
        }
        if (this.mExpansionHeight == f) {
            this.mExpansionHeight = this.mMinExpansionHeight;
        }
    }

    public final void updateQsState$1() {
        QS qs = this.mQs;
        if (qs == null) {
            return;
        }
        qs.setExpanded(getExpanded());
    }

    public final void updateResources() {
        boolean zShouldUseSplitNotificationShade = this.mSplitShadeStateController.shouldUseSplitNotificationShade(this.mResources);
        this.mSplitShadeEnabled = zShouldUseSplitNotificationShade;
        QS qs = this.mQs;
        if (qs != null) {
            qs.setInSplitShade(zShouldUseSplitNotificationShade);
        }
        this.mSplitShadeNotificationsScrimMarginBottom = this.mResources.getDimensionPixelSize(R.dimen.split_shade_notifications_scrim_margin_bottom);
        NotificationPanelView notificationPanelView = this.mPanelView;
        this.mUseLargeScreenShadeHeader = notificationPanelView.getResources().getBoolean(R.bool.config_use_large_screen_shade_header);
        int largeScreenHeaderHeight = ((LargeScreenHeaderHelper) this.mLargeScreenHeaderHelperLazy.get()).getLargeScreenHeaderHeight();
        this.mLargeScreenShadeHeaderHeight = largeScreenHeaderHeight;
        if (!this.mUseLargeScreenShadeHeader) {
            largeScreenHeaderHeight = this.mResources.getDimensionPixelSize(R.dimen.notification_panel_margin_top);
        }
        boolean z = this.mUseLargeScreenShadeHeader;
        ShadeHeaderController shadeHeaderController = this.mShadeHeaderController;
        if (shadeHeaderController.largeScreenActive != z) {
            shadeHeaderController.largeScreenActive = z;
            shadeHeaderController.updateTransition$1();
        }
        this.mAmbientState.mStackTopMargin = largeScreenHeaderHeight;
        this.mQuickQsHeaderHeight = this.mLargeScreenShadeHeaderHeight;
        this.mEnableClipping = this.mResources.getBoolean(R.bool.qs_enable_clipping);
        Context context = notificationPanelView.getContext();
        ((WindowManagerProviderImpl) this.mWindowManagerProvider).getClass();
        WindowMetrics currentWindowMetrics = WindowManagerUtils.getWindowManager(context).getCurrentWindowMetrics();
        this.mCachedGestureInsets = currentWindowMetrics.getWindowInsets().getInsets(WindowInsets.Type.systemGestures());
        this.mCachedWindowWidth = currentWindowMetrics.getBounds().width();
    }
}
