package com.android.systemui.statusbar.notification;

import android.util.Log;
import android.util.MathUtils;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpUtil;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationBackgroundView;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    public HeadsUpManager headsUpManager;
    public InteractionJankMonitor jankMonitor;
    public ExpandableNotificationRow notification;
    public String notificationKey;
    public NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor;
    public NotificationListContainer notificationListContainer;

    public final void applyParams(LaunchAnimationParameters launchAnimationParameters) {
        int iMin;
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        boolean z = false;
        if (launchAnimationParameters == null) {
            ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
            if (expandableNotificationRow2 != null) {
                expandableNotificationRow2.setClipTopAmount(0);
            }
            expandableNotificationRow.setTranslationX(0.0f);
        } else {
            expandableNotificationRow.getClass();
            if (launchAnimationParameters.visible) {
                Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
                TransitionAnimator.Companion companion = TransitionAnimator.Companion;
                ActivityTransitionAnimator.Companion companion2 = ActivityTransitionAnimator.Companion;
                float f = 500L;
                float f2 = 0L;
                PathInterpolator pathInterpolator = (PathInterpolator) interpolator;
                float fLerp = MathUtils.lerp(launchAnimationParameters.startTranslationZ, expandableNotificationRow.mNotificationLaunchHeight, pathInterpolator.getInterpolation(TransitionAnimator.Companion.getProgressInternal(f, launchAnimationParameters.linearProgress, f2, 50L)));
                expandableNotificationRow.setTranslationZ(fLerp);
                float width = launchAnimationParameters.getWidth() - expandableNotificationRow.getWidth();
                expandableNotificationRow.mExtraWidthForClipping = width;
                expandableNotificationRow.invalidate();
                if (launchAnimationParameters.startRoundedTopClipping > 0) {
                    float interpolation = pathInterpolator.getInterpolation(TransitionAnimator.Companion.getProgressInternal(f, launchAnimationParameters.linearProgress, f2, 100L));
                    int i = launchAnimationParameters.startNotificationTop;
                    iMin = (int) Math.min(MathUtils.lerp(i, launchAnimationParameters.top, interpolation), i);
                } else {
                    iMin = launchAnimationParameters.top;
                }
                int i2 = launchAnimationParameters.bottom - iMin;
                expandableNotificationRow.setFinalActualHeight(i2);
                int i3 = launchAnimationParameters.notificationParentTop;
                int i4 = iMin - i3;
                int i5 = launchAnimationParameters.startClipTopAmount;
                int iLerp = (int) MathUtils.lerp(i5, 0, launchAnimationParameters.progress);
                ExpandableNotificationRow expandableNotificationRow3 = expandableNotificationRow.mNotificationParent;
                if (expandableNotificationRow3 != null) {
                    float translationY = expandableNotificationRow3.getTranslationY();
                    i4 -= (int) translationY;
                    expandableNotificationRow.mNotificationParent.setTranslationZ(fLerp);
                    expandableNotificationRow.mNotificationParent.setClipTopAmount(Math.min(launchAnimationParameters.parentStartClipTopAmount, iLerp + i4));
                    ExpandableNotificationRow expandableNotificationRow4 = expandableNotificationRow.mNotificationParent;
                    expandableNotificationRow4.mExtraWidthForClipping = width;
                    expandableNotificationRow4.invalidate();
                    float f3 = launchAnimationParameters.bottom - i3;
                    ExpandableNotificationRow expandableNotificationRow5 = expandableNotificationRow.mNotificationParent;
                    int iMax = (int) (Math.max(f3, (expandableNotificationRow5.mActualHeight + translationY) - expandableNotificationRow5.mClipBottomAmount) - Math.min(launchAnimationParameters.top - i3, translationY));
                    ExpandableNotificationRow expandableNotificationRow6 = expandableNotificationRow.mNotificationParent;
                    expandableNotificationRow6.mMinimumHeightForClipping = iMax;
                    expandableNotificationRow6.updateClipping$1();
                    expandableNotificationRow6.invalidate();
                } else if (i5 != 0) {
                    expandableNotificationRow.setClipTopAmount(iLerp);
                }
                expandableNotificationRow.setTranslationY(i4);
                expandableNotificationRow.setTranslationX(launchAnimationParameters.getCenterX() - (((expandableNotificationRow.getWidth() / 2.0f) + expandableNotificationRow.getLocationOnScreen()[0]) - expandableNotificationRow.getTranslationX()));
                expandableNotificationRow.invalidateOutline();
                NotificationBackgroundView notificationBackgroundView = expandableNotificationRow.mBackgroundNormal;
                int width2 = launchAnimationParameters.getWidth();
                notificationBackgroundView.mExpandAnimationHeight = i2;
                notificationBackgroundView.mExpandAnimationWidth = width2;
                notificationBackgroundView.invalidate();
                expandableNotificationRow.mBackgroundNormal.setRadius(launchAnimationParameters.topCornerRadius, launchAnimationParameters.bottomCornerRadius);
            } else if (expandableNotificationRow.getVisibility() == 0) {
                expandableNotificationRow.setVisibility(4);
            }
        }
        NotificationStackScrollLayout notificationStackScrollLayout = ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.notificationListContainer).this$0.mView;
        notificationStackScrollLayout.mLaunchAnimationParams = launchAnimationParameters;
        boolean z2 = launchAnimationParameters != null;
        if (z2 != notificationStackScrollLayout.mLaunchingNotification) {
            notificationStackScrollLayout.mLaunchingNotification = z2;
            if (launchAnimationParameters != null && (launchAnimationParameters.startRoundedTopClipping > 0 || launchAnimationParameters.parentStartRoundedTopClipping > 0)) {
                z = true;
            }
            notificationStackScrollLayout.mLaunchingNotificationNeedsToBeClipped = z;
            if (!z || !z2) {
                notificationStackScrollLayout.mLaunchedNotificationClipPath.reset();
            }
            notificationStackScrollLayout.invalidate();
        }
        notificationStackScrollLayout.updateLaunchedNotificationClipPath();
        notificationStackScrollLayout.requestChildrenUpdate();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        NotificationListContainer notificationListContainer = this.notificationListContainer;
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        int i = expandableNotificationRow.mClipBottomAmount;
        int i2 = expandableNotificationRow.mBottomOverlap;
        if (i < i2) {
            i = i2;
        }
        int iMax = Math.max(0, expandableNotificationRow.mActualHeight - i);
        int[] locationOnScreen = expandableNotificationRow.getLocationOnScreen();
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = (NotificationStackScrollLayoutController.NotificationListContainerImpl) notificationListContainer;
        NotificationStackScrollLayout notificationStackScrollLayout = notificationListContainerImpl.this$0.mView;
        int i3 = notificationStackScrollLayout.mIsExpanded ? notificationStackScrollLayout.mQsScrollBoundaryPosition : 0;
        int i4 = locationOnScreen[1];
        int i5 = i3 - i4;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = i4 + i5;
        float topCornerRadius = i5 > 0 ? 0.0f : expandableNotificationRow.getTopCornerRadius();
        int i7 = locationOnScreen[1] + iMax;
        int i8 = locationOnScreen[0];
        LaunchAnimationParameters launchAnimationParameters = new LaunchAnimationParameters(i6, i7, i8, expandableNotificationRow.getWidth() + i8, topCornerRadius, expandableNotificationRow.getBottomCornerRadius());
        launchAnimationParameters.startTranslationZ = expandableNotificationRow.getTranslationZ();
        launchAnimationParameters.startNotificationTop = locationOnScreen[1];
        NotificationStackScrollLayout notificationStackScrollLayout2 = notificationListContainerImpl.this$0.mView;
        notificationStackScrollLayout2.getClass();
        launchAnimationParameters.notificationParentTop = notificationStackScrollLayout2.getLocationOnScreen()[1];
        launchAnimationParameters.startRoundedTopClipping = i5;
        launchAnimationParameters.startClipTopAmount = expandableNotificationRow.mClipTopAmount;
        if (expandableNotificationRow.isChildInGroup()) {
            int i9 = i3 - expandableNotificationRow.mNotificationParent.getLocationOnScreen()[1];
            launchAnimationParameters.parentStartRoundedTopClipping = i9 >= 0 ? i9 : 0;
            int i10 = expandableNotificationRow.mNotificationParent.mClipTopAmount;
            launchAnimationParameters.parentStartClipTopAmount = i10;
            if (i10 != 0) {
                float translationY = i10 - expandableNotificationRow.getTranslationY();
                if (translationY > 0.0f) {
                    launchAnimationParameters.startClipTopAmount = (int) Math.ceil(translationY);
                }
            }
        }
        return launchAnimationParameters;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        return (ViewGroup) this.notification.getRootView();
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return true;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onIntentStarted(boolean z) {
        String strM = ClockEventController$$ExternalSyntheticOutline0.m("onIntentStarted(willAnimate=", ")", z);
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", strM);
        }
        this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(z);
        this.notification.getClass();
        if (z) {
            return;
        }
        removeHun(strM, true);
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onTransitionAnimationCancelled() {
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", "onLaunchAnimationCancelled()");
        }
        this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(false);
        this.notification.getClass();
        removeHun("onLaunchAnimationCancelled()", true);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        if (ActivityTransitionAnimator.DEBUG_TRANSITION_ANIMATION) {
            Log.d("NotificationLaunchAnimatorController", "onLaunchAnimationEnd()");
        }
        this.jankMonitor.end(16);
        expandableNotificationRow.setExpandAnimationRunning(false);
        this.notificationLaunchAnimationInteractor.setIsLaunchAnimationRunning(false);
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.notificationListContainer).setExpandingNotification(null);
        applyParams(null);
        removeHun("onLaunchAnimationEnd()", false);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        LaunchAnimationParameters launchAnimationParameters = (LaunchAnimationParameters) state;
        launchAnimationParameters.progress = f;
        launchAnimationParameters.linearProgress = f2;
        applyParams(launchAnimationParameters);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        expandableNotificationRow.setExpandAnimationRunning(true);
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.notificationListContainer).setExpandingNotification(expandableNotificationRow);
        this.jankMonitor.begin(expandableNotificationRow, 16);
    }

    public final void removeHun(String str, boolean z) {
        HeadsUpManager headsUpManager = this.headsUpManager;
        ExpandableNotificationRow expandableNotificationRow = this.notification;
        EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
        ExpandableNotificationRow expandableNotificationRow2 = null;
        PipelineEntry parent = entryAdapter != null ? entryAdapter.getParent() : null;
        GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
        NotificationEntry notificationEntry = groupEntry != null ? groupEntry.mSummary : null;
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) headsUpManager;
        if (headsUpManagerImpl.isHeadsUpEntry(this.notificationKey)) {
            expandableNotificationRow2 = expandableNotificationRow;
        } else if (notificationEntry != null && headsUpManagerImpl.isHeadsUpEntry(notificationEntry.key)) {
            expandableNotificationRow2 = notificationEntry.row;
        }
        if (expandableNotificationRow2 == null) {
            return;
        }
        HeadsUpUtil.setNeedsHeadsUpDisappearAnimationAfterClick(expandableNotificationRow, z);
        headsUpManagerImpl.removeNotification$1(expandableNotificationRow2.mKey, str, z);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
    }
}
