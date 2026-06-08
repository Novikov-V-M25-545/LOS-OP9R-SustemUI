package com.android.systemui.statusbar.notification.collection.inflation;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowBinderImpl$$ExternalSyntheticLambda1 implements NotifBindPipeline.BindCallback {
    public /* synthetic */ NotificationRowBinderImpl f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ ExpandableNotificationRow f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ NotifInflaterImpl.AnonymousClass1 f$5;

    @Override // com.android.systemui.statusbar.notification.row.NotifBindPipeline.BindCallback
    public final void onBindFinished(NotificationEntry notificationEntry) {
        NotificationRowBinderImpl notificationRowBinderImpl = this.f$0;
        NotificationEntry notificationEntry2 = this.f$1;
        ExpandableNotificationRow expandableNotificationRow = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        NotifInflaterImpl.AnonymousClass1 anonymousClass1 = this.f$5;
        LogBuffer logBuffer = notificationRowBinderImpl.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotificationRowBinder", LogLevel.DEBUG, new NotificationRowBinderLogger$$ExternalSyntheticLambda0(1), null);
        ((LogMessageImpl) logMessageObtain).str1 = notificationEntry2.key;
        logBuffer.commit(logMessageObtain);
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
        expandableNotificationRow.mRedactionType = i;
        anonymousClass1.onAsyncInflationFinished();
    }
}
