package com.android.systemui.statusbar.notification.stack;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.view.DisplayCutout;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.core.animation.ObjectAnimator;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TrackGroupUtils;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.SystemBarUtils;
import com.android.keyguard.BouncerPanelExpansionCalculator;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper;
import com.android.systemui.SwipeHelper;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.scene.shared.flag.SceneContainerFlag;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.NotificationPanelViewController;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticLambda0;
import com.android.systemui.shade.QSHeaderBoundsProvider;
import com.android.systemui.shade.QuickSettingsControllerImpl;
import com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda2;
import com.android.systemui.shade.QuickSettingsControllerImpl$$ExternalSyntheticLambda6;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.LaunchAnimationParameters;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryWithDismissStats;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.SectionHeaderNodeControllerImpl;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.footer.ui.view.FooterView;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimationEvent;
import com.android.systemui.statusbar.notification.headsup.HeadsUpAnimator;
import com.android.systemui.statusbar.notification.headsup.HeadsUpUtil;
import com.android.systemui.statusbar.notification.row.ActivatableNotificationView;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.StackScrollerDecorView;
import com.android.systemui.statusbar.notification.stack.MagneticNotificationRowManagerImpl;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator;
import com.android.systemui.statusbar.notification.stack.StackStateAnimator.AnonymousClass2;
import com.android.systemui.statusbar.notification.stack.shared.model.ShadeScrollState;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1;
import com.android.systemui.statusbar.notification.stack.ui.viewbinder.SharedNotificationContainerBinder;
import com.android.systemui.statusbar.notification.ui.viewbinder.HeadsUpNotificationViewBinderKt$isHeadsUpAnimatingAway$1$1;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.Assert;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.state.DownstreamObservableState$SubscribedValue;
import com.android.wm.shell.R;
import com.android.wm.shell.animation.FlingAnimationUtils;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import kotlin.collections.EmptyList;
import kotlinx.coroutines.channels.ProducerCoroutine;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationStackScrollLayout extends ViewGroup implements Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    static final float RUBBER_BAND_FACTOR_NORMAL = 0.1f;
    public final AnonymousClass4 collectVisibleLocationsCallable;
    public int mActivePointerId;
    public final ArrayList mAddedHeadsUpChildren;
    public final AmbientState mAmbientState;
    public boolean mAnimateNextTopPaddingChange;
    public boolean mAnimateStackYForContentHeightChange;
    public final ArrayList mAnimationEvents;
    public final HashSet mAnimationFinishedRunnables;
    public boolean mAnimationRunning;
    public boolean mAnimationsEnabled;
    public final Rect mBackgroundAnimationRect;
    public float mBackgroundXFactor;
    public boolean mBackwardScrollable;
    public final RenderEffect mBlurEffect;
    public final RenderNode mBlurNode;
    public int mBottomPadding;
    public boolean mChangePositionInProgress;
    public boolean mCheckForLeavebehind;
    public boolean mChildTransferInProgress;
    public final ArrayList mChildrenChangingPositions;
    public final HashSet mChildrenToAddAnimated;
    public final ArrayList mChildrenToRemoveAnimated;
    public boolean mChildrenUpdateRequested;
    public final AnonymousClass1 mChildrenUpdater;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda3 mClearAllAnimationListener;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 mClearAllFinishedWhilePanelExpandedRunnable;
    public boolean mClearAllInProgress;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda3 mClearAllListener;
    public final HashSet mClearTransientViewsWhenFinished;
    public final Rect mClipRect;
    public int mContentHeight;
    public boolean mContinuousShadowUpdate;
    public NotificationStackScrollLayoutController mController;
    public int mCornerRadius;
    public int mCurrentStackHeight;
    public final boolean mDebugLines;
    public final Paint mDebugPaint;
    public final boolean mDebugRemoveAnimation;
    public Set mDebugTextUsedYPositions;
    public boolean mDisallowDismissInThisMotion;
    public boolean mDisallowScrollingInThisMotion;
    public boolean mDismissUsingRowTranslationX;
    public boolean mDontReportNextOverScroll;
    public int mDownX;
    public StackScrollerDecorView mEmptyShadeView;
    public boolean mEverythingNeedsAnimation;
    public final ExpandHelper mExpandHelper;
    public final AnonymousClass6 mExpandHelperCallback;
    public ExpandableNotificationRow mExpandedGroupView;
    public float mExpandedHeight;
    public final ArrayList mExpandedHeightListeners;
    public boolean mExpandedInThisMotion;
    public boolean mExpandingNotification;
    public ExpandableNotificationRow mExpandingNotificationRow;
    public float mExtraTopInsetForFullShadeTransition;
    public Runnable mFinishScrollingCallback;
    public boolean mFlingAfterUpEvent;
    public FooterView mFooterView;
    public boolean mForceNoOverlappingRendering;
    public View mForcedScroll;
    public boolean mForwardScrollable;
    public final HashSet mFromMoreCardAdditions;
    public int mGapHeight;
    public long mGoToFullShadeDelay;
    public boolean mGoToFullShadeNeedsAnimation;
    public final GroupExpansionManagerImpl mGroupExpansionManager;
    public final GroupMembershipManagerImpl mGroupMembershipManager;
    boolean mHeadsUpAnimatingAway;
    public final HeadsUpNotificationViewBinderKt$isHeadsUpAnimatingAway$1$1 mHeadsUpAnimatingAwayListener;
    public final HeadsUpAnimator mHeadsUpAnimator;
    public final AnonymousClass6 mHeadsUpCallback;
    public final Map mHeadsUpChangeAnimations;
    public boolean mHeadsUpGoingAwayAnimationsAllowed;
    public final ListenerSet mHeadsUpHeightChangedListeners;
    public int mHeadsUpInset;
    public boolean mHideSensitiveNeedsAnimation;
    public Interpolator mHideXInterpolator;
    public boolean mHighPriorityBeforeSpeedBump;
    int mImeInset;
    public boolean mInHeadsUpPinnedMode;
    public float mInitialTouchX;
    public float mInitialTouchY;
    public final AnonymousClass5 mInsetsCallback;
    public float mInterpolatedHideAmount;
    public float mIntrinsicContentHeight;
    public int mIntrinsicPadding;
    public boolean mIsBeingDragged;
    public boolean mIsClipped;
    public boolean mIsExpanded;
    public boolean mIsExpansionChanging;
    public boolean mIsInsetAnimationRunning;
    public final boolean mIsSmallLandscapeLockscreenEnabled;
    public final float mKeyguardBottomPadding;
    public boolean mKeyguardBypassEnabled;
    public String mLastInitViewDumpString;
    public long mLastInitViewElapsedRealtime;
    public int mLastMotionY;
    public float mLastSentAppear;
    public float mLastSentExpandedHeight;
    public String mLastUpdateSidePaddingDumpString;
    public long mLastUpdateSidePaddingElapsedRealtime;
    public LaunchAnimationParameters mLaunchAnimationParams;
    public final Path mLaunchedNotificationClipPath;
    public final float[] mLaunchedNotificationRadii;
    public boolean mLaunchingNotification;
    public boolean mLaunchingNotificationNeedsToBeClipped;
    public float mLinearHideAmount;
    public NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1 mLocationsChangedListener;
    public NotificationStackScrollLogger mLogger;
    public int mMaxDisplayedNotifications;
    public int mMaxLayoutHeight;
    public float mMaxOverScroll;
    public int mMaxScrollAfterExpand;
    public int mMaxTopPadding;
    public int mMaximumVelocity;
    public int mMinInteractionHeight;
    public float mMinTopOverScrollToEscape;
    public int mMinimumPaddings;
    public int mMinimumSpacingBetweenChildren;
    public int mMinimumVelocity;
    public boolean mNeedViewResizeAnimation;
    public boolean mNeedsAnimation;
    public final Path mNegativeRoundedClipPath;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda1 mNotGoneIndexComparator;
    public NotificationStackSizeCalculator mNotificationStackSizeCalculator;
    public final AnonymousClass9 mObservableLeft;
    public final AnonymousClass6 mOnChildHeightChangedListener;
    public final AnonymousClass7 mOnChildSensitivityChangedListener;
    public NotificationPanelViewController$$ExternalSyntheticLambda0 mOnEmptySpaceClickListener;
    public NotificationPanelViewController.AnonymousClass11 mOnHeightChangedListener;
    public SharedNotificationContainerBinder.AnonymousClass3 mOnHeightChangedRunnable;
    public SharedNotificationContainerBinder.AnonymousClass3 mOnKeyguardTopLevelNotificationRemovedRunnable;
    public QuickSettingsControllerImpl$$ExternalSyntheticLambda6 mOnStackYChanged;
    public boolean mOnlyScrollingInThisMotion;
    public final AnonymousClass3 mOutlineProvider;
    public float mOverScrolledBottomPixels;
    public float mOverScrolledTopPixels;
    public int mOverflingDistance;
    public QuickSettingsControllerImpl.NsslOverscrollTopChangedListener mOverscrollTopChangedListener;
    public int mOwnScrollY;
    public int mPaddingBetweenElements;
    public boolean mPanelTracking;
    public boolean mPulsing;
    public QSHeaderBoundsProvider mQSHeaderBoundsProvider;
    public float mQsExpansionFraction;
    public boolean mQsFullScreen;
    public final Rect mQsHeaderBound;
    public int mQsScrollBoundaryPosition;
    public int mQsTilePadding;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda3 mReflingAndAnimateScroll;
    public Rect mRequestedClipBounds;
    public NotificationStackScrollLayoutController$$ExternalSyntheticLambda5 mResetUserExpandedStatesRunnable;
    public final float[] mRoundedClipCornerRadii;
    public final Path mRoundedClipPath;
    public int mRoundedRectClippingBottom;
    public int mRoundedRectClippingLeft;
    public int mRoundedRectClippingRight;
    public int mRoundedRectClippingTop;
    public int mRoundedRectClippingYTranslation;
    public final AnonymousClass1 mRunningAnimationUpdater;
    public final AnonymousClass6 mScrollAdapter;
    public QuickSettingsControllerImpl$$ExternalSyntheticLambda6 mScrollListener;
    public final ScrollViewFields mScrollViewFields;
    public boolean mScrollable;
    public boolean mScrolledToTopOnFirstDown;
    public OverScrollerWrapper mScroller;
    public boolean mScrollingEnabled;
    public final NotificationSection[] mSections;
    public final NotificationSectionsManager mSectionsManager;
    public boolean mShadeNeedsToClose;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda0 mShadowUpdater;
    public NotificationShelf mShelf;
    public boolean mShouldShowShelfOnly;
    public boolean mShouldSkipTopPaddingAnimationAfterFold;
    public boolean mShouldUseRoundedRectClipping;
    public boolean mShouldUseSplitNotificationShade;
    public int mSidePaddings;
    public boolean mSkinnyNotifsInLandscape;
    public float mSlopMultiplier;
    public boolean mSpeedBumpIndexDirty;
    public final int mSplitShadeMinContentHeight;
    public SplitShadeStateControllerImpl mSplitShadeStateController;
    public final StackScrollAlgorithm mStackScrollAlgorithm;
    public final StackStateAnimator mStateAnimator;
    int mStatusBarHeight;
    public int mStatusBarState;
    public boolean mSuppressChildrenMeasureAndLayout;
    public NotificationSwipeHelper mSwipeHelper;
    public final ArrayList mSwipedOutViews;
    public final float[] mTempFloat2;
    public final int[] mTempInt2;
    public final ArrayList mTmpHeadsUpChangeAnimations;
    public final ArrayList mTmpNonOverlapChildren;
    public final Rect mTmpRect;
    public final ArrayList mTmpSortedChildren;
    public final ArrayDeque mTmpStack;
    public ExpandableNotificationRow mTopHeadsUpRow;
    public boolean mTopPaddingNeedsAnimation;
    public float mTopPaddingOverflow;
    public NotificationStackScrollLayoutController.TouchHandler mTouchHandler;
    public boolean mTouchIsClick;
    public int mTouchSlop;
    public VelocityTracker mVelocityTracker;
    public final NotificationStackScrollLayout$$ExternalSyntheticLambda1 mViewPositionComparator;
    public int mWaterfallTopInset;
    public boolean mWillExpand;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationStackScrollLayout this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:130:0x029a  */
        /* JADX WARN: Removed duplicated region for block: B:236:0x04a3  */
        /* JADX WARN: Removed duplicated region for block: B:259:0x057a  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x011e  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onPreDraw() {
            /*
                Method dump skipped, instruction units count: 2360
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.AnonymousClass1.onPreDraw():boolean");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Callable {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            int i = NotificationStackScrollLayout.$r8$clinit;
            notificationStackScrollLayout.getClass();
            HashMap map = new HashMap();
            int childCount = notificationStackScrollLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                ExpandableView expandableView = (ExpandableView) notificationStackScrollLayout.getChildAt(i2);
                if (expandableView instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) expandableView).collectVisibleLocations(map);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        public boolean canChildBeExpanded(ExpandableView expandableView) {
            if (!(expandableView instanceof ExpandableNotificationRow)) {
                return false;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (!expandableNotificationRow.isExpandable() || expandableNotificationRow.areGutsExposed()) {
                return false;
            }
            return this.this$0.mIsExpanded || !expandableNotificationRow.mPinnedStatus.isPinned();
        }

        public void expansionStateChanged(boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            notificationStackScrollLayout.mExpandingNotification = z;
            if (notificationStackScrollLayout.mExpandedInThisMotion) {
                return;
            }
            notificationStackScrollLayout.mMaxScrollAfterExpand = notificationStackScrollLayout.getOwnScrollY();
            notificationStackScrollLayout.mExpandedInThisMotion = true;
        }

        public void setUserExpandedChild(View view, boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (!z || !notificationStackScrollLayout.onKeyguard()) {
                    expandableNotificationRow.setUserExpanded(z, true);
                    expandableNotificationRow.onExpandedByGesture(z);
                } else {
                    expandableNotificationRow.setUserLocked(false);
                    notificationStackScrollLayout.updateContentHeight();
                    notificationStackScrollLayout.notifyHeightChangeListener(expandableNotificationRow, false);
                }
            }
        }

        public void setUserLockedChild(View view, boolean z) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (view instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) view).setUserLocked(z);
            }
            notificationStackScrollLayout.cancelLongPress();
            notificationStackScrollLayout.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements PipelineEntry.OnSensitivityChangedListener {
        public /* synthetic */ NotificationStackScrollLayout this$0;

        @Override // com.android.systemui.statusbar.notification.collection.PipelineEntry.OnSensitivityChangedListener
        public final void onSensitivityChanged(NotificationEntry notificationEntry) {
            NotificationStackScrollLayout notificationStackScrollLayout = this.this$0;
            if (notificationStackScrollLayout.mAnimationsEnabled) {
                notificationStackScrollLayout.mHideSensitiveNeedsAnimation = true;
                notificationStackScrollLayout.requestChildrenUpdate();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnimationEvent {
        public static final AnimationFilter[] FILTERS;
        public static final int[] LENGTHS;
        public final int animationType;
        public final AnimationFilter filter;
        public boolean headsUpFromBottom;
        public boolean headsUpHasStatusBarChip;
        public final long length;
        public final ExpandableView mChangingView;
        public View viewAfterChangingView;

        static {
            AnimationFilter animationFilter = new AnimationFilter();
            animationFilter.animateAlpha = true;
            animationFilter.animateHeight = true;
            animationFilter.animateTopInset = true;
            animationFilter.animateY = true;
            animationFilter.animateZ = true;
            AnimationFilter animationFilter2 = new AnimationFilter();
            animationFilter2.animateAlpha = true;
            animationFilter2.animateHeight = true;
            animationFilter2.animateTopInset = true;
            animationFilter2.animateY = true;
            animationFilter2.animateZ = true;
            AnimationFilter animationFilter3 = new AnimationFilter();
            animationFilter3.animateHeight = true;
            animationFilter3.animateTopInset = true;
            animationFilter3.animateY = true;
            animationFilter3.animateZ = true;
            AnimationFilter animationFilter4 = new AnimationFilter();
            animationFilter4.animateHeight = true;
            animationFilter4.animateTopInset = true;
            animationFilter4.animateY = true;
            animationFilter4.animateZ = true;
            AnimationFilter animationFilter5 = new AnimationFilter();
            animationFilter5.animateZ = true;
            AnimationFilter animationFilter6 = new AnimationFilter();
            AnimationFilter animationFilter7 = new AnimationFilter();
            animationFilter7.animateAlpha = true;
            animationFilter7.animateHeight = true;
            animationFilter7.animateTopInset = true;
            animationFilter7.animateY = true;
            animationFilter7.animateZ = true;
            AnimationFilter animationFilter8 = new AnimationFilter();
            animationFilter8.animateHeight = true;
            animationFilter8.animateTopInset = true;
            animationFilter8.animateY = true;
            animationFilter8.animateZ = true;
            animationFilter8.hasDelays = true;
            AnimationFilter animationFilter9 = new AnimationFilter();
            animationFilter9.animateHideSensitive = true;
            AnimationFilter animationFilter10 = new AnimationFilter();
            animationFilter10.animateHeight = true;
            animationFilter10.animateTopInset = true;
            animationFilter10.animateY = true;
            animationFilter10.animateZ = true;
            AnimationFilter animationFilter11 = new AnimationFilter();
            animationFilter11.animateAlpha = true;
            animationFilter11.animateHeight = true;
            animationFilter11.animateTopInset = true;
            animationFilter11.animateY = true;
            animationFilter11.animateZ = true;
            AnimationFilter animationFilter12 = new AnimationFilter();
            animationFilter12.animateHeight = true;
            animationFilter12.animateTopInset = true;
            animationFilter12.animateY = true;
            animationFilter12.animateZ = true;
            AnimationFilter animationFilter13 = new AnimationFilter();
            animationFilter13.animateHeight = true;
            animationFilter13.animateTopInset = true;
            animationFilter13.animateY = true;
            animationFilter13.animateZ = true;
            animationFilter13.hasDelays = true;
            AnimationFilter animationFilter14 = new AnimationFilter();
            animationFilter14.animateHeight = true;
            animationFilter14.animateTopInset = true;
            animationFilter14.animateY = true;
            animationFilter14.animateZ = true;
            animationFilter14.hasDelays = true;
            AnimationFilter animationFilter15 = new AnimationFilter();
            animationFilter15.animateHeight = true;
            animationFilter15.animateTopInset = true;
            animationFilter15.animateY = true;
            animationFilter15.animateZ = true;
            AnimationFilter animationFilter16 = new AnimationFilter();
            animationFilter16.animateAlpha = true;
            animationFilter16.animateHideSensitive = true;
            animationFilter16.animateHeight = true;
            animationFilter16.animateTopInset = true;
            animationFilter16.animateY = true;
            animationFilter16.animateZ = true;
            AnimationFilter animationFilter17 = new AnimationFilter();
            animationFilter17.animateHeight = true;
            animationFilter17.animateTopInset = true;
            animationFilter17.animateY = true;
            animationFilter17.animateZ = true;
            animationFilter17.hasDelays = true;
            AnimationFilter animationFilter18 = new AnimationFilter();
            animationFilter18.animateHeight = true;
            animationFilter18.animateTopInset = true;
            animationFilter18.animateY = true;
            animationFilter18.animateZ = true;
            animationFilter18.hasDelays = true;
            FILTERS = new AnimationFilter[]{animationFilter, animationFilter2, animationFilter3, animationFilter4, animationFilter5, animationFilter6, animationFilter7, animationFilter8, animationFilter9, animationFilter10, animationFilter11, animationFilter12, animationFilter13, animationFilter14, animationFilter15, animationFilter16, animationFilter17, animationFilter18};
            LENGTHS = new int[]{464, 464, 360, 360, 220, 220, 360, 448, 360, 360, 360, 400, 400, 400, 360, 360, 400, 400};
        }

        public AnimationEvent(ExpandableView expandableView, int i) {
            this(expandableView, i, LENGTHS[i]);
        }

        public AnimationEvent(ExpandableView expandableView, int i, long j) {
            AnimationFilter animationFilter = FILTERS[i];
            AnimationUtils.currentAnimationTimeMillis();
            this.mChangingView = expandableView;
            this.animationType = i;
            this.length = j;
            this.filter = animationFilter;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r11v17, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$9] */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda1] */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda1] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$3] */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$5] */
    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.ScaleGestureDetector$OnScaleGestureListener, com.android.systemui.ExpandHelper$2] */
    public NotificationStackScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        final int i = 0;
        this.mShadeNeedsToClose = false;
        this.mCurrentStackHeight = Integer.MAX_VALUE;
        this.mActivePointerId = -1;
        this.mImeInset = 0;
        ScrollViewFields scrollViewFields = new ScrollViewFields();
        scrollViewFields.scrollState = new ShadeScrollState();
        final int i2 = 1;
        scrollViewFields.interactive = true;
        this.mScrollViewFields = scrollViewFields;
        this.mChildrenToAddAnimated = new HashSet();
        this.mAddedHeadsUpChildren = new ArrayList();
        this.mChildrenToRemoveAnimated = new ArrayList();
        this.mChildrenChangingPositions = new ArrayList();
        this.mFromMoreCardAdditions = new HashSet();
        this.mAnimationEvents = new ArrayList();
        this.mSwipedOutViews = new ArrayList();
        this.mAnimationsEnabled = false;
        this.mSpeedBumpIndexDirty = true;
        new CopyOnWriteArrayList();
        this.mHeadsUpHeightChangedListeners = new ListenerSet();
        this.mIsExpanded = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mChildrenUpdater = anonymousClass1;
        this.mTempInt2 = new int[2];
        this.mTempFloat2 = new float[2];
        this.mAnimationFinishedRunnables = new HashSet();
        this.mClearTransientViewsWhenFinished = new HashSet();
        this.mHeadsUpChangeAnimations = new HashMap();
        this.mTmpHeadsUpChangeAnimations = new ArrayList();
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRunningAnimationUpdater = anonymousClass12;
        this.mTmpSortedChildren = new ArrayList();
        this.mTmpNonOverlapChildren = new ArrayList();
        this.mTmpStack = new ArrayDeque();
        this.mQsHeaderBound = new Rect();
        NotificationStackScrollLayout$$ExternalSyntheticLambda0 notificationStackScrollLayout$$ExternalSyntheticLambda0 = new NotificationStackScrollLayout$$ExternalSyntheticLambda0();
        notificationStackScrollLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mShadowUpdater = notificationStackScrollLayout$$ExternalSyntheticLambda0;
        this.mViewPositionComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ExpandableView expandableView = (ExpandableView) obj;
                ExpandableView expandableView2 = (ExpandableView) obj2;
                switch (i) {
                    case 0:
                        int i3 = NotificationStackScrollLayout.$r8$clinit;
                        return Float.compare(expandableView.getTranslationY() + expandableView.mActualHeight, expandableView2.getTranslationY() + expandableView2.mActualHeight);
                    default:
                        int i4 = NotificationStackScrollLayout.$r8$clinit;
                        int iCompare = Integer.compare(expandableView.mViewState.notGoneIndex, expandableView2.mViewState.notGoneIndex);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        return Boolean.compare(expandableView.mTransientContainer != null, expandableView2.mTransientContainer != null) * (-1);
                }
            }
        };
        this.mNotGoneIndexComparator = new Comparator() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                ExpandableView expandableView = (ExpandableView) obj;
                ExpandableView expandableView2 = (ExpandableView) obj2;
                switch (i2) {
                    case 0:
                        int i3 = NotificationStackScrollLayout.$r8$clinit;
                        return Float.compare(expandableView.getTranslationY() + expandableView.mActualHeight, expandableView2.getTranslationY() + expandableView2.mActualHeight);
                    default:
                        int i4 = NotificationStackScrollLayout.$r8$clinit;
                        int iCompare = Integer.compare(expandableView.mViewState.notGoneIndex, expandableView2.mViewState.notGoneIndex);
                        if (iCompare != 0) {
                            return iCompare;
                        }
                        return Boolean.compare(expandableView.mTransientContainer != null, expandableView2.mTransientContainer != null) * (-1);
                }
            }
        };
        this.mOutlineProvider = new ViewOutlineProvider() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.3
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                if (!NotificationStackScrollLayout.this.mAmbientState.isHiddenAtAll()) {
                    ViewOutlineProvider.BACKGROUND.getOutline(view, outline);
                    return;
                }
                NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayout.this;
                float interpolation = notificationStackScrollLayout.mHideXInterpolator.getInterpolation((1.0f - notificationStackScrollLayout.mLinearHideAmount) * notificationStackScrollLayout.mBackgroundXFactor);
                NotificationStackScrollLayout notificationStackScrollLayout2 = NotificationStackScrollLayout.this;
                Rect rect = notificationStackScrollLayout2.mBackgroundAnimationRect;
                int i3 = notificationStackScrollLayout2.mCornerRadius;
                outline.setRoundRect(rect, MathUtils.lerp(i3 / 2.0f, i3, interpolation));
                outline.setAlpha(1.0f - NotificationStackScrollLayout.this.mAmbientState.mHideAmount);
            }
        };
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.collectVisibleLocationsCallable = anonymousClass4;
        this.mInsetsCallback = new WindowInsetsAnimation.Callback() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.5
            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                NotificationStackScrollLayout.this.mIsInsetAnimationRunning = false;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                NotificationStackScrollLayout.this.mIsInsetAnimationRunning = true;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
                NotificationStackScrollLayout notificationStackScrollLayout = NotificationStackScrollLayout.this;
                int i3 = NotificationStackScrollLayout.$r8$clinit;
                notificationStackScrollLayout.updateImeInset(windowInsets);
                return windowInsets;
            }
        };
        this.mInterpolatedHideAmount = 0.0f;
        this.mLinearHideAmount = 0.0f;
        this.mBackgroundXFactor = 1.0f;
        this.mMaxDisplayedNotifications = -1;
        this.mKeyguardBottomPadding = -1.0f;
        this.mClipRect = new Rect();
        this.mHeadsUpGoingAwayAnimationsAllowed = true;
        NotificationStackScrollLayout$$ExternalSyntheticLambda3 notificationStackScrollLayout$$ExternalSyntheticLambda3 = new NotificationStackScrollLayout$$ExternalSyntheticLambda3(i);
        notificationStackScrollLayout$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mReflingAndAnimateScroll = notificationStackScrollLayout$$ExternalSyntheticLambda3;
        this.mBackgroundAnimationRect = new Rect();
        this.mExpandedHeightListeners = new ArrayList();
        this.mTmpRect = new Rect();
        this.mHideXInterpolator = Interpolators.FAST_OUT_SLOW_IN;
        this.mRoundedClipPath = new Path();
        this.mNegativeRoundedClipPath = new Path();
        this.mBlurNode = new RenderNode("BlurNode");
        this.mBlurEffect = null;
        this.mLaunchedNotificationClipPath = new Path();
        this.mShouldUseRoundedRectClipping = false;
        this.mRoundedClipCornerRadii = new float[8];
        this.mAnimateStackYForContentHeightChange = false;
        this.mLaunchedNotificationRadii = new float[8];
        this.mDismissUsingRowTranslationX = true;
        this.mShouldSkipTopPaddingAnimationAfterFold = false;
        this.mSplitShadeStateController = null;
        this.mIsSmallLandscapeLockscreenEnabled = false;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnChildHeightChangedListener = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnChildSensitivityChangedListener = anonymousClass7;
        AnonymousClass6 anonymousClass62 = new AnonymousClass6();
        anonymousClass62.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScrollAdapter = anonymousClass62;
        this.mSuppressChildrenMeasureAndLayout = false;
        this.mObservableLeft = new Object() { // from class: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.9
            public final DownstreamObservableState$SubscribedValue subscribedValue;
            public final ListenerSet subscriptions;

            {
                new ListenerSet();
            }

            public final String toString() {
                return "DownstreamObservableState(" + Integer.valueOf(NotificationStackScrollLayout.this.getLeft()) + ")";
            }
        };
        AnonymousClass6 anonymousClass63 = new AnonymousClass6();
        anonymousClass63.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHeadsUpCallback = anonymousClass63;
        AnonymousClass6 anonymousClass64 = new AnonymousClass6();
        anonymousClass64.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpandHelperCallback = anonymousClass64;
        Resources resources = getResources();
        FeatureFlagsClassicDebug featureFlagsClassicDebug = (FeatureFlagsClassicDebug) ((FeatureFlags) Dependency.sDependency.getDependencyInner(FeatureFlags.class));
        this.mIsSmallLandscapeLockscreenEnabled = featureFlagsClassicDebug.isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE);
        this.mDebugLines = featureFlagsClassicDebug.isEnabledInternal(Flags.NSSL_DEBUG_LINES);
        this.mDebugRemoveAnimation = featureFlagsClassicDebug.isEnabledInternal(Flags.NSSL_DEBUG_REMOVE_ANIMATION);
        NotificationSectionsManager notificationSectionsManager = (NotificationSectionsManager) Dependency.sDependency.getDependencyInner(NotificationSectionsManager.class);
        this.mSectionsManager = notificationSectionsManager;
        if (notificationSectionsManager.initialized) {
            throw new IllegalStateException("NotificationSectionsManager already initialized");
        }
        notificationSectionsManager.initialized = true;
        notificationSectionsManager.parent = this;
        notificationSectionsManager.reinflateViews();
        notificationSectionsManager.configurationController.addCallback(notificationSectionsManager.configurationListener);
        int[] iArr = {1, 8, 2, 9, 3, 7, 4, 5, 10, 11, 12, 13, 6};
        ArrayList arrayList = new ArrayList(13);
        for (int i3 = 0; i3 < 13; i3++) {
            int i4 = iArr[i3];
            NotificationSection notificationSection = new NotificationSection();
            notificationSection.mBucket = i4;
            VarHandle.storeStoreFence();
            arrayList.add(notificationSection);
        }
        this.mSections = (NotificationSection[]) arrayList.toArray(new NotificationSection[0]);
        this.mAmbientState = (AmbientState) Dependency.sDependency.getDependencyInner(AmbientState.class);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_min_height);
        resources.getDimensionPixelSize(R.dimen.notification_max_height);
        this.mSplitShadeMinContentHeight = resources.getDimensionPixelSize(R.dimen.nssl_split_shade_min_content_height);
        Context context2 = getContext();
        AnonymousClass6 anonymousClass65 = this.mExpandHelperCallback;
        final ExpandHelper expandHelper = new ExpandHelper();
        expandHelper.mExpansionStyle = 0;
        expandHelper.mEnabled = true;
        ?? r6 = new ScaleGestureDetector.SimpleOnScaleGestureListener() { // from class: com.android.systemui.ExpandHelper.2
            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
                return true;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
                ExpandHelper expandHelper2 = ExpandHelper.this;
                if (!expandHelper2.mOnlyMovements) {
                    expandHelper2.startExpanding(expandHelper2.mResizedView, 4);
                }
                return ExpandHelper.this.mExpanding;
            }

            @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
            public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            }
        };
        expandHelper.mScaleGestureListener = r6;
        expandHelper.mSmallSize = dimensionPixelSize;
        expandHelper.mContext = context2;
        expandHelper.mCallback = anonymousClass65;
        ExpandHelper.ViewScaler viewScaler = new ExpandHelper.ViewScaler();
        viewScaler.this$0 = expandHelper;
        VarHandle.storeStoreFence();
        expandHelper.mScaler = viewScaler;
        expandHelper.mGravity = 48;
        expandHelper.mScaleAnimation = ObjectAnimator.ofFloat(viewScaler, ExpandHelper.VIEW_SCALER_HEIGHT_PROPERTY, 0.0f);
        expandHelper.mPullGestureMinXSpan = context2.getResources().getDimension(R.dimen.pull_span_min);
        expandHelper.mTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        expandHelper.mSlopMultiplier = ViewConfiguration.getAmbiguousGestureMultiplier();
        expandHelper.mSGD = new ScaleGestureDetector(context2, r6);
        expandHelper.mFlingAnimationUtils = new FlingAnimationUtils(context2.getResources().getDisplayMetrics(), 0.3f);
        VarHandle.storeStoreFence();
        this.mExpandHelper = expandHelper;
        expandHelper.mEventSource = this;
        expandHelper.mScrollAdapter = this.mScrollAdapter;
        HeadsUpAnimator headsUpAnimator = new HeadsUpAnimator();
        headsUpAnimator.headsUpAppearStartAboveScreen = context.getResources().getDimensionPixelSize(R.dimen.heads_up_appear_y_above_screen);
        headsUpAnimator.statusBarHeight = SystemBarUtils.getStatusBarHeight(context);
        VarHandle.storeStoreFence();
        this.mHeadsUpAnimator = headsUpAnimator;
        StackScrollAlgorithm stackScrollAlgorithm = new StackScrollAlgorithm();
        StackScrollAlgorithm.StackScrollAlgorithmState stackScrollAlgorithmState = new StackScrollAlgorithm.StackScrollAlgorithmState();
        stackScrollAlgorithmState.visibleChildren = new ArrayList();
        VarHandle.storeStoreFence();
        stackScrollAlgorithm.mTempAlgorithmState = stackScrollAlgorithmState;
        stackScrollAlgorithm.mHostView = this;
        stackScrollAlgorithm.mHeadsUpAnimator = headsUpAnimator;
        stackScrollAlgorithm.initView(context);
        VarHandle.storeStoreFence();
        this.mStackScrollAlgorithm = stackScrollAlgorithm;
        StackStateAnimator stackStateAnimator = new StackStateAnimator();
        stackStateAnimator.mTmpState = new ExpandableViewState(true);
        stackStateAnimator.mNewEvents = new ArrayList();
        stackStateAnimator.mNewAddChildren = new ArrayList();
        stackStateAnimator.mHeadsUpAppearChildren = new HashSet();
        stackStateAnimator.mHeadsUpDisappearChildren = new HashSet();
        HashSet hashSet = new HashSet();
        stackStateAnimator.mAnimatorSet = hashSet;
        stackStateAnimator.mAnimationListenerPool = new Stack();
        stackStateAnimator.mAnimationEndPool = new Stack();
        stackStateAnimator.mAnimationFilter = new AnimationFilter();
        stackStateAnimator.mTransientViewsToRemove = new ArrayList();
        stackStateAnimator.mHostLayout = this;
        stackStateAnimator.mHeadsUpAnimator = headsUpAnimator;
        stackStateAnimator.initView(context);
        StackStateAnimator.AnonymousClass1 anonymousClass13 = new StackStateAnimator.AnonymousClass1();
        anonymousClass13.this$0 = stackStateAnimator;
        StackStateAnimator$1$$ExternalSyntheticLambda0 stackStateAnimator$1$$ExternalSyntheticLambda0 = new StackStateAnimator$1$$ExternalSyntheticLambda0();
        stackStateAnimator$1$$ExternalSyntheticLambda0.f$0 = hashSet;
        VarHandle.storeStoreFence();
        anonymousClass13.mDynamicAnimationConsumer = stackStateAnimator$1$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        stackStateAnimator.mAnimationProperties = anonymousClass13;
        VarHandle.storeStoreFence();
        this.mStateAnimator = stackStateAnimator;
        setOutlineProvider(this.mOutlineProvider);
        setWillNotDraw(!this.mDebugLines);
        if (this.mDebugLines) {
            Paint paint = new Paint();
            this.mDebugPaint = paint;
            paint.setColor(-65536);
            paint.setStrokeWidth(2.0f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setTextSize(25.0f);
        }
        this.mGroupMembershipManager = (GroupMembershipManagerImpl) Dependency.sDependency.getDependencyInner(GroupMembershipManagerImpl.class);
        this.mGroupExpansionManager = (GroupExpansionManagerImpl) Dependency.sDependency.getDependencyInner(GroupExpansionManagerImpl.class);
        setImportantForAccessibility(1);
        setWindowInsetsAnimationCallback(this.mInsetsCallback);
    }

    public static boolean canClipChildRow(ExpandableNotificationRow expandableNotificationRow) {
        ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
        if (!expandableNotificationRow2.isGroupExpanded$1() || expandableNotificationRow2.isGroupExpansionChanging()) {
            return false;
        }
        return !expandableNotificationRow2.isChildInGroup() || canClipChildRow(expandableNotificationRow2);
    }

    public static boolean includeChildInClearAll(ExpandableNotificationRow expandableNotificationRow, int i) {
        if (expandableNotificationRow != null && !expandableNotificationRow.areGutsExposed() && expandableNotificationRow.hasFinishedInitialization() && expandableNotificationRow.mEntryAdapter.isClearable() && (!expandableNotificationRow.shouldShowPublic() || !expandableNotificationRow.mSensitiveHiddenInGeneral)) {
            int sectionBucket = expandableNotificationRow.mEntryAdapter.getSectionBucket();
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unknown selection: "));
                    }
                    if (sectionBucket == 6 || sectionBucket == 13 || sectionBucket == 12 || sectionBucket == 11 || sectionBucket == 10) {
                    }
                } else if (sectionBucket < 6) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean isPinnedHeadsUp(View view) {
        if (!(view instanceof ExpandableNotificationRow)) {
            return false;
        }
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
        return expandableNotificationRow.mIsHeadsUp && expandableNotificationRow.mPinnedStatus.isPinned();
    }

    public final void addTransientView(View view, int i) {
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
            String str = ((ExpandableNotificationRow) view).mLoggingKey;
            LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(15), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.int1 = i;
            logBuffer.commit(logMessageObtain);
        }
        super.addTransientView(view, i);
    }

    public final void animateScroll() {
        if (!this.mScroller.delegate.computeScrollOffset()) {
            Runnable runnable = this.mFinishScrollingCallback;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        int ownScrollY = getOwnScrollY();
        int currY = this.mScroller.delegate.getCurrY();
        if (ownScrollY != currY) {
            int scrollRange$1 = getScrollRange$1();
            if ((currY < 0 && ownScrollY >= 0) || (currY > scrollRange$1 && ownScrollY <= scrollRange$1)) {
                float currVelocity = this.mScroller.delegate.getCurrVelocity();
                if (currVelocity >= this.mMinimumVelocity) {
                    this.mMaxOverScroll = (Math.abs(currVelocity) / 1000.0f) * this.mOverflingDistance;
                }
            }
            customOverScrollBy(currY - ownScrollY, ownScrollY, scrollRange$1, (int) this.mMaxOverScroll);
        }
        postOnAnimation(this.mReflingAndAnimateScroll);
    }

    public final void applyCurrentState$1() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            ExpandableViewState expandableViewState = expandableView.mViewState;
            if (!expandableViewState.gone) {
                expandableViewState.applyToView(expandableView);
            }
        }
        NotificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1 notificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1 = this.mLocationsChangedListener;
        if (notificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1 != null) {
            ((ProducerCoroutine) notificationStatsLoggerBinderKt$onNotificationLocationsUpdated$1$callback$1.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(this.collectVisibleLocationsCallable);
        }
        Iterator it = this.mAnimationFinishedRunnables.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.mAnimationFinishedRunnables.clear();
        setAnimationRunning(false);
        updateViewShadows();
    }

    public void avoidNotificationOverlaps() {
        float f;
        createSortedNotificationLists(this.mTmpSortedChildren, this.mTmpNonOverlapChildren);
        this.mTmpNonOverlapChildren.forEach(new NotificationStackScrollLayout$$ExternalSyntheticLambda5());
        float fMax = -1.0737418E9f;
        float f2 = -1.0737418E9f;
        float fMax2 = -1.0737418E9f;
        ExpandableView expandableView = null;
        for (int i = 0; i < this.mTmpSortedChildren.size(); i++) {
            ExpandableView expandableView2 = (ExpandableView) this.mTmpSortedChildren.get(i);
            float[] fArr = this.mTempFloat2;
            float headerHeight$1 = 0.0f;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            if (!expandableView2.hasIdentityMatrix()) {
                expandableView2.getMatrix().mapPoints(this.mTempFloat2);
            }
            float[] fArr2 = this.mTempFloat2;
            fArr2[1] = fArr2[1] + expandableView2.getTop();
            Object parent = expandableView2.getParent();
            while ((parent instanceof View) && parent != this) {
                View view = (View) parent;
                float[] fArr3 = this.mTempFloat2;
                fArr3[1] = fArr3[1] - view.getScrollY();
                if (!view.hasIdentityMatrix()) {
                    view.getMatrix().mapPoints(this.mTempFloat2);
                }
                float[] fArr4 = this.mTempFloat2;
                fArr4[1] = fArr4[1] + view.getTop();
                parent = view.getParent();
                if (parent == this) {
                    f = this.mTempFloat2[1];
                    break;
                }
            }
            f = this.mTempFloat2[1];
            boolean z = expandableView2.mTransientContainer != null;
            if (!(((expandableView2 instanceof ExpandableNotificationRow) && (expandableView2.mTransientContainer instanceof NotificationChildrenContainer)) ? true : expandableView2.isChildInGroup())) {
                fMax = Math.max(fMax, f2);
            }
            expandableView2.setTopOverlap(Math.round(Math.max(fMax - f, 0.0f)));
            if (expandableView != null) {
                expandableView.setBottomOverlap(Math.round(Math.max(fMax2 - f, 0.0f)));
            }
            if (expandableView2 instanceof ActivatableNotificationView) {
                ActivatableNotificationView activatableNotificationView = (ActivatableNotificationView) expandableView2;
                if (z) {
                    fMax2 = Math.max(fMax, f + expandableView2.mActualHeight + this.mMinimumSpacingBetweenChildren);
                    expandableView = expandableView2;
                } else {
                    int i2 = activatableNotificationView.mHasCustomOutline ? activatableNotificationView.mOutlineRect.bottom : activatableNotificationView.mActualHeight - activatableNotificationView.mClipBottomAmount;
                    if (activatableNotificationView.mDrawingAppearAnimation) {
                        i2 += (int) activatableNotificationView.mAppearAnimationTranslation;
                    }
                    float fMax3 = Math.max(fMax, i2 + f + this.mMinimumSpacingBetweenChildren);
                    if (expandableView2.isSummaryWithChildren() && expandableView2.isGroupExpanded$1()) {
                        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView2;
                        if (expandableNotificationRow.mIsSummaryWithChildren) {
                            NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
                            headerHeight$1 = childrenContainerNonNull.getHeaderHeight$1() + childrenContainerNonNull.mDividerHeight;
                        }
                        fMax = Math.max(fMax, f + headerHeight$1);
                        f2 = fMax3;
                    } else {
                        fMax = fMax3;
                    }
                    expandableView = null;
                }
            }
            if (!z) {
                expandableView2.setBottomOverlap(0);
            }
        }
        if (expandableView != null) {
            expandableView.setBottomOverlap(0);
        }
        this.mTmpSortedChildren.clear();
        this.mTmpNonOverlapChildren.clear();
    }

    public final float calculateAppearFraction(float f) {
        if (!isHeadsUpTransition()) {
            return this.mAmbientState.mExpansionFraction;
        }
        float appearEndPosition = getAppearEndPosition();
        float appearStartPosition = getAppearStartPosition();
        return MathUtils.constrain((f - appearStartPosition) / (appearEndPosition - appearStartPosition), -1.0f, 1.0f);
    }

    public float calculateInterpolatedStackHeight(float f, float f2) {
        return MathUtils.lerp(0.5f * f, f, f2);
    }

    @Override // android.view.View
    public final void cancelLongPress() {
        this.mSwipeHelper.cancelLongPress();
    }

    public final void changeViewPosition(ExpandableView expandableView, int i) {
        Assert.isMainThread();
        if (this.mChangePositionInProgress) {
            throw new IllegalStateException("Reentrant call to changeViewPosition");
        }
        int iIndexOfChild = indexOfChild(expandableView);
        boolean z = false;
        if (iIndexOfChild == -1) {
            if ((expandableView instanceof ExpandableNotificationRow) && expandableView.mTransientContainer != null) {
                z = true;
            }
            StringBuilder sb = new StringBuilder("Attempting to re-position ");
            sb.append(z ? "transient" : "");
            sb.append(" view {");
            sb.append(expandableView);
            sb.append("}");
            Log.e("StackScroller", sb.toString());
            return;
        }
        if (expandableView == null || expandableView.getParent() != this || iIndexOfChild == i) {
            return;
        }
        this.mChangePositionInProgress = true;
        expandableView.mChangingPosition = true;
        removeView(expandableView);
        addView(expandableView, i);
        expandableView.mChangingPosition = false;
        this.mChangePositionInProgress = false;
        if (this.mIsExpanded && this.mAnimationsEnabled && expandableView.getVisibility() != 8) {
            this.mChildrenChangingPositions.add(expandableView);
            this.mNeedsAnimation = true;
        }
    }

    public final void clampScrollPosition() {
        int scrollRange$1 = getScrollRange$1();
        if (scrollRange$1 < getOwnScrollY()) {
            AmbientState ambientState = this.mAmbientState;
            if (ambientState.mClearAllInProgress) {
                return;
            }
            setOwnScrollY(scrollRange$1, scrollRange$1 < (this.mShouldUseSplitNotificationShade ? this.mSidePaddings : ambientState.mTopPadding - this.mQsScrollBoundaryPosition) && this.mAnimateStackYForContentHeightChange);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void clearChildFocus(View view) {
        super.clearChildFocus(view);
        if (this.mForcedScroll == view) {
            this.mForcedScroll = null;
        }
    }

    public final void clearNotifications(int i, boolean z, boolean z2) {
        NotificationStackScrollLayoutController.NotificationPanelEvent notificationPanelEvent;
        int childCount = getChildCount();
        ArrayList arrayList = new ArrayList(childCount);
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((childAt instanceof SectionHeaderView) && z2) {
                arrayList.add(childAt);
            }
            if (childAt instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                if (isVisible(expandableNotificationRow) && includeChildInClearAll(expandableNotificationRow, i)) {
                    arrayList.add(expandableNotificationRow);
                }
                List attachedChildren = expandableNotificationRow.getAttachedChildren();
                if (isVisible(expandableNotificationRow) && attachedChildren != null && expandableNotificationRow.mChildrenExpanded) {
                    for (ExpandableNotificationRow expandableNotificationRow2 : expandableNotificationRow.getAttachedChildren()) {
                        if (isVisible(expandableNotificationRow2) && includeChildInClearAll(expandableNotificationRow2, i)) {
                            arrayList.add(expandableNotificationRow2);
                        }
                    }
                }
            }
        }
        int childCount2 = getChildCount();
        ArrayList arrayList2 = new ArrayList(childCount2);
        for (int i3 = 0; i3 < childCount2; i3++) {
            View childAt2 = getChildAt(i3);
            if (childAt2 instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow3 = (ExpandableNotificationRow) childAt2;
                if (includeChildInClearAll(expandableNotificationRow3, i)) {
                    arrayList2.add(expandableNotificationRow3);
                }
                List<ExpandableNotificationRow> attachedChildren2 = expandableNotificationRow3.getAttachedChildren();
                if ((isVisible(expandableNotificationRow3) || (this.mShelf.getVisibility() != 8 && expandableNotificationRow3.mInShelf)) && attachedChildren2 != null) {
                    for (ExpandableNotificationRow expandableNotificationRow4 : attachedChildren2) {
                        if (includeChildInClearAll(expandableNotificationRow3, i)) {
                            arrayList2.add(expandableNotificationRow4);
                        }
                    }
                }
            }
        }
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda3 notificationStackScrollLayoutController$$ExternalSyntheticLambda3 = this.mClearAllListener;
        if (notificationStackScrollLayoutController$$ExternalSyntheticLambda3 != null) {
            UiEventLogger uiEventLogger = ((NotificationStackScrollLayoutController) notificationStackScrollLayoutController$$ExternalSyntheticLambda3.f$0).mUiEventLogger;
            if (i == 0) {
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.DISMISS_ALL_NOTIFICATIONS_PANEL;
            } else if (i == 2) {
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.DISMISS_SILENT_NOTIFICATIONS_PANEL;
            } else {
                if (NotificationStackScrollLayoutController.DEBUG) {
                    NotificationStackScrollLayoutController.NotificationPanelEvent notificationPanelEvent2 = NotificationStackScrollLayoutController.NotificationPanelEvent.INVALID;
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unexpected selection"));
                }
                notificationPanelEvent = NotificationStackScrollLayoutController.NotificationPanelEvent.INVALID;
            }
            uiEventLogger.log(notificationPanelEvent);
        }
        NotificationStackScrollLayout$$ExternalSyntheticLambda9 notificationStackScrollLayout$$ExternalSyntheticLambda9 = new NotificationStackScrollLayout$$ExternalSyntheticLambda9();
        notificationStackScrollLayout$$ExternalSyntheticLambda9.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda9.f$1 = arrayList2;
        notificationStackScrollLayout$$ExternalSyntheticLambda9.f$2 = i;
        VarHandle.storeStoreFence();
        if (arrayList.isEmpty()) {
            notificationStackScrollLayout$$ExternalSyntheticLambda9.accept(Boolean.TRUE);
            return;
        }
        setClearAllInProgress(true);
        this.mShadeNeedsToClose = z;
        InteractionJankMonitor.getInstance().begin(this, 62);
        int size = arrayList.size() - 1;
        int iMax = 60;
        int i4 = 0;
        while (size >= 0) {
            View view = (View) arrayList.get(size);
            NotificationStackScrollLayout$$ExternalSyntheticLambda9 notificationStackScrollLayout$$ExternalSyntheticLambda92 = size == 0 ? notificationStackScrollLayout$$ExternalSyntheticLambda9 : null;
            if (view instanceof SectionHeaderView) {
                ((StackScrollerDecorView) view).setContentVisible(false, true, notificationStackScrollLayout$$ExternalSyntheticLambda92);
            } else {
                this.mSwipeHelper.dismissChild(view, 0.0f, notificationStackScrollLayout$$ExternalSyntheticLambda92, i4, true, 200L, true);
            }
            iMax = Math.max(30, iMax - 5);
            i4 += iMax;
            size--;
        }
    }

    public final void clearTemporaryViewsInGroup(ViewGroup viewGroup, String str) {
        while (viewGroup != null && viewGroup.getTransientViewCount() != 0) {
            View transientView = viewGroup.getTransientView(0);
            viewGroup.removeTransientView(transientView);
            if (transientView instanceof ExpandableView) {
                ((ExpandableView) transientView).mTransientContainer = null;
                if (transientView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) transientView;
                    NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
                    if (notificationStackScrollLogger != null) {
                        String str2 = expandableNotificationRow.mLoggingKey;
                        LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
                        LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(17), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = str2;
                        logMessageImpl.str2 = str;
                        logBuffer.commit(logMessageObtain);
                    }
                }
            }
        }
    }

    public void createSortedNotificationLists(List list, List list2) {
        for (int i = 0; i < getChildCount(); i++) {
            this.mTmpStack.add((ExpandableView) getChildAt(i));
        }
        for (int i2 = 0; i2 < getTransientViewCount(); i2++) {
            this.mTmpStack.add((ExpandableView) getTransientView(i2));
        }
        while (!this.mTmpStack.isEmpty()) {
            ExpandableView expandableView = (ExpandableView) this.mTmpStack.pop();
            if (!(expandableView instanceof NotificationShelf)) {
                boolean zIsBackgroundOpaque = expandableView.isBackgroundOpaque();
                boolean zCanClipChildRow = !zIsBackgroundOpaque;
                if (expandableView instanceof ExpandableNotificationRow) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    if (!zIsBackgroundOpaque && expandableNotificationRow.isChildInGroup()) {
                        zCanClipChildRow = canClipChildRow(expandableNotificationRow);
                    }
                    List attachedChildren = expandableNotificationRow.getAttachedChildren();
                    if (expandableNotificationRow.mIsSummaryWithChildren && attachedChildren != null) {
                        this.mTmpStack.addAll(attachedChildren);
                        NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                        for (int i3 = 0; i3 < notificationChildrenContainer.getTransientViewCount(); i3++) {
                            this.mTmpStack.add((ExpandableView) notificationChildrenContainer.getTransientView(i3));
                        }
                    }
                }
                if (zCanClipChildRow && expandableView.getVisibility() == 0 && expandableView.getAlpha() != 0.0f) {
                    list.add(expandableView);
                } else {
                    list2.add(expandableView);
                }
            }
        }
        Collections.sort(list, this.mNotGoneIndexComparator);
    }

    public final void customOverScrollBy(int i, int i2, int i3, int i4) {
        boolean z;
        float f;
        boolean z2;
        int i5 = i2 + i;
        int i6 = -i4;
        int i7 = i4 + i3;
        if (i5 > i7) {
            z = true;
            i5 = i7;
        } else if (i5 < i6) {
            i5 = i6;
            z = true;
        } else {
            z = false;
        }
        if (this.mScroller.delegate.isFinished()) {
            setOwnScrollY(i5);
            return;
        }
        setOwnScrollY(i5);
        if (!z) {
            float currentOverScrollAmount = getCurrentOverScrollAmount(true);
            if (getOwnScrollY() < 0) {
                notifyOverscrollTopListener(-getOwnScrollY(), isRubberbanded(true));
                return;
            } else {
                notifyOverscrollTopListener(currentOverScrollAmount, isRubberbanded(true));
                return;
            }
        }
        int scrollRange$1 = getScrollRange$1();
        boolean z3 = getOwnScrollY() <= 0;
        boolean z4 = getOwnScrollY() >= scrollRange$1;
        if (z3 || z4) {
            if (z3) {
                f = -getOwnScrollY();
                setOwnScrollY(0);
                this.mDontReportNextOverScroll = true;
                z2 = true;
            } else {
                float ownScrollY = getOwnScrollY() - scrollRange$1;
                setOwnScrollY(scrollRange$1);
                f = ownScrollY;
                z2 = false;
            }
            setOverScrollAmount(f, z2, false, true);
            setOverScrollAmount(0.0f, z2, true, true);
            this.mScroller.delegate.forceFinished(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.mBlurEffect == null) {
            if (!this.mLaunchingNotification && this.mShouldUseRoundedRectClipping) {
                canvas.clipPath(this.mRoundedClipPath);
            }
            super.dispatchDraw(canvas);
            return;
        }
        this.mBlurNode.setPosition(0, 0, canvas.getWidth(), canvas.getHeight());
        this.mBlurNode.setRenderEffect(this.mBlurEffect);
        super.dispatchDraw(this.mBlurNode.beginRecording());
        this.mBlurNode.endRecording();
        int iSave = canvas.save();
        if (this.mShouldUseRoundedRectClipping) {
            canvas.clipPath(this.mRoundedClipPath);
        }
        canvas.drawRenderNode(this.mBlurNode);
        canvas.restoreToCount(iSave);
        for (int i = 0; i < getChildCount(); i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView != null ? expandableView.isHeadsUpState() : false) {
                super.drawChild(canvas, expandableView, getDrawingTime());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = "StackScroller";
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.mShouldUseRoundedRectClipping;
        if (this.mBlurEffect != null) {
            if (view instanceof ExpandableView ? ((ExpandableView) view).isHeadsUpState() : false) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        if (!this.mLaunchingNotification || !z) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ExpandableView expandableView = (ExpandableView) view;
        Path path = (expandableView.isExpandAnimationRunning() || expandableView.hasExpandingChild()) ? null : this.mRoundedClipPath;
        if (this.mShouldUseRoundedRectClipping && path != null) {
            canvas.clipPath(path);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return zDrawChild;
    }

    public final void drawDebugInfo(Canvas canvas, int i, int i2, String str) {
        this.mDebugPaint.setColor(i2);
        float f = i;
        canvas.drawLine(0.0f, f, getWidth(), f, this.mDebugPaint);
        while (this.mDebugTextUsedYPositions.contains(Integer.valueOf(i))) {
            i = (int) (this.mDebugPaint.getTextSize() + i);
        }
        this.mDebugTextUsedYPositions.add(Integer.valueOf(i));
        canvas.drawText(str, 0.0f, i, this.mDebugPaint);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        indentingPrintWriterAsIndenting.println("Internal state:");
        NotificationStackScrollLayout$$ExternalSyntheticLambda6 notificationStackScrollLayout$$ExternalSyntheticLambda6 = new NotificationStackScrollLayout$$ExternalSyntheticLambda6();
        notificationStackScrollLayout$$ExternalSyntheticLambda6.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda6.f$1 = indentingPrintWriterAsIndenting;
        notificationStackScrollLayout$$ExternalSyntheticLambda6.f$2 = jElapsedRealtime;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationStackScrollLayout$$ExternalSyntheticLambda6);
        indentingPrintWriterAsIndenting.println();
        indentingPrintWriterAsIndenting.println("Contents:");
        NotificationStackScrollLayout$$ExternalSyntheticLambda7 notificationStackScrollLayout$$ExternalSyntheticLambda7 = new NotificationStackScrollLayout$$ExternalSyntheticLambda7();
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$0 = this;
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$1 = indentingPrintWriterAsIndenting;
        notificationStackScrollLayout$$ExternalSyntheticLambda7.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationStackScrollLayout$$ExternalSyntheticLambda7);
    }

    public final void endDrag() {
        setIsBeingDragged(false);
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
        if (getCurrentOverScrollAmount(true) > 0.0f) {
            setOverScrollAmount(0.0f, true, true, true);
        }
        if (getCurrentOverScrollAmount(false) > 0.0f) {
            setOverScrollAmount(0.0f, false, true, true);
        }
    }

    public final void finalizeClearAllAnimation() {
        if (this.mAmbientState.mClearAllInProgress) {
            setClearAllInProgress(false);
            if (this.mShadeNeedsToClose) {
                this.mShadeNeedsToClose = false;
                if (this.mIsExpanded) {
                    this.mClearAllFinishedWhilePanelExpandedRunnable.run();
                }
            }
        }
    }

    public final void generateAddAnimation(ExpandableView expandableView) {
        if (this.mIsExpanded && this.mAnimationsEnabled && !this.mChangePositionInProgress && !this.mAmbientState.isFullyHidden()) {
            this.mChildrenToAddAnimated.add(expandableView);
            this.mNeedsAnimation = true;
        }
        if (!(expandableView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView).mIsHeadsUp : false) || !this.mAnimationsEnabled || this.mChangePositionInProgress || this.mAmbientState.isFullyHidden()) {
            return;
        }
        this.mAddedHeadsUpChildren.add(expandableView);
        this.mChildrenToAddAnimated.remove(expandableView);
    }

    public final boolean generateRemoveAnimation(ExpandableView expandableView) {
        String str;
        str = "";
        if (this.mDebugRemoveAnimation) {
            str = expandableView instanceof ExpandableNotificationRow ? ((ExpandableNotificationRow) expandableView).mKey : "";
            FragmentManagerViewModel$$ExternalSyntheticOutline0.m("generateRemoveAnimation ", str, "StackScroller");
        }
        boolean z = false;
        for (HeadsUpAnimationEvent headsUpAnimationEvent : this.mHeadsUpChangeAnimations.values()) {
            ExpandableNotificationRow expandableNotificationRow = headsUpAnimationEvent.row;
            boolean z2 = headsUpAnimationEvent.isHeadsUpAppearance;
            if (expandableView == expandableNotificationRow) {
                this.mTmpHeadsUpChangeAnimations.add(expandableNotificationRow);
                z |= z2;
            }
        }
        if (z) {
            ArrayList arrayList = this.mTmpHeadsUpChangeAnimations;
            NotificationStackScrollLayout$$ExternalSyntheticLambda4 notificationStackScrollLayout$$ExternalSyntheticLambda4 = new NotificationStackScrollLayout$$ExternalSyntheticLambda4();
            notificationStackScrollLayout$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            arrayList.forEach(notificationStackScrollLayout$$ExternalSyntheticLambda4);
            ((ExpandableNotificationRow) expandableView).setHeadsUpAnimatingAway(false);
        }
        this.mTmpHeadsUpChangeAnimations.clear();
        if (z && this.mAddedHeadsUpChildren.contains(expandableView)) {
            if (this.mDebugRemoveAnimation) {
                FragmentManagerViewModel$$ExternalSyntheticOutline0.m("removedBecauseOfHeadsUp ", str, "StackScroller");
            }
            this.mAddedHeadsUpChildren.remove(expandableView);
            return false;
        }
        if (!this.mIsExpanded) {
            boolean z3 = HeadsUpUtil.LOG_DEBUG;
            Boolean bool = (Boolean) expandableView.getTag(R.id.is_clicked_heads_up_tag);
            if (bool != null && bool.booleanValue()) {
                this.mClearTransientViewsWhenFinished.add(expandableView);
                return expandableView.mInRemovalAnimation;
            }
        }
        if (this.mDebugRemoveAnimation) {
            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("generateRemove ", str, "\nmIsExpanded ");
            sbM.append(this.mIsExpanded);
            sbM.append("\nmAnimationsEnabled ");
            sbM.append(this.mAnimationsEnabled);
            Log.d("StackScroller", sbM.toString());
        }
        if (this.mIsExpanded && this.mAnimationsEnabled) {
            if (!this.mChildrenToAddAnimated.contains(expandableView)) {
                if (this.mDebugRemoveAnimation) {
                    FragmentManagerViewModel$$ExternalSyntheticOutline0.m("needsAnimation = true ", str, "StackScroller");
                }
                this.mChildrenToRemoveAnimated.add(expandableView);
                this.mNeedsAnimation = true;
                return true;
            }
            this.mChildrenToAddAnimated.remove(expandableView);
            this.mFromMoreCardAdditions.remove(expandableView);
        }
        return false;
    }

    public final float getAppearEndPosition() {
        int height = this.mAmbientState.mStackTopMargin;
        if (this.mEmptyShadeView.getVisibility() != 8) {
            height = this.mEmptyShadeView.getHeight();
        } else if (isHeadsUpTransition() || (this.mInHeadsUpPinnedMode && !this.mAmbientState.mDozing)) {
            if (this.mShelf.getVisibility() != 8) {
                height += this.mShelf.getHeight() + this.mPaddingBetweenElements;
            }
            height += getPositionInLinearLayout$1(this.mAmbientState.getTrackedHeadsUpRow()) + getTopHeadsUpPinnedHeight();
        } else if (this.mShelf.getVisibility() != 8) {
            height += this.mShelf.getHeight();
        }
        return height + (onKeyguard() ? this.mAmbientState.mTopPadding : this.mIntrinsicPadding);
    }

    public final float getAppearStartPosition() {
        NotificationSection notificationSection;
        if (!isHeadsUpTransition()) {
            return getMinExpansionHeight();
        }
        NotificationSection[] notificationSectionArr = this.mSections;
        int length = notificationSectionArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                notificationSection = null;
                break;
            }
            notificationSection = notificationSectionArr[i];
            if (notificationSection.mFirstVisibleChild != null) {
                break;
            }
            i++;
        }
        return (this.mHeadsUpInset - this.mAmbientState.mStackTopMargin) + (notificationSection != null ? notificationSection.mFirstVisibleChild.getPinnedHeadsUpHeight() : 0);
    }

    public final ExpandableView getChildAtPosition(float f, float f2, boolean z, boolean z2) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() == 0 && (!z2 || !(expandableView instanceof StackScrollerDecorView))) {
                float translationY = expandableView.getTranslationY();
                float fMax = Math.max(Math.max(0, expandableView.mClipTopAmount), expandableView.mTopOverlap) + translationY;
                float fMax2 = (expandableView.mActualHeight + translationY) - Math.max(expandableView.mClipBottomAmount, expandableView.mBottomOverlap);
                int width = getWidth();
                if ((fMax2 - fMax >= this.mMinInteractionHeight || !z) && f2 >= fMax && f2 <= fMax2 && f >= 0 && f <= width) {
                    if (!(expandableView instanceof ExpandableNotificationRow)) {
                        return expandableView;
                    }
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                    boolean zEquals = Objects.equals(expandableNotificationRow.mNotificationParent, this.mTopHeadsUpRow);
                    if (this.mIsExpanded || !expandableNotificationRow.mIsHeadsUp || !expandableNotificationRow.mPinnedStatus.isPinned() || this.mTopHeadsUpRow == expandableNotificationRow || zEquals) {
                        return expandableNotificationRow.getViewAtPosition(f2 - translationY);
                    }
                }
            }
        }
        return null;
    }

    public final ExpandableView getChildAtRawPosition(float f, float f2) {
        getLocationOnScreen(this.mTempInt2);
        int[] iArr = this.mTempInt2;
        return getChildAtPosition(f - iArr[0], f2 - iArr[1], true, true);
    }

    public final List getChildrenWithBackground() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8 && !(expandableView instanceof StackScrollerDecorView) && expandableView != this.mShelf) {
                arrayList.add(expandableView);
            }
        }
        return arrayList;
    }

    public final float getCurrentOverScrollAmount(boolean z) {
        AmbientState ambientState = this.mAmbientState;
        return z ? ambientState.mOverScrollTopAmount : ambientState.mOverScrollBottomAmount;
    }

    public final int getEmptyBottomMarginInternal() {
        return Math.max(this.mMaxLayoutHeight - (this.mShouldUseSplitNotificationShade ? Math.max(this.mSplitShadeMinContentHeight, this.mContentHeight) : this.mContentHeight), 0);
    }

    public final View getFirstChildBelowTranlsationY(float f, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8) {
                float translationY = childAt.getTranslationY();
                if (translationY >= f) {
                    return childAt;
                }
                if (!z && (childAt instanceof ExpandableNotificationRow)) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) childAt;
                    if (expandableNotificationRow.mIsSummaryWithChildren && expandableNotificationRow.mChildrenExpanded) {
                        ArrayList arrayList = (ArrayList) expandableNotificationRow.getAttachedChildren();
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) arrayList.get(i2);
                            if (expandableNotificationRow2.getTranslationY() + translationY >= f) {
                                return expandableNotificationRow2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public final ExpandableView getFirstChildNotGoneInternal() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() != 8 && childAt != this.mShelf) {
                return (ExpandableView) childAt;
            }
        }
        return null;
    }

    public boolean getIsBeingDragged() {
        return this.mIsBeingDragged;
    }

    public final int getLayoutMinHeightInternal() {
        if (!isHeadsUpTransition()) {
            if (this.mShelf.getVisibility() == 8) {
                return 0;
            }
            return this.mShelf.getHeight();
        }
        ExpandableNotificationRow trackedHeadsUpRow = this.mAmbientState.getTrackedHeadsUpRow();
        if (!trackedHeadsUpRow.isAboveShelf()) {
            return getTopHeadsUpPinnedHeight();
        }
        return getTopHeadsUpPinnedHeight() + ((int) MathUtils.lerp(0, getPositionInLinearLayout$1(trackedHeadsUpRow), this.mAmbientState.mAppearFraction));
    }

    public final int getMinExpansionHeight() {
        return (this.mShelf.getHeight() - Math.max(0, ((this.mShelf.getHeight() - this.mStatusBarHeight) + this.mWaterfallTopInset) / 2)) + this.mWaterfallTopInset;
    }

    public int getOwnScrollY() {
        return this.mOwnScrollY;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getPositionInLinearLayout$1(android.view.View r20) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.getPositionInLinearLayout$1(android.view.View):int");
    }

    public final float getRubberBandFactor(boolean z) {
        if (!z) {
            return RUBBER_BAND_FACTOR_NORMAL;
        }
        if (this.mExpandedInThisMotion) {
            return 0.15f;
        }
        if (this.mIsExpansionChanging || this.mPanelTracking) {
            return 0.21f;
        }
        if (!this.mScrolledToTopOnFirstDown || this.mShouldUseSplitNotificationShade) {
            return RUBBER_BAND_FACTOR_NORMAL;
        }
        return 1.0f;
    }

    public final int getScrollRange$1() {
        int topHeadsUpPinnedHeight = this.mContentHeight;
        if (!this.mIsExpanded && this.mInHeadsUpPinnedMode) {
            topHeadsUpPinnedHeight = this.mHeadsUpInset + getTopHeadsUpPinnedHeight();
        }
        int iMax = Math.max(0, topHeadsUpPinnedHeight - this.mMaxLayoutHeight);
        int iMax2 = Math.max(0, this.mImeInset - ((getRootView().getHeight() - getHeight()) - getLocationOnScreen()[1]));
        int iMin = Math.min(iMax2, Math.max(0, topHeadsUpPinnedHeight - (getHeight() - iMax2))) + iMax;
        if (iMin > 0) {
            return Math.max(this.mShouldUseSplitNotificationShade ? this.mSidePaddings : this.mAmbientState.mTopPadding - this.mQsScrollBoundaryPosition, iMin);
        }
        return iMin;
    }

    public final int getTopHeadsUpPinnedHeight() {
        ExpandableNotificationRow expandableNotificationRow = this.mTopHeadsUpRow;
        if (expandableNotificationRow == null) {
            return 0;
        }
        GroupMembershipManagerImpl groupMembershipManagerImpl = this.mGroupMembershipManager;
        EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
        groupMembershipManagerImpl.getClass();
        if (entryAdapter.getParent() != null && !entryAdapter.isGroupRoot() && !entryAdapter.isTopLevelEntry() && expandableNotificationRow.isChildInGroup()) {
            expandableNotificationRow = expandableNotificationRow.mNotificationParent;
        }
        return expandableNotificationRow.getPinnedHeadsUpHeight(true);
    }

    public final float getTouchSlop$2(MotionEvent motionEvent) {
        return motionEvent.getClassification() == 1 ? this.mTouchSlop * this.mSlopMultiplier : this.mTouchSlop;
    }

    public final void handleEmptySpaceClick(MotionEvent motionEvent) {
        boolean zIsBelowLastNotification = isBelowLastNotification(this.mInitialTouchX, this.mInitialTouchY);
        int i = this.mStatusBarState;
        boolean z = this.mTouchIsClick;
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null) {
            String strActionToString = MotionEvent.actionToString(motionEvent.getActionMasked());
            LogBuffer logBuffer = notificationStackScrollLogger.shadeLogBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.DEBUG, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(4), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.int1 = i;
            logMessageImpl.bool1 = z;
            logMessageImpl.bool2 = zIsBelowLastNotification;
            logMessageImpl.str1 = strActionToString;
            logBuffer.commit(logMessageObtain);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            if (this.mStatusBarState != 1 && this.mTouchIsClick && isBelowLastNotification(this.mInitialTouchX, this.mInitialTouchY)) {
                NotificationStackScrollLogger notificationStackScrollLogger2 = this.mLogger;
                if (notificationStackScrollLogger2 != null) {
                    notificationStackScrollLogger2.shadeLogBuffer.log("NotificationStackScroll", LogLevel.DEBUG, "handleEmptySpaceClick: touch event propagated further", null);
                }
                NotificationPanelViewController$$ExternalSyntheticLambda0 notificationPanelViewController$$ExternalSyntheticLambda0 = this.mOnEmptySpaceClickListener;
                notificationPanelViewController$$ExternalSyntheticLambda0.f$0.onEmptySpaceClick(this.mInitialTouchX, this.mInitialTouchY);
                return;
            }
            return;
        }
        if (actionMasked != 2) {
            NotificationStackScrollLogger notificationStackScrollLogger3 = this.mLogger;
            if (notificationStackScrollLogger3 == null) {
                return;
            }
            notificationStackScrollLogger3.shadeLogBuffer.log("NotificationStackScroll", LogLevel.DEBUG, "handleEmptySpaceClick: MotionEvent ignored", null);
            return;
        }
        float touchSlop$2 = getTouchSlop$2(motionEvent);
        if (this.mTouchIsClick) {
            if (Math.abs(motionEvent.getY() - this.mInitialTouchY) > touchSlop$2 || Math.abs(motionEvent.getX() - this.mInitialTouchX) > touchSlop$2) {
                this.mTouchIsClick = false;
            }
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return !this.mForceNoOverlappingRendering && super.hasOverlappingRendering();
    }

    public final void initView(Context context, NotificationSwipeHelper notificationSwipeHelper, NotificationStackSizeCalculator notificationStackSizeCalculator) {
        OverScroller overScroller = new OverScroller(getContext());
        OverScrollerWrapper overScrollerWrapper = new OverScrollerWrapper();
        overScrollerWrapper.delegate = overScroller;
        VarHandle.storeStoreFence();
        this.mScroller = overScrollerWrapper;
        this.mSwipeHelper = notificationSwipeHelper;
        this.mNotificationStackSizeCalculator = notificationStackSizeCalculator;
        setDescendantFocusability(LineageHardwareManager.FEATURE_PICTURE_ADJUSTMENT);
        setClipChildren(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mSlopMultiplier = viewConfiguration.getScaledAmbiguousGestureMultiplier();
        this.mMinimumVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mOverflingDistance = viewConfiguration.getScaledOverflingDistance();
        Resources resources = context.getResources();
        NotificationSwipeHelper notificationSwipeHelper2 = this.mSwipeHelper;
        notificationSwipeHelper2.getClass();
        float f = resources.getDisplayMetrics().density;
        notificationSwipeHelper2.mDensityScale = f;
        ((NotificationStackScrollLayoutController.AnonymousClass8) ((SwipeHelper) notificationSwipeHelper2).mCallback).this$0.mMagneticNotificationRowManager.onDensityChange(f);
        notificationSwipeHelper2.mFalsingThreshold = resources.getDimensionPixelSize(R.dimen.swipe_helper_falsing_threshold);
        boolean z = resources.getBoolean(R.bool.is_small_screen_landscape);
        boolean z2 = this.mIsSmallLandscapeLockscreenEnabled && z;
        boolean z3 = resources.getBoolean(R.bool.config_skinnyNotifsInLandscape);
        if (z2) {
            this.mSkinnyNotifsInLandscape = false;
        } else {
            this.mSkinnyNotifsInLandscape = z3;
        }
        StringBuilder sb = new StringBuilder("mIsSmallLandscapeLockscreenEnabled=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" isSmallScreenLandscape=", " useSmallLandscapeLockscreenResources=", sb, this.mIsSmallLandscapeLockscreenEnabled, z);
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" skinnyNotifsInLandscape=", " mSkinnyNotifsInLandscape=", sb, z2, z3);
        sb.append(this.mSkinnyNotifsInLandscape);
        this.mLastInitViewDumpString = sb.toString();
        this.mLastInitViewElapsedRealtime = SystemClock.elapsedRealtime();
        this.mGapHeight = resources.getDimensionPixelSize(R.dimen.notification_section_divider_height);
        this.mStackScrollAlgorithm.initView(context);
        this.mStateAnimator.initView(context);
        AmbientState ambientState = this.mAmbientState;
        ambientState.getClass();
        ambientState.mZDistanceBetweenElements = Math.max(1, context.getResources().getDimensionPixelSize(R.dimen.z_distance_between_notifications));
        this.mPaddingBetweenElements = Math.max(1, resources.getDimensionPixelSize(R.dimen.notification_divider_height));
        this.mMinimumSpacingBetweenChildren = Math.max(1, resources.getDimensionPixelSize(R.dimen.notification_minimum_spacing_between_children));
        this.mMinTopOverScrollToEscape = resources.getDimensionPixelSize(R.dimen.min_top_overscroll_to_qs);
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(((ViewGroup) this).mContext);
        this.mBottomPadding = resources.getDimensionPixelSize(R.dimen.notification_panel_padding_bottom);
        this.mMinimumPaddings = resources.getDimensionPixelSize(R.dimen.notification_side_paddings);
        this.mQsTilePadding = resources.getDimensionPixelOffset(R.dimen.qs_tile_margin_horizontal);
        this.mSidePaddings = this.mMinimumPaddings;
        this.mMinInteractionHeight = resources.getDimensionPixelSize(R.dimen.notification_min_interaction_height);
        this.mCornerRadius = resources.getDimensionPixelSize(R.dimen.notification_corner_radius);
        this.mHeadsUpInset = resources.getDimensionPixelSize(R.dimen.heads_up_status_bar_padding) + this.mStatusBarHeight;
        this.mQsScrollBoundaryPosition = SystemBarUtils.getQuickQsOffsetHeight(((ViewGroup) this).mContext);
    }

    public final boolean isBelowLastNotification(float f, float f2) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            ExpandableView expandableView = (ExpandableView) getChildAt(childCount);
            if (expandableView.getVisibility() != 8) {
                float y = expandableView.getY();
                if (y > f2) {
                    return false;
                }
                boolean z = f2 > (((float) expandableView.mActualHeight) + y) - ((float) Math.max(expandableView.mClipBottomAmount, expandableView.mBottomOverlap));
                FooterView footerView = this.mFooterView;
                if (expandableView != footerView) {
                    if (expandableView == this.mEmptyShadeView) {
                        return true;
                    }
                    if (!z) {
                        return false;
                    }
                } else if (z) {
                    continue;
                } else {
                    float x = f - footerView.getX();
                    float f3 = f2 - y;
                    if (x >= footerView.mContent.getX() && x <= footerView.mContent.getX() + footerView.mContent.getWidth() && f3 >= footerView.mContent.getY() && f3 <= footerView.mContent.getY() + footerView.mContent.getHeight()) {
                        return false;
                    }
                }
            }
        }
        AmbientState ambientState = this.mAmbientState;
        return f2 > ((float) ambientState.mTopPadding) + ambientState.mStackTranslation;
    }

    public final boolean isFullySwipedOut(ExpandableView expandableView) {
        float measuredWidth;
        float fAbs = Math.abs(expandableView.getTranslation());
        if (this.mDismissUsingRowTranslationX) {
            float measuredWidth2 = expandableView.getMeasuredWidth();
            float measuredWidth3 = getMeasuredWidth();
            measuredWidth = measuredWidth3 - ((measuredWidth3 - measuredWidth2) / 2.0f);
        } else {
            measuredWidth = expandableView.getMeasuredWidth();
        }
        return fAbs >= Math.abs(measuredWidth);
    }

    public final boolean isHeadsUpTransition() {
        return this.mAmbientState.getTrackedHeadsUpRow() != null;
    }

    public boolean isInScrollableRegion(MotionEvent motionEvent) {
        boolean zContains;
        QSHeaderBoundsProvider qSHeaderBoundsProvider = this.mQSHeaderBoundsProvider;
        if (qSHeaderBoundsProvider == null) {
            zContains = false;
        } else {
            qSHeaderBoundsProvider.boundsOnScreenProvider.invoke(this.mQsHeaderBound);
            this.mQsHeaderBound.offsetTo(Math.round((motionEvent.getRawX() - motionEvent.getX()) + ((Integer) this.mQSHeaderBoundsProvider.leftProvider.invoke()).intValue()), Math.round(motionEvent.getRawY() - motionEvent.getY()));
            zContains = this.mQsHeaderBound.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        }
        return !zContains;
    }

    public final boolean isRubberbanded(boolean z) {
        return !z || this.mExpandedInThisMotion || this.mIsExpansionChanging || this.mPanelTracking || !this.mScrolledToTopOnFirstDown;
    }

    public boolean isVisible(View view) {
        boolean clipBounds = view.getClipBounds(this.mTmpRect);
        if (view.getVisibility() == 0) {
            return !clipBounds || this.mTmpRect.height() > 0;
        }
        return false;
    }

    public final void logHunAnimationSkipped(ExpandableNotificationRow expandableNotificationRow, String str) {
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger == null) {
            return;
        }
        String str2 = expandableNotificationRow.mLoggingKey;
        LogBuffer logBuffer = notificationStackScrollLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(12), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str2;
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void notifyAppearChangedListeners() {
        float fSaturate;
        float f;
        if (this.mKeyguardBypassEnabled && onKeyguard()) {
            float f2 = this.mAmbientState.mPulseHeight;
            f = 0.0f;
            if (f2 == 100000.0f) {
                f2 = 0.0f;
            }
            fSaturate = MathUtils.smoothStep(0.0f, this.mIntrinsicPadding, f2);
            float f3 = this.mAmbientState.mPulseHeight;
            if (f3 != 100000.0f) {
                f = f3;
            }
        } else {
            fSaturate = MathUtils.saturate(calculateAppearFraction(this.mExpandedHeight));
            f = this.mExpandedHeight;
        }
        if (fSaturate == this.mLastSentAppear && f == this.mLastSentExpandedHeight) {
            return;
        }
        this.mLastSentAppear = fSaturate;
        this.mLastSentExpandedHeight = f;
        for (int i = 0; i < this.mExpandedHeightListeners.size(); i++) {
            ((BiConsumer) this.mExpandedHeightListeners.get(i)).accept(Float.valueOf(f), Float.valueOf(fSaturate));
        }
    }

    public final void notifyHeightChangeListener(ExpandableView expandableView, boolean z) {
        NotificationPanelViewController.AnonymousClass11 anonymousClass11 = this.mOnHeightChangedListener;
        if (anonymousClass11 != null) {
            NotificationPanelViewController notificationPanelViewController = anonymousClass11.this$0;
            if (expandableView != null || !notificationPanelViewController.mQsController.getExpanded()) {
                if (z && notificationPanelViewController.mInterpolatedDarkAmount == 0.0f) {
                    notificationPanelViewController.mAnimateNextPositionUpdate = true;
                }
                ExpandableView firstChildNotGoneInternal = notificationPanelViewController.mNotificationStackScrollLayoutController.mView.getFirstChildNotGoneInternal();
                ExpandableNotificationRow expandableNotificationRow = firstChildNotGoneInternal instanceof ExpandableNotificationRow ? (ExpandableNotificationRow) firstChildNotGoneInternal : null;
                if (expandableNotificationRow != null && (expandableView == expandableNotificationRow || expandableNotificationRow.mNotificationParent == expandableNotificationRow)) {
                    notificationPanelViewController.requestScrollerTopPaddingUpdate();
                }
                notificationPanelViewController.updateExpandedHeightToMaxHeight();
            }
        }
        SharedNotificationContainerBinder.AnonymousClass3 anonymousClass3 = this.mOnHeightChangedRunnable;
        if (anonymousClass3 != null) {
            anonymousClass3.run();
        }
    }

    public final void notifyOverscrollTopListener(float f, boolean z) {
        this.mExpandHelper.mOnlyMovements = f > 1.0f;
        if (this.mDontReportNextOverScroll) {
            this.mDontReportNextOverScroll = false;
            return;
        }
        QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = this.mOverscrollTopChangedListener;
        if (nsslOverscrollTopChangedListener != null) {
            QuickSettingsControllerImpl quickSettingsControllerImpl = nsslOverscrollTopChangedListener.this$0;
            if (quickSettingsControllerImpl.mSplitShadeEnabled) {
                return;
            }
            ValueAnimator valueAnimator = quickSettingsControllerImpl.mExpansionAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            if (!quickSettingsControllerImpl.isExpansionEnabled()) {
                f = 0.0f;
            }
            if (f < 1.0f) {
                f = 0.0f;
            }
            boolean z2 = f != 0.0f && z;
            quickSettingsControllerImpl.mStackScrollerOverscrolling = z2;
            QS qs = quickSettingsControllerImpl.mQs;
            if (qs != null) {
                qs.setOverscrolling(z2);
            }
            quickSettingsControllerImpl.mExpansionFromOverscroll = f != 0.0f;
            quickSettingsControllerImpl.mLastOverscroll = f;
            quickSettingsControllerImpl.updateQsState$1();
            quickSettingsControllerImpl.setExpansionHeight(quickSettingsControllerImpl.mMinExpansionHeight + f);
        }
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        this.mWaterfallTopInset = 0;
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        if (displayCutout != null) {
            this.mWaterfallTopInset = displayCutout.getWaterfallInsets().top;
        }
        if (!this.mIsInsetAnimationRunning) {
            updateImeInset(windowInsets);
        }
        return windowInsets;
    }

    public final void onChildHeightChanged(ExpandableView expandableView, boolean z) {
        NotificationSection notificationSection;
        NotificationSection notificationSection2;
        boolean z2 = this.mAnimateStackYForContentHeightChange;
        if (z) {
            this.mAnimateStackYForContentHeightChange = true;
        }
        updateContentHeight();
        boolean z3 = expandableView instanceof ExpandableNotificationRow;
        if (z3) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (!onKeyguard() && expandableNotificationRow.mUserLocked && expandableNotificationRow != getFirstChildNotGoneInternal() && !expandableNotificationRow.mIsSummaryWithChildren) {
                float translationY = expandableNotificationRow.getTranslationY() + expandableNotificationRow.mActualHeight;
                if (expandableNotificationRow.isChildInGroup()) {
                    translationY += expandableNotificationRow.mNotificationParent.getTranslationY();
                }
                int height = this.mMaxLayoutHeight + ((int) this.mAmbientState.mStackTranslation);
                int length = this.mSections.length - 1;
                while (true) {
                    if (length < 0) {
                        notificationSection2 = null;
                        break;
                    }
                    notificationSection2 = this.mSections[length];
                    if (notificationSection2.mLastVisibleChild != null) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (expandableNotificationRow != (notificationSection2 == null ? null : notificationSection2.mLastVisibleChild) && this.mShelf.getVisibility() != 8) {
                    height -= this.mShelf.getHeight() + this.mPaddingBetweenElements;
                }
                float f = height;
                if (translationY > f) {
                    setOwnScrollY((int) ((getOwnScrollY() + translationY) - f));
                    this.mDisallowScrollingInThisMotion = true;
                }
            }
        }
        clampScrollPosition();
        notifyHeightChangeListener(expandableView, z);
        ExpandableNotificationRow expandableNotificationRow2 = z3 ? (ExpandableNotificationRow) expandableView : null;
        NotificationSection[] notificationSectionArr = this.mSections;
        int length2 = notificationSectionArr.length;
        int i = 0;
        while (true) {
            if (i >= length2) {
                notificationSection = null;
                break;
            }
            notificationSection = notificationSectionArr[i];
            if (notificationSection.mFirstVisibleChild != null) {
                break;
            } else {
                i++;
            }
        }
        ExpandableView expandableView2 = notificationSection != null ? notificationSection.mFirstVisibleChild : null;
        if (expandableNotificationRow2 != null && (expandableNotificationRow2 == expandableView2 || expandableNotificationRow2.mNotificationParent == expandableView2)) {
            updateAlgorithmLayoutMinHeight();
        }
        if (z && this.mAnimationsEnabled && (this.mIsExpanded || (expandableNotificationRow2 != null && expandableNotificationRow2.mPinnedStatus.isPinned()))) {
            this.mNeedViewResizeAnimation = true;
            this.mNeedsAnimation = true;
        }
        requestChildrenUpdate();
        if (this.mTopHeadsUpRow == expandableView) {
            Iterator it = this.mHeadsUpHeightChangedListeners.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
        this.mAnimateStackYForContentHeightChange = z2;
    }

    public final void onClearAllAnimationsEnd(int i, List list) {
        InteractionJankMonitor.getInstance().end(62);
        NotificationStackScrollLayoutController$$ExternalSyntheticLambda3 notificationStackScrollLayoutController$$ExternalSyntheticLambda3 = this.mClearAllAnimationListener;
        if (notificationStackScrollLayoutController$$ExternalSyntheticLambda3 != null) {
            NotificationStackScrollLayoutController notificationStackScrollLayoutController = (NotificationStackScrollLayoutController) notificationStackScrollLayoutController$$ExternalSyntheticLambda3.f$0;
            NotifCollection notifCollection = notificationStackScrollLayoutController.mNotifCollection;
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    EntryAdapter entryAdapter = ((ExpandableNotificationRow) it.next()).mEntryAdapter;
                    arrayList.add(new EntryWithDismissStats(new DismissedByUserStats(3, ((NotificationVisibilityProviderImpl) notificationStackScrollLayoutController.mVisibilityProvider).obtain(entryAdapter.getKey())), entryAdapter.getKey(), entryAdapter.getBackingHashCode()));
                }
                notifCollection.dismissNotifications(arrayList, false);
                return;
            }
            int i2 = ((NotificationLockscreenUserManagerImpl) notificationStackScrollLayoutController.mLockscreenUserManager).mCurrentUserId;
            notifCollection.getClass();
            Assert.isMainThread();
            notifCollection.checkForReentrantCall();
            LogBuffer logBuffer = notifCollection.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(10), null);
            ((LogMessageImpl) logMessageObtain).int1 = i2;
            logBuffer.commit(logMessageObtain);
            try {
                notifCollection.mStatusBarService.onClearAllNotifications(i2);
            } catch (RemoteException e) {
                LogMessage logMessageObtain2 = logBuffer.obtain("NotifCollection", LogLevel.WTF, new NotifCollectionLogger$$ExternalSyntheticLambda3(11), null);
                ((LogMessageImpl) logMessageObtain2).str1 = e.toString();
                logBuffer.commit(logMessageObtain2);
            }
            Assert.isMainThread();
            ArrayList arrayList2 = new ArrayList(notifCollection.mReadOnlyNotificationSet);
            int size = arrayList2.size();
            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                NotificationEntry notificationEntry = (NotificationEntry) arrayList2.get(size2);
                if ((i2 != -1 && notificationEntry.mSbn.getUser().getIdentifier() != -1 && notificationEntry.mSbn.getUser().getIdentifier() != i2) || !notificationEntry.isClearable() || NotifCollection.hasFlag(notificationEntry, LineageHardwareManager.FEATURE_AUTO_CONTRAST) || notificationEntry.mDismissState == NotificationEntry.DismissState.DISMISSED) {
                    notifCollection.updateDismissInterceptors(notificationEntry);
                    if (((ArrayList) notificationEntry.mDismissInterceptors).size() > 0) {
                        LogMessage logMessageObtain3 = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(9), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain3;
                        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                        logMessageImpl.int1 = size2;
                        logMessageImpl.int2 = size;
                        logBuffer.commit(logMessageObtain3);
                    }
                    arrayList2.remove(size2);
                }
            }
            notifCollection.locallyDismissNotifications(arrayList2, false);
            notifCollection.dispatchEventsAndRebuildList("dismissAllNotifications");
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getResources();
        updateSplitNotificationShade();
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(((ViewGroup) this).mContext);
        this.mSwipeHelper.mPagingTouchSlop = ViewConfiguration.get(getContext()).getScaledPagingTouchSlop();
        initView(getContext(), this.mSwipeHelper, this.mNotificationStackSizeCalculator);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.mDebugLines) {
            Set set = this.mDebugTextUsedYPositions;
            if (set == null) {
                this.mDebugTextUsedYPositions = new HashSet();
            } else {
                set.clear();
            }
            this.mDebugPaint.setColor(-12303292);
            canvas.drawPath(this.mRoundedClipPath, this.mDebugPaint);
            drawDebugInfo(canvas, 0, -65536, "y = 0");
            int i = this.mAmbientState.mTopPadding;
            drawDebugInfo(canvas, i, -65536, SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "getTopPadding() = "));
            int iMin = Math.min(this.mMaxLayoutHeight, this.mCurrentStackHeight);
            drawDebugInfo(canvas, iMin, -256, SubMenuBuilder$$ExternalSyntheticOutline0.m(iMin, "getLayoutHeight() = "));
            int i2 = this.mMaxLayoutHeight;
            drawDebugInfo(canvas, i2, -65281, SubMenuBuilder$$ExternalSyntheticOutline0.m(i2, "mMaxLayoutHeight = "));
            if (this.mKeyguardBottomPadding >= 0.0f) {
                int height = getHeight() - ((int) this.mKeyguardBottomPadding);
                drawDebugInfo(canvas, height, -65536, SubMenuBuilder$$ExternalSyntheticOutline0.m(height, "getHeight() - mKeyguardBottomPadding = "));
            }
            int height2 = getHeight() - getEmptyBottomMarginInternal();
            drawDebugInfo(canvas, height2, -16711936, SubMenuBuilder$$ExternalSyntheticOutline0.m(height2, "getHeight() - getEmptyBottomMargin() = "));
            int i3 = (int) this.mAmbientState.mStackY;
            drawDebugInfo(canvas, i3, -16711681, SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "mAmbientState.getStackY() = "));
            AmbientState ambientState = this.mAmbientState;
            int i4 = (int) (ambientState.mStackY + ambientState.mStackHeight);
            drawDebugInfo(canvas, i4, -3355444, SubMenuBuilder$$ExternalSyntheticOutline0.m(i4, "mAmbientState.getStackY() + mAmbientState.getStackHeight() = "));
            int i5 = (int) (this.mAmbientState.mStackY + this.mIntrinsicContentHeight);
            drawDebugInfo(canvas, i5, -256, SubMenuBuilder$$ExternalSyntheticOutline0.m(i5, "mAmbientState.getStackY() + mIntrinsicContentHeight = "));
            int i6 = this.mContentHeight;
            drawDebugInfo(canvas, i6, -65281, SubMenuBuilder$$ExternalSyntheticOutline0.m(i6, "mContentHeight = "));
            int i7 = this.mRoundedRectClippingBottom;
            drawDebugInfo(canvas, i7, -12303292, SubMenuBuilder$$ExternalSyntheticOutline0.m(i7, "mRoundedRectClippingBottom) = "));
        }
    }

    @Override // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        if (!this.mScrollingEnabled || !this.mIsExpanded || this.mSwipeHelper.mIsSwiping || this.mExpandingNotification || this.mDisallowScrollingInThisMotion) {
            return false;
        }
        if ((motionEvent.getSource() & 2) != 0 && motionEvent.getAction() == 8 && !this.mIsBeingDragged) {
            float axisValue = motionEvent.getAxisValue(9);
            if (axisValue != 0.0f) {
                int verticalScrollFactor = (int) (axisValue * getVerticalScrollFactor());
                int scrollRange$1 = getScrollRange$1();
                int ownScrollY = getOwnScrollY();
                int i = ownScrollY - verticalScrollFactor;
                int i2 = i >= 0 ? i > scrollRange$1 ? scrollRange$1 : i : 0;
                if (i2 != ownScrollY) {
                    setOwnScrollY(i2);
                    return true;
                }
            }
        }
        return super.onGenericMotionEvent(motionEvent);
    }

    public final void onInitializeAccessibilityEventInternal(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEventInternal(accessibilityEvent);
        accessibilityEvent.setScrollable(this.mScrollable);
        accessibilityEvent.setMaxScrollX(((ViewGroup) this).mScrollX);
        accessibilityEvent.setScrollY(getOwnScrollY());
        accessibilityEvent.setMaxScrollY(getScrollRange$1());
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (this.mScrollable) {
            accessibilityNodeInfo.setScrollable(true);
            if (this.mBackwardScrollable) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP);
            }
            if (this.mForwardScrollable) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN);
            }
        }
        accessibilityNodeInfo.setClassName(ScrollView.class.getName());
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        NotificationStackScrollLayoutController.TouchHandler touchHandler = this.mTouchHandler;
        if (touchHandler == null || !touchHandler.onInterceptTouchEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEventScroll(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.onInterceptTouchEventScroll(android.view.MotionEvent):boolean");
    }

    public final boolean onKeyguard() {
        return this.mStatusBarState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (!this.mSuppressChildrenMeasureAndLayout) {
            float width = getWidth() / 2.0f;
            for (int i5 = 0; i5 < getChildCount(); i5++) {
                float measuredWidth = r8.getMeasuredWidth() / 2.0f;
                getChildAt(i5).layout((int) (width - measuredWidth), 0, (int) (measuredWidth + width), r8.getMeasuredHeight());
            }
        }
        this.mMaxLayoutHeight = getHeight();
        updateAlgorithmHeightAndPadding();
        updateContentHeight();
        clampScrollPosition();
        requestChildrenUpdate();
        updateFirstAndLastBackgroundViews();
        updateAlgorithmLayoutMinHeight();
        updateOwnTranslationZ();
        QSHeaderBoundsProvider qSHeaderBoundsProvider = this.mQSHeaderBoundsProvider;
        if (qSHeaderBoundsProvider != null) {
            qSHeaderBoundsProvider.heightProvider.invoke();
        }
        this.mStackScrollAlgorithm.getClass();
        this.mAnimateStackYForContentHeightChange = false;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("NotificationStackScrollLayout#onMeasure");
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int i3 = getResources().getConfiguration().orientation;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(size, "viewWidth=", " skinnyNotifsInLandscape=");
        sbM.append(this.mSkinnyNotifsInLandscape);
        sbM.append(" orientation=");
        sbM.append(i3);
        this.mLastUpdateSidePaddingDumpString = sbM.toString();
        this.mLastUpdateSidePaddingElapsedRealtime = SystemClock.elapsedRealtime();
        if (size == 0) {
            Log.e("StackScroller", "updateSidePadding: viewWidth is zero");
            this.mSidePaddings = this.mMinimumPaddings;
        } else if (i3 == 1) {
            this.mSidePaddings = this.mMinimumPaddings;
        } else if (this.mShouldUseSplitNotificationShade) {
            if (this.mSkinnyNotifsInLandscape) {
                Log.e("StackScroller", "updateSidePadding: mSkinnyNotifsInLandscape has betrayed us!");
            }
            this.mSidePaddings = this.mMinimumPaddings;
        } else {
            int i4 = this.mMinimumPaddings;
            int i5 = this.mQsTilePadding;
            this.mSidePaddings = (((size - (i4 * 2)) - (i5 * 3)) / 4) + i4 + i5;
        }
        if (this.mSuppressChildrenMeasureAndLayout) {
            Trace.endSection();
            return;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - (this.mSidePaddings * 2), View.MeasureSpec.getMode(i));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0);
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            measureChild(getChildAt(i6), iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        Trace.endSection();
    }

    public final void onOverScrollFling(int i, boolean z) {
        QuickSettingsControllerImpl.NsslOverscrollTopChangedListener nsslOverscrollTopChangedListener = this.mOverscrollTopChangedListener;
        if (nsslOverscrollTopChangedListener != null) {
            float f = i;
            QuickSettingsControllerImpl quickSettingsControllerImpl = nsslOverscrollTopChangedListener.this$0;
            if (!quickSettingsControllerImpl.isSplitShadeAndTouchXOutsideQs(quickSettingsControllerImpl.mInitialTouchX)) {
                quickSettingsControllerImpl.mLastOverscroll = 0.0f;
                quickSettingsControllerImpl.mExpansionFromOverscroll = false;
                if (z) {
                    quickSettingsControllerImpl.mStackScrollerOverscrolling = false;
                    QS qs = quickSettingsControllerImpl.mQs;
                    if (qs != null) {
                        qs.setOverscrolling(false);
                    }
                }
                quickSettingsControllerImpl.setExpansionHeight(quickSettingsControllerImpl.mExpansionHeight);
                boolean zIsExpansionEnabled = quickSettingsControllerImpl.isExpansionEnabled();
                if (!zIsExpansionEnabled && z) {
                    f = 0.0f;
                }
                int i2 = (z && zIsExpansionEnabled) ? 0 : 1;
                QuickSettingsControllerImpl$$ExternalSyntheticLambda2 quickSettingsControllerImpl$$ExternalSyntheticLambda2 = new QuickSettingsControllerImpl$$ExternalSyntheticLambda2(2);
                quickSettingsControllerImpl$$ExternalSyntheticLambda2.f$0 = nsslOverscrollTopChangedListener;
                VarHandle.storeStoreFence();
                quickSettingsControllerImpl.flingQs(f, i2, quickSettingsControllerImpl$$ExternalSyntheticLambda2, false);
            }
        }
        this.mDontReportNextOverScroll = true;
        setOverScrollAmount(0.0f, true, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onScrollTouch(android.view.MotionEvent r21) {
        /*
            Method dump skipped, instruction units count: 803
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.onScrollTouch(android.view.MotionEvent):boolean");
    }

    public final void onSecondaryPointerUp$1(MotionEvent motionEvent) {
        int action = (motionEvent.getAction() & 65280) >> 8;
        if (motionEvent.getPointerId(action) == this.mActivePointerId) {
            int i = action == 0 ? 1 : 0;
            this.mLastMotionY = (int) motionEvent.getY(i);
            this.mActivePointerId = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        NotificationStackScrollLayoutController.TouchHandler touchHandler = this.mTouchHandler;
        return (touchHandler == null || !(zOnTouchEvent = touchHandler.onTouchEvent(motionEvent))) ? super.onTouchEvent(motionEvent) : zOnTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof ExpandableView) {
            onViewAddedInternal((ExpandableView) view);
        }
    }

    public final void onViewAddedInternal(ExpandableView expandableView) {
        expandableView.setHideSensitiveForIntrinsicHeight(this.mAmbientState.mHideSensitive);
        expandableView.mOnHeightChangedListener = this.mOnChildHeightChangedListener;
        boolean z = expandableView instanceof ExpandableNotificationRow;
        if (z) {
            ((ExpandableNotificationRow) expandableView).mEntryAdapter.addOnSensitivityChangedListener(this.mOnChildSensitivityChangedListener);
        }
        generateAddAnimation(expandableView);
        boolean z2 = (this.mAnimationsEnabled || this.mPulsing) && (this.mIsExpanded || isPinnedHeadsUp(expandableView));
        if (z) {
            ((ExpandableNotificationRow) expandableView).setAnimationRunning(z2);
        }
        if (z) {
            ((ExpandableNotificationRow) expandableView).setChronometerRunning(this.mIsExpanded);
        }
        if (z) {
            ((ExpandableNotificationRow) expandableView).setDismissUsingRowTranslationX(this.mDismissUsingRowTranslationX, true);
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        SharedNotificationContainerBinder.AnonymousClass3 anonymousClass3;
        super.onViewRemoved(view);
        ExpandableView expandableView = (ExpandableView) view;
        if (!this.mChildTransferInProgress) {
            if (this.mAmbientState.isOnKeyguard() && (anonymousClass3 = this.mOnKeyguardTopLevelNotificationRemovedRunnable) != null && (expandableView instanceof ExpandableNotificationRow)) {
                anonymousClass3.run();
            }
            onViewRemovedInternal(expandableView, this);
        }
        this.mShelf.getClass();
        expandableView.requestRoundnessReset(NotificationShelf.SHELF_SCROLL);
    }

    public final void onViewRemovedInternal(ExpandableView expandableView, ViewGroup viewGroup) {
        if (this.mChangePositionInProgress) {
            return;
        }
        expandableView.mOnHeightChangedListener = null;
        boolean z = expandableView instanceof ExpandableNotificationRow;
        if (z) {
            ((ExpandableNotificationRow) expandableView).mEntryAdapter.removeOnSensitivityChangedListener(this.mOnChildSensitivityChangedListener);
        }
        int positionInLinearLayout$1 = getPositionInLinearLayout$1(expandableView);
        int intrinsicHeight = expandableView.getIntrinsicHeight() + this.mPaddingBetweenElements;
        int i = positionInLinearLayout$1 + intrinsicHeight;
        int i2 = this.mShouldUseSplitNotificationShade ? this.mSidePaddings : this.mAmbientState.mTopPadding - this.mQsScrollBoundaryPosition;
        this.mAnimateStackYForContentHeightChange = true;
        if (i <= getOwnScrollY() - i2 || positionInLinearLayout$1 < getOwnScrollY() - i2) {
            setOwnScrollY(getOwnScrollY() - intrinsicHeight);
        }
        if (viewGroup == null || !generateRemoveAnimation(expandableView)) {
            this.mSwipedOutViews.remove(expandableView);
            if (z) {
                ((ExpandableNotificationRow) expandableView).removeChildrenWithKeepInParent();
            }
        } else if (!this.mSwipedOutViews.contains(expandableView) || !isFullySwipedOut(expandableView)) {
            NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
            if (notificationStackScrollLogger != null) {
                LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
                if (z) {
                    if (viewGroup instanceof NotificationChildrenContainer) {
                        String str = ((ExpandableNotificationRow) expandableView).mLoggingKey;
                        String str2 = ((NotificationChildrenContainer) viewGroup).mContainingNotification.mLoggingKey;
                        LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(14), null);
                        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                        logMessageImpl.str1 = str;
                        logMessageImpl.str2 = str2;
                        logBuffer.commit(logMessageObtain);
                    } else if (viewGroup instanceof NotificationStackScrollLayout) {
                        String str3 = ((ExpandableNotificationRow) expandableView).mLoggingKey;
                        LogMessage logMessageObtain2 = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(0), null);
                        ((LogMessageImpl) logMessageObtain2).str1 = str3;
                        logBuffer.commit(logMessageObtain2);
                    } else {
                        String str4 = ((ExpandableNotificationRow) expandableView).mLoggingKey;
                        LogMessage logMessageObtain3 = logBuffer.obtain("NotificationStackScroll", LogLevel.ERROR, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(16), null);
                        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain3;
                        logMessageImpl2.str1 = str4;
                        logMessageImpl2.str2 = viewGroup.toString();
                        logBuffer.commit(logMessageObtain3);
                    }
                }
            }
            viewGroup.addTransientView(expandableView, 0);
            expandableView.mTransientContainer = viewGroup;
        }
        if (z) {
            ((ExpandableNotificationRow) expandableView).setAnimationRunning(false);
        }
        if (z) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
            if (expandableNotificationRow.mRefocusOnDismiss || expandableNotificationRow.isAccessibilityFocused()) {
                View firstChildBelowTranlsationY = expandableNotificationRow.mChildAfterViewWhenDismissed;
                if (firstChildBelowTranlsationY == null) {
                    ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mGroupParentWhenDismissed;
                    firstChildBelowTranlsationY = getFirstChildBelowTranlsationY(expandableNotificationRow2 != null ? expandableNotificationRow2.getTranslationY() : expandableView.getTranslationY(), true);
                }
                if (firstChildBelowTranlsationY != null) {
                    firstChildBelowTranlsationY.requestAccessibilityFocus();
                }
            }
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        cancelLongPress();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        if (r6 != 16908346) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean performAccessibilityActionInternal(int r6, android.os.Bundle r7) {
        /*
            r5 = this;
            boolean r7 = super.performAccessibilityActionInternal(r6, r7)
            r0 = 1
            if (r7 == 0) goto L8
            return r0
        L8:
            boolean r7 = r5.isEnabled()
            r1 = 0
            if (r7 != 0) goto L10
            goto L6a
        L10:
            r7 = 4096(0x1000, float:5.74E-42)
            if (r6 == r7) goto L25
            r7 = 8192(0x2000, float:1.148E-41)
            if (r6 == r7) goto L23
            r7 = 16908344(0x1020038, float:2.3877386E-38)
            if (r6 == r7) goto L23
            r7 = 16908346(0x102003a, float:2.3877392E-38)
            if (r6 == r7) goto L25
            goto L6a
        L23:
            r6 = -1
            goto L26
        L25:
            r6 = r0
        L26:
            int r7 = r5.getHeight()
            int r2 = r5.mPaddingBottom
            int r7 = r7 - r2
            com.android.systemui.statusbar.notification.stack.AmbientState r2 = r5.mAmbientState
            int r2 = r2.mTopPadding
            int r7 = r7 - r2
            int r2 = r5.mPaddingTop
            int r7 = r7 - r2
            com.android.systemui.statusbar.NotificationShelf r2 = r5.mShelf
            int r2 = r2.getHeight()
            int r7 = r7 - r2
            int r2 = r5.getOwnScrollY()
            int r6 = r6 * r7
            int r6 = r6 + r2
            int r7 = r5.getScrollRange$1()
            int r6 = java.lang.Math.min(r6, r7)
            int r6 = java.lang.Math.max(r1, r6)
            int r7 = r5.getOwnScrollY()
            if (r6 == r7) goto L6a
            com.android.systemui.statusbar.notification.stack.OverScrollerWrapper r7 = r5.mScroller
            int r2 = r5.mScrollX
            int r3 = r5.getOwnScrollY()
            int r4 = r5.getOwnScrollY()
            int r6 = r6 - r4
            android.widget.OverScroller r7 = r7.delegate
            r7.startScroll(r2, r3, r1, r6)
            r5.animateScroll()
            return r0
        L6a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.performAccessibilityActionInternal(int, android.os.Bundle):boolean");
    }

    public final void removeTransientView(View view) {
        NotificationStackScrollLogger notificationStackScrollLogger = this.mLogger;
        if (notificationStackScrollLogger != null && (view instanceof ExpandableNotificationRow)) {
            String str = ((ExpandableNotificationRow) view).mLoggingKey;
            LogBuffer logBuffer = notificationStackScrollLogger.notificationRenderBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotificationStackScroll", LogLevel.INFO, new NotificationStackScrollLogger$$ExternalSyntheticLambda0(11), null);
            ((LogMessageImpl) logMessageObtain).str1 = str;
            logBuffer.commit(logMessageObtain);
        }
        super.removeTransientView(view);
    }

    public final void requestChildrenUpdate() {
        if (this.mChildrenUpdateRequested) {
            return;
        }
        getViewTreeObserver().addOnPreDrawListener(this.mChildrenUpdater);
        this.mChildrenUpdateRequested = true;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (z) {
            cancelLongPress();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        Trace.instant(4096L, "NotificationStackScrollLayout#requestLayout");
        super.requestLayout();
    }

    public final void resetAllSwipeState() {
        List<ExpandableNotificationRow> attachedChildren;
        Trace.beginSection("NSSL.resetAllSwipeState()");
        NotificationSwipeHelper notificationSwipeHelper = this.mSwipeHelper;
        notificationSwipeHelper.resetSwipeStates(true);
        MagneticNotificationRowManagerImpl magneticNotificationRowManagerImpl = ((NotificationStackScrollLayoutController.AnonymousClass8) notificationSwipeHelper.mCallback).this$0.mMagneticNotificationRowManager;
        magneticNotificationRowManagerImpl.detachDirectionEstimator.reset();
        for (MagneticRowListener magneticRowListener : magneticNotificationRowManagerImpl.currentMagneticListeners) {
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).cancelMagneticAnimations();
            }
            if (magneticRowListener != null) {
                ((ExpandableView.AnonymousClass2) magneticRowListener).this$0.cancelTranslationAnimations();
            }
        }
        magneticNotificationRowManagerImpl.setCurrentState(MagneticNotificationRowManagerImpl.State.IDLE);
        EmptyList emptyList = EmptyList.INSTANCE;
        magneticNotificationRowManagerImpl.currentMagneticListeners = emptyList;
        magneticNotificationRowManagerImpl.notificationRoundnessManager.setViewsAffectedBySwipe(emptyList);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            NotificationSwipeHelper notificationSwipeHelper2 = this.mSwipeHelper;
            notificationSwipeHelper2.getClass();
            if (childAt.getTranslationX() != 0.0f || childAt.getAlpha() != 1.0f) {
                notificationSwipeHelper2.setTranslation(childAt, 0.0f);
                notificationSwipeHelper2.updateSwipeProgressFromOffset(childAt, 0.0f, true);
            }
            if ((childAt instanceof ExpandableNotificationRow) && (attachedChildren = ((ExpandableNotificationRow) childAt).getAttachedChildren()) != null) {
                for (ExpandableNotificationRow expandableNotificationRow : attachedChildren) {
                    NotificationSwipeHelper notificationSwipeHelper3 = this.mSwipeHelper;
                    notificationSwipeHelper3.getClass();
                    if (expandableNotificationRow.getTranslationX() != 0.0f || expandableNotificationRow.getAlpha() != 1.0f) {
                        notificationSwipeHelper3.setTranslation(expandableNotificationRow, 0.0f);
                        notificationSwipeHelper3.updateSwipeProgressFromOffset(expandableNotificationRow, 0.0f, true);
                    }
                }
            }
        }
        updateContinuousShadowDrawing();
        Trace.endSection();
    }

    public final boolean scrollTo(View view) {
        ExpandableView expandableView = (ExpandableView) view;
        int positionInLinearLayout$1 = getPositionInLinearLayout$1(view);
        int iTargetScrollForView = targetScrollForView(expandableView, positionInLinearLayout$1);
        int intrinsicHeight = expandableView.getIntrinsicHeight() + positionInLinearLayout$1;
        if (getOwnScrollY() >= iTargetScrollForView && intrinsicHeight >= getOwnScrollY()) {
            return false;
        }
        OverScrollerWrapper overScrollerWrapper = this.mScroller;
        overScrollerWrapper.delegate.startScroll(((ViewGroup) this).mScrollX, getOwnScrollY(), 0, iTargetScrollForView - getOwnScrollY());
        this.mDontReportNextOverScroll = true;
        animateScroll();
        return true;
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        super.setAlpha(f);
        if (Trace.isEnabled()) {
            Trace.setCounter(TrackGroupUtils.trackGroup("shade", "NSSLResultingAlpha"), (int) (f * 100.0f));
        }
    }

    public final void setAnimationRunning(boolean z) {
        if (z != this.mAnimationRunning) {
            if (z) {
                getViewTreeObserver().addOnPreDrawListener(this.mRunningAnimationUpdater);
            } else {
                getViewTreeObserver().removeOnPreDrawListener(this.mRunningAnimationUpdater);
            }
            this.mAnimationRunning = z;
            updateContinuousShadowDrawing();
        }
    }

    public void setClearAllInProgress(boolean z) {
        this.mClearAllInProgress = z;
        this.mAmbientState.mClearAllInProgress = z;
        this.mController.mNotificationRoundnessManager.mIsClearAllInProgress = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setExpandedHeight(float r8) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.setExpandedHeight(float):void");
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        if (this.mHeadsUpAnimatingAway != z) {
            this.mHeadsUpAnimatingAway = z;
        }
        updateClipping$1();
    }

    public void setIsBeingDragged(boolean z) {
        this.mIsBeingDragged = z;
        if (z) {
            requestDisallowInterceptTouchEvent(true);
            cancelLongPress();
            this.mSwipeHelper.resetExposedMenuView(true, true);
        }
    }

    public void setIsExpanded(boolean z) {
        boolean z2 = z != this.mIsExpanded;
        this.mIsExpanded = z;
        this.mStackScrollAlgorithm.mIsExpanded = z;
        this.mAmbientState.mShadeExpanded = z;
        this.mStateAnimator.mShadeExpanded = z;
        this.mSwipeHelper.mIsExpanded = z;
        if (z2) {
            this.mWillExpand = false;
            if (z) {
                for (int i = 0; i < getChildCount(); i++) {
                    ExpandableView expandableView = (ExpandableView) getChildAt(i);
                    if (expandableView instanceof ExpandableNotificationRow) {
                        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) expandableView;
                        if (!expandableNotificationRow.mExpandAnimationRunning) {
                            expandableNotificationRow.resetAllContentAlphas();
                        }
                    }
                }
            } else {
                this.mGroupExpansionManager.collapseGroups();
                ExpandHelper expandHelper = this.mExpandHelper;
                expandHelper.finishExpanding(0.0f, true, false);
                expandHelper.mResizedView = null;
                expandHelper.mSGD = new ScaleGestureDetector(expandHelper.mContext, expandHelper.mScaleGestureListener);
                if (!this.mIsExpansionChanging) {
                    resetAllSwipeState();
                }
                finalizeClearAllAnimation();
            }
            updateNotificationAnimationStates();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) childAt).setChronometerRunning(this.mIsExpanded);
                }
            }
            requestChildrenUpdate();
            updateUseRoundedRectClipping();
            updateDismissBehavior();
        }
    }

    public final void setOverScrollAmount(float f, boolean z, boolean z2, boolean z3) {
        setOverScrollAmount(f, z, z2, z3, isRubberbanded(z));
    }

    public void setOwnScrollY(int i) {
        setOwnScrollY(i, false);
    }

    public final float setPulseHeight(float f) {
        float fMax;
        this.mAmbientState.setPulseHeight(f);
        if (this.mKeyguardBypassEnabled) {
            notifyAppearChangedListeners();
            fMax = Math.max(0.0f, f - this.mIntrinsicPadding);
        } else {
            fMax = Math.max(0.0f, f - this.mAmbientState.getInnerHeight(true));
        }
        requestChildrenUpdate();
        return fMax;
    }

    public void setStatusBarState(int i) {
        this.mStatusBarState = i;
        AmbientState ambientState = this.mAmbientState;
        if (ambientState.mStatusBarState != 1) {
            ambientState.mIsFlingRequiredAfterLockScreenSwipeUp = false;
        }
        ambientState.mStatusBarState = i;
        NotificationShelf notificationShelf = this.mShelf;
        boolean z = i == 1;
        if (notificationShelf.mOnKeyguard != z) {
            notificationShelf.mOnKeyguard = z;
            notificationShelf.updateBackgroundTint();
        }
        this.mSpeedBumpIndexDirty = true;
        updateDismissBehavior();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public boolean shouldRefuseTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0018 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
    public final void startAnimationToState$1() {
        /*
            Method dump skipped, instruction units count: 2360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.startAnimationToState$1():void");
    }

    public final int targetScrollForView(ExpandableView expandableView, int i) {
        return ((Math.max(0, this.mImeInset - ((getRootView().getHeight() - getHeight()) - getLocationOnScreen()[1])) + (expandableView.getIntrinsicHeight() + i)) - getHeight()) + ((this.mIsExpanded || !isPinnedHeadsUp(expandableView)) ? this.mAmbientState.mTopPadding : this.mHeadsUpInset);
    }

    public final void updateAlgorithmHeightAndPadding() {
        this.mAmbientState.mLayoutHeight = Math.min(this.mMaxLayoutHeight, this.mCurrentStackHeight);
        this.mAmbientState.mLayoutMaxHeight = this.mMaxLayoutHeight;
        updateAlgorithmLayoutMinHeight();
    }

    public final void updateAlgorithmLayoutMinHeight() {
        this.mAmbientState.mLayoutMinHeight = (this.mQsFullScreen || isHeadsUpTransition()) ? getLayoutMinHeightInternal() : 0;
    }

    public final void updateClipping$1() {
        boolean z = (this.mRequestedClipBounds == null || this.mInHeadsUpPinnedMode || this.mHeadsUpAnimatingAway) ? false : true;
        if (this.mIsClipped != z) {
            this.mIsClipped = z;
        }
        if (this.mAmbientState.isHiddenAtAll()) {
            invalidateOutline();
            if (this.mAmbientState.isFullyHidden()) {
                setClipBounds(null);
            }
        } else if (z) {
            setClipBounds(this.mRequestedClipBounds);
        } else {
            setClipBounds(null);
        }
        setClipToOutline(false);
    }

    public final void updateContentHeight() {
        float fComputeHeight = ((int) (this.mAmbientState.isOnKeyguard() ? 0 : this.mMinimumPaddings)) + ((int) this.mNotificationStackSizeCalculator.computeHeight(this, this.mMaxDisplayedNotifications, this.mShelf != null ? r2.getHeight() : 0, "updateContentHeight"));
        this.mIntrinsicContentHeight = fComputeHeight;
        this.mContentHeight = (int) (fComputeHeight + Math.max(this.mIntrinsicPadding, this.mAmbientState.mTopPadding) + this.mBottomPadding);
        boolean z = !this.mQsFullScreen && getScrollRange$1() > 0;
        if (z != this.mScrollable) {
            this.mScrollable = z;
            setFocusable(z);
            updateForwardAndBackwardScrollability();
        }
        clampScrollPosition();
        updateStackPosition(false);
        this.mAmbientState.mContentHeight = this.mContentHeight;
    }

    public final void updateContinuousShadowDrawing() {
        boolean z = this.mAnimationRunning || this.mSwipeHelper.mIsSwiping;
        if (z != this.mContinuousShadowUpdate) {
            if (z) {
                getViewTreeObserver().addOnPreDrawListener(this.mShadowUpdater);
            } else {
                getViewTreeObserver().removeOnPreDrawListener(this.mShadowUpdater);
            }
            this.mContinuousShadowUpdate = z;
        }
    }

    public final void updateDecorViews() {
        int color = ((ViewGroup) this).mContext.getColor(android.R.color.materialColorOnTertiaryFixed);
        int color2 = ((ViewGroup) this).mContext.getColor(android.R.color.materialColorOnTertiaryFixedVariant);
        ColorUpdateLogger.Companion companion = ColorUpdateLogger.Companion;
        NotificationSectionsManager notificationSectionsManager = this.mSectionsManager;
        SectionHeaderView sectionHeaderView = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.peopleHeaderController)._view;
        if (sectionHeaderView != null) {
            sectionHeaderView.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView2 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.silentHeaderController)._view;
        if (sectionHeaderView2 != null) {
            sectionHeaderView2.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView3 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.alertingHeaderController)._view;
        if (sectionHeaderView3 != null) {
            sectionHeaderView3.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView4 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.newsHeaderController)._view;
        if (sectionHeaderView4 != null) {
            sectionHeaderView4.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView5 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.socialHeaderController)._view;
        if (sectionHeaderView5 != null) {
            sectionHeaderView5.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView6 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.recsHeaderController)._view;
        if (sectionHeaderView6 != null) {
            sectionHeaderView6.setForegroundColors(color, color2);
        }
        SectionHeaderView sectionHeaderView7 = ((SectionHeaderNodeControllerImpl) notificationSectionsManager.promoHeaderController)._view;
        if (sectionHeaderView7 != null) {
            sectionHeaderView7.setForegroundColors(color, color2);
        }
        FooterView footerView = this.mFooterView;
        if (footerView != null) {
            footerView.updateColors$2();
        }
        StackScrollerDecorView stackScrollerDecorView = this.mEmptyShadeView;
        if (stackScrollerDecorView != null) {
            EmptyShadeView emptyShadeView = (EmptyShadeView) stackScrollerDecorView;
            emptyShadeView.mEmptyText.setTextColor(color2);
            emptyShadeView.mEmptyFooterText.setTextColor(color);
            emptyShadeView.mEmptyFooterText.setCompoundDrawableTintList(ColorStateList.valueOf(color));
        }
    }

    public final void updateDismissBehavior() {
        boolean z = true;
        if (this.mShouldUseSplitNotificationShade && (this.mStatusBarState == 1 || !this.mIsExpanded)) {
            z = false;
        }
        if (this.mDismissUsingRowTranslationX != z) {
            this.mDismissUsingRowTranslationX = z;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof ExpandableNotificationRow) {
                    ((ExpandableNotificationRow) childAt).setDismissUsingRowTranslationX(z, false);
                }
            }
        }
    }

    public final void updateFirstAndLastBackgroundViews() {
        ExpandableView expandableView;
        int childCount = getChildCount() - 1;
        while (true) {
            if (childCount < 0) {
                expandableView = null;
                break;
            }
            expandableView = (ExpandableView) getChildAt(childCount);
            if (expandableView.getVisibility() != 8 && !(expandableView instanceof StackScrollerDecorView) && expandableView != this.mShelf) {
                break;
            } else {
                childCount--;
            }
        }
        this.mSectionsManager.updateFirstAndLastViewsForAllSections(this.mSections, getChildrenWithBackground());
        this.mAmbientState.mLastVisibleBackgroundChild = expandableView;
        invalidate();
    }

    public final void updateForcedScroll() {
        View view = this.mForcedScroll;
        if (view != null && (!view.hasFocus() || !this.mForcedScroll.isAttachedToWindow())) {
            this.mForcedScroll = null;
        }
        View view2 = this.mForcedScroll;
        if (view2 != null) {
            ExpandableView expandableView = (ExpandableView) view2;
            int positionInLinearLayout$1 = getPositionInLinearLayout$1(expandableView);
            int iTargetScrollForView = targetScrollForView(expandableView, positionInLinearLayout$1);
            int intrinsicHeight = expandableView.getIntrinsicHeight() + positionInLinearLayout$1;
            int iMax = Math.max(0, Math.min(iTargetScrollForView, getScrollRange$1()));
            if (getOwnScrollY() < iMax || intrinsicHeight < getOwnScrollY()) {
                setOwnScrollY(iMax);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateForwardAndBackwardScrollability() {
        /*
            r5 = this;
            boolean r0 = r5.mScrollable
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$6 r0 = r5.mScrollAdapter
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r0 = r0.this$0
            int r3 = r0.getOwnScrollY()
            int r0 = r0.getScrollRange$1()
            if (r3 < r0) goto L15
            goto L17
        L15:
            r0 = r2
            goto L18
        L17:
            r0 = r1
        L18:
            boolean r3 = r5.mScrollable
            if (r3 == 0) goto L29
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout$6 r3 = r5.mScrollAdapter
            com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout r3 = r3.this$0
            int r3 = r3.getOwnScrollY()
            if (r3 != 0) goto L27
            goto L29
        L27:
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            boolean r4 = r5.mForwardScrollable
            if (r0 != r4) goto L32
            boolean r4 = r5.mBackwardScrollable
            if (r3 == r4) goto L33
        L32:
            r1 = r2
        L33:
            r5.mForwardScrollable = r0
            r5.mBackwardScrollable = r3
            if (r1 == 0) goto L3e
            r0 = 2048(0x800, float:2.87E-42)
            r5.sendAccessibilityEvent(r0)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.updateForwardAndBackwardScrollability():void");
    }

    public final void updateImeInset(WindowInsets windowInsets) {
        ExpandableViewState expandableViewState;
        int i = windowInsets.getInsets(WindowInsets.Type.ime()).bottom;
        this.mImeInset = i;
        FooterView footerView = this.mFooterView;
        if (footerView != null && (expandableViewState = footerView.mViewState) != null) {
            FooterView.FooterViewState footerViewState = (FooterView.FooterViewState) expandableViewState;
            footerViewState.resetY = (i > 0) | footerViewState.resetY;
        }
        if (this.mForcedScroll != null) {
            updateForcedScroll();
        }
        int scrollRange$1 = getScrollRange$1();
        if (getOwnScrollY() > scrollRange$1) {
            setOwnScrollY(scrollRange$1);
        }
    }

    public void updateInterpolatedStackHeight(float f, float f2) {
        this.mAmbientState.mStackHeight = calculateInterpolatedStackHeight(f, f2);
    }

    public void updateIntrinsicStackHeight() {
        SceneContainerFlag.isUnexpectedlyInLegacyMode();
    }

    public final void updateLaunchedNotificationClipPath() {
        if (this.mLaunchingNotificationNeedsToBeClipped && this.mLaunchingNotification && this.mExpandingNotificationRow != null) {
            int[] iArr = new int[2];
            getLocationOnScreen(iArr);
            int iMin = Math.min(this.mLaunchAnimationParams.left - iArr[0], this.mRoundedRectClippingLeft);
            int iMax = Math.max(this.mLaunchAnimationParams.right - iArr[0], this.mRoundedRectClippingRight);
            int iMax2 = Math.max(this.mLaunchAnimationParams.bottom - iArr[1], this.mRoundedRectClippingBottom);
            Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
            LaunchAnimationParameters launchAnimationParameters = this.mLaunchAnimationParams;
            launchAnimationParameters.getClass();
            TransitionAnimator.Companion companion = TransitionAnimator.Companion;
            ActivityTransitionAnimator.Companion companion2 = ActivityTransitionAnimator.Companion;
            int iMin2 = (int) Math.min(MathUtils.lerp(this.mRoundedRectClippingTop, this.mLaunchAnimationParams.top - iArr[1], ((PathInterpolator) interpolator).getInterpolation(TransitionAnimator.Companion.getProgressInternal(500L, launchAnimationParameters.linearProgress, 0L, 100L))), this.mRoundedRectClippingTop);
            LaunchAnimationParameters launchAnimationParameters2 = this.mLaunchAnimationParams;
            float f = launchAnimationParameters2.topCornerRadius;
            float f2 = launchAnimationParameters2.bottomCornerRadius;
            float[] fArr = this.mLaunchedNotificationRadii;
            fArr[0] = f;
            fArr[1] = f;
            fArr[2] = f;
            fArr[3] = f;
            fArr[4] = f2;
            fArr[5] = f2;
            fArr[6] = f2;
            fArr[7] = f2;
            this.mLaunchedNotificationClipPath.reset();
            this.mLaunchedNotificationClipPath.addRoundRect(iMin, iMin2, iMax, iMax2, this.mLaunchedNotificationRadii, Path.Direction.CW);
            ExpandableNotificationRow expandableNotificationRow = this.mExpandingNotificationRow;
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            if (expandableNotificationRow2 != null) {
                expandableNotificationRow = expandableNotificationRow2;
            }
            this.mLaunchedNotificationClipPath.offset((-expandableNotificationRow.getLeft()) - expandableNotificationRow.getTranslationX(), (-expandableNotificationRow.getTop()) - expandableNotificationRow.getTranslationY());
            expandableNotificationRow.mExpandingClipPath = this.mLaunchedNotificationClipPath;
            expandableNotificationRow.invalidate();
            if (this.mShouldUseRoundedRectClipping) {
                invalidate();
            }
        }
    }

    public final void updateNotificationAnimationStates() {
        boolean z = this.mAnimationsEnabled || this.mPulsing;
        NotificationShelf notificationShelf = this.mShelf;
        notificationShelf.mAnimationsEnabled = z;
        if (!z) {
            notificationShelf.mShelfIcons.setAnimationsEnabled(false);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            z &= this.mIsExpanded || isPinnedHeadsUp(childAt);
            if (childAt instanceof ExpandableNotificationRow) {
                ((ExpandableNotificationRow) childAt).setAnimationRunning(z);
            }
        }
    }

    public final void updateOwnTranslationZ() {
        ExpandableView firstChildNotGoneInternal;
        setTranslationZ((this.mKeyguardBypassEnabled && this.mAmbientState.isHiddenAtAll() && (firstChildNotGoneInternal = getFirstChildNotGoneInternal()) != null && firstChildNotGoneInternal.showingPulsing()) ? firstChildNotGoneInternal.getTranslationZ() : 0.0f);
    }

    public final void updateRoundedClipPath() {
        this.mRoundedClipPath.reset();
        Path path = this.mRoundedClipPath;
        float f = this.mRoundedRectClippingLeft;
        int i = this.mRoundedRectClippingTop;
        int i2 = this.mRoundedRectClippingYTranslation;
        path.addRoundRect(f, i + i2, this.mRoundedRectClippingRight, this.mRoundedRectClippingBottom + i2, this.mRoundedClipCornerRadii, Path.Direction.CW);
        if (this.mShouldUseRoundedRectClipping) {
            invalidate();
        }
    }

    public void updateSplitNotificationShade() {
        boolean zShouldUseSplitNotificationShade = this.mSplitShadeStateController.shouldUseSplitNotificationShade(getResources());
        if (zShouldUseSplitNotificationShade != this.mShouldUseSplitNotificationShade) {
            this.mShouldUseSplitNotificationShade = zShouldUseSplitNotificationShade;
            this.mShouldSkipTopPaddingAnimationAfterFold = true;
            this.mAmbientState.mUseSplitShade = zShouldUseSplitNotificationShade;
            updateDismissBehavior();
            updateUseRoundedRectClipping();
            requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateStackEndHeightAndStackHeight(float r8) {
        /*
            r7 = this;
            com.android.systemui.statusbar.notification.stack.AmbientState r0 = r7.mAmbientState
            float r1 = r0.mStackHeight
            float r2 = r7.mQsExpansionFraction
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 > 0) goto L45
            boolean r0 = r0.isOnKeyguard()
            if (r0 == 0) goto L20
            com.android.systemui.statusbar.notification.stack.AmbientState r0 = r7.mAmbientState
            boolean r2 = r0.mIsSwipingUp
            if (r2 != 0) goto L45
            boolean r2 = r0.mIsFlinging
            if (r2 == 0) goto L20
            boolean r0 = r0.mIsFlingRequiredAfterLockScreenSwipeUp
            if (r0 == 0) goto L20
            goto L45
        L20:
            int r0 = r7.getHeight()
            float r0 = (float) r0
            int r2 = r7.getEmptyBottomMarginInternal()
            float r2 = (float) r2
            com.android.systemui.statusbar.notification.stack.AmbientState r4 = r7.mAmbientState
            int r4 = r4.mTopPadding
            float r4 = (float) r4
            int r5 = r7.mMaxDisplayedNotifications
            r6 = -1
            if (r5 == r6) goto L37
            float r0 = r7.mIntrinsicContentHeight
            goto L3d
        L37:
            float r0 = r0 - r2
            float r0 = r0 - r4
            float r0 = java.lang.Math.max(r3, r0)
        L3d:
            com.android.systemui.statusbar.notification.stack.AmbientState r2 = r7.mAmbientState
            r2.mStackEndHeight = r0
            r7.updateInterpolatedStackHeight(r0, r8)
            goto L4c
        L45:
            com.android.systemui.statusbar.notification.stack.AmbientState r0 = r7.mAmbientState
            float r0 = r0.mStackEndHeight
            r7.updateInterpolatedStackHeight(r0, r8)
        L4c:
            com.android.systemui.statusbar.notification.stack.AmbientState r8 = r7.mAmbientState
            float r8 = r8.mStackHeight
            int r8 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r8 == 0) goto L57
            r7.requestChildrenUpdate()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout.updateStackEndHeightAndStackHeight(float):void");
    }

    public final void updateStackPosition(boolean z) {
        float currentOverScrollAmount = this.mShouldUseSplitNotificationShade ? getCurrentOverScrollAmount(true) : 0.0f;
        float currentOverScrollAmount2 = (((r2.mTopPadding + this.mExtraTopInsetForFullShadeTransition) + this.mAmbientState.mOverExpansion) + currentOverScrollAmount) - getCurrentOverScrollAmount(false);
        AmbientState ambientState = this.mAmbientState;
        float fAboutToShowBouncerProgress = ambientState.mExpansionFraction;
        StatusBarKeyguardViewManager statusBarKeyguardViewManager = ambientState.mStatusBarKeyguardViewManager;
        if (statusBarKeyguardViewManager != null && statusBarKeyguardViewManager.isPrimaryBouncerInTransit() && this.mQsExpansionFraction > 0.0f) {
            fAboutToShowBouncerProgress = BouncerPanelExpansionCalculator.aboutToShowBouncerProgress(fAboutToShowBouncerProgress);
        }
        this.mAmbientState.mStackY = MathUtils.lerp(0.0f, currentOverScrollAmount2, fAboutToShowBouncerProgress);
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda6 = this.mOnStackYChanged;
        if (quickSettingsControllerImpl$$ExternalSyntheticLambda6 != null) {
            quickSettingsControllerImpl$$ExternalSyntheticLambda6.accept(Boolean.valueOf(z));
        }
        updateStackEndHeightAndStackHeight(fAboutToShowBouncerProgress);
    }

    public final void updateUseRoundedRectClipping() {
        boolean z = this.mIsExpanded && ((this.mQsExpansionFraction > 0.5f ? 1 : (this.mQsExpansionFraction == 0.5f ? 0 : -1)) < 0 || this.mShouldUseSplitNotificationShade);
        if (z != this.mShouldUseRoundedRectClipping) {
            this.mShouldUseRoundedRectClipping = z;
            invalidate();
        }
    }

    public final void updateViewShadows() {
        for (int i = 0; i < getChildCount(); i++) {
            ExpandableView expandableView = (ExpandableView) getChildAt(i);
            if (expandableView.getVisibility() != 8) {
                this.mTmpSortedChildren.add(expandableView);
            }
        }
        Collections.sort(this.mTmpSortedChildren, this.mViewPositionComparator);
        ExpandableView expandableView2 = null;
        int i2 = 0;
        while (i2 < this.mTmpSortedChildren.size()) {
            ExpandableView expandableView3 = (ExpandableView) this.mTmpSortedChildren.get(i2);
            float translationZ = expandableView3.getTranslationZ();
            float translationZ2 = (expandableView2 == null ? translationZ : expandableView2.getTranslationZ()) - translationZ;
            if (translationZ2 <= 0.0f || translationZ2 >= RUBBER_BAND_FACTOR_NORMAL) {
                expandableView3.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
            } else {
                expandableView3.setFakeShadowIntensity(translationZ2 / RUBBER_BAND_FACTOR_NORMAL, expandableView2.getOutlineAlpha(), (int) ((expandableView2.getTranslationY() + expandableView2.mActualHeight) - expandableView3.getTranslationY()), (int) (expandableView2.getTranslation() + expandableView2.getOutlineTranslation()));
            }
            i2++;
            expandableView2 = expandableView3;
        }
        this.mTmpSortedChildren.clear();
    }

    public final void updateVisibility$4() {
        this.mController.mView.setVisibility(!this.mAmbientState.isFullyHidden() || !onKeyguard() ? 0 : 4);
    }

    public final void setOverScrollAmount(float f, boolean z, boolean z2, boolean z3, boolean z4) {
        if (z3) {
            StackStateAnimator stackStateAnimator = this.mStateAnimator;
            ValueAnimator valueAnimator = z ? stackStateAnimator.mTopOverScrollAnimator : stackStateAnimator.mBottomOverScrollAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
        float fMax = Math.max(0.0f, f);
        if (!z2) {
            float rubberBandFactor = fMax / getRubberBandFactor(z);
            if (z) {
                this.mOverScrolledTopPixels = rubberBandFactor;
            } else {
                this.mOverScrolledBottomPixels = rubberBandFactor;
            }
            AmbientState ambientState = this.mAmbientState;
            if (z) {
                ambientState.mOverScrollTopAmount = fMax;
            } else {
                ambientState.mOverScrollBottomAmount = fMax;
            }
            if (z) {
                notifyOverscrollTopListener(fMax, z4);
            }
            updateStackPosition(false);
            requestChildrenUpdate();
            return;
        }
        StackStateAnimator stackStateAnimator2 = this.mStateAnimator;
        float currentOverScrollAmount = stackStateAnimator2.mHostLayout.getCurrentOverScrollAmount(z);
        if (fMax == currentOverScrollAmount) {
            return;
        }
        ValueAnimator valueAnimator2 = z ? stackStateAnimator2.mTopOverScrollAnimator : stackStateAnimator2.mBottomOverScrollAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(currentOverScrollAmount, fMax);
        valueAnimatorOfFloat.setDuration(360L);
        StackStateAnimator.AnonymousClass4 anonymousClass4 = new StackStateAnimator.AnonymousClass4();
        anonymousClass4.this$0 = stackStateAnimator2;
        anonymousClass4.val$onTop = z;
        anonymousClass4.val$isRubberbanded = z4;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass4);
        valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
        valueAnimatorOfFloat.addListener(stackStateAnimator2.new AnonymousClass2(z));
        valueAnimatorOfFloat.start();
        if (z) {
            stackStateAnimator2.mTopOverScrollAnimator = valueAnimatorOfFloat;
        } else {
            stackStateAnimator2.mBottomOverScrollAnimator = valueAnimatorOfFloat;
        }
    }

    public final void setOwnScrollY(int i, boolean z) {
        AmbientState ambientState = this.mAmbientState;
        if (ambientState.mIsClosing || ambientState.mClearAllInProgress || i == getOwnScrollY()) {
            return;
        }
        int i2 = ((ViewGroup) this).mScrollX;
        onScrollChanged(i2, i, i2, getOwnScrollY());
        this.mOwnScrollY = i;
        AmbientState ambientState2 = this.mAmbientState;
        int ownScrollY = getOwnScrollY();
        ambientState2.getClass();
        ambientState2.mScrollY = Math.max(ownScrollY, 0);
        QuickSettingsControllerImpl$$ExternalSyntheticLambda6 quickSettingsControllerImpl$$ExternalSyntheticLambda6 = this.mScrollListener;
        if (quickSettingsControllerImpl$$ExternalSyntheticLambda6 != null) {
            quickSettingsControllerImpl$$ExternalSyntheticLambda6.accept(Integer.valueOf(getOwnScrollY()));
        }
        updateForwardAndBackwardScrollability();
        requestChildrenUpdate();
        updateStackPosition(z);
    }
}
