package com.android.systemui.statusbar.notification.row;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IndentingPrintWriter;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.core.PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.app.tracing.TraceUtils$$ExternalSyntheticLambda0;
import com.android.app.tracing.TrackGroupUtils;
import com.android.internal.graphics.ColorUtils;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.FrameworkStatsLog;
import com.android.internal.widget.CallLayout;
import com.android.internal.widget.ConversationLayout;
import com.android.internal.widget.MessagingLayout;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.Flags;
import com.android.systemui.flags.RefactorFlag;
import com.android.systemui.flags.RefactorFlag$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.flags.UnreleasedFlag;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.Plugin;
import com.android.systemui.plugins.PluginListener;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.AboveShelfObserver;
import com.android.systemui.statusbar.notification.BundleInteractedEvent;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.ConversationNotificationManager$onEntryViewBound$1;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationClicker;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.collection.BundleEntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.PinnedStatus;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.shared.NotificationBundleUi;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MagneticRowListener;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerLogger;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.stack.SwipeableView;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLoggerImpl;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$$ExternalSyntheticLambda5;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.statusbar.policy.SmartReplyView;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.wm.shell.shared.animation.PhysicsAnimator;
import com.android.wm.shell.shared.animation.PhysicsAnimatorKt;
import com.google.android.msdl.data.model.MSDLToken;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandableNotificationRow extends ActivatableNotificationView implements PluginListener, SwipeableView, NotificationFadeAware {
    public long initializationTime;
    public boolean mAboveShelf;
    public AboveShelfObserver mAboveShelfChangedListener;
    public boolean mAnimationRunning;
    public String mAppName;
    public BigPictureIconManager mBigPictureIconManager;
    public View.OnClickListener mBubbleClickListener;
    public BundleInteractionLogger mBundleInteractionLogger;
    public KeyguardBypassController mBypassController;
    public View mChildAfterViewWhenDismissed;
    public boolean mChildIsExpanding;
    public NotificationChildrenContainer mChildrenContainer;
    public NotificationChildrenContainerLogger mChildrenContainerLogger;
    public ViewStub mChildrenContainerStub;
    public boolean mChildrenExpanded;
    public ColorUpdateLogger mColorUpdateLogger;
    public NotificationDismissibilityProviderImpl mDismissibilityProvider;
    public ExpandableNotificationRowDragController mDragController;
    public boolean mEnableNonGroupedNotificationExpand;
    public EntryAdapter mEntryAdapter;
    public boolean mExpandAnimationRunning;
    public final AnonymousClass1 mExpandClickListener;
    public boolean mExpandable;
    public boolean mExpandedWhenPinned;
    public Path mExpandingClipPath;
    public ConversationNotificationManager$onEntryViewBound$1 mExpansionChangedListener;
    public final ExpandableNotificationRow$$ExternalSyntheticLambda0 mExpireRecentlyAlertedFlag;
    public FalsingManager mFalsingManager;
    public boolean mGroupExpansionChanging;
    public GroupExpansionManagerImpl mGroupExpansionManager;
    public GroupMembershipManagerImpl mGroupMembershipManager;
    public ExpandableNotificationRow mGroupParentWhenDismissed;
    public NotificationGuts mGuts;
    public ViewStub mGutsStub;
    public boolean mHasStatusBarChipDuringHeadsUpAnimation;
    public boolean mHasUserChangedExpansion;
    public float mHeaderVisibleAmount;
    public NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 mHeadsUpAnimatingAwayListener;
    public HeadsUpManager mHeadsUpManager;
    public boolean mHeadsupDisappearRunning;
    public boolean mHideSensitiveForIntrinsicHeight;
    public boolean mIgnoreLockscreenConstraints;
    public ImageModelIndex mImageModelIndex;
    public final NotificationInlineImageResolver mImageResolver;
    public boolean mIsBundle;
    public boolean mIsFaded;
    public boolean mIsHeadsUp;
    public boolean mIsMinimized;
    public boolean mIsShowingAppIcon;
    public boolean mIsSnoozed;
    public boolean mIsSummaryWithChildren;
    public boolean mIsSystemChildExpanded;
    public boolean mIsSystemExpanded;
    public boolean mJustClicked;
    public boolean mKeepInParentForDismissAnimation;
    public String mKey;
    public boolean mLastChronometerRunning;
    public NotificationMenuRow mLayoutListener;
    public NotificationContentView[] mLayouts;
    public ExpandableNotificationRowController.AnonymousClass2 mLogger;
    public String mLoggingKey;
    public ExpandableNotificationRowController$$ExternalSyntheticLambda0 mLongPressListener;
    public int mMaxExpandedHeight;
    public int mMaxExpandedHeightForPromotedOngoing;
    public int mMaxHeadsUpHeight;
    public int mMaxHeadsUpHeightBeforeN;
    public int mMaxHeadsUpHeightBeforeP;
    public int mMaxHeadsUpHeightBeforeS;
    public int mMaxSmallHeight;
    public int mMaxSmallHeightBeforeN;
    public int mMaxSmallHeightBeforeP;
    public int mMaxSmallHeightBeforeS;
    public int mMaxSmallHeightWithSummarization;
    public NotificationMenuRowPlugin mMenuRow;
    public MetricsLogger mMetricsLogger;
    public boolean mMustStayOnScreen;
    public NotificationActivityStarter mNotificationActivityStarter;
    public NotificationGutsManager mNotificationGutsManager;
    public int mNotificationLaunchHeight;
    public ExpandableNotificationRow mNotificationParent;
    public View.OnClickListener mOnClickListener;
    public NotificationClicker.AnonymousClass1 mOnDragSuccessListener;
    public OnExpandClickListener mOnExpandClickListener;
    public ExpandableNotificationRow$$ExternalSyntheticLambda5 mOnFeedbackClickListener;
    public ConversationNotificationManager$onEntryViewBound$1.AnonymousClass1 mOnIntrinsicHeightReachedRunnable;
    public OnUserInteractionCallbackImpl mOnUserInteractionCallback;
    public PeopleNotificationIdentifierImpl mPeopleNotificationIdentifier;
    public PinnedStatus mPinnedStatus;
    public NotificationContentView mPrivateLayout;
    public NotificationContentView mPublicLayout;
    public NotificationRebindingTracker mRebindingTracker;
    public int mRedactionType;
    public boolean mRemoved;
    public RowContentBindStage mRowContentBindStage;
    public boolean mSaveSpaceOnLockscreen;
    public StatusBarNotificationPresenter$$ExternalSyntheticLambda5 mSecureStateProvider;
    public boolean mSensitive;
    public boolean mSensitiveHiddenInGeneral;
    public boolean mShowGroupBackgroundWhenExpanded;
    public boolean mShowNoBackground;
    public boolean mShowPublicExpander;
    public boolean mShowSnooze;
    public boolean mShowingPublic;
    public boolean mShowingPublicInitialized;
    public final float mSmallRoundness;
    public StatusBarStateController mStatusBarStateController;
    public Animator mTranslateAnim;
    public ArrayList mTranslateableViews;
    public float mTranslationWhenRemoved;
    public boolean mUpdateSelfBackgroundOnUpdate;
    public boolean mUserExpanded;
    public boolean mUserLocked;
    public boolean mWasChildInGroupWhenRemoved;
    public static final long RECENTLY_ALERTED_THRESHOLD_MS = TimeUnit.SECONDS.toMillis(30);
    public static final SourceType$Companion$from$1 BASE_VALUE = SourceType$Companion$from$1.from("BaseValue");
    public static final SourceType$Companion$from$1 FROM_PARENT = SourceType$Companion$from$1.from("FromParent(ENR)");
    public static final int SLOW_MEASURE_SIMULATE_DELAY_MS = SystemProperties.getInt("persist.notifications.extra_measure_delay_ms", 150);
    public static final AnonymousClass2 TRANSLATE_CONTENT = new AnonymousClass2("translate");

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ ExpandableNotificationRow this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandableNotificationRow expandableNotificationRow = this.this$0;
            SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
            expandableNotificationRow.toggleExpansionState(view, true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ExpandableNotificationRow) obj).getTranslation());
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((ExpandableNotificationRow) obj).setTranslation(f);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NotificationViewState extends ExpandableViewState {
        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void animateTo(View view, AnimationProperties animationProperties) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mExpandAnimationRunning) {
                    return;
                }
                if (expandableNotificationRow.mChildIsExpanding) {
                    setZTranslation(expandableNotificationRow.getTranslationZ());
                    this.clipTopAmount = expandableNotificationRow.mClipTopAmount;
                }
                super.animateTo(view, animationProperties);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                    int size = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
                    ViewState viewState = new ViewState(true);
                    float groupExpandFraction = notificationChildrenContainer.getGroupExpandFraction();
                    boolean z = (notificationChildrenContainer.mChildrenExpanded && notificationChildrenContainer.mShowDividersWhenExpanded) || ((!notificationChildrenContainer.showingAsLowPriority() && (notificationChildrenContainer.mUserLocked || notificationChildrenContainer.mContainingNotification.isGroupExpansionChanging())) && !notificationChildrenContainer.mHideDividersDuringExpand);
                    for (int i = size - 1; i >= 0; i--) {
                        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((ArrayList) notificationChildrenContainer.mAttachedChildren).get(i);
                        ExpandableViewState expandableViewState = expandableNotificationRow2.mViewState;
                        expandableViewState.animateTo(expandableNotificationRow2, animationProperties);
                        View view2 = (View) ((ArrayList) notificationChildrenContainer.mDividers).get(i);
                        viewState.initFrom(view2);
                        viewState.setYTranslation(expandableViewState.mYTranslation - notificationChildrenContainer.mDividerHeight);
                        float fInterpolate = (!notificationChildrenContainer.mChildrenExpanded || expandableViewState.mAlpha == 0.0f) ? 0.0f : notificationChildrenContainer.mDividerAlpha;
                        if (notificationChildrenContainer.mUserLocked && !notificationChildrenContainer.showingAsLowPriority()) {
                            float f = expandableViewState.mAlpha;
                            if (f != 0.0f) {
                                fInterpolate = NotificationUtils.interpolate(0.0f, notificationChildrenContainer.mDividerAlpha, Math.min(f, groupExpandFraction));
                            }
                        }
                        viewState.hidden = !z;
                        viewState.setAlpha(fInterpolate);
                        viewState.animateTo(view2, animationProperties);
                        expandableNotificationRow2.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
                    }
                    if (notificationChildrenContainer.mOverflowNumber != null) {
                        if (notificationChildrenContainer.mNeverAppliedGroupState) {
                            ViewState viewState2 = notificationChildrenContainer.mGroupOverFlowState;
                            float f2 = viewState2.mAlpha;
                            viewState2.setAlpha(0.0f);
                            notificationChildrenContainer.mGroupOverFlowState.applyToView(notificationChildrenContainer.mOverflowNumber);
                            notificationChildrenContainer.mGroupOverFlowState.setAlpha(f2);
                            notificationChildrenContainer.mNeverAppliedGroupState = false;
                        }
                        notificationChildrenContainer.mGroupOverFlowState.animateTo(notificationChildrenContainer.mOverflowNumber, animationProperties);
                    }
                    View view3 = notificationChildrenContainer.mGroupHeader;
                    if (view3 != null) {
                        ViewState viewState3 = notificationChildrenContainer.mHeaderViewState;
                        if (viewState3 != null) {
                            viewState3.applyToView(view3);
                        }
                        NotificationHeaderView notificationHeaderView = notificationChildrenContainer.mCurrentHeader;
                        if (notificationHeaderView != null) {
                            NotificationHeaderView notificationHeaderView2 = notificationHeaderView;
                            ViewState viewState4 = notificationChildrenContainer.mTopLineViewState;
                            if (viewState4 != null) {
                                viewState4.animateTo(notificationHeaderView2.getTopLineView(), animationProperties);
                            }
                            ViewState viewState5 = notificationChildrenContainer.mExpandButtonViewState;
                            if (viewState5 != null) {
                                viewState5.animateTo(notificationHeaderView2.getExpandButton(), animationProperties);
                            }
                        }
                    }
                    notificationChildrenContainer.updateChildrenClipping();
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ExpandableViewState, com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mExpandAnimationRunning) {
                    return;
                }
                if (expandableNotificationRow.mChildIsExpanding) {
                    setZTranslation(expandableNotificationRow.getTranslationZ());
                    this.clipTopAmount = expandableNotificationRow.mClipTopAmount;
                }
                super.applyToView(view);
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                    int size = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
                    ViewState viewState = new ViewState(true);
                    float groupExpandFraction = notificationChildrenContainer.mUserLocked ? notificationChildrenContainer.getGroupExpandFraction() : 0.0f;
                    boolean z = (notificationChildrenContainer.mChildrenExpanded && notificationChildrenContainer.mShowDividersWhenExpanded) || ((!notificationChildrenContainer.showingAsLowPriority() && (notificationChildrenContainer.mUserLocked || notificationChildrenContainer.mContainingNotification.isGroupExpansionChanging())) && !notificationChildrenContainer.mHideDividersDuringExpand);
                    for (int i = 0; i < size; i++) {
                        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) ((ArrayList) notificationChildrenContainer.mAttachedChildren).get(i);
                        ExpandableViewState expandableViewState = expandableNotificationRow2.mViewState;
                        expandableViewState.applyToView(expandableNotificationRow2);
                        View view2 = (View) ((ArrayList) notificationChildrenContainer.mDividers).get(i);
                        viewState.initFrom(view2);
                        viewState.setYTranslation(expandableViewState.mYTranslation - notificationChildrenContainer.mDividerHeight);
                        float fInterpolate = (!notificationChildrenContainer.mChildrenExpanded || expandableViewState.mAlpha == 0.0f) ? 0.0f : notificationChildrenContainer.mDividerAlpha;
                        if (notificationChildrenContainer.mUserLocked && !notificationChildrenContainer.showingAsLowPriority()) {
                            float f = expandableViewState.mAlpha;
                            if (f != 0.0f) {
                                fInterpolate = NotificationUtils.interpolate(0.0f, notificationChildrenContainer.mDividerAlpha, Math.min(f, groupExpandFraction));
                            }
                        }
                        viewState.hidden = !z;
                        viewState.setAlpha(fInterpolate);
                        viewState.applyToView(view2);
                        expandableNotificationRow2.setFakeShadowIntensity(0.0f, 0.0f, 0, 0);
                    }
                    ViewState viewState2 = notificationChildrenContainer.mGroupOverFlowState;
                    if (viewState2 != null) {
                        viewState2.applyToView(notificationChildrenContainer.mOverflowNumber);
                        notificationChildrenContainer.mNeverAppliedGroupState = false;
                    }
                    ViewState viewState3 = notificationChildrenContainer.mHeaderViewState;
                    if (viewState3 != null) {
                        viewState3.applyToView(notificationChildrenContainer.mGroupHeader);
                    }
                    if (!notificationChildrenContainer.showingAsLowPriority()) {
                        ViewState viewState4 = notificationChildrenContainer.mTopLineViewState;
                        if (viewState4 != null) {
                            viewState4.applyToView(notificationChildrenContainer.mGroupHeader.getTopLineView());
                        }
                        ViewState viewState5 = notificationChildrenContainer.mExpandButtonViewState;
                        if (viewState5 != null) {
                            viewState5.applyToView(notificationChildrenContainer.mGroupHeader.getExpandButton());
                        }
                    }
                    notificationChildrenContainer.updateChildrenClipping();
                }
            }
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void onYTranslationAnimationFinished(View view) {
            super.onYTranslationAnimationFinished(view);
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                if (expandableNotificationRow.mHeadsupDisappearRunning) {
                    expandableNotificationRow.setHeadsUpAnimatingAway(false);
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnExpandClickListener {
    }

    public static void $r8$lambda$hPa1Mzj_3yJAOE5v3bdoAE38btg(ExpandableNotificationRow expandableNotificationRow, ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0, View view) {
        NotificationMenuRowPlugin.MenuItem feedbackMenuItem;
        expandableNotificationRow.createMenu();
        NotificationMenuRowPlugin notificationMenuRowPlugin = expandableNotificationRow.mMenuRow;
        if (notificationMenuRowPlugin == null || (feedbackMenuItem = notificationMenuRowPlugin.getFeedbackMenuItem(((FrameLayout) expandableNotificationRow).mContext)) == null) {
            return;
        }
        ((NotificationGutsManager) expandableNotificationRowController$$ExternalSyntheticLambda0.f$0).openGuts(expandableNotificationRow, view.getWidth() / 2, view.getHeight() / 2, feedbackMenuItem);
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, context);
        throw new UnsupportedOperationException("Insecure constructor");
    }

    public static /* synthetic */ void access$001(ExpandableNotificationRow expandableNotificationRow, long j, float f, boolean z, boolean z2, Runnable runnable, AnimatorListenerAdapter animatorListenerAdapter) {
        super.performRemoveAnimation(j, f, z, z2, null, runnable, animatorListenerAdapter, ExpandableView.ClipSide.BOTTOM);
    }

    public static void setChronometerRunningForChild(View view, boolean z) {
        if (view != null) {
            View viewFindViewById = view.findViewById(R.id.chooser_row);
            if (viewFindViewById instanceof Chronometer) {
                ((Chronometer) viewFindViewById).setStarted(z);
            }
        }
    }

    public static void setIconAnimationRunningForChild(View view, boolean z) {
        if (view != null) {
            setImageViewAnimationRunning((ImageView) view.findViewById(R.id.icon), z);
            setImageViewAnimationRunning((ImageView) view.findViewById(R.id.rtl), z);
        }
    }

    public static void setImageViewAnimationRunning(ImageView imageView, boolean z) {
        if (imageView != null) {
            Drawable drawable = imageView.getDrawable();
            if (drawable instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawable;
                if (z) {
                    animationDrawable.start();
                    return;
                } else {
                    animationDrawable.stop();
                    return;
                }
            }
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                if (z) {
                    animatedVectorDrawable.start();
                } else {
                    animatedVectorDrawable.stop();
                }
            }
        }
    }

    public final void addChildNotification(ExpandableNotificationRow expandableNotificationRow, int i) {
        if (this.mChildrenContainer == null) {
            this.mChildrenContainerStub.inflate();
        }
        if (expandableNotificationRow.mKeepInParentForDismissAnimation) {
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                String str = expandableNotificationRow.mLoggingKey;
                String str2 = this.mLoggingKey;
                LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.WARNING, new NotificationRowLogger$$ExternalSyntheticLambda0(8), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = str2;
                logBuffer.commit(logMessageObtain);
                return;
            }
            return;
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        notificationChildrenContainer.getClass();
        if (expandableNotificationRow.getParent() != null) {
            expandableNotificationRow.removeFromTransientContainerForAdditionTo(notificationChildrenContainer);
        }
        if (i < 0) {
            i = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
        }
        notificationChildrenContainer.mAttachedChildren.add(i, expandableNotificationRow);
        notificationChildrenContainer.addView(expandableNotificationRow);
        expandableNotificationRow.setUserLocked(notificationChildrenContainer.mUserLocked);
        View viewInflateDivider = notificationChildrenContainer.inflateDivider();
        notificationChildrenContainer.addView(viewInflateDivider);
        notificationChildrenContainer.mDividers.add(i, viewInflateDivider);
        expandableNotificationRow.setNotificationFaded(notificationChildrenContainer.mContainingNotificationIsFaded);
        ExpandableViewState expandableViewState = expandableNotificationRow.mViewState;
        if (expandableViewState != null) {
            expandableViewState.cancelAnimations(expandableNotificationRow);
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass22 = expandableNotificationRow.mLogger;
            String str3 = expandableNotificationRow.mLoggingKey;
            boolean z = expandableNotificationRow.mDrawingAppearAnimation;
            LogBuffer logBuffer2 = anonymousClass22.this$0.mLogBufferLogger.notificationRenderBuffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotifRow", LogLevel.WARNING, new NotificationRowLogger$$ExternalSyntheticLambda0(7), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = str3;
            logMessageImpl2.bool1 = z;
            logBuffer2.commit(logMessageObtain2);
            ValueAnimator valueAnimator = expandableNotificationRow.mAppearAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                expandableNotificationRow.mAppearAnimator = null;
            }
            expandableNotificationRow.enableAppearDrawing(false);
        }
        notificationChildrenContainer.applyRoundnessAndInvalidate();
        onAttachedChildrenCountChanged();
        expandableNotificationRow.setIsChildInGroup(this, true);
    }

    public final void addTransientView(View view, int i) {
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                String str = expandableNotificationRow.mLoggingKey;
                String str2 = this.mLoggingKey;
                LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.ERROR, new NotificationRowLogger$$ExternalSyntheticLambda0(0), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = str2;
                logMessageImpl.int1 = i;
                logBuffer.commit(logMessageObtain);
            }
        }
        super.addTransientView(view, i);
    }

    public final String appendTraceStyleTag(String str) {
        if (!Trace.isEnabled()) {
            return str;
        }
        StringBuilder sbM = PriorityGoalRow$GoalVariableAccessor$$ExternalSyntheticOutline0.m(str, "(");
        sbM.append(this.mEntryAdapter.getStyle());
        sbM.append(")");
        return sbM.toString();
    }

    public final void applyAudiblyAlertedRecently(boolean z) {
        if (this.mIsSummaryWithChildren) {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = notificationChildrenContainer.mGroupHeaderWrapper;
            if (notificationHeaderViewWrapper != null) {
                notificationHeaderViewWrapper.setRecentlyAudiblyAlerted(z);
            }
            NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = notificationChildrenContainer.mMinimizedGroupHeaderWrapper;
            if (notificationHeaderViewWrapper2 != null) {
                notificationHeaderViewWrapper2.setRecentlyAudiblyAlerted(z);
            }
        }
        NotificationContentView notificationContentView = this.mPrivateLayout;
        if (notificationContentView.mContractedChild != null) {
            notificationContentView.mContractedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (notificationContentView.mExpandedChild != null) {
            notificationContentView.mExpandedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (notificationContentView.mHeadsUpChild != null) {
            notificationContentView.mHeadsUpWrapper.setRecentlyAudiblyAlerted(z);
        }
        NotificationContentView notificationContentView2 = this.mPublicLayout;
        if (notificationContentView2.mContractedChild != null) {
            notificationContentView2.mContractedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (notificationContentView2.mExpandedChild != null) {
            notificationContentView2.mExpandedWrapper.setRecentlyAudiblyAlerted(z);
        }
        if (notificationContentView2.mHeadsUpChild != null) {
            notificationContentView2.mHeadsUpWrapper.setRecentlyAudiblyAlerted(z);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        if (this.mIsSummaryWithChildren) {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            RoundableState roundableState = ((ActivatableNotificationView) this).mRoundableState;
            notificationChildrenContainer.requestRoundness(roundableState.topRoundness, roundableState.bottomRoundness, FROM_PARENT, false);
        }
        super.applyRoundnessAndInvalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean areChildrenExpanded() {
        return this.mChildrenExpanded;
    }

    public final boolean areGutsExposed() {
        NotificationGuts notificationGuts = this.mGuts;
        return notificationGuts != null && notificationGuts.mExposed;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final float calculateMaxRadius() {
        float fCalculateMaxRadius = super.calculateMaxRadius();
        return this.mIsBundle ? Math.min(fCalculateMaxRadius, getContext().getResources().getDimension(com.android.wm.shell.R.dimen.notification_bundle_header_height) / 2.0f) : fCalculateMaxRadius;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean canExpandableViewBeDismissed() {
        if (areGutsExposed() || !hasFinishedInitialization()) {
            return false;
        }
        return canViewBeDismissed();
    }

    public final boolean canShowHeadsUp$1() {
        KeyguardBypassController keyguardBypassController;
        boolean zCanPeek = this.mEntryAdapter.canPeek();
        if (!this.mOnKeyguard) {
            return true;
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if ((statusBarStateController != null && statusBarStateController.isDozing()) || (keyguardBypassController = this.mBypassController) == null || keyguardBypassController.getBypassEnabled()) {
            return true;
        }
        if (zCanPeek) {
            return this.mIgnoreLockscreenConstraints || !this.mSaveSpaceOnLockscreen;
        }
        return false;
    }

    public final boolean canViewBeDismissed() {
        if (this.mDismissibilityProvider.nonDismissableEntryKeys.contains(this.mKey)) {
            return false;
        }
        return (shouldShowPublic() && this.mSensitiveHiddenInGeneral) ? false : true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void cancelTranslationAnimations() {
        PhysicsAnimator physicsAnimator = (PhysicsAnimator) PhysicsAnimatorKt.animators.get(this);
        if (physicsAnimator != null) {
            physicsAnimator.cancel();
        }
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r4 != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        if (hasRoundedCorner() == false) goto L37;
     */
    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean childNeedsClipping(android.view.View r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.NotificationContentView
            r1 = 1
            if (r0 == 0) goto L47
            r0 = r7
            com.android.systemui.statusbar.notification.row.NotificationContentView r0 = (com.android.systemui.statusbar.notification.row.NotificationContentView) r0
            boolean r2 = r6.isClippingNeeded()
            if (r2 == 0) goto Lf
            goto L57
        Lf:
            boolean r2 = r6.hasRoundedCorner()
            if (r2 == 0) goto L61
            com.android.systemui.statusbar.notification.RoundableState r2 = r6.mRoundableState
            float r3 = r2.topRoundness
            float r2 = r2.bottomRoundness
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r3 = 0
            if (r2 == 0) goto L23
            r2 = r1
            goto L24
        L23:
            r2 = r3
        L24:
            int r4 = r0.mVisibleType
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r4 = r0.getVisibleWrapper(r4)
            if (r4 != 0) goto L2e
            r4 = r3
            goto L32
        L2e:
            boolean r4 = r4.shouldClipToRounding(r2)
        L32:
            boolean r5 = r0.mUserExpanding
            if (r5 == 0) goto L44
            int r5 = r0.mTransformationStartVisibleType
            com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper r0 = r0.getVisibleWrapper(r5)
            if (r0 != 0) goto L3f
            goto L43
        L3f:
            boolean r3 = r0.shouldClipToRounding(r2)
        L43:
            r4 = r4 | r3
        L44:
            if (r4 == 0) goto L61
            goto L57
        L47:
            com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer r0 = r6.mChildrenContainer
            if (r7 != r0) goto L58
            boolean r0 = r6.isClippingNeeded()
            if (r0 != 0) goto L57
            boolean r0 = r6.hasRoundedCorner()
            if (r0 == 0) goto L61
        L57:
            return r1
        L58:
            boolean r0 = r7 instanceof com.android.systemui.statusbar.notification.row.NotificationGuts
            if (r0 == 0) goto L61
            boolean r6 = r6.hasRoundedCorner()
            return r6
        L61:
            boolean r6 = super.childNeedsClipping(r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.childNeedsClipping(android.view.View):boolean");
    }

    public final boolean childrenRequireOverlappingRendering() {
        RemoteInputView remoteInputView;
        if (this.mEntryAdapter.isColorized()) {
            return true;
        }
        NotificationContentView showingLayout = getShowingLayout();
        return (showingLayout == null || (remoteInputView = showingLayout.mExpandedRemoteInput) == null || !remoteInputView.isActive()) ? false : true;
    }

    public final void collectVisibleLocations(Map map) {
        if (getVisibility() != 0) {
            return;
        }
        map.put(this.mKey, Integer.valueOf(this.mViewState.location));
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null) {
            return;
        }
        List list = notificationChildrenContainer.mAttachedChildren;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ((ExpandableNotificationRow) arrayList.get(i)).collectVisibleLocations(map);
            i++;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final ExpandableViewState createExpandableViewState() {
        return new NotificationViewState(true);
    }

    public final NotificationMenuRowPlugin createMenu() {
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin == null) {
            return null;
        }
        if (notificationMenuRowPlugin.getMenuView() == null) {
            this.mMenuRow.createMenu(this);
            this.mMenuRow.setAppName(this.mAppName);
            addView(this.mMenuRow.getMenuView(), 0, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.mMenuRow;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        Path path = this.mExpandingClipPath;
        if (path != null && (this.mExpandAnimationRunning || this.mChildIsExpanding)) {
            canvas.clipPath(path);
        }
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void doLongClickCallback(int i, int i2) {
        createMenu();
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        doLongClickCallback(i, i2, notificationMenuRowPlugin != null ? notificationMenuRowPlugin.getLongpressMenuItem(((FrameLayout) this).mContext) : null);
    }

    public final void doSmartActionClick(int i, int i2) {
        createMenu();
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        NotificationMenuRowPlugin.MenuItem longpressMenuItem = notificationMenuRowPlugin != null ? notificationMenuRowPlugin.getLongpressMenuItem(((FrameLayout) this).mContext) : null;
        Object gutsContent = longpressMenuItem.getGutsContent();
        if (gutsContent instanceof NotificationConversationInfo) {
            ((NotificationConversationInfo) gutsContent).setSelectedAction(2);
        }
        doLongClickCallback(i, i2, longpressMenuItem);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("Notification: " + this.mKey);
        ExpandableNotificationRow$$ExternalSyntheticLambda7 expandableNotificationRow$$ExternalSyntheticLambda7 = new ExpandableNotificationRow$$ExternalSyntheticLambda7(0);
        expandableNotificationRow$$ExternalSyntheticLambda7.f$0 = this;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$1 = indentingPrintWriterAsIndenting;
        expandableNotificationRow$$ExternalSyntheticLambda7.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableNotificationRow$$ExternalSyntheticLambda7);
    }

    public final List getAttachedChildren() {
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null) {
            return null;
        }
        return notificationChildrenContainer.mAttachedChildren;
    }

    public final NotificationChildrenContainer getChildrenContainerNonNull() {
        if (this.mChildrenContainer == null) {
            this.mChildrenContainerStub.inflate();
        }
        return this.mChildrenContainer;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getCollapsedHeight() {
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            return getMinHeight(false);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        return notificationChildrenContainer.getMinHeight(notificationChildrenContainer.getMaxAllowedVisibleChildren(true), notificationChildrenContainer.mCurrentHeaderTranslation, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final View getContentView() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout() : this.mChildrenContainer;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final Path getCustomClipPath(View view) {
        if (view instanceof NotificationGuts) {
            return getClipPath(true);
        }
        return null;
    }

    public final ExpandableNotificationRow$$ExternalSyntheticLambda4 getDismissButtonOnClickListener() {
        ExpandableNotificationRow$$ExternalSyntheticLambda4 expandableNotificationRow$$ExternalSyntheticLambda4 = new ExpandableNotificationRow$$ExternalSyntheticLambda4();
        expandableNotificationRow$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        return expandableNotificationRow$$ExternalSyntheticLambda4;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final float getHeaderVisibleAmount() {
        return this.mHeaderVisibleAmount;
    }

    public final int getHeadsUpHeight() {
        return getShowingLayout().getHeadsUpHeight(false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getHeadsUpHeightWithoutHeader() {
        if (!canShowHeadsUp$1() || !this.mIsHeadsUp) {
            return getCollapsedHeight();
        }
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            return getShowingLayout().getHeadsUpHeight(true);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        return notificationChildrenContainer.getMinHeight(notificationChildrenContainer.getMaxAllowedVisibleChildren(true), 0, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getHeightWithoutLockscreenConstraints() {
        this.mIgnoreLockscreenConstraints = true;
        int intrinsicHeight = getIntrinsicHeight();
        this.mIgnoreLockscreenConstraints = false;
        return intrinsicHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getIntrinsicHeight() {
        boolean z;
        if (this.mUserLocked) {
            return this.mActualHeight;
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts == null || !(z = notificationGuts.mExposed)) {
            return (this.mSensitive && this.mHideSensitiveForIntrinsicHeight) ? getMinHeight(false) : this.mIsSummaryWithChildren ? this.mChildrenContainer.getIntrinsicHeight() : (!isChildInGroup() || isGroupExpanded$1()) ? (canShowHeadsUp$1() && isHeadsUpState()) ? (this.mPinnedStatus.isPinned() || this.mHeadsupDisappearRunning) ? getPinnedHeadsUpHeight(true) : isExpanded(false) ? Math.max(getMaxExpandHeight(), getHeadsUpHeight()) : Math.max(getCollapsedHeight(), getHeadsUpHeight()) : isExpanded(false) ? getMaxExpandHeight() : getCollapsedHeight() : this.mPrivateLayout.getMinHeight(false);
        }
        NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
        return (gutsContent == null || !z) ? notificationGuts.getHeight() : gutsContent.getActualHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getMaxContentHeight() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? getShowingLayout().getMaxHeight() : this.mChildrenContainer.getMaxContentHeight();
    }

    public final int getMaxExpandHeight() {
        int i;
        NotificationContentView notificationContentView = this.mPrivateLayout;
        if (notificationContentView.mExpandedChild != null) {
            i = 1;
        } else {
            if (notificationContentView.mContractedChild == null) {
                return notificationContentView.getMinHeight(false);
            }
            i = 0;
        }
        return notificationContentView.getExtraRemoteInputHeight(notificationContentView.mExpandedRemoteInput) + notificationContentView.getViewHeight(i, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getMinHeight(boolean z) {
        NotificationGuts notificationGuts;
        boolean z2;
        if (!z && (notificationGuts = this.mGuts) != null && (z2 = notificationGuts.mExposed)) {
            NotificationGuts.GutsContent gutsContent = notificationGuts.mGutsContent;
            return (gutsContent == null || !z2) ? notificationGuts.getHeight() : gutsContent.getActualHeight();
        }
        if (!z && canShowHeadsUp$1() && this.mIsHeadsUp && ((Boolean) ((HeadsUpManagerImpl) this.mHeadsUpManager).mTrackingHeadsUp.getValue()).booleanValue()) {
            return getPinnedHeadsUpHeight(false);
        }
        if (!this.mIsSummaryWithChildren || isGroupExpanded$1() || shouldShowPublic()) {
            return (!z && canShowHeadsUp$1() && this.mIsHeadsUp) ? getHeadsUpHeight() : getShowingLayout().getMinHeight(false);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        return notificationChildrenContainer.getMinHeight(notificationChildrenContainer.getNumberOfChildrenWhenCollapsed(), notificationChildrenContainer.mCurrentHeaderTranslation, false);
    }

    public final NotificationViewWrapper getNotificationViewWrapper() {
        NotificationViewWrapper notificationViewWrapper;
        NotificationViewWrapper notificationViewWrapper2;
        NotificationViewWrapper notificationViewWrapper3;
        if (this.mIsSummaryWithChildren) {
            return this.mChildrenContainer.mGroupHeaderWrapper;
        }
        NotificationContentView notificationContentView = this.mPrivateLayout;
        if (notificationContentView.mContractedChild != null && (notificationViewWrapper3 = notificationContentView.mContractedWrapper) != null) {
            return notificationViewWrapper3;
        }
        if (notificationContentView.mExpandedChild != null && (notificationViewWrapper2 = notificationContentView.mExpandedWrapper) != null) {
            return notificationViewWrapper2;
        }
        if (notificationContentView.mHeadsUpChild == null || (notificationViewWrapper = notificationContentView.mHeadsUpWrapper) == null) {
            return null;
        }
        return notificationViewWrapper;
    }

    public final int getOriginalIconColor() {
        NotificationContentView showingLayout = getShowingLayout();
        NotificationViewWrapper visibleWrapper = showingLayout.getVisibleWrapper(showingLayout.mVisibleType);
        int originalIconColor = visibleWrapper != null ? visibleWrapper.getOriginalIconColor() : 1;
        if (originalIconColor != 1) {
            return originalIconColor;
        }
        return this.mEntryAdapter.getContrastedColor(calculateBgColor(false, false), ((FrameLayout) this).mContext, this.mIsMinimized && !isExpanded(false));
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getPinnedHeadsUpHeight() {
        return getPinnedHeadsUpHeight(true);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final StatusBarIconView getShelfIcon() {
        return this.mEntryAdapter.getIcons().mShelfIcon;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final View getShelfTransformationTarget() {
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            NotificationContentView showingLayout = getShowingLayout();
            NotificationViewWrapper visibleWrapper = showingLayout.getVisibleWrapper(showingLayout.mVisibleType);
            if (visibleWrapper != null) {
                return visibleWrapper.getShelfTransformationTarget();
            }
            return null;
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = notificationChildrenContainer.showingAsLowPriority() ? notificationChildrenContainer.mMinimizedGroupHeaderWrapper : notificationChildrenContainer.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper == null) {
            return null;
        }
        return notificationHeaderViewWrapper.getShelfTransformationTarget();
    }

    public final NotificationContentView getShowingLayout() {
        return shouldShowPublic() ? this.mPublicLayout : this.mPrivateLayout;
    }

    public final HybridNotificationView getSingleLineView() {
        return this.mPrivateLayout.mSingleLineView;
    }

    public final Animator getTranslateViewAnimator(final float f, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, TRANSLATE_CONTENT, f);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.3
            public boolean cancelled = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                this.cancelled = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                NotificationMenuRowPlugin notificationMenuRowPlugin;
                if (!this.cancelled && f == 0.0f && (notificationMenuRowPlugin = ExpandableNotificationRow.this.mMenuRow) != null) {
                    notificationMenuRowPlugin.resetMenu();
                }
                ExpandableNotificationRow.this.mTranslateAnim = null;
            }
        });
        this.mTranslateAnim = objectAnimatorOfFloat;
        return objectAnimatorOfFloat;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final float getTranslation() {
        if (this.mDismissUsingRowTranslationX) {
            return getTranslationX();
        }
        ArrayList arrayList = this.mTranslateableViews;
        if (arrayList == null || arrayList.isEmpty()) {
            return 0.0f;
        }
        return ((View) this.mTranslateableViews.get(0)).getTranslationX();
    }

    public final ExpandableNotificationRow getViewAtPosition(float f) {
        ExpandableNotificationRow viewAtPosition;
        if (this.mIsSummaryWithChildren && this.mChildrenExpanded) {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            int size = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    viewAtPosition = null;
                    break;
                }
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) notificationChildrenContainer.mAttachedChildren).get(i);
                float translationY = expandableNotificationRow.getTranslationY();
                float fMax = Math.max(Math.max(0, expandableNotificationRow.mClipTopAmount), expandableNotificationRow.mTopOverlap) + translationY;
                float f2 = translationY + expandableNotificationRow.mActualHeight;
                if (f >= fMax && f <= f2) {
                    viewAtPosition = expandableNotificationRow.getViewAtPosition(f - fMax);
                    break;
                }
                i++;
            }
            if (viewAtPosition != null) {
                return viewAtPosition;
            }
        }
        return this;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean hasExpandingChild() {
        return this.mChildIsExpanding;
    }

    public final boolean hasFinishedInitialization() {
        return this.initializationTime != -1 && SystemClock.elapsedRealtime() > this.initializationTime + 400;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final boolean hasOverlappingRendering() {
        return super.hasOverlappingRendering() && childrenRequireOverlappingRendering();
    }

    public final void initDimens$1() {
        this.mMaxSmallHeightBeforeN = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_min_height_legacy, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightBeforeP = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_min_height_before_p, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightBeforeS = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_min_height_before_s, ((FrameLayout) this).mContext);
        this.mMaxSmallHeight = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_2025_min_height, ((FrameLayout) this).mContext);
        this.mMaxSmallHeightWithSummarization = NotificationUtils.getFontScaledHeight(R.dimen.notification_header_padding_top, ((FrameLayout) this).mContext);
        this.mMaxExpandedHeight = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_height, ((FrameLayout) this).mContext);
        this.mMaxExpandedHeightForPromotedOngoing = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_height_for_promoted_ongoing, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeN = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_heads_up_height_legacy, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeP = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_heads_up_height_before_p, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeightBeforeS = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_heads_up_height_before_s, ((FrameLayout) this).mContext);
        this.mMaxHeadsUpHeight = NotificationUtils.getFontScaledHeight(com.android.wm.shell.R.dimen.notification_max_heads_up_height, ((FrameLayout) this).mContext);
        Resources resources = getResources();
        this.mEnableNonGroupedNotificationExpand = resources.getBoolean(com.android.wm.shell.R.bool.config_enableNonGroupedNotificationExpand);
        this.mShowGroupBackgroundWhenExpanded = resources.getBoolean(com.android.wm.shell.R.bool.config_showGroupNotificationBgWhenExpanded);
    }

    public final void initialize(EntryAdapter entryAdapter, DaggerReferenceGlobalRootComponent.RemoteInputViewSubcomponentFactory remoteInputViewSubcomponentFactory, String str, String str2, ExpandableNotificationRowController.AnonymousClass2 anonymousClass2, KeyguardBypassController keyguardBypassController, GroupMembershipManagerImpl groupMembershipManagerImpl, GroupExpansionManagerImpl groupExpansionManagerImpl, HeadsUpManager headsUpManager, RowContentBindStage rowContentBindStage, OnExpandClickListener onExpandClickListener, ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0, FalsingManager falsingManager, StatusBarStateController statusBarStateController, PeopleNotificationIdentifierImpl peopleNotificationIdentifierImpl, OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, NotificationGutsManager notificationGutsManager, NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl, MetricsLogger metricsLogger, NotificationChildrenContainerLogger notificationChildrenContainerLogger, ColorUpdateLogger colorUpdateLogger, SmartReplyConstants smartReplyConstants, SmartReplyController smartReplyController, IStatusBarService iStatusBarService, UiEventLogger uiEventLogger, NotificationRebindingTracker notificationRebindingTracker, BundleInteractionLogger bundleInteractionLogger, NotificationActivityStarter notificationActivityStarter) {
        this.mEntryAdapter = entryAdapter;
        boolean z = entryAdapter instanceof BundleEntryAdapter;
        this.mIsBundle = z;
        if (z) {
            float fCalculateMaxRadius = calculateMaxRadius();
            RoundableState roundableState = ((ActivatableNotificationView) this).mRoundableState;
            if (roundableState == null) {
                ((ActivatableNotificationView) this).mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
            } else if (roundableState.maxRadius != fCalculateMaxRadius) {
                roundableState.maxRadius = fCalculateMaxRadius;
                roundableState.roundable.applyRoundnessAndInvalidate();
            }
        }
        this.mAppName = str;
        this.mRebindingTracker = notificationRebindingTracker;
        this.mNotificationActivityStarter = notificationActivityStarter;
        if (this.mMenuRow == null) {
            this.mMenuRow = new NotificationMenuRow(((FrameLayout) this).mContext, peopleNotificationIdentifierImpl, notificationActivityStarter);
        }
        if (this.mMenuRow.getMenuView() != null) {
            this.mMenuRow.setAppName(this.mAppName);
        }
        this.mLogger = anonymousClass2;
        this.mKey = str2;
        this.mLoggingKey = NotificationUtils.logKey(str2);
        this.mBypassController = keyguardBypassController;
        this.mGroupMembershipManager = groupMembershipManagerImpl;
        this.mGroupExpansionManager = groupExpansionManagerImpl;
        this.mPrivateLayout.getClass();
        this.mHeadsUpManager = headsUpManager;
        this.mRowContentBindStage = rowContentBindStage;
        this.mOnExpandClickListener = onExpandClickListener;
        ExpandableNotificationRow$$ExternalSyntheticLambda5 expandableNotificationRow$$ExternalSyntheticLambda5 = new ExpandableNotificationRow$$ExternalSyntheticLambda5(1);
        expandableNotificationRow$$ExternalSyntheticLambda5.f$0 = this;
        expandableNotificationRow$$ExternalSyntheticLambda5.f$1 = expandableNotificationRowController$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.mOnFeedbackClickListener = expandableNotificationRow$$ExternalSyntheticLambda5;
        this.mFalsingManager = falsingManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifierImpl;
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mPeopleIdentifier = this.mPeopleNotificationIdentifier;
            notificationContentView.mRemoteInputSubcomponentFactory = remoteInputViewSubcomponentFactory;
            notificationContentView.mSmartReplyConstants = smartReplyConstants;
            notificationContentView.mSmartReplyController = smartReplyController;
            notificationContentView.mStatusBarService = iStatusBarService;
            notificationContentView.mUiEventLogger = uiEventLogger;
            notificationContentView.setIsRootNamespace(true);
        }
        this.mOnUserInteractionCallback = onUserInteractionCallbackImpl;
        this.mNotificationGutsManager = notificationGutsManager;
        this.mMetricsLogger = metricsLogger;
        this.mChildrenContainerLogger = notificationChildrenContainerLogger;
        this.mColorUpdateLogger = colorUpdateLogger;
        this.mDismissibilityProvider = notificationDismissibilityProviderImpl;
        this.mBundleInteractionLogger = bundleInteractionLogger;
        setHapticFeedbackEnabled(false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isAboveShelf() {
        if (!canShowHeadsUp$1()) {
            return false;
        }
        if (this.mPinnedStatus.isPinned() || this.mHeadsupDisappearRunning) {
            return true;
        }
        return (this.mIsHeadsUp && this.mAboveShelf) || this.mExpandAnimationRunning || this.mChildIsExpanding;
    }

    public boolean isBundledSummaryClickable() {
        return this.mIsSummaryWithChildren && !isGroupExpanded$1() && isChildInGroup();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isChildInGroup() {
        return this.mNotificationParent != null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isContentExpandable() {
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            return getShowingLayout().mIsContentExpandable;
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isExpandAnimationRunning() {
        return this.mExpandAnimationRunning;
    }

    public final boolean isExpandable() {
        return (!this.mIsSummaryWithChildren || shouldShowPublic()) ? !isPromotedOngoing() && this.mEnableNonGroupedNotificationExpand && this.mExpandable : !this.mChildrenExpanded;
    }

    public final boolean isExpanded(boolean z) {
        if (isPromotedOngoing()) {
            if (shouldShowPublic()) {
                return false;
            }
            if (this.mOnKeyguard && !z && !this.mIgnoreLockscreenConstraints) {
                return !this.mSaveSpaceOnLockscreen;
            }
        } else {
            if (shouldShowPublic()) {
                return false;
            }
            if (this.mOnKeyguard && !z) {
                return false;
            }
            if ((this.mHasUserChangedExpansion || (!this.mIsSystemExpanded && !this.mIsSystemChildExpanded)) && !this.mUserExpanded) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isGroupExpanded$1() {
        return this.mGroupExpansionManager.isGroupExpanded(this.mEntryAdapter);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isGroupExpansionChanging() {
        return isChildInGroup() ? this.mNotificationParent.isGroupExpansionChanging() : this.mGroupExpansionChanging;
    }

    public boolean isGroupRoot() {
        GroupMembershipManagerImpl groupMembershipManagerImpl = this.mGroupMembershipManager;
        EntryAdapter entryAdapter = this.mEntryAdapter;
        groupMembershipManagerImpl.getClass();
        return entryAdapter.isGroupRoot();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpAnimatingAway() {
        return this.mHeadsupDisappearRunning;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isHeadsUpState() {
        return this.mIsHeadsUp || this.mHeadsupDisappearRunning;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isPinned() {
        return this.mPinnedStatus.isPinned();
    }

    public final boolean isPromotedOngoing() {
        EntryAdapter entryAdapter = this.mEntryAdapter;
        if (entryAdapter == null) {
            return false;
        }
        return entryAdapter.isPromotedOngoing();
    }

    public final boolean isShowingExpanded() {
        if (!shouldShowPublic() && ((!this.mIsMinimized || isExpanded(false)) && isGroupRoot())) {
            return isGroupExpanded$1();
        }
        if (this.mEnableNonGroupedNotificationExpand) {
            return this.mPinnedStatus.isPinned() ? this.mExpandedWhenPinned : isExpanded(false);
        }
        return false;
    }

    @Override // android.view.View
    public final boolean isSoundEffectsEnabled() {
        StatusBarNotificationPresenter$$ExternalSyntheticLambda5 statusBarNotificationPresenter$$ExternalSyntheticLambda5;
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        return (statusBarStateController == null || !statusBarStateController.isDozing() || (statusBarNotificationPresenter$$ExternalSyntheticLambda5 = this.mSecureStateProvider) == null || statusBarNotificationPresenter$$ExternalSyntheticLambda5.getAsBoolean()) && super.isSoundEffectsEnabled();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isSummaryWithChildren() {
        return this.mIsSummaryWithChildren;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void markHeadsUpSeen() {
        this.mMustStayOnScreen = false;
        updateBackgroundTint();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean mustStayOnScreen() {
        return (this.mIsHeadsUp && this.mMustStayOnScreen) || this.mPinnedStatus.isPinned();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void notifyHeightChanged(boolean z) {
        super.notifyHeightChanged(z);
        getShowingLayout().selectLayout(z || this.mUserLocked, false);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationFinished(boolean z, boolean z2) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        String str = this.mLoggingKey;
        LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.DEBUG, new NotificationRowLogger$$ExternalSyntheticLambda0(6), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logBuffer.commit(logMessageObtain);
        if (!z) {
            setHeadsUpAnimatingAway(false);
        } else {
            resetAllContentAlphas();
            setNotificationFaded(false);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationSkipped(boolean z) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        String str = this.mLoggingKey;
        LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.WARNING, new NotificationRowLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void onAppearAnimationStarted(boolean z) {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        String str = this.mLoggingKey;
        LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.DEBUG, new NotificationRowLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void onAttachedChildrenCountChanged() {
        NotificationViewWrapper notificationViewWrapper;
        boolean z = this.mIsSummaryWithChildren;
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        boolean z2 = notificationChildrenContainer != null && ((ArrayList) notificationChildrenContainer.mAttachedChildren).size() > 0;
        this.mIsSummaryWithChildren = z2;
        if (z2) {
            Trace.beginSection("ExpNotRow#onChildCountChanged (summary)");
        }
        if (!this.mIsSummaryWithChildren && z) {
            NotificationContentView notificationContentView = this.mPublicLayout;
            long when = this.mEntryAdapter.getWhen();
            if ((notificationContentView.mContractedChild == null || (notificationViewWrapper = notificationContentView.mContractedWrapper) == null) && ((notificationContentView.mExpandedChild == null || (notificationViewWrapper = notificationContentView.mExpandedWrapper) == null) && (notificationContentView.mHeadsUpChild == null || (notificationViewWrapper = notificationContentView.mHeadsUpWrapper) == null))) {
                notificationViewWrapper = null;
            }
            if (notificationViewWrapper instanceof NotificationHeaderViewWrapper) {
                ((NotificationHeaderViewWrapper) notificationViewWrapper).setNotificationWhen(when);
            }
        }
        getShowingLayout().updateBackgroundColor(false);
        this.mPrivateLayout.updateExpandButtonsDuringLayout(isExpandable(), false);
        if (this.mIsSummaryWithChildren) {
            this.mChildrenContainer.mGroupingUtil.updateChildrenAppearance();
        }
        updateChildrenVisibility();
        if (this.mIsSummaryWithChildren) {
            NotificationChildrenContainer notificationChildrenContainer2 = this.mChildrenContainer;
            RoundableState roundableState = ((ActivatableNotificationView) this).mRoundableState;
            notificationChildrenContainer2.requestRoundness(roundableState.topRoundness, roundableState.bottomRoundness, FROM_PARENT, false);
        }
        if (this.mIsSummaryWithChildren) {
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isChildInGroup()) {
            requestRoundnessReset(BASE_VALUE);
        } else {
            float f = this.mSmallRoundness;
            requestRoundness(f, f, BASE_VALUE, getRoundableState().targetView.isShown());
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onConfigurationChanged();
        }
        NotificationInlineImageResolver notificationInlineImageResolver = this.mImageResolver;
        if (notificationInlineImageResolver != null) {
            notificationInlineImageResolver.mMaxImageWidth = notificationInlineImageResolver.getMaxImageWidth();
            notificationInlineImageResolver.mMaxImageHeight = notificationInlineImageResolver.getMaxImageHeight();
        }
        BigPictureIconManager bigPictureIconManager = this.mBigPictureIconManager;
        if (bigPictureIconManager != null) {
            bigPictureIconManager.maxWidth = bigPictureIconManager.context.getResources().getDimensionPixelSize(ActivityManager.isLowRamDeviceStatic() ? R.dimen.notification_header_icon_size : R.dimen.notification_header_height);
            bigPictureIconManager.maxHeight = bigPictureIconManager.context.getResources().getDimensionPixelSize(ActivityManager.isLowRamDeviceStatic() ? R.dimen.notification_header_expand_icon_size : R.dimen.notification_header_background_height);
        }
    }

    public final void onDensityOrFontScaleChanged() {
        this.mAlwaysRoundBothCorners = getResources().getBoolean(com.android.wm.shell.R.bool.config_clipNotificationsToOutline);
        float fCalculateMaxRadius = calculateMaxRadius();
        RoundableState roundableState = ((ActivatableNotificationView) this).mRoundableState;
        if (roundableState == null) {
            ((ActivatableNotificationView) this).mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
        } else if (roundableState.maxRadius != fCalculateMaxRadius) {
            roundableState.maxRadius = fCalculateMaxRadius;
            roundableState.roundable.applyRoundnessAndInvalidate();
        }
        setClipToOutline(this.mAlwaysRoundBothCorners);
        applyRoundnessAndInvalidate();
        initDimens$1();
        this.mBackgroundNormal.setCustomBackground$1();
        reInflateViews$1();
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.dispatchConfigurationChanged(getResources().getConfiguration());
        }
    }

    public final void onExpandedByGesture(boolean z) {
        this.mMetricsLogger.action(isGroupRoot() ? 410 : 409, z);
    }

    public final void onExpansionChanged(boolean z, boolean z2) {
        boolean zIsExpanded = (!this.mIsSummaryWithChildren || (this.mIsMinimized && !z2)) ? isExpanded(false) : isGroupExpanded$1();
        if (zIsExpanded != z2) {
            updateShelfIconColor();
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                String str = this.mLoggingKey;
                int i = this.mViewState.location;
                NotificationStatsLoggerImpl notificationStatsLoggerImpl = (NotificationStatsLoggerImpl) anonymousClass2.this$0.mStatsLogger;
                notificationStatsLoggerImpl.getClass();
                NotificationStatsLoggerImpl.ExpansionState expansionState = new NotificationStatsLoggerImpl.ExpansionState(str, z, zIsExpanded, (i & 5) != 0, i);
                notificationStatsLoggerImpl.expansionStates.put(str, expansionState);
                notificationStatsLoggerImpl.maybeLogNotificationExpansionChange(expansionState);
            }
            if (this.mIsSummaryWithChildren) {
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer.mIsMinimized) {
                    boolean z3 = notificationChildrenContainer.mUserLocked;
                    if (z3) {
                        notificationChildrenContainer.setUserLocked(z3);
                    }
                    notificationChildrenContainer.updateHeaderVisibility(true);
                }
            }
            ConversationNotificationManager$onEntryViewBound$1 conversationNotificationManager$onEntryViewBound$1 = this.mExpansionChangedListener;
            if (conversationNotificationManager$onEntryViewBound$1 != null) {
                conversationNotificationManager$onEntryViewBound$1.onExpansionChanged(zIsExpanded);
            }
            if (AccessibilityManager.getInstance(((FrameLayout) this).mContext).isEnabled()) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(LineageHardwareManager.FEATURE_TOUCH_HOVERING);
                accessibilityEventObtain.setContentChangeTypes(LineageHardwareManager.FEATURE_READING_ENHANCEMENT);
                sendAccessibilityEventUnchecked(accessibilityEventObtain);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mPublicLayout = (NotificationContentView) findViewById(com.android.wm.shell.R.id.expandedPublic);
        NotificationContentView notificationContentView = (NotificationContentView) findViewById(com.android.wm.shell.R.id.expanded);
        this.mPrivateLayout = notificationContentView;
        NotificationContentView[] notificationContentViewArr = {notificationContentView, this.mPublicLayout};
        this.mLayouts = notificationContentViewArr;
        int i = 0;
        for (NotificationContentView notificationContentView2 : notificationContentViewArr) {
            notificationContentView2.mExpandClickListener = this.mExpandClickListener;
            notificationContentView2.mContainingNotification = this;
        }
        ViewStub viewStub = (ViewStub) findViewById(com.android.wm.shell.R.id.notification_guts_stub);
        this.mGutsStub = viewStub;
        ExpandableNotificationRow$$ExternalSyntheticLambda1 expandableNotificationRow$$ExternalSyntheticLambda1 = new ExpandableNotificationRow$$ExternalSyntheticLambda1(i);
        expandableNotificationRow$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        viewStub.setOnInflateListener(expandableNotificationRow$$ExternalSyntheticLambda1);
        ViewStub viewStub2 = (ViewStub) findViewById(com.android.wm.shell.R.id.child_container_stub);
        this.mChildrenContainerStub = viewStub2;
        ExpandableNotificationRow$$ExternalSyntheticLambda1 expandableNotificationRow$$ExternalSyntheticLambda12 = new ExpandableNotificationRow$$ExternalSyntheticLambda1(1);
        expandableNotificationRow$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        viewStub2.setOnInflateListener(expandableNotificationRow$$ExternalSyntheticLambda12);
        this.mTranslateableViews = new ArrayList();
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            this.mTranslateableViews.add(getChildAt(i2));
        }
        this.mTranslateableViews.remove(this.mChildrenContainerStub);
        this.mTranslateableViews.remove(this.mGutsStub);
        setDefaultFocusHighlightEnabled(false);
    }

    public final void onInitializeAccessibilityNodeInfoInternal(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        NotificationGuts.GutsContent gutsContent;
        String string;
        super.onInitializeAccessibilityNodeInfoInternal(accessibilityNodeInfo);
        if (this.mLongPressListener == null) {
            z = false;
        } else if (areGutsExposed()) {
            NotificationGuts notificationGuts = this.mGuts;
            z = !((notificationGuts == null || (gutsContent = notificationGuts.mGutsContent) == null || !gutsContent.isLeavebehind()) ? false : true);
        } else {
            z = true;
        }
        if (z) {
            if (isPromotedOngoing()) {
                accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK.getId(), getContext().getResources().getString(com.android.wm.shell.R.string.notification_promoted_ongoing_long_click)));
            } else {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_LONG_CLICK);
            }
        }
        accessibilityNodeInfo.setLongClickable(z);
        if (canViewBeDismissed() && !this.mIsSnoozed) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_DISMISS);
        }
        if (this.mIsSnoozed || !isContentExpandable()) {
            accessibilityNodeInfo.setExpandedState(0);
        } else if (isShowingExpanded()) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_COLLAPSE);
            accessibilityNodeInfo.setExpandedState(3);
        } else {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_EXPAND);
            accessibilityNodeInfo.setExpandedState(1);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getSnoozeMenuItem(getContext()) != null) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(com.android.wm.shell.R.id.action_snooze, getContext().getResources().getString(com.android.wm.shell.R.string.notification_menu_snooze_action)));
        }
        if (this.mIsBundle) {
            BundleHeaderViewModel bundleHeaderViewModel = getChildrenContainerNonNull().mBundleHeaderViewModel;
            if (bundleHeaderViewModel != null) {
                BundleInteractor bundleInteractor = bundleHeaderViewModel.interactor;
                Context context = bundleInteractor.context;
                BundleRepository bundleRepository = bundleInteractor.repository;
                Resources resources = context.getResources();
                String string2 = bundleInteractor.context.getResources().getString(bundleRepository.titleText);
                Resources resources2 = bundleInteractor.context.getResources();
                Integer num = (Integer) bundleRepository.numberOfChildren$delegate.getValue();
                string = resources.getString(com.android.wm.shell.R.string.notification_bundle_header_joined_description, string2, PluralMessageFormaterKt.icuMessageFormat(resources2, com.android.wm.shell.R.string.notification_bundle_header_counter, num != null ? num.intValue() : 0));
            } else {
                string = null;
            }
            accessibilityNodeInfo.setContentDescription(string);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            this.mFalsingManager.isFalseTap(2);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return super.onKeyDown(i, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return false;
        }
        doLongClickCallback(getWidth() / 2, getHeight() / 2);
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!KeyEvent.isConfirmKey(i)) {
            return super.onKeyUp(i, keyEvent);
        }
        if (keyEvent.isCanceled()) {
            return true;
        }
        performClick();
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        NotificationViewWrapper visibleWrapper;
        Trace.beginSection(appendTraceStyleTag("ExpNotRow#onLayout"));
        int intrinsicHeight = getIntrinsicHeight();
        super.onLayout(z, i, i2, i3, i4);
        if (intrinsicHeight != getIntrinsicHeight() && (intrinsicHeight != 0 || this.mActualHeight > 0)) {
            notifyHeightChanged(true);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentHeightUpdate();
        }
        if (!this.mIsSummaryWithChildren || shouldShowPublic()) {
            NotificationContentView showingLayout = getShowingLayout();
            visibleWrapper = showingLayout.getVisibleWrapper(showingLayout.mVisibleType);
        } else {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            visibleWrapper = notificationChildrenContainer.showingAsLowPriority() ? notificationChildrenContainer.mMinimizedGroupHeaderWrapper : notificationChildrenContainer.mGroupHeaderWrapper;
        }
        View icon = visibleWrapper == null ? null : visibleWrapper.getIcon();
        if (icon != null) {
            getRelativeTopPadding(icon);
            icon.getHeight();
        }
        NotificationMenuRow notificationMenuRow = this.mLayoutListener;
        if (notificationMenuRow != null) {
            notificationMenuRow.mIconsPlaced = false;
            notificationMenuRow.setMenuLocation();
            notificationMenuRow.mParent.mLayoutListener = null;
        }
        Trace.endSection();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection(appendTraceStyleTag("ExpNotRow#onMeasure"));
        super.onMeasure(i, i2);
        UnreleasedFlag unreleasedFlag = Flags.ENABLE_NOTIFICATIONS_SIMULATE_SLOW_MEASURE;
        RefactorFlag$Companion$$ExternalSyntheticLambda0 refactorFlag$Companion$$ExternalSyntheticLambda0 = new RefactorFlag$Companion$$ExternalSyntheticLambda0(0);
        refactorFlag$Companion$$ExternalSyntheticLambda0.f$0 = unreleasedFlag;
        VarHandle.storeStoreFence();
        try {
            if (((Boolean) new RefactorFlag(unreleasedFlag, refactorFlag$Companion$$ExternalSyntheticLambda0).isEnabled$delegate.getValue()).booleanValue()) {
                try {
                    Trace.beginSection("ExtraDebugMeasureDelay");
                    Thread.sleep(SLOW_MEASURE_SIMULATE_DELAY_MS);
                    Trace.endSection();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginConnected(Plugin plugin, Context context) {
        NotificationMenuRowPlugin notificationMenuRowPlugin = (NotificationMenuRowPlugin) plugin;
        NotificationMenuRowPlugin notificationMenuRowPlugin2 = this.mMenuRow;
        boolean z = (notificationMenuRowPlugin2 == null || notificationMenuRowPlugin2.getMenuView() == null) ? false : true;
        if (z) {
            removeView(this.mMenuRow.getMenuView());
        }
        if (notificationMenuRowPlugin == null) {
            return;
        }
        this.mMenuRow = notificationMenuRowPlugin;
        if (notificationMenuRowPlugin.shouldUseDefaultMenuItems()) {
            ArrayList arrayList = new ArrayList();
            Context context2 = ((FrameLayout) this).mContext;
            arrayList.add(new NotificationMenuRow.NotificationMenuItem(context2, context2.getResources().getString(com.android.wm.shell.R.string.notification_menu_gear_description), (NotificationConversationInfo) LayoutInflater.from(context2).inflate(com.android.wm.shell.R.layout.notification_2025_conversation_info, (ViewGroup) null, false), -1));
            Context context3 = ((FrameLayout) this).mContext;
            arrayList.add(new NotificationMenuRow.NotificationMenuItem(context3, context3.getResources().getString(com.android.wm.shell.R.string.notification_menu_gear_description), (PartialConversationInfo) LayoutInflater.from(context3).inflate(com.android.wm.shell.R.layout.notification_2025_partial_conversation_info, (ViewGroup) null, false), -1));
            Context context4 = ((FrameLayout) this).mContext;
            arrayList.add(new NotificationMenuRow.NotificationMenuItem(context4, context4.getResources().getString(com.android.wm.shell.R.string.notification_menu_gear_description), (NotificationInfo) LayoutInflater.from(context4).inflate(com.android.wm.shell.R.layout.notification_2025_info, (ViewGroup) null, false), -1));
            arrayList.add(NotificationMenuRow.createSnoozeItem(((FrameLayout) this).mContext));
            this.mMenuRow.setMenuItems(arrayList);
        }
        if (z) {
            createMenu();
        }
    }

    @Override // com.android.systemui.plugins.PluginListener
    public final void onPluginDisconnected(Plugin plugin) {
        boolean z = this.mMenuRow.getMenuView() != null;
        this.mMenuRow = new NotificationMenuRow(((FrameLayout) this).mContext, this.mPeopleNotificationIdentifier, this.mNotificationActivityStarter);
        if (z) {
            createMenu();
        }
    }

    public final boolean onRequestSendAccessibilityEventInternal(View view, AccessibilityEvent accessibilityEvent) {
        if (!super.onRequestSendAccessibilityEventInternal(view, accessibilityEvent)) {
            return false;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        onInitializeAccessibilityEvent(accessibilityEventObtain);
        dispatchPopulateAccessibilityEvent(accessibilityEventObtain);
        accessibilityEvent.appendRecord(accessibilityEventObtain);
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || !isChildInGroup() || isGroupExpanded$1() || isBundledSummaryClickable()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void onUiModeChanged() {
        if (this.mIsBundle) {
            updateBackgroundColorsOfSelf();
        } else {
            this.mUpdateSelfBackgroundOnUpdate = true;
        }
        reInflateViews$1();
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            Iterator it = notificationChildrenContainer.mAttachedChildren.iterator();
            while (it.hasNext()) {
                ((ExpandableNotificationRow) it.next()).onUiModeChanged();
            }
        }
    }

    public final boolean performAccessibilityActionInternal(int i, Bundle bundle) {
        NotificationMenuRowPlugin notificationMenuRowPlugin;
        if (!super.performAccessibilityActionInternal(i, bundle)) {
            if (i == 32) {
                doLongClickCallback(getWidth() / 2, getHeight() / 2);
                return true;
            }
            if (i == 262144 || i == 524288) {
                this.mExpandClickListener.onClick(this);
                return true;
            }
            if (i == 1048576) {
                performDismiss(true);
                return true;
            }
            if (i != com.android.wm.shell.R.id.action_snooze || (notificationMenuRowPlugin = this.mMenuRow) == null) {
                return false;
            }
            NotificationMenuRowPlugin.MenuItem snoozeMenuItem = notificationMenuRowPlugin.getSnoozeMenuItem(getContext());
            if (snoozeMenuItem != null) {
                doLongClickCallback(getWidth() / 2, getHeight() / 2, snoozeMenuItem);
            }
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
        this.mLogger.logStartAppearAnimation(this.mLoggingKey, true);
        super.performAddAnimation(j, j2, z, z2, runnable);
    }

    public final void performDismiss(boolean z) {
        List attachedChildren;
        int iIndexOf;
        this.mMetricsLogger.count("notification_dismissed", 1);
        this.mDismissed = true;
        this.mRefocusOnDismiss = z;
        boolean z2 = this.mIsBundle;
        if (!z2) {
            this.mLongPressListener = null;
            this.mDragController = null;
        }
        if (z2) {
            this.mIsSystemExpanded = false;
        }
        this.mGroupParentWhenDismissed = this.mNotificationParent;
        this.mChildAfterViewWhenDismissed = null;
        if (isChildInGroup() && (iIndexOf = (attachedChildren = this.mNotificationParent.getAttachedChildren()).indexOf(this)) != -1) {
            ArrayList arrayList = (ArrayList) attachedChildren;
            if (iIndexOf < arrayList.size() - 1) {
                this.mChildAfterViewWhenDismissed = (View) arrayList.get(iIndexOf + 1);
            }
        }
        if (this.mDismissibilityProvider.nonDismissableEntryKeys.contains(this.mKey) || this.mOnUserInteractionCallback == null) {
            return;
        }
        post(this.mEntryAdapter.registerFutureDismissal());
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final long performRemoveAnimation(final long j, final float f, final boolean z, final boolean z2, final Runnable runnable, final Runnable runnable2, final AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        this.mLogger.logStartAppearAnimation(this.mLoggingKey, false);
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin == null || !notificationMenuRowPlugin.isMenuVisible()) {
            super.performRemoveAnimation(j, f, z, z2, runnable, runnable2, animatorListenerAdapter, clipSide);
            return 0L;
        }
        Animator translateViewAnimator = getTranslateViewAnimator(0.0f, null);
        translateViewAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ExpandableNotificationRow.access$001(ExpandableNotificationRow.this, j, f, z, z2, runnable2, animatorListenerAdapter);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
            }
        });
        translateViewAnimator.start();
        return translateViewAnimator.getDuration();
    }

    public final void reInflateViews$1() {
        HybridNotificationView hybridNotificationView;
        Trace.beginSection("ExpandableNotificationRow#reInflateViews");
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.initDimens$2();
            for (int i = 0; i < ((ArrayList) notificationChildrenContainer.mDividers).size(); i++) {
                View view = (View) ((ArrayList) notificationChildrenContainer.mDividers).get(i);
                int iIndexOfChild = notificationChildrenContainer.indexOfChild(view);
                notificationChildrenContainer.removeView(view);
                View viewInflateDivider = notificationChildrenContainer.inflateDivider();
                notificationChildrenContainer.addView(viewInflateDivider, iIndexOfChild);
                notificationChildrenContainer.mDividers.set(i, viewInflateDivider);
            }
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            int iIndexOfChild2 = indexOfChild(notificationGuts);
            removeView(notificationGuts);
            NotificationGuts notificationGuts2 = (NotificationGuts) LayoutInflater.from(((FrameLayout) this).mContext).inflate(com.android.wm.shell.R.layout.notification_guts, (ViewGroup) this, false);
            this.mGuts = notificationGuts2;
            notificationGuts2.setVisibility(notificationGuts.mExposed ? 0 : 8);
            addView(this.mGuts, iIndexOfChild2);
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        View menuView = notificationMenuRowPlugin == null ? null : notificationMenuRowPlugin.getMenuView();
        if (menuView != null) {
            int iIndexOfChild3 = indexOfChild(menuView);
            removeView(menuView);
            this.mMenuRow.createMenu(this);
            this.mMenuRow.setAppName(this.mAppName);
            addView(this.mMenuRow.getMenuView(), iIndexOfChild3);
        }
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mMinContractedHeight = notificationContentView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.min_notification_layout_height);
            notificationContentView.mMinSingleLineHeight = notificationContentView.getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.conversation_single_line_face_pile_size);
            if (notificationContentView.mIsChildInGroup && (hybridNotificationView = notificationContentView.mSingleLineView) != null) {
                notificationContentView.removeView(hybridNotificationView);
                notificationContentView.mSingleLineView = null;
            }
        }
        if (this.mEntryAdapter.isViewBacked()) {
            this.mEntryAdapter.prepareForInflation();
            this.mEntryAdapter.markForReinflation(this.mRowContentBindStage);
            NotificationRebindingTracker notificationRebindingTracker = this.mRebindingTracker;
            String str = this.mKey;
            notificationRebindingTracker.getClass();
            String strTrackGroup = TrackGroupUtils.trackGroup("Notifications", "Rebinding");
            int iNextInt = ThreadLocalRandom.current().nextInt();
            Trace.asyncTraceForTrackBegin(4096L, strTrackGroup, "Rebinding in progress for " + str, iNextInt);
            TraceUtils$$ExternalSyntheticLambda0 traceUtils$$ExternalSyntheticLambda0 = new TraceUtils$$ExternalSyntheticLambda0();
            traceUtils$$ExternalSyntheticLambda0.f$1 = strTrackGroup;
            traceUtils$$ExternalSyntheticLambda0.f$2 = iNextInt;
            VarHandle.storeStoreFence();
            StateFlowImpl stateFlowImpl = notificationRebindingTracker.rebindingKeys;
            stateFlowImpl.updateState(null, SetsKt.plus((Set) stateFlowImpl.getValue(), str));
            NotificationRebindingTracker$trackRebinding$1 notificationRebindingTracker$trackRebinding$1 = new NotificationRebindingTracker$trackRebinding$1();
            notificationRebindingTracker$trackRebinding$1.$endTrace = traceUtils$$ExternalSyntheticLambda0;
            notificationRebindingTracker$trackRebinding$1.this$0 = notificationRebindingTracker;
            notificationRebindingTracker$trackRebinding$1.$key = str;
            VarHandle.storeStoreFence();
            EntryAdapter entryAdapter = this.mEntryAdapter;
            RowContentBindStage rowContentBindStage = this.mRowContentBindStage;
            ExpandableNotificationRow$$ExternalSyntheticLambda10 expandableNotificationRow$$ExternalSyntheticLambda10 = new ExpandableNotificationRow$$ExternalSyntheticLambda10();
            expandableNotificationRow$$ExternalSyntheticLambda10.f$0 = notificationRebindingTracker$trackRebinding$1;
            VarHandle.storeStoreFence();
            entryAdapter.requestRebind(rowContentBindStage, expandableNotificationRow$$ExternalSyntheticLambda10);
            Trace.endSection();
        }
    }

    public final void removeChildNotification(ExpandableNotificationRow expandableNotificationRow) {
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.removeNotification(expandableNotificationRow);
            expandableNotificationRow.mKeepInParentForDismissAnimation = false;
        }
        onAttachedChildrenCountChanged();
        expandableNotificationRow.setIsChildInGroup(null, false);
    }

    public final void removeChildrenWithKeepInParent() {
        if (this.mChildrenContainer == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mChildrenContainer.mAttachedChildren);
        int size = arrayList.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) obj;
            if (expandableNotificationRow.mKeepInParentForDismissAnimation) {
                this.mChildrenContainer.removeNotification(expandableNotificationRow);
                expandableNotificationRow.setIsChildInGroup(null, false);
                expandableNotificationRow.mKeepInParentForDismissAnimation = false;
                ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
                if (anonymousClass2 != null) {
                    String str = expandableNotificationRow.mLoggingKey;
                    String str2 = this.mLoggingKey;
                    LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.DEBUG, new NotificationRowLogger$$ExternalSyntheticLambda0(15), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.str1 = str;
                    logMessageImpl.str2 = str2;
                    logBuffer.commit(logMessageObtain);
                }
                z = true;
            }
        }
        if (z) {
            onAttachedChildrenCountChanged();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void removeFromTransientContainer() {
        ViewGroup viewGroup = this.mTransientContainer;
        ViewParent parent = getParent();
        if (viewGroup == null || viewGroup != parent) {
            super.removeFromTransientContainer();
            return;
        }
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        if (anonymousClass2 != null) {
            ExpandableNotificationRowController expandableNotificationRowController = anonymousClass2.this$0;
            if (viewGroup instanceof NotificationChildrenContainer) {
                String str = this.mLoggingKey;
                String str2 = ((NotificationChildrenContainer) viewGroup).mContainingNotification.mLoggingKey;
                LogBuffer logBuffer = expandableNotificationRowController.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.INFO, new NotificationRowLogger$$ExternalSyntheticLambda0(9), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = str2;
                logBuffer.commit(logMessageObtain);
            } else if (viewGroup instanceof NotificationStackScrollLayout) {
                String str3 = this.mLoggingKey;
                LogBuffer logBuffer2 = expandableNotificationRowController.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("NotifRow", LogLevel.INFO, new NotificationRowLogger$$ExternalSyntheticLambda0(11), null);
                ((LogMessageImpl) logMessageObtain2).str1 = str3;
                logBuffer2.commit(logMessageObtain2);
            } else {
                String str4 = this.mLoggingKey;
                LogBuffer logBuffer3 = expandableNotificationRowController.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain3 = logBuffer3.obtain("NotifRow", LogLevel.WARNING, new NotificationRowLogger$$ExternalSyntheticLambda0(12), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain3;
                logMessageImpl2.str1 = str4;
                logMessageImpl2.str2 = viewGroup.toString();
                logBuffer3.commit(logMessageObtain3);
            }
        }
        super.removeFromTransientContainer();
    }

    public final void removeTransientView(View view) {
        if (view instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
            ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
            if (anonymousClass2 != null) {
                String str = expandableNotificationRow.mLoggingKey;
                String str2 = this.mLoggingKey;
                LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.ERROR, new NotificationRowLogger$$ExternalSyntheticLambda0(13), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = str;
                logMessageImpl.str2 = str2;
                logBuffer.commit(logMessageObtain);
            }
        }
        super.removeTransientView(view);
    }

    public final void reset$1() {
        this.mShowingPublicInitialized = false;
        this.mDismissed = false;
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin == null || !notificationMenuRowPlugin.isMenuVisible()) {
            resetTranslation();
        }
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mOnHeightChangedListener;
        if (anonymousClass6 != null) {
            NotificationStackScrollLayout notificationStackScrollLayout = anonymousClass6.this$0;
            setAnimationRunning((notificationStackScrollLayout.mAnimationsEnabled || notificationStackScrollLayout.mPulsing) && (notificationStackScrollLayout.mIsExpanded || NotificationStackScrollLayout.isPinnedHeadsUp(this)));
            setChronometerRunning(notificationStackScrollLayout.mIsExpanded);
            if (notificationStackScrollLayout.mTopHeadsUpRow == this) {
                Iterator it = notificationStackScrollLayout.mHeadsUpHeightChangedListeners.listeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
        requestLayout();
        this.mTargetPoint = null;
        if (this.mIsBundle) {
            this.mIsSystemExpanded = false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void resetAllContentAlphas() {
        ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
        String str = this.mLoggingKey;
        LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.INFO, new NotificationRowLogger$$ExternalSyntheticLambda0(10), null);
        ((LogMessageImpl) logMessageObtain).str1 = str;
        logBuffer.commit(logMessageObtain);
        this.mPrivateLayout.setAlpha(1.0f);
        this.mPrivateLayout.setLayerType(0, null);
        this.mPublicLayout.setAlpha(1.0f);
        this.mPublicLayout.setLayerType(0, null);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setAlpha(1.0f);
            this.mChildrenContainer.setLayerType(0, null);
        }
    }

    public final void resetTranslation() {
        Animator animator = this.mTranslateAnim;
        if (animator != null) {
            animator.cancel();
        }
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(0.0f);
        } else if (this.mTranslateableViews != null) {
            for (int i = 0; i < this.mTranslateableViews.size(); i++) {
                ((View) this.mTranslateableViews.get(i)).setTranslationX(0.0f);
            }
            invalidateOutline();
            StatusBarIconView shelfIcon = getShelfIcon();
            if (shelfIcon != null) {
                shelfIcon.setScrollX(0);
            }
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null) {
            notificationMenuRowPlugin.resetMenu();
        }
    }

    public final void setAboveShelf(boolean z) {
        boolean zIsAboveShelf = isAboveShelf();
        this.mAboveShelf = z;
        if (isAboveShelf() != zIsAboveShelf) {
            this.mAboveShelfChangedListener.onAboveShelfStateChanged(!zIsAboveShelf);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setActualHeight(int i, boolean z) {
        ViewGroup viewGroup;
        boolean z2 = i != this.mActualHeight;
        super.setActualHeight(i, z);
        if (z2 && this.mRemoved && (viewGroup = (ViewGroup) getParent()) != null) {
            viewGroup.invalidate();
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null && notificationGuts.mExposed) {
            notificationGuts.mActualHeight = i;
            notificationGuts.invalidate();
            return;
        }
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mUnrestrictedContentHeight = Math.max(i, notificationContentView.getMinHeight(false));
            notificationContentView.mContentHeight = Math.min(notificationContentView.mUnrestrictedContentHeight, notificationContentView.mContainingNotification.getIntrinsicHeight() - notificationContentView.getExtraRemoteInputHeight(notificationContentView.mExpandedRemoteInput));
            notificationContentView.selectLayout(notificationContentView.mAnimate, false);
            if (notificationContentView.mContractedChild != null) {
                int minContentHeightHint = notificationContentView.getMinContentHeightHint();
                NotificationViewWrapper visibleWrapper = notificationContentView.getVisibleWrapper(notificationContentView.mVisibleType);
                if (visibleWrapper != null) {
                    visibleWrapper.setContentHeight(notificationContentView.mUnrestrictedContentHeight, minContentHeightHint);
                }
                NotificationViewWrapper visibleWrapper2 = notificationContentView.getVisibleWrapper(notificationContentView.mTransformationStartVisibleType);
                if (visibleWrapper2 != null) {
                    visibleWrapper2.setContentHeight(notificationContentView.mUnrestrictedContentHeight, minContentHeightHint);
                }
                notificationContentView.updateClipping();
                notificationContentView.invalidateOutline();
            }
        }
        if (this.mIsSummaryWithChildren) {
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            if (notificationChildrenContainer.mUserLocked) {
                notificationChildrenContainer.mActualHeight = i;
                float groupExpandFraction = notificationChildrenContainer.getGroupExpandFraction();
                boolean zShowingAsLowPriority = notificationChildrenContainer.showingAsLowPriority();
                if (notificationChildrenContainer.mUserLocked && notificationChildrenContainer.showingAsLowPriority()) {
                    float groupExpandFraction2 = notificationChildrenContainer.getGroupExpandFraction();
                    notificationChildrenContainer.mGroupHeaderWrapper.transformFrom(groupExpandFraction2, notificationChildrenContainer.mMinimizedGroupHeaderWrapper);
                    notificationChildrenContainer.mGroupHeader.setVisibility(0);
                    notificationChildrenContainer.mMinimizedGroupHeaderWrapper.transformTo(groupExpandFraction2, notificationChildrenContainer.mGroupHeaderWrapper);
                }
                int maxAllowedVisibleChildren = notificationChildrenContainer.getMaxAllowedVisibleChildren(true);
                int size = ((ArrayList) notificationChildrenContainer.mAttachedChildren).size();
                for (int i2 = 0; i2 < size; i2++) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) notificationChildrenContainer.mAttachedChildren).get(i2);
                    float minHeight = zShowingAsLowPriority ? expandableNotificationRow.getShowingLayout().getMinHeight(false) : expandableNotificationRow.isExpanded(true) ? expandableNotificationRow.getMaxExpandHeight() : expandableNotificationRow.getShowingLayout().getMinHeight(true);
                    if (i2 < maxAllowedVisibleChildren) {
                        expandableNotificationRow.setFinalActualHeight((int) NotificationUtils.interpolate(expandableNotificationRow.getShowingLayout().getMinHeight(false), minHeight, groupExpandFraction));
                    } else {
                        expandableNotificationRow.setFinalActualHeight((int) minHeight);
                    }
                }
            }
        }
        NotificationGuts notificationGuts2 = this.mGuts;
        if (notificationGuts2 != null) {
            notificationGuts2.mActualHeight = i;
            notificationGuts2.invalidate();
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentHeightUpdate();
        }
        if (this.mOnIntrinsicHeightReachedRunnable == null || this.mActualHeight != getIntrinsicHeight()) {
            return;
        }
        this.mOnIntrinsicHeightReachedRunnable.run();
        this.mOnIntrinsicHeightReachedRunnable = null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setActualHeightAnimating(boolean z) {
        NotificationContentView notificationContentView = this.mPrivateLayout;
        if (notificationContentView == null || z) {
            return;
        }
        notificationContentView.mContentHeightAtAnimationStart = -1;
    }

    public final void setAnimationRunning(boolean z) {
        int i = 0;
        for (NotificationContentView notificationContentView : this.mLayouts) {
            if (notificationContentView != null) {
                if (z != notificationContentView.mContentAnimating) {
                    NotificationViewWrapper notificationViewWrapper = notificationContentView.mContractedWrapper;
                    if (notificationViewWrapper != null) {
                        notificationViewWrapper.setAnimationsRunning(z);
                    }
                    NotificationViewWrapper notificationViewWrapper2 = notificationContentView.mExpandedWrapper;
                    if (notificationViewWrapper2 != null) {
                        notificationViewWrapper2.setAnimationsRunning(z);
                    }
                    NotificationViewWrapper notificationViewWrapper3 = notificationContentView.mHeadsUpWrapper;
                    if (notificationViewWrapper3 != null) {
                        notificationViewWrapper3.setAnimationsRunning(z);
                    }
                    notificationContentView.mContentAnimating = z;
                }
                View view = notificationContentView.mContractedChild;
                View view2 = notificationContentView.mExpandedChild;
                View view3 = notificationContentView.mHeadsUpChild;
                setIconAnimationRunningForChild(view, z);
                setIconAnimationRunningForChild(view2, z);
                setIconAnimationRunningForChild(view3, z);
            }
        }
        if (this.mIsSummaryWithChildren) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mChildrenContainer.mGroupHeaderWrapper;
            if (notificationHeaderViewWrapper != null) {
                setIconAnimationRunningForChild(notificationHeaderViewWrapper.mIcon, z);
            }
            NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mChildrenContainer.mMinimizedGroupHeaderWrapper;
            if (notificationHeaderViewWrapper2 != null) {
                setIconAnimationRunningForChild(notificationHeaderViewWrapper2.mIcon, z);
            }
            List list = this.mChildrenContainer.mAttachedChildren;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                ((ExpandableNotificationRow) arrayList.get(i)).setAnimationRunning(z);
                i++;
            }
        }
        this.mAnimationRunning = z;
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void setBackgroundTintColor(int i) {
        EntryAdapter entryAdapter = this.mEntryAdapter;
        boolean z = false;
        boolean zIsColorized = entryAdapter != null ? entryAdapter.isColorized() : false;
        boolean zUsesTransparentBackground = usesTransparentBackground();
        if (zIsColorized) {
            i = ColorUtils.setAlphaComponent(i, (int) ((zUsesTransparentBackground ? 0.9f : 1.0f) * 255.0f));
        } else if (!zUsesTransparentBackground && this.mBgTint == 0) {
            i = this.mOpaqueColor;
        }
        super.setBackgroundTintColor(i);
        NotificationContentView showingLayout = getShowingLayout();
        if (showingLayout != null) {
            StatusBarNotification statusBarNotification = showingLayout.mSbn;
            if (statusBarNotification != null && statusBarNotification.getNotification().isColorized()) {
                z = true;
            }
            SmartReplyView smartReplyView = showingLayout.mExpandedSmartReplyView;
            if (smartReplyView != null) {
                smartReplyView.setBackgroundTintColor(i, z);
            }
            SmartReplyView smartReplyView2 = showingLayout.mHeadsUpSmartReplyView;
            if (smartReplyView2 != null) {
                smartReplyView2.setBackgroundTintColor(i, z);
            }
            RemoteInputView remoteInputView = showingLayout.mExpandedRemoteInput;
            if (remoteInputView != null) {
                remoteInputView.setBackgroundTintColor(i, z);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setBottomOverlap(int i) {
        if (this.mExpandAnimationRunning || i == this.mBottomOverlap) {
            return;
        }
        super.setBottomOverlap(i);
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mBottomOverlap = i;
            notificationContentView.updateClipping();
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            notificationGuts.mBottomOverlap = i;
            notificationGuts.invalidate();
        }
    }

    public void setChildrenContainer(NotificationChildrenContainer notificationChildrenContainer) {
        this.mChildrenContainer = notificationChildrenContainer;
    }

    public final void setChronometerRunning(boolean z, NotificationContentView notificationContentView) {
        if (notificationContentView != null) {
            boolean z2 = z || this.mPinnedStatus.isPinned();
            View view = notificationContentView.mContractedChild;
            View view2 = notificationContentView.mExpandedChild;
            View view3 = notificationContentView.mHeadsUpChild;
            setChronometerRunningForChild(view, z2);
            setChronometerRunningForChild(view2, z2);
            setChronometerRunningForChild(view3, z2);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setClipBottomAmount(int i) {
        if (this.mExpandAnimationRunning) {
            return;
        }
        if (i != this.mClipBottomAmount) {
            super.setClipBottomAmount(i);
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.mClipBottomAmount = i;
                notificationContentView.updateClipping();
            }
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.mClipBottomAmount = i;
                notificationGuts.invalidate();
            }
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null || this.mChildIsExpanding) {
            return;
        }
        notificationChildrenContainer.mClipBottomAmount = i;
        notificationChildrenContainer.updateChildrenClipping();
    }

    public final void setClipToActualHeight(boolean z) {
        boolean z2 = true;
        this.mClipToActualHeight = z || this.mUserLocked;
        updateClipping$1();
        NotificationContentView showingLayout = getShowingLayout();
        if (!z && !this.mUserLocked) {
            z2 = false;
        }
        showingLayout.mClipToActualHeight = z2;
        showingLayout.updateClipping();
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setClipTopAmount(int i) {
        super.setClipTopAmount(i);
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.mClipTopAmount = i;
            notificationContentView.updateClipping();
        }
        NotificationGuts notificationGuts = this.mGuts;
        if (notificationGuts != null) {
            notificationGuts.mClipTopAmount = i;
            notificationGuts.invalidate();
        }
    }

    public final void setContentAlpha(float f) {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.setAlpha(f);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            if (notificationChildrenContainer.mGroupHeader != null) {
                for (int i = 0; i < notificationChildrenContainer.mGroupHeader.getChildCount(); i++) {
                    notificationChildrenContainer.mGroupHeader.getChildAt(i).setAlpha(f);
                }
            }
            Iterator it = notificationChildrenContainer.mAttachedChildren.iterator();
            while (it.hasNext()) {
                ((ExpandableNotificationRow) it.next()).setContentAlpha(f);
            }
        }
    }

    public final void setDismissUsingRowTranslationX(boolean z, boolean z2) {
        if (!z2 && z == this.mDismissUsingRowTranslationX) {
            return;
        }
        float translation = getTranslation();
        if (translation != 0.0f) {
            setTranslation(0.0f);
        }
        this.mDismissUsingRowTranslationX = z;
        if (translation != 0.0f) {
            setTranslation(translation);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null) {
            return;
        }
        List list = notificationChildrenContainer.mAttachedChildren;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ((ExpandableNotificationRow) arrayList.get(i)).setDismissUsingRowTranslationX(z, z2);
            i++;
        }
    }

    public void setEntryAdapter(EntryAdapter entryAdapter) {
        this.mEntryAdapter = entryAdapter;
    }

    @Deprecated
    public void setEntryLegacy(NotificationEntry notificationEntry) {
        NotificationBundleUi.assertInLegacyMode();
        throw null;
    }

    public final void setExpandAnimationRunning(boolean z) {
        if (z) {
            setAboveShelf(true);
            this.mExpandAnimationRunning = true;
            this.mViewState.cancelAnimations(this);
            this.mNotificationLaunchHeight = Math.max(1, getContext().getResources().getDimensionPixelSize(com.android.wm.shell.R.dimen.z_distance_between_notifications)) * 4;
        } else {
            this.mExpandAnimationRunning = false;
            setAboveShelf(isAboveShelf());
            setVisibility(0);
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.setAlpha(1.0f);
            }
            resetAllContentAlphas();
            this.mExtraWidthForClipping = 0.0f;
            invalidate();
            ExpandableNotificationRow expandableNotificationRow = this.mNotificationParent;
            if (expandableNotificationRow != null) {
                expandableNotificationRow.mExtraWidthForClipping = 0.0f;
                expandableNotificationRow.invalidate();
                ExpandableNotificationRow expandableNotificationRow2 = this.mNotificationParent;
                expandableNotificationRow2.mMinimumHeightForClipping = 0;
                expandableNotificationRow2.updateClipping$1();
                expandableNotificationRow2.invalidate();
            }
        }
        ExpandableNotificationRow expandableNotificationRow3 = this.mNotificationParent;
        if (expandableNotificationRow3 != null) {
            expandableNotificationRow3.mChildIsExpanding = this.mExpandAnimationRunning;
            expandableNotificationRow3.updateClipping$1();
            expandableNotificationRow3.invalidate();
        }
        updateChildrenVisibility();
        updateClipping$1();
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.mExpandAnimationRunning = z;
        Drawable drawable = notificationBackgroundView.mBackground;
        if (drawable instanceof LayerDrawable) {
            ((GradientDrawable) ((LayerDrawable) drawable).getDrawable(0)).setAntiAlias(!z);
        }
        boolean z2 = notificationBackgroundView.mExpandAnimationRunning;
        if (!z2) {
            int i = notificationBackgroundView.mDrawableAlpha;
            notificationBackgroundView.mDrawableAlpha = i;
            if (!z2) {
                notificationBackgroundView.mBackground.setAlpha(i);
            }
        }
        notificationBackgroundView.invalidate();
    }

    public final void setHeadsUpAnimatingAway(boolean z) {
        NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0;
        boolean zIsAboveShelf = isAboveShelf();
        boolean z2 = z != this.mHeadsupDisappearRunning;
        this.mHeadsupDisappearRunning = z;
        NotificationContentView notificationContentView = this.mPrivateLayout;
        notificationContentView.mHeadsUpAnimatingAway = z;
        notificationContentView.selectLayout(false, true);
        if (z2 && (notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 = this.mHeadsUpAnimatingAwayListener) != null) {
            notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0.accept(Boolean.valueOf(z));
        }
        if (isAboveShelf() != zIsAboveShelf) {
            this.mAboveShelfChangedListener.onAboveShelfStateChanged(!zIsAboveShelf);
        }
        updateBackgroundTint();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setHideSensitive(boolean z, boolean z2, long j, long j2) {
        if (getVisibility() == 8) {
            return;
        }
        boolean z3 = this.mShowingPublic;
        boolean z4 = this.mSensitive && z;
        this.mShowingPublic = z4;
        boolean z5 = z4 == z3;
        if (this.mShowingPublicInitialized && z5) {
            return;
        }
        boolean z6 = z4 && z5;
        float f = 0.0f;
        if (!z2 || z6) {
            boolean z7 = getShowingLayout().getAlpha() == 0.0f;
            if (this.mShowingPublic != z3 || z7) {
                this.mPublicLayout.animate().cancel();
                this.mPrivateLayout.animate().cancel();
                NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
                if (notificationChildrenContainer != null) {
                    notificationChildrenContainer.animate().cancel();
                }
                resetAllContentAlphas();
            } else {
                ExpandableNotificationRowController.AnonymousClass2 anonymousClass2 = this.mLogger;
                String str = this.mLoggingKey;
                LogBuffer logBuffer = anonymousClass2.this$0.mLogBufferLogger.notificationRenderBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.INFO, new NotificationRowLogger$$ExternalSyntheticLambda0(14), null);
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
            }
            this.mPublicLayout.setVisibility(this.mShowingPublic ? 0 : 4);
            updateChildrenVisibility();
        } else {
            View[] viewArr = this.mIsSummaryWithChildren ? new View[]{this.mChildrenContainer} : new View[]{this.mPrivateLayout};
            View[] viewArr2 = {this.mPublicLayout};
            View[] viewArr3 = z4 ? viewArr : viewArr2;
            if (z4) {
                viewArr = viewArr2;
            }
            long j3 = (j2 / 10) / 2;
            long j4 = (j2 / 3) + j3;
            long j5 = j3 + (j2 - j4);
            int length = viewArr3.length;
            int i = 0;
            while (i < length) {
                View view = viewArr3[i];
                view.setVisibility(0);
                view.animate().cancel();
                ViewPropertyAnimator duration = view.animate().alpha(f).setStartDelay(j).setDuration(j4);
                ExpandableNotificationRow$$ExternalSyntheticLambda3 expandableNotificationRow$$ExternalSyntheticLambda3 = new ExpandableNotificationRow$$ExternalSyntheticLambda3();
                expandableNotificationRow$$ExternalSyntheticLambda3.f$0 = this;
                expandableNotificationRow$$ExternalSyntheticLambda3.f$1 = view;
                VarHandle.storeStoreFence();
                duration.withEndAction(expandableNotificationRow$$ExternalSyntheticLambda3);
                i++;
                f = 0.0f;
            }
            for (View view2 : viewArr) {
                view2.setVisibility(0);
                view2.setAlpha(0.0f);
                view2.animate().cancel();
                view2.animate().alpha(1.0f).setStartDelay((j + j2) - j5).setDuration(j5);
            }
        }
        getShowingLayout().updateBackgroundColor(z2);
        this.mPrivateLayout.updateExpandButtonsDuringLayout(isExpandable(), false);
        updateShelfIconColor();
        this.mShowingPublicInitialized = true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setHideSensitiveForIntrinsicHeight(boolean z) {
        this.mHideSensitiveForIntrinsicHeight = z;
        if (!this.mIsSummaryWithChildren) {
            return;
        }
        List list = this.mChildrenContainer.mAttachedChildren;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ((ExpandableNotificationRow) arrayList.get(i)).setHideSensitiveForIntrinsicHeight(z);
            i++;
        }
    }

    public void setIgnoreLockscreenConstraints(boolean z) {
        this.mIgnoreLockscreenConstraints = z;
    }

    public final void setIsChildInGroup(ExpandableNotificationRow expandableNotificationRow, boolean z) {
        ExpandableNotificationRow expandableNotificationRow2;
        if (this.mExpandAnimationRunning && !z && (expandableNotificationRow2 = this.mNotificationParent) != null) {
            expandableNotificationRow2.mChildIsExpanding = false;
            expandableNotificationRow2.updateClipping$1();
            expandableNotificationRow2.invalidate();
            ExpandableNotificationRow expandableNotificationRow3 = this.mNotificationParent;
            expandableNotificationRow3.mExpandingClipPath = null;
            expandableNotificationRow3.invalidate();
            ExpandableNotificationRow expandableNotificationRow4 = this.mNotificationParent;
            expandableNotificationRow4.mExtraWidthForClipping = 0.0f;
            expandableNotificationRow4.invalidate();
            ExpandableNotificationRow expandableNotificationRow5 = this.mNotificationParent;
            expandableNotificationRow5.mMinimumHeightForClipping = 0;
            expandableNotificationRow5.updateClipping$1();
            expandableNotificationRow5.invalidate();
        }
        if (!z) {
            expandableNotificationRow = null;
        }
        this.mNotificationParent = expandableNotificationRow;
        this.mPrivateLayout.setIsChildInGroup(z);
        this.mPublicLayout.setIsChildInGroup(z);
        updateBackgroundForGroupState();
        updateClickAndFocus();
        if (this.mNotificationParent != null) {
            setOverrideTintColor(0.0f, 0);
            this.mNotificationParent.updateBackgroundForGroupState();
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        boolean z2 = !isChildInGroup();
        if (z2 != notificationBackgroundView.mBottomAmountClips) {
            notificationBackgroundView.mBottomAmountClips = z2;
            notificationBackgroundView.invalidate();
        }
        if (isChildInGroup()) {
            requestRoundnessReset(BASE_VALUE);
        } else {
            float f = this.mSmallRoundness;
            requestRoundness(f, f, BASE_VALUE, getRoundableState().targetView.isShown());
        }
    }

    public void setMagneticRowListener(MagneticRowListener magneticRowListener) {
        this.mMagneticRowListener = magneticRowListener;
    }

    public final void setNotificationFaded(boolean z) {
        this.mIsFaded = z;
        if (!childrenRequireOverlappingRendering()) {
            setLayerType(0, null);
            NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
            if (notificationChildrenContainer != null) {
                notificationChildrenContainer.setNotificationFaded(z);
            } else {
                NotificationFadeAware.setLayerTypeForFaded(notificationChildrenContainer, z);
            }
            for (NotificationContentView notificationContentView : this.mLayouts) {
                if (notificationContentView != null) {
                    notificationContentView.setNotificationFaded(z);
                } else {
                    NotificationFadeAware.setLayerTypeForFaded(notificationContentView, z);
                }
            }
            return;
        }
        NotificationFadeAware.setLayerTypeForFaded(this, z);
        NotificationChildrenContainer notificationChildrenContainer2 = this.mChildrenContainer;
        if (notificationChildrenContainer2 != null) {
            notificationChildrenContainer2.setNotificationFaded(false);
        } else {
            NotificationFadeAware.setLayerTypeForFaded(notificationChildrenContainer2, false);
        }
        for (NotificationContentView notificationContentView2 : this.mLayouts) {
            if (notificationContentView2 != null) {
                notificationContentView2.setNotificationFaded(false);
            } else {
                NotificationFadeAware.setLayerTypeForFaded(notificationContentView2, false);
            }
        }
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.mOnClickListener = onClickListener;
        updateClickAndFocus();
    }

    public final void setOnKeyguard(boolean z) {
        if (z == this.mOnKeyguard) {
            return;
        }
        boolean zIsAboveShelf = isAboveShelf();
        boolean zIsExpanded = isExpanded(false);
        if (this.mOnKeyguard != z) {
            this.mOnKeyguard = z;
            updateBackgroundTint();
        }
        onExpansionChanged(false, zIsExpanded);
        if (zIsExpanded != isExpanded(false)) {
            if (this.mIsSummaryWithChildren) {
                this.mChildrenContainer.updateGroupOverflow();
            }
            notifyHeightChanged(false);
        }
        if (isAboveShelf() != zIsAboveShelf) {
            this.mAboveShelfChangedListener.onAboveShelfStateChanged(!zIsAboveShelf);
        }
    }

    public void setPrivateLayout(NotificationContentView notificationContentView) {
        this.mPrivateLayout = notificationContentView;
        this.mLayouts = new NotificationContentView[]{notificationContentView, this.mPublicLayout};
    }

    public void setPublicLayout(NotificationContentView notificationContentView) {
        this.mPublicLayout = notificationContentView;
        this.mLayouts = new NotificationContentView[]{this.mPrivateLayout, notificationContentView};
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView, com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setTopOverlap(int i) {
        if (this.mTopOverlap != i) {
            super.setTopOverlap(i);
            for (NotificationContentView notificationContentView : this.mLayouts) {
                notificationContentView.mTopOverlap = i;
                notificationContentView.updateClipping();
            }
            NotificationGuts notificationGuts = this.mGuts;
            if (notificationGuts != null) {
                notificationGuts.mTopOverlap = i;
                notificationGuts.invalidate();
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final void setTranslation(float f) {
        invalidate();
        if (this.mDismissUsingRowTranslationX) {
            setTranslationX(f);
        } else if (this.mTranslateableViews != null) {
            for (int i = 0; i < this.mTranslateableViews.size(); i++) {
                if (this.mTranslateableViews.get(i) != null) {
                    ((View) this.mTranslateableViews.get(i)).setTranslationX(f);
                }
            }
            invalidateOutline();
            StatusBarIconView shelfIcon = getShelfIcon();
            if (shelfIcon != null) {
                shelfIcon.setScrollX((int) (-f));
            }
        }
        NotificationMenuRowPlugin notificationMenuRowPlugin = this.mMenuRow;
        if (notificationMenuRowPlugin != null && notificationMenuRowPlugin.getMenuView() != null) {
            this.mMenuRow.onParentTranslationUpdate(f);
        }
        ViewParent parent = getParent();
        if (parent instanceof NotificationChildrenContainer) {
            ((NotificationChildrenContainer) parent).invalidate();
        }
    }

    public final void setUserExpanded(boolean z, boolean z2) {
        if (this.mIsBundle || (z2 && !shouldShowPublic() && ((!this.mIsMinimized || isExpanded(false)) && isGroupRoot()))) {
            boolean zIsGroupExpanded$1 = isGroupExpanded$1();
            if (this.mEntryAdapter.isGroupRoot()) {
                this.mGroupExpansionManager.setGroupExpanded(this.mEntryAdapter, z);
            }
            this.mHasUserChangedExpansion = true;
            this.mUserExpanded = z;
            onExpansionChanged(true, zIsGroupExpanded$1);
            return;
        }
        if (!z || this.mExpandable) {
            boolean zIsExpanded = isExpanded(false);
            this.mHasUserChangedExpansion = true;
            this.mUserExpanded = z;
            onExpansionChanged(true, zIsExpanded);
            if (zIsExpanded || !isExpanded(false) || this.mActualHeight == getIntrinsicHeight()) {
                return;
            }
            notifyHeightChanged(true);
        }
    }

    public final void setUserLocked(boolean z) {
        if (isPromotedOngoing()) {
            return;
        }
        this.mUserLocked = z;
        NotificationContentView notificationContentView = this.mPrivateLayout;
        notificationContentView.mUserExpanding = z;
        if (z) {
            notificationContentView.mTransformationStartVisibleType = notificationContentView.mVisibleType;
        } else {
            notificationContentView.mTransformationStartVisibleType = -1;
            int iCalculateVisibleType = notificationContentView.calculateVisibleType();
            notificationContentView.mVisibleType = iCalculateVisibleType;
            notificationContentView.updateViewVisibilities(iCalculateVisibleType);
            notificationContentView.updateBackgroundColor(false);
        }
        NotificationContentView notificationContentView2 = this.mPublicLayout;
        notificationContentView2.mUserExpanding = z;
        if (z) {
            notificationContentView2.mTransformationStartVisibleType = notificationContentView2.mVisibleType;
        } else {
            notificationContentView2.mTransformationStartVisibleType = -1;
            int iCalculateVisibleType2 = notificationContentView2.calculateVisibleType();
            notificationContentView2.mVisibleType = iCalculateVisibleType2;
            notificationContentView2.updateViewVisibilities(iCalculateVisibleType2);
            notificationContentView2.updateBackgroundColor(false);
        }
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setUserLocked(z);
            if (this.mIsSummaryWithChildren) {
                if (z || !isGroupExpanded$1()) {
                    updateBackgroundForGroupState();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean shouldClipToActualHeight() {
        return !this.mExpandAnimationRunning;
    }

    public final boolean shouldShowPublic() {
        return this.mSensitive && this.mHideSensitiveForIntrinsicHeight;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean showingPulsing() {
        if (!isHeadsUpState()) {
            return false;
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        if (statusBarStateController != null && statusBarStateController.isDozing()) {
            return true;
        }
        if (!this.mOnKeyguard) {
            return false;
        }
        KeyguardBypassController keyguardBypassController = this.mBypassController;
        return keyguardBypassController == null || keyguardBypassController.getBypassEnabled();
    }

    public final void toggleExpansionState(View view, boolean z) {
        boolean z2;
        if (this.mIsBundle || (!shouldShowPublic() && ((!this.mIsMinimized || isExpanded(false)) && isGroupRoot()))) {
            this.mGroupExpansionChanging = true;
            boolean zIsGroupExpanded = this.mGroupExpansionManager.isGroupExpanded(this.mEntryAdapter);
            boolean z3 = !zIsGroupExpanded;
            ((StatusBarNotificationPresenter) this.mOnExpandClickListener).onExpandClicked(this, this.mEntryAdapter, z3);
            if (this.mIsBundle) {
                BundleInteractionLogger bundleInteractionLogger = this.mBundleInteractionLogger;
                int bundleType = this.mEntryAdapter.getBundleType();
                bundleInteractionLogger.getClass();
                FrameworkStatsLog.write(1000, !zIsGroupExpanded ? BundleInteractedEvent.NOTIF_BUNDLE_EXPANDED.getId() : BundleInteractedEvent.NOTIF_BUNDLE_COLLAPSED.getId(), bundleType, true);
            } else if (z) {
                this.mMetricsLogger.action(408, z3);
            }
            setUserExpanded(z3, true);
            return;
        }
        if (this.mEnableNonGroupedNotificationExpand) {
            if (view != null && view.isAccessibilityFocused()) {
                this.mPrivateLayout.mFocusOnVisibilityChange = true;
            }
            if (this.mPinnedStatus.isPinned()) {
                z2 = !this.mExpandedWhenPinned;
                this.mExpandedWhenPinned = z2;
                ConversationNotificationManager$onEntryViewBound$1 conversationNotificationManager$onEntryViewBound$1 = this.mExpansionChangedListener;
                if (conversationNotificationManager$onEntryViewBound$1 != null) {
                    conversationNotificationManager$onEntryViewBound$1.onExpansionChanged(z2);
                }
            } else {
                z2 = !isExpanded(false);
                setUserExpanded(z2, false);
            }
            notifyHeightChanged(true);
            ((StatusBarNotificationPresenter) this.mOnExpandClickListener).onExpandClicked(this, this.mEntryAdapter, z2);
            if (z) {
                this.mMetricsLogger.action(407, z2);
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void updateBackgroundColors() {
        updateBackgroundColorsOfSelf();
        if (this.mIsSummaryWithChildren) {
            Iterator it = this.mChildrenContainer.mAttachedChildren.iterator();
            while (it.hasNext()) {
                ((ExpandableNotificationRow) it.next()).updateBackgroundColors();
            }
        }
    }

    public final void updateBackgroundColorsOfSelf() {
        updateColors$2();
        this.mBackgroundNormal.setCustomBackground$1();
        updateBackgroundTint();
        this.mColorUpdateLogger.getClass();
    }

    public final void updateBackgroundForGroupState() {
        boolean z = this.mIsSummaryWithChildren;
        if (z && this.mIsBundle) {
            this.mShowNoBackground = true;
            this.mChildrenContainer.updateHeaderForExpansion(true);
        } else if (z) {
            boolean z2 = (this.mShowGroupBackgroundWhenExpanded || !isGroupExpanded$1() || isGroupExpansionChanging() || this.mUserLocked) ? false : true;
            this.mShowNoBackground = z2;
            this.mChildrenContainer.updateHeaderForExpansion(z2);
            List list = this.mChildrenContainer.mAttachedChildren;
            int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i >= arrayList.size()) {
                    break;
                }
                ((ExpandableNotificationRow) arrayList.get(i)).updateBackgroundForGroupState();
                i++;
            }
        } else if (isChildInGroup()) {
            NotificationContentView showingLayout = getShowingLayout();
            NotificationViewWrapper visibleWrapper = showingLayout.getVisibleWrapper((showingLayout.mContainingNotification.isGroupExpanded$1() || showingLayout.mContainingNotification.mUserLocked) ? showingLayout.calculateVisibleType() : showingLayout.mVisibleType);
            int customBackgroundColor = visibleWrapper != null ? visibleWrapper.getCustomBackgroundColor() : 0;
            if (customBackgroundColor == 0) {
                this.mShowNoBackground = !this.mNotificationParent.mShowNoBackground;
            } else {
                this.mShowNoBackground = !(isGroupExpanded$1() || ((this.mNotificationParent.isGroupExpansionChanging() || this.mNotificationParent.mUserLocked) && customBackgroundColor != 0));
            }
        } else {
            this.mShowNoBackground = false;
        }
        if (!this.mHasCustomOutline) {
            setOutlineProvider(needsOutline() ? this.mProvider : null);
        }
        this.mBackgroundNormal.setVisibility(this.mShowNoBackground ? 4 : 0);
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final void updateBackgroundTint() {
        int i = 0;
        updateBackgroundTint(false);
        updateBackgroundForGroupState();
        if (!this.mIsSummaryWithChildren) {
            return;
        }
        List list = this.mChildrenContainer.mAttachedChildren;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) arrayList.get(i);
            expandableNotificationRow.updateBackgroundTint();
            expandableNotificationRow.updateBackgroundForGroupState();
            i++;
        }
    }

    public final void updateBubbleButton() {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            notificationContentView.applyBubbleAction(notificationContentView.mExpandedChild);
        }
    }

    public final void updateChildrenVisibility() {
        NotificationGuts notificationGuts;
        boolean z = this.mExpandAnimationRunning && (notificationGuts = this.mGuts) != null && notificationGuts.mExposed;
        this.mPrivateLayout.setVisibility((this.mShowingPublic || this.mIsSummaryWithChildren || z) ? 4 : 0);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            if (this.mIsBundle) {
                notificationChildrenContainer.setVisibility(z ? 4 : 0);
            } else {
                notificationChildrenContainer.setVisibility((this.mShowingPublic || !this.mIsSummaryWithChildren || z) ? 4 : 0);
            }
        }
        updateLimits();
    }

    public final void updateClickAndFocus() {
        boolean z = true;
        boolean z2 = !isChildInGroup() || isGroupExpanded$1();
        if (this.mOnClickListener == null || (!z2 && !isBundledSummaryClickable())) {
            z = false;
        }
        if (isFocusable() != z2) {
            setFocusable(z2);
        }
        if (isClickable() != z) {
            setClickable(z);
        }
    }

    public final void updateContentAccessibilityImportanceForGuts(boolean z) {
        setImportantForAccessibility(z ? 0 : 2);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer != null) {
            notificationChildrenContainer.setImportantForAccessibility(z ? 0 : 4);
        }
        NotificationContentView[] notificationContentViewArr = this.mLayouts;
        if (notificationContentViewArr != null) {
            for (NotificationContentView notificationContentView : notificationContentViewArr) {
                notificationContentView.setImportantForAccessibility(z ? 0 : 4);
            }
        }
        if (z) {
            requestAccessibilityFocus();
        }
    }

    public final void updateLimits() {
        for (NotificationContentView notificationContentView : this.mLayouts) {
            int i = isPromotedOngoing() ? this.mMaxExpandedHeightForPromotedOngoing : this.mMaxExpandedHeight;
            View view = notificationContentView.mContractedChild;
            boolean z = true;
            boolean z2 = (view == null || view.getId() == 16909654) ? false : true;
            int targetSdk = this.mEntryAdapter.getTargetSdk();
            boolean z3 = targetSdk < 24;
            boolean z4 = targetSdk < 28;
            boolean z5 = targetSdk < 31;
            boolean z6 = view instanceof CallLayout;
            if (!(view instanceof MessagingLayout) && !(view instanceof ConversationLayout)) {
                z = false;
            }
            int i2 = (z2 && z5 && !this.mIsSummaryWithChildren) ? z3 ? this.mMaxSmallHeightBeforeN : z4 ? this.mMaxSmallHeightBeforeP : this.mMaxSmallHeightBeforeS : z6 ? i : (!z || TextUtils.isEmpty(this.mEntryAdapter.getSummarization())) ? this.mMaxSmallHeight : this.mMaxSmallHeightWithSummarization;
            View view2 = notificationContentView.mHeadsUpChild;
            int iMax = (view2 == null || view2.getId() == 16909654 || !z5) ? this.mMaxHeadsUpHeight : z3 ? this.mMaxHeadsUpHeightBeforeN : z4 ? this.mMaxHeadsUpHeightBeforeP : this.mMaxHeadsUpHeightBeforeS;
            NotificationViewWrapper visibleWrapper = notificationContentView.getVisibleWrapper(2);
            if (visibleWrapper != null) {
                iMax = Math.max(iMax, visibleWrapper.getMinLayoutHeight());
            }
            notificationContentView.mSmallHeight = i2;
            notificationContentView.mHeadsUpHeight = iMax;
            notificationContentView.mNotificationMaxHeight = i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void updateShelfIconColor() {
        /*
            r6 = this;
            com.android.systemui.statusbar.StatusBarIconView r0 = r6.getShelfIcon()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r2 = 2131362779(0x7f0a03db, float:1.8345348E38)
            java.lang.Object r2 = r0.getTag(r2)
            boolean r2 = r1.equals(r2)
            r3 = 0
            if (r2 == 0) goto L3f
            android.content.Context r2 = r6.mContext
            com.android.internal.util.ContrastColorUtil r2 = com.android.internal.util.ContrastColorUtil.getInstance(r2)
            r4 = 2131362778(0x7f0a03da, float:1.8345346E38)
            java.lang.Object r5 = r0.getTag(r4)
            if (r5 == 0) goto L2b
            boolean r1 = r1.equals(r5)
            goto L3a
        L2b:
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            boolean r1 = r2.isGrayscaleIcon(r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r0.setTag(r4, r2)
        L3a:
            if (r1 == 0) goto L3d
            goto L3f
        L3d:
            r1 = r3
            goto L40
        L3f:
            r1 = 1
        L40:
            if (r1 == 0) goto L46
            int r3 = r6.getOriginalIconColor()
        L46:
            r0.setStaticDrawableColor(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableNotificationRow.updateShelfIconColor():void");
    }

    @Override // com.android.systemui.statusbar.notification.row.ActivatableNotificationView
    public final boolean usesTransparentBackground() {
        if (!super.usesTransparentBackground() || mustStayOnScreen()) {
            return false;
        }
        return (!isChildInGroup() || this.mNotificationParent.usesTransparentBackground()) && !this.mHeadsupDisappearRunning;
    }

    public final int getPinnedHeadsUpHeight(boolean z) {
        return this.mIsSummaryWithChildren ? this.mChildrenContainer.getIntrinsicHeight() : isPromotedOngoing() ? getMaxExpandHeight() : this.mExpandedWhenPinned ? Math.max(getMaxExpandHeight(), getHeadsUpHeight()) : getShowingLayout().mIsHUNCompact ? getHeadsUpHeight() : z ? Math.max(getCollapsedHeight(), getHeadsUpHeight()) : getHeadsUpHeight();
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet, NotificationEntry notificationEntry) {
        this(context, attributeSet, context.getUserId() == notificationEntry.mSbn.getNormalizedUserId() ? context : context.createContextAsUser(UserHandle.of(notificationEntry.mSbn.getNormalizedUserId()), 0));
        NotificationBundleUi.assertInLegacyMode();
        throw null;
    }

    public final void doLongClickCallback(int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
        ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0 = this.mLongPressListener;
        if (expandableNotificationRowController$$ExternalSyntheticLambda0 == null || menuItem == null) {
            return;
        }
        ExpandableNotificationRowController expandableNotificationRowController = (ExpandableNotificationRowController) expandableNotificationRowController$$ExternalSyntheticLambda0.f$0;
        expandableNotificationRowController.mMSDLPlayer.playToken(MSDLToken.LONG_PRESS, null);
        ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
        if (expandableNotificationRow.mIsSummaryWithChildren && !expandableNotificationRow.mIsBundle) {
            expandableNotificationRow.mExpandClickListener.onClick(expandableNotificationRow);
        } else {
            expandableNotificationRowController.mNotificationGutsManager.openGuts(this, i, i2, menuItem);
        }
    }

    public final void setChronometerRunning(boolean z) {
        this.mLastChronometerRunning = z;
        setChronometerRunning(z, this.mPrivateLayout);
        setChronometerRunning(z, this.mPublicLayout);
        NotificationChildrenContainer notificationChildrenContainer = this.mChildrenContainer;
        if (notificationChildrenContainer == null) {
            return;
        }
        List list = notificationChildrenContainer.mAttachedChildren;
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ((ExpandableNotificationRow) arrayList.get(i)).setChronometerRunning(z);
            i++;
        }
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet, UserHandle userHandle) {
        this(context, attributeSet, context.getUserId() == userHandle.getIdentifier() ? context : context.createContextAsUser(userHandle, 0));
    }

    public ExpandableNotificationRow(Context context, AttributeSet attributeSet, Context context2) {
        super(context, attributeSet);
        this.mUpdateSelfBackgroundOnUpdate = true;
        this.mShowSnooze = false;
        this.mHasStatusBarChipDuringHeadsUpAnimation = false;
        this.mImageModelIndex = null;
        this.mShowPublicExpander = true;
        this.mHeaderVisibleAmount = 1.0f;
        this.mLastChronometerRunning = true;
        this.mPinnedStatus = PinnedStatus.NotPinned;
        this.initializationTime = -1L;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExpandClickListener = anonymousClass1;
        new CopyOnWriteArrayList();
        this.mRedactionType = 0;
        ExpandableNotificationRow$$ExternalSyntheticLambda0 expandableNotificationRow$$ExternalSyntheticLambda0 = new ExpandableNotificationRow$$ExternalSyntheticLambda0();
        expandableNotificationRow$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mExpireRecentlyAlertedFlag = expandableNotificationRow$$ExternalSyntheticLambda0;
        NotificationInlineImageCache notificationInlineImageCache = new NotificationInlineImageCache();
        notificationInlineImageCache.mCache = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        NotificationInlineImageResolver notificationInlineImageResolver = new NotificationInlineImageResolver();
        notificationInlineImageResolver.mContext = context2;
        notificationInlineImageResolver.mImageCache = notificationInlineImageCache;
        notificationInlineImageCache.mResolver = notificationInlineImageResolver;
        notificationInlineImageResolver.mMaxImageWidth = notificationInlineImageResolver.getMaxImageWidth();
        notificationInlineImageResolver.mMaxImageHeight = notificationInlineImageResolver.getMaxImageHeight();
        VarHandle.storeStoreFence();
        this.mImageResolver = notificationInlineImageResolver;
        this.mSmallRoundness = getResources().getDimension(com.android.wm.shell.R.dimen.notification_corner_radius_small) / ((ActivatableNotificationView) this).mRoundableState.maxRadius;
        AnonymousClass2 anonymousClass2 = TRANSLATE_CONTENT;
        anonymousClass2.getName();
        FloatPropertyCompat.AnonymousClass1 anonymousClass12 = new FloatPropertyCompat.AnonymousClass1();
        anonymousClass12.val$property = anonymousClass2;
        VarHandle.storeStoreFence();
        this.mMagneticAnimator = new SpringAnimation(this, anonymousClass12);
        initDimens$1();
    }
}
