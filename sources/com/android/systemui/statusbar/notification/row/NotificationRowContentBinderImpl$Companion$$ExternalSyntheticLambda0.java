package com.android.systemui.statusbar.notification.row;

import android.R;
import android.os.Trace;
import android.view.NotificationHeaderView;
import android.view.View;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ NotificationRowContentBinderImpl$Companion$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                ExpandableNotificationRow expandableNotificationRow = this.f$0;
                boolean z = this.f$1;
                NotificationHeaderView notificationHeaderView = (NotificationHeaderView) obj;
                expandableNotificationRow.mIsMinimized = z;
                expandableNotificationRow.mPrivateLayout.getClass();
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                if (notificationChildrenContainer != null) {
                    notificationChildrenContainer.mIsMinimized = z;
                    if (notificationChildrenContainer.mContainingNotification != null) {
                        notificationChildrenContainer.updateHeaderVisibility(false);
                    }
                    boolean z2 = notificationChildrenContainer.mUserLocked;
                    if (z2) {
                        notificationChildrenContainer.setUserLocked(z2);
                    }
                }
                NotificationChildrenContainer childrenContainerNonNull = expandableNotificationRow.getChildrenContainerNonNull();
                childrenContainerNonNull.mHeaderClickListener = expandableNotificationRow.mExpandClickListener;
                NotificationHeaderView notificationHeaderView2 = childrenContainerNonNull.mGroupHeader;
                if (notificationHeaderView2 != null) {
                    childrenContainerNonNull.removeView(notificationHeaderView2);
                    childrenContainerNonNull.mGroupHeader = null;
                    childrenContainerNonNull.mGroupHeaderWrapper = null;
                }
                if (notificationHeaderView != null) {
                    childrenContainerNonNull.mGroupHeader = notificationHeaderView;
                    notificationHeaderView.findViewById(R.id.expandChallengeHandle).setVisibility(0);
                    childrenContainerNonNull.mGroupHeader.setOnClickListener(childrenContainerNonNull.mHeaderClickListener);
                    NotificationHeaderViewWrapper notificationHeaderViewWrapper = (NotificationHeaderViewWrapper) NotificationViewWrapper.wrap(childrenContainerNonNull.getContext(), childrenContainerNonNull.mGroupHeader, childrenContainerNonNull.mContainingNotification);
                    childrenContainerNonNull.mGroupHeaderWrapper = notificationHeaderViewWrapper;
                    NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda0 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
                    notificationChildrenContainer$$ExternalSyntheticLambda0.f$0 = childrenContainerNonNull;
                    VarHandle.storeStoreFence();
                    notificationHeaderViewWrapper.mRoundnessChangedListener = notificationChildrenContainer$$ExternalSyntheticLambda0;
                    childrenContainerNonNull.addView((View) childrenContainerNonNull.mGroupHeader, 0);
                    childrenContainerNonNull.invalidate();
                    childrenContainerNonNull.mGroupHeaderWrapper.mExpandButton.setExpanded(childrenContainerNonNull.mChildrenExpanded);
                    childrenContainerNonNull.mGroupHeaderWrapper.onContentUpdated(childrenContainerNonNull.mContainingNotification);
                    childrenContainerNonNull.updateGroupOverflow();
                    childrenContainerNonNull.resetHeaderVisibilityIfNeeded(childrenContainerNonNull.mGroupHeader, childrenContainerNonNull.showingAsLowPriority() ? childrenContainerNonNull.mMinimizedGroupHeader : childrenContainerNonNull.mGroupHeader);
                    childrenContainerNonNull.updateHeaderVisibility(false);
                    childrenContainerNonNull.mGroupingUtil.updateChildrenAppearance();
                    Trace.endSection();
                }
                expandableNotificationRow.updateBackgroundForGroupState();
                break;
            default:
                ExpandableNotificationRow expandableNotificationRow2 = this.f$0;
                boolean z3 = this.f$1;
                NotificationHeaderView notificationHeaderView3 = (NotificationHeaderView) obj;
                expandableNotificationRow2.mIsMinimized = z3;
                expandableNotificationRow2.mPrivateLayout.getClass();
                NotificationChildrenContainer notificationChildrenContainer2 = expandableNotificationRow2.mChildrenContainer;
                if (notificationChildrenContainer2 != null) {
                    notificationChildrenContainer2.mIsMinimized = z3;
                    if (notificationChildrenContainer2.mContainingNotification != null) {
                        notificationChildrenContainer2.updateHeaderVisibility(false);
                    }
                    boolean z4 = notificationChildrenContainer2.mUserLocked;
                    if (z4) {
                        notificationChildrenContainer2.setUserLocked(z4);
                    }
                }
                NotificationChildrenContainer childrenContainerNonNull2 = expandableNotificationRow2.getChildrenContainerNonNull();
                ExpandableNotificationRow.AnonymousClass1 anonymousClass1 = expandableNotificationRow2.mExpandClickListener;
                NotificationHeaderView notificationHeaderView4 = childrenContainerNonNull2.mMinimizedGroupHeader;
                if (notificationHeaderView4 != null) {
                    childrenContainerNonNull2.removeView(notificationHeaderView4);
                    childrenContainerNonNull2.mMinimizedGroupHeader = null;
                    childrenContainerNonNull2.mMinimizedGroupHeaderWrapper = null;
                }
                if (notificationHeaderView3 != null) {
                    childrenContainerNonNull2.mMinimizedGroupHeader = notificationHeaderView3;
                    notificationHeaderView3.findViewById(R.id.expandChallengeHandle).setVisibility(0);
                    childrenContainerNonNull2.mMinimizedGroupHeader.setOnClickListener(anonymousClass1);
                    NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = (NotificationHeaderViewWrapper) NotificationViewWrapper.wrap(childrenContainerNonNull2.getContext(), childrenContainerNonNull2.mMinimizedGroupHeader, childrenContainerNonNull2.mContainingNotification);
                    childrenContainerNonNull2.mMinimizedGroupHeaderWrapper = notificationHeaderViewWrapper2;
                    NotificationChildrenContainer$$ExternalSyntheticLambda0 notificationChildrenContainer$$ExternalSyntheticLambda02 = new NotificationChildrenContainer$$ExternalSyntheticLambda0();
                    notificationChildrenContainer$$ExternalSyntheticLambda02.f$0 = childrenContainerNonNull2;
                    VarHandle.storeStoreFence();
                    notificationHeaderViewWrapper2.mRoundnessChangedListener = notificationChildrenContainer$$ExternalSyntheticLambda02;
                    childrenContainerNonNull2.addView((View) childrenContainerNonNull2.mMinimizedGroupHeader, 0);
                    childrenContainerNonNull2.invalidate();
                    childrenContainerNonNull2.mMinimizedGroupHeaderWrapper.onContentUpdated(childrenContainerNonNull2.mContainingNotification);
                    childrenContainerNonNull2.resetHeaderVisibilityIfNeeded(childrenContainerNonNull2.mMinimizedGroupHeader, childrenContainerNonNull2.showingAsLowPriority() ? childrenContainerNonNull2.mMinimizedGroupHeader : childrenContainerNonNull2.mGroupHeader);
                    childrenContainerNonNull2.updateHeaderVisibility(false);
                    childrenContainerNonNull2.mGroupingUtil.updateChildrenAppearance();
                }
                break;
        }
        return unit;
    }
}
