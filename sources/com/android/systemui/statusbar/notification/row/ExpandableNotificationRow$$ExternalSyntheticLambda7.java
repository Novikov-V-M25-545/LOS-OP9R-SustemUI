package com.android.systemui.statusbar.notification.row;

import android.util.IndentingPrintWriter;
import android.view.View;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.PhysicsPropertyAnimator;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.policy.RemoteInputViewControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ String[] f$2;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this.f$0;
                IndentingPrintWriter indentingPrintWriter = this.f$1;
                String[] strArr = this.f$2;
                SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
                indentingPrintWriter.println(expandableNotificationRow);
                indentingPrintWriter.print("visibility: " + expandableNotificationRow.getVisibility());
                indentingPrintWriter.print(", alpha: " + expandableNotificationRow.getAlpha());
                indentingPrintWriter.print(", translationX: " + expandableNotificationRow.getTranslation());
                indentingPrintWriter.print(", translationY: " + expandableNotificationRow.getTranslationY());
                StringBuilder sb = new StringBuilder(", entry dismissable: ");
                int i = 1;
                sb.append(!expandableNotificationRow.mDismissibilityProvider.nonDismissableEntryKeys.contains(expandableNotificationRow.mKey));
                indentingPrintWriter.print(sb.toString());
                StringBuilder sb2 = new StringBuilder(", mOnUserInteractionCallback==null: ");
                sb2.append(expandableNotificationRow.mOnUserInteractionCallback == null);
                indentingPrintWriter.print(sb2.toString());
                indentingPrintWriter.print(", removed: " + expandableNotificationRow.mRemoved);
                indentingPrintWriter.print(", dismissed: " + expandableNotificationRow.mDismissed);
                indentingPrintWriter.print(", expandAnimationRunning: " + expandableNotificationRow.mExpandAnimationRunning);
                indentingPrintWriter.print(", mShowingPublic: " + expandableNotificationRow.mShowingPublic);
                indentingPrintWriter.print(", mShowingPublicInitialized: " + expandableNotificationRow.mShowingPublicInitialized);
                NotificationContentView showingLayout = expandableNotificationRow.getShowingLayout();
                StringBuilder sb3 = new StringBuilder(", privateShowing: ");
                sb3.append(showingLayout == expandableNotificationRow.mPrivateLayout);
                indentingPrintWriter.print(sb3.toString());
                StringBuilder sb4 = new StringBuilder(", childrenContainerShowing: ");
                sb4.append(!expandableNotificationRow.shouldShowPublic() && expandableNotificationRow.mIsSummaryWithChildren);
                indentingPrintWriter.print(sb4.toString());
                indentingPrintWriter.print(", mShowNoBackground: " + expandableNotificationRow.mShowNoBackground);
                indentingPrintWriter.print(", clipBounds: " + expandableNotificationRow.getClipBounds());
                indentingPrintWriter.print(", isPromotedOngoing: " + expandableNotificationRow.isPromotedOngoing());
                indentingPrintWriter.print(", isShowingExpanded: " + expandableNotificationRow.isShowingExpanded());
                StringBuilder sb5 = new StringBuilder(", isAccessibilityExpandable: ");
                sb5.append(!expandableNotificationRow.mIsSnoozed && expandableNotificationRow.isContentExpandable());
                indentingPrintWriter.print(sb5.toString());
                indentingPrintWriter.print(", isExpandable: " + expandableNotificationRow.isExpandable());
                indentingPrintWriter.print(", mExpandable: " + expandableNotificationRow.mExpandable);
                indentingPrintWriter.print(", isUserExpanded: " + expandableNotificationRow.mUserExpanded);
                indentingPrintWriter.print(", hasUserChangedExpansion: " + expandableNotificationRow.mHasUserChangedExpansion);
                indentingPrintWriter.print(", isOnKeyguard: " + expandableNotificationRow.mOnKeyguard);
                indentingPrintWriter.print(", isSummaryWithChildren: " + expandableNotificationRow.mIsSummaryWithChildren);
                indentingPrintWriter.print(", enableNonGroupedExpand: " + expandableNotificationRow.mEnableNonGroupedNotificationExpand);
                indentingPrintWriter.print(", isPinned: " + expandableNotificationRow.mPinnedStatus.isPinned());
                indentingPrintWriter.print(", expandedWhenPinned: " + expandableNotificationRow.mExpandedWhenPinned);
                indentingPrintWriter.print(", isMinimized: " + expandableNotificationRow.mIsMinimized);
                indentingPrintWriter.print(", isAboveShelf: " + expandableNotificationRow.isAboveShelf());
                indentingPrintWriter.print(", redactionType: " + expandableNotificationRow.mRedactionType);
                indentingPrintWriter.println();
                indentingPrintWriter.print("Heights: ");
                indentingPrintWriter.print("intrinsic", Integer.valueOf(expandableNotificationRow.getIntrinsicHeight()));
                indentingPrintWriter.print("actual", Integer.valueOf(expandableNotificationRow.mActualHeight));
                indentingPrintWriter.print("maxContent", Integer.valueOf(expandableNotificationRow.getMaxContentHeight()));
                indentingPrintWriter.print("maxExpanded", Integer.valueOf(expandableNotificationRow.getMaxExpandHeight()));
                indentingPrintWriter.print("collapsed", Integer.valueOf(expandableNotificationRow.getCollapsedHeight()));
                indentingPrintWriter.print("headsup", Integer.valueOf(expandableNotificationRow.getHeadsUpHeight()));
                indentingPrintWriter.print("headsup  without header", Integer.valueOf(expandableNotificationRow.getHeadsUpHeightWithoutHeader()));
                indentingPrintWriter.print("minHeight", Integer.valueOf(expandableNotificationRow.getMinHeight(false)));
                indentingPrintWriter.print("pinned headsup", Integer.valueOf(expandableNotificationRow.getPinnedHeadsUpHeight(true)));
                indentingPrintWriter.println();
                indentingPrintWriter.print("Intrinsic Height Factors: ");
                indentingPrintWriter.print("isUserLocked()", Boolean.valueOf(expandableNotificationRow.mUserLocked));
                indentingPrintWriter.print("isChildInGroup()", Boolean.valueOf(expandableNotificationRow.isChildInGroup()));
                indentingPrintWriter.print("isGroupExpanded()", Boolean.valueOf(expandableNotificationRow.isGroupExpanded$1()));
                indentingPrintWriter.print("sensitive", Boolean.valueOf(expandableNotificationRow.mSensitive));
                indentingPrintWriter.print("hideSensitiveForIntrinsicHeight", Boolean.valueOf(expandableNotificationRow.mHideSensitiveForIntrinsicHeight));
                indentingPrintWriter.print("isSummaryWithChildren", Boolean.valueOf(expandableNotificationRow.mIsSummaryWithChildren));
                indentingPrintWriter.print("canShowHeadsUp()", Boolean.valueOf(expandableNotificationRow.canShowHeadsUp$1()));
                indentingPrintWriter.print("isHeadsUpState()", Boolean.valueOf(expandableNotificationRow.isHeadsUpState()));
                indentingPrintWriter.print("isPinned()", Boolean.valueOf(expandableNotificationRow.mPinnedStatus.isPinned()));
                indentingPrintWriter.print("headsupDisappearRunning", Boolean.valueOf(expandableNotificationRow.mHeadsupDisappearRunning));
                indentingPrintWriter.print("isExpanded()", Boolean.valueOf(expandableNotificationRow.isExpanded(false)));
                indentingPrintWriter.println();
                indentingPrintWriter.print("contentView visibility: " + showingLayout.getVisibility());
                indentingPrintWriter.print(", alpha: " + showingLayout.getAlpha());
                indentingPrintWriter.print(", clipBounds: " + showingLayout.getClipBounds());
                indentingPrintWriter.print(", contentHeight: " + showingLayout.mContentHeight);
                indentingPrintWriter.print(", visibleType: " + showingLayout.mVisibleType);
                View viewForVisibleType = showingLayout.getViewForVisibleType(showingLayout.mVisibleType);
                indentingPrintWriter.print(", visibleView ");
                if (viewForVisibleType != null) {
                    indentingPrintWriter.print(" visibility: " + viewForVisibleType.getVisibility());
                    indentingPrintWriter.print(", alpha: " + viewForVisibleType.getAlpha());
                    indentingPrintWriter.print(", clipBounds: " + viewForVisibleType.getClipBounds());
                } else {
                    indentingPrintWriter.print("null");
                }
                indentingPrintWriter.println();
                IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(indentingPrintWriter);
                indentingPrintWriterAsIndenting.print("ContentDimensions: ");
                int i2 = showingLayout.mVisibleType;
                indentingPrintWriterAsIndenting.print("visibleType(String)", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? "NONE" : "SINGLELINE" : "HEADSUP" : "EXPANDED" : "CONTRACTED");
                indentingPrintWriterAsIndenting.print("measured width", Integer.valueOf(showingLayout.getMeasuredWidth()));
                indentingPrintWriterAsIndenting.print("measured height", Integer.valueOf(showingLayout.getMeasuredHeight()));
                indentingPrintWriterAsIndenting.print("maxHeight", Integer.valueOf(showingLayout.getMaxHeight()));
                indentingPrintWriterAsIndenting.print("minHeight", Integer.valueOf(showingLayout.getMinHeight(false)));
                indentingPrintWriterAsIndenting.println();
                indentingPrintWriterAsIndenting.println("ChildViews:");
                NotificationContentView$$ExternalSyntheticLambda0 notificationContentView$$ExternalSyntheticLambda0 = new NotificationContentView$$ExternalSyntheticLambda0(0);
                notificationContentView$$ExternalSyntheticLambda0.f$0 = showingLayout;
                notificationContentView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
                VarHandle.storeStoreFence();
                DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, notificationContentView$$ExternalSyntheticLambda0);
                indentingPrintWriterAsIndenting.print("expandedRemoteInputHeight", Integer.valueOf(showingLayout.getExtraRemoteInputHeight(showingLayout.mExpandedRemoteInput)));
                indentingPrintWriterAsIndenting.print("headsUpRemoteInputHeight", 0);
                indentingPrintWriterAsIndenting.println();
                indentingPrintWriter.println("mBubblesEnabledForUser: " + showingLayout.mBubblesEnabledForUser);
                indentingPrintWriter.print("RemoteInputViews { ");
                indentingPrintWriter.print(" visibleType: " + showingLayout.mVisibleType);
                indentingPrintWriter.print(", headsUpRemoteInputController: null");
                if (showingLayout.mExpandedRemoteInputController != null) {
                    indentingPrintWriter.print(", expandedRemoteInputController.isActive: " + ((RemoteInputViewControllerImpl) showingLayout.mExpandedRemoteInputController).view.isActive());
                } else {
                    indentingPrintWriter.print(", expandedRemoteInputController: null");
                }
                indentingPrintWriter.println(" }");
                indentingPrintWriter.print("AppearAnimation: ");
                indentingPrintWriter.print("mDrawingAppearAnimation", Boolean.valueOf(expandableNotificationRow.mDrawingAppearAnimation));
                indentingPrintWriter.print("mAppearAnimationFraction", Float.valueOf(expandableNotificationRow.mAppearAnimationFraction));
                indentingPrintWriter.print("mIsHeadsUpAnimation", Boolean.valueOf(expandableNotificationRow.mIsHeadsUpAnimation));
                indentingPrintWriter.print("mIsHeadsUpCycling", Boolean.valueOf(expandableNotificationRow.mIsHeadsUpCycling));
                indentingPrintWriter.print("mTargetPoint", expandableNotificationRow.mTargetPoint);
                indentingPrintWriter.println();
                indentingPrintWriter.print("CustomOutline: ");
                indentingPrintWriter.print("mHasCustomOutline", Boolean.valueOf(expandableNotificationRow.mHasCustomOutline));
                indentingPrintWriter.print("mOutlineRect", expandableNotificationRow.mOutlineRect);
                indentingPrintWriter.print("mOutlineAlpha", Float.valueOf(expandableNotificationRow.mOutlineAlpha));
                indentingPrintWriter.print("mAlwaysRoundBothCorners", Boolean.valueOf(expandableNotificationRow.mAlwaysRoundBothCorners));
                indentingPrintWriter.println();
                indentingPrintWriter.print("Clipping: ");
                indentingPrintWriter.print("mInRemovalAnimation", Boolean.valueOf(expandableNotificationRow.mInRemovalAnimation));
                indentingPrintWriter.print("mClipTopAmount", Integer.valueOf(expandableNotificationRow.mClipTopAmount));
                indentingPrintWriter.print("mTopOverlap", Integer.valueOf(expandableNotificationRow.mTopOverlap));
                indentingPrintWriter.print("mClipBottomAmount", Integer.valueOf(expandableNotificationRow.mClipBottomAmount));
                indentingPrintWriter.print("mBottomOverlap", Integer.valueOf(expandableNotificationRow.mBottomOverlap));
                indentingPrintWriter.print("mClipToActualHeight", Boolean.valueOf(expandableNotificationRow.mClipToActualHeight));
                indentingPrintWriter.print("mExtraWidthForClipping", Float.valueOf(expandableNotificationRow.mExtraWidthForClipping));
                indentingPrintWriter.print("mMinimumHeightForClipping", Integer.valueOf(expandableNotificationRow.mMinimumHeightForClipping));
                indentingPrintWriter.print("getClipBounds()", expandableNotificationRow.getClipBounds());
                indentingPrintWriter.println();
                ExpandableViewState expandableViewState = expandableNotificationRow.mViewState;
                if (expandableViewState != null) {
                    expandableViewState.dump(indentingPrintWriter, strArr);
                    indentingPrintWriter.println();
                } else {
                    indentingPrintWriter.println("no viewState!!!");
                }
                indentingPrintWriter.println(((ActivatableNotificationView) expandableNotificationRow).mRoundableState.debugString());
                BigPictureIconManager bigPictureIconManager = expandableNotificationRow.mBigPictureIconManager;
                if (bigPictureIconManager != null) {
                    bigPictureIconManager.dump(indentingPrintWriter, strArr);
                }
                indentingPrintWriter.println("Background View: " + expandableNotificationRow.mBackgroundNormal);
                StringBuilder sb6 = new StringBuilder("PhysicalAnimation#translationY: ");
                PhysicsProperty physicsProperty = PhysicsPropertyAnimator.Y_TRANSLATION;
                sb6.append(expandableNotificationRow.getTag(physicsProperty.tag) != null ? expandableNotificationRow.getTag(physicsProperty.tag) : "none");
                indentingPrintWriter.println(sb6.toString());
                StringBuilder sb7 = new StringBuilder("PhysicalAnimation#height: ");
                sb7.append(expandableNotificationRow.getTag(R.id.height_animator_tag) != null ? expandableNotificationRow.getTag(R.id.height_animator_tag) : "none");
                indentingPrintWriter.println(sb7.toString());
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                int transientViewCount = notificationChildrenContainer != null ? notificationChildrenContainer.getTransientViewCount() : 0;
                if (expandableNotificationRow.mIsSummaryWithChildren || transientViewCount > 0) {
                    NotificationChildrenContainer notificationChildrenContainer2 = expandableNotificationRow.mChildrenContainer;
                    indentingPrintWriter.println("NotificationChildrenContainer { visibility: " + notificationChildrenContainer2.getVisibility() + ", alpha: " + notificationChildrenContainer2.getAlpha() + ", translationY: " + notificationChildrenContainer2.getTranslationY() + ", clipBounds: " + notificationChildrenContainer2.getClipBounds() + ", roundableState: " + notificationChildrenContainer2.mRoundableState.debugString() + "}");
                    StringBuilder sb8 = new StringBuilder("Children Container Intrinsic Height: ");
                    sb8.append(expandableNotificationRow.mChildrenContainer.getIntrinsicHeight());
                    indentingPrintWriter.println(sb8.toString());
                    indentingPrintWriter.println();
                    List attachedChildren = expandableNotificationRow.getAttachedChildren();
                    StringBuilder sb9 = new StringBuilder("Children: ");
                    ArrayList arrayList = (ArrayList) attachedChildren;
                    sb9.append(arrayList.size());
                    sb9.append(" {");
                    indentingPrintWriter.print(sb9.toString());
                    ExpandableNotificationRow$$ExternalSyntheticLambda7 expandableNotificationRow$$ExternalSyntheticLambda7 = new ExpandableNotificationRow$$ExternalSyntheticLambda7(i);
                    expandableNotificationRow$$ExternalSyntheticLambda7.f$0 = arrayList;
                    expandableNotificationRow$$ExternalSyntheticLambda7.f$1 = indentingPrintWriter;
                    expandableNotificationRow$$ExternalSyntheticLambda7.f$2 = strArr;
                    VarHandle.storeStoreFence();
                    DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, expandableNotificationRow$$ExternalSyntheticLambda7);
                    indentingPrintWriter.println("}");
                    indentingPrintWriter.print("Transient Views: " + transientViewCount + " {");
                    ExpandableNotificationRow$$ExternalSyntheticLambda9 expandableNotificationRow$$ExternalSyntheticLambda9 = new ExpandableNotificationRow$$ExternalSyntheticLambda9();
                    expandableNotificationRow$$ExternalSyntheticLambda9.f$0 = expandableNotificationRow;
                    expandableNotificationRow$$ExternalSyntheticLambda9.f$1 = transientViewCount;
                    expandableNotificationRow$$ExternalSyntheticLambda9.f$2 = indentingPrintWriter;
                    expandableNotificationRow$$ExternalSyntheticLambda9.f$3 = strArr;
                    VarHandle.storeStoreFence();
                    DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, expandableNotificationRow$$ExternalSyntheticLambda9);
                    indentingPrintWriter.println("}");
                } else {
                    NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
                    if (notificationContentView != null) {
                        if (notificationContentView.mHeadsUpSmartReplyView != null) {
                            indentingPrintWriter.println("HeadsUp SmartReplyView:");
                            indentingPrintWriter.increaseIndent();
                            notificationContentView.mHeadsUpSmartReplyView.dump(indentingPrintWriter);
                            indentingPrintWriter.decreaseIndent();
                        }
                        if (notificationContentView.mExpandedSmartReplyView != null) {
                            indentingPrintWriter.println("Expanded SmartReplyView:");
                            indentingPrintWriter.increaseIndent();
                            notificationContentView.mExpandedSmartReplyView.dump(indentingPrintWriter);
                            indentingPrintWriter.decreaseIndent();
                        }
                    }
                }
                break;
            default:
                List<ExpandableNotificationRow> list = (List) this.f$0;
                PrintWriter printWriter = this.f$1;
                String[] strArr2 = this.f$2;
                SourceType$Companion$from$1 sourceType$Companion$from$12 = ExpandableNotificationRow.BASE_VALUE;
                for (ExpandableNotificationRow expandableNotificationRow2 : list) {
                    printWriter.println();
                    expandableNotificationRow2.dump(printWriter, strArr2);
                }
                break;
        }
    }
}
