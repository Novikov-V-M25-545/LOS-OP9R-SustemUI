package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.content.Intent;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda2 implements NotificationInfo.OnSettingsClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ NotificationGuts f$1;
    public /* synthetic */ StatusBarNotification f$2;
    public /* synthetic */ ExpandableNotificationRow f$3;

    public /* synthetic */ NotificationGutsManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationInfo.OnSettingsClickListener
    public void onClick(NotificationChannel notificationChannel, int i) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        NotificationGuts notificationGuts = this.f$1;
        StatusBarNotification statusBarNotification = this.f$2;
        ExpandableNotificationRow expandableNotificationRow = this.f$3;
        notificationGutsManager.mMetricsLogger.action(205);
        notificationGuts.resetFalsingCheck();
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = notificationGutsManager.mOnSettingsClickListener;
        String key = statusBarNotification.getKey();
        anonymousClass2.getClass();
        try {
            anonymousClass2.this$0.mBarService.onNotificationSettingsViewed(key);
        } catch (RemoteException unused) {
        }
        ((StatusBarNotificationActivityStarter) notificationGutsManager.mNotificationActivityStarter).startNotificationGutsIntent(new Intent("android.settings.NOTIFICATION_BUNDLES"), i, expandableNotificationRow);
    }

    public void onClick(Intent intent) {
        switch (this.$r8$classId) {
            case 0:
                NotificationGutsManager notificationGutsManager = this.f$0;
                NotificationGuts notificationGuts = this.f$1;
                StatusBarNotification statusBarNotification = this.f$2;
                ExpandableNotificationRow expandableNotificationRow = this.f$3;
                notificationGuts.resetFalsingCheck();
                notificationGutsManager.mUiEventLogger.log(NotificationFeedbackEvent.NOTIFICATION_FEEDBACK_CONVERSATION, statusBarNotification.getInstanceId());
                ((StatusBarNotificationActivityStarter) notificationGutsManager.mNotificationActivityStarter).startNotificationGutsIntent(intent, statusBarNotification.getUid(), expandableNotificationRow);
                break;
            case 1:
                NotificationGutsManager notificationGutsManager2 = this.f$0;
                NotificationGuts notificationGuts2 = this.f$1;
                StatusBarNotification statusBarNotification2 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow2 = this.f$3;
                notificationGuts2.resetFalsingCheck();
                notificationGutsManager2.mUiEventLogger.log(NotificationFeedbackEvent.NOTIFICATION_FEEDBACK_BUNDLE, statusBarNotification2.getInstanceId());
                ((StatusBarNotificationActivityStarter) notificationGutsManager2.mNotificationActivityStarter).startNotificationGutsIntent(intent, statusBarNotification2.getUid(), expandableNotificationRow2);
                break;
            case 2:
                NotificationGutsManager notificationGutsManager3 = this.f$0;
                NotificationGuts notificationGuts3 = this.f$1;
                StatusBarNotification statusBarNotification3 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow3 = this.f$3;
                notificationGuts3.resetFalsingCheck();
                ((StatusBarNotificationActivityStarter) notificationGutsManager3.mNotificationActivityStarter).startNotificationGutsIntent(intent, statusBarNotification3.getUid(), expandableNotificationRow3);
                break;
            default:
                NotificationGutsManager notificationGutsManager4 = this.f$0;
                NotificationGuts notificationGuts4 = this.f$1;
                StatusBarNotification statusBarNotification4 = this.f$2;
                ExpandableNotificationRow expandableNotificationRow4 = this.f$3;
                notificationGuts4.resetFalsingCheck();
                ((StatusBarNotificationActivityStarter) notificationGutsManager4.mNotificationActivityStarter).startNotificationGutsIntent(intent, statusBarNotification4.getUid(), expandableNotificationRow4);
                break;
        }
    }
}
