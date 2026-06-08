package com.android.systemui.statusbar.notification.row;

import android.view.View;
import android.view.ViewStub;
import com.android.systemui.statusbar.NotificationGroupingUtil;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ExpandableNotificationRow$$ExternalSyntheticLambda1 implements ViewStub.OnInflateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ExpandableNotificationRow f$0;

    public /* synthetic */ ExpandableNotificationRow$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i = this.$r8$classId;
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        switch (i) {
            case 0:
                SourceType$Companion$from$1 sourceType$Companion$from$1 = ExpandableNotificationRow.BASE_VALUE;
                NotificationGuts notificationGuts = (NotificationGuts) view;
                expandableNotificationRow.mGuts = notificationGuts;
                notificationGuts.mClipTopAmount = expandableNotificationRow.mClipTopAmount;
                notificationGuts.invalidate();
                NotificationGuts notificationGuts2 = expandableNotificationRow.mGuts;
                notificationGuts2.mClipBottomAmount = expandableNotificationRow.mClipBottomAmount;
                notificationGuts2.invalidate();
                NotificationGuts notificationGuts3 = expandableNotificationRow.mGuts;
                notificationGuts3.mTopOverlap = expandableNotificationRow.mTopOverlap;
                notificationGuts3.invalidate();
                NotificationGuts notificationGuts4 = expandableNotificationRow.mGuts;
                notificationGuts4.mBottomOverlap = expandableNotificationRow.mBottomOverlap;
                notificationGuts4.invalidate();
                NotificationGuts notificationGuts5 = expandableNotificationRow.mGuts;
                notificationGuts5.mActualHeight = expandableNotificationRow.mActualHeight;
                notificationGuts5.invalidate();
                expandableNotificationRow.mGutsStub = null;
                break;
            default:
                SourceType$Companion$from$1 sourceType$Companion$from$12 = ExpandableNotificationRow.BASE_VALUE;
                NotificationChildrenContainer notificationChildrenContainer = (NotificationChildrenContainer) view;
                expandableNotificationRow.mChildrenContainer = notificationChildrenContainer;
                notificationChildrenContainer.mIsMinimized = expandableNotificationRow.mIsMinimized;
                if (notificationChildrenContainer.mContainingNotification != null) {
                    notificationChildrenContainer.updateHeaderVisibility(false);
                }
                boolean z = notificationChildrenContainer.mUserLocked;
                if (z) {
                    notificationChildrenContainer.setUserLocked(z);
                }
                NotificationChildrenContainer notificationChildrenContainer2 = expandableNotificationRow.mChildrenContainer;
                notificationChildrenContainer2.mContainingNotification = expandableNotificationRow;
                notificationChildrenContainer2.mGroupingUtil = new NotificationGroupingUtil(expandableNotificationRow);
                expandableNotificationRow.mChildrenContainer.onNotificationUpdated();
                NotificationChildrenContainer notificationChildrenContainer3 = expandableNotificationRow.mChildrenContainer;
                notificationChildrenContainer3.mLogger = expandableNotificationRow.mChildrenContainerLogger;
                expandableNotificationRow.mTranslateableViews.add(notificationChildrenContainer3);
                break;
        }
    }
}
