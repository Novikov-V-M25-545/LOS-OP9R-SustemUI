package com.android.systemui.statusbar.notification.stack;

import android.util.IndentingPrintWriter;
import com.android.systemui.util.DumpUtilsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationStackScrollLayout$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout f$0;
    public /* synthetic */ IndentingPrintWriter f$1;
    public /* synthetic */ long f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.f$0;
        IndentingPrintWriter indentingPrintWriter = this.f$1;
        long j = this.f$2;
        DumpUtilsKt.println(indentingPrintWriter, "pulsing", Boolean.valueOf(notificationStackScrollLayout.mPulsing));
        DumpUtilsKt.println(indentingPrintWriter, "expanded", Boolean.valueOf(notificationStackScrollLayout.mIsExpanded));
        DumpUtilsKt.println(indentingPrintWriter, "headsUpPinned", Boolean.valueOf(notificationStackScrollLayout.mInHeadsUpPinnedMode));
        DumpUtilsKt.println(indentingPrintWriter, "roundedRectClipping", Boolean.valueOf(notificationStackScrollLayout.mShouldUseRoundedRectClipping));
        DumpUtilsKt.println(indentingPrintWriter, "negativeRoundedRectClipping", Boolean.FALSE);
        DumpUtilsKt.println(indentingPrintWriter, "qsClipDismiss", Boolean.valueOf(notificationStackScrollLayout.mDismissUsingRowTranslationX));
        DumpUtilsKt.println(indentingPrintWriter, "visibility", DumpUtilsKt.visibilityString(notificationStackScrollLayout.getVisibility()));
        DumpUtilsKt.println(indentingPrintWriter, "alpha", Float.valueOf(notificationStackScrollLayout.getAlpha()));
        DumpUtilsKt.println(indentingPrintWriter, "suppressChildrenMeasureLayout", Boolean.valueOf(notificationStackScrollLayout.mSuppressChildrenMeasureAndLayout));
        DumpUtilsKt.println(indentingPrintWriter, "scrollY", Integer.valueOf(notificationStackScrollLayout.mAmbientState.mScrollY));
        DumpUtilsKt.println(indentingPrintWriter, "showShelfOnly", Boolean.valueOf(notificationStackScrollLayout.mShouldShowShelfOnly));
        DumpUtilsKt.println(indentingPrintWriter, "hideAmount", Float.valueOf(notificationStackScrollLayout.mAmbientState.mHideAmount));
        DumpUtilsKt.println(indentingPrintWriter, "ambientStateSwipingUp", Boolean.valueOf(notificationStackScrollLayout.mAmbientState.mIsSwipingUp));
        DumpUtilsKt.println(indentingPrintWriter, "maxDisplayedNotifications", Integer.valueOf(notificationStackScrollLayout.mMaxDisplayedNotifications));
        DumpUtilsKt.println(indentingPrintWriter, "intrinsicPadding", Integer.valueOf(notificationStackScrollLayout.mIntrinsicPadding));
        DumpUtilsKt.println(indentingPrintWriter, "bottomPadding", Integer.valueOf(notificationStackScrollLayout.mBottomPadding));
        indentingPrintWriter.append("roundedRectClipping{l=").print(notificationStackScrollLayout.mRoundedRectClippingLeft);
        indentingPrintWriter.append(" t=").print(notificationStackScrollLayout.mRoundedRectClippingTop);
        indentingPrintWriter.append(" r=").print(notificationStackScrollLayout.mRoundedRectClippingRight);
        indentingPrintWriter.append(" b=").print(notificationStackScrollLayout.mRoundedRectClippingBottom);
        indentingPrintWriter.append(" +y=").print(notificationStackScrollLayout.mRoundedRectClippingYTranslation);
        indentingPrintWriter.append("} topRadius=").print(notificationStackScrollLayout.mRoundedClipCornerRadii[0]);
        indentingPrintWriter.append(" bottomRadius=").println(notificationStackScrollLayout.mRoundedClipCornerRadii[4]);
        DumpUtilsKt.println(indentingPrintWriter, "requestedClipBounds", notificationStackScrollLayout.mRequestedClipBounds);
        DumpUtilsKt.println(indentingPrintWriter, "isClipped", Boolean.valueOf(notificationStackScrollLayout.mIsClipped));
        DumpUtilsKt.println(indentingPrintWriter, "translationX", Float.valueOf(notificationStackScrollLayout.getTranslationX()));
        DumpUtilsKt.println(indentingPrintWriter, "translationY", Float.valueOf(notificationStackScrollLayout.getTranslationY()));
        DumpUtilsKt.println(indentingPrintWriter, "translationZ", Float.valueOf(notificationStackScrollLayout.getTranslationZ()));
        DumpUtilsKt.println(indentingPrintWriter, "skinnyNotifsInLandscape", Boolean.valueOf(notificationStackScrollLayout.mSkinnyNotifsInLandscape));
        DumpUtilsKt.println(indentingPrintWriter, "minimumPaddings", Integer.valueOf(notificationStackScrollLayout.mMinimumPaddings));
        DumpUtilsKt.println(indentingPrintWriter, "qsTilePadding", Integer.valueOf(notificationStackScrollLayout.mQsTilePadding));
        DumpUtilsKt.println(indentingPrintWriter, "sidePaddings", Integer.valueOf(notificationStackScrollLayout.mSidePaddings));
        DumpUtilsKt.println(indentingPrintWriter, "elapsedRealtime", Long.valueOf(j));
        DumpUtilsKt.println(indentingPrintWriter, "lastInitView", notificationStackScrollLayout.mLastInitViewDumpString);
        DumpUtilsKt.println(indentingPrintWriter, "lastInitViewElapsedRealtime", Long.valueOf(notificationStackScrollLayout.mLastInitViewElapsedRealtime));
        DumpUtilsKt.println(indentingPrintWriter, "lastInitViewMillisAgo", Long.valueOf(j - notificationStackScrollLayout.mLastInitViewElapsedRealtime));
        DumpUtilsKt.println(indentingPrintWriter, "shouldUseSplitNotificationShade", Boolean.valueOf(notificationStackScrollLayout.mShouldUseSplitNotificationShade));
        DumpUtilsKt.println(indentingPrintWriter, "lastUpdateSidePadding", notificationStackScrollLayout.mLastUpdateSidePaddingDumpString);
        DumpUtilsKt.println(indentingPrintWriter, "lastUpdateSidePaddingElapsedRealtime", Long.valueOf(notificationStackScrollLayout.mLastUpdateSidePaddingElapsedRealtime));
        DumpUtilsKt.println(indentingPrintWriter, "lastUpdateSidePaddingMillisAgo", Long.valueOf(j - notificationStackScrollLayout.mLastUpdateSidePaddingElapsedRealtime));
        DumpUtilsKt.println(indentingPrintWriter, "isSmallLandscapeLockscreenEnabled", Boolean.valueOf(notificationStackScrollLayout.mIsSmallLandscapeLockscreenEnabled));
        DumpUtilsKt.println(indentingPrintWriter, "isAnimating", Boolean.valueOf(!notificationStackScrollLayout.mStateAnimator.mAnimatorSet.isEmpty()));
        NotificationStackSizeCalculator notificationStackSizeCalculator = notificationStackScrollLayout.mNotificationStackSizeCalculator;
        indentingPrintWriter.println("NotificationStackSizeCalculator saveSpaceOnLockscreen=" + notificationStackSizeCalculator.saveSpaceOnLockscreen);
        indentingPrintWriter.println("NotificationStackSizeCalculator limitLockScreenToOneImportant=" + notificationStackSizeCalculator.minimalismSettingEnabled);
        ScrollViewFields scrollViewFields = notificationStackScrollLayout.mScrollViewFields;
        scrollViewFields.getClass();
        indentingPrintWriter.append("StackViewStates").println(":");
        indentingPrintWriter.increaseIndent();
        try {
            DumpUtilsKt.println(indentingPrintWriter, "scrimClippingShape", null);
            DumpUtilsKt.println(indentingPrintWriter, "negativeClippingShape", null);
            DumpUtilsKt.println(indentingPrintWriter, "scrollState", scrollViewFields.scrollState);
            DumpUtilsKt.println(indentingPrintWriter, "intrinsicStackHeight", 0);
            DumpUtilsKt.println(indentingPrintWriter, "interactive", Boolean.valueOf(scrollViewFields.interactive));
            indentingPrintWriter.decreaseIndent();
            DumpUtilsKt.println(indentingPrintWriter, "intrinsicContentHeight", Float.valueOf(notificationStackScrollLayout.mIntrinsicContentHeight));
            DumpUtilsKt.println(indentingPrintWriter, "contentHeight", Integer.valueOf(notificationStackScrollLayout.mContentHeight));
            DumpUtilsKt.println(indentingPrintWriter, "topPadding", Integer.valueOf(notificationStackScrollLayout.mAmbientState.mTopPadding));
            DumpUtilsKt.println(indentingPrintWriter, "maxTopPadding", Integer.valueOf(notificationStackScrollLayout.mMaxTopPadding));
            DumpUtilsKt.println(indentingPrintWriter, "qsExpandFraction", Float.valueOf(notificationStackScrollLayout.mQsExpansionFraction));
        } catch (Throwable th) {
            indentingPrintWriter.decreaseIndent();
            throw th;
        }
    }
}
