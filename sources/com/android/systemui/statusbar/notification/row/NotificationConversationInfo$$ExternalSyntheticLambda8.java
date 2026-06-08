package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.view.View;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationConversationInfo$$ExternalSyntheticLambda8 implements View.OnClickListener {
    public /* synthetic */ NotificationConversationInfo f$0;
    public /* synthetic */ int f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationConversationInfo notificationConversationInfo = this.f$0;
        int i = this.f$1;
        NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1 = notificationConversationInfo.mOnSettingsClickListener;
        NotificationChannel notificationChannel = notificationConversationInfo.mNotificationChannel;
        NotificationGutsManager notificationGutsManager = notificationGutsManager$$ExternalSyntheticLambda1.f$0;
        NotificationGuts notificationGuts = notificationGutsManager$$ExternalSyntheticLambda1.f$1;
        StatusBarNotification statusBarNotification = notificationGutsManager$$ExternalSyntheticLambda1.f$2;
        String str = notificationGutsManager$$ExternalSyntheticLambda1.f$3;
        ExpandableNotificationRow expandableNotificationRow = notificationGutsManager$$ExternalSyntheticLambda1.f$4;
        notificationGutsManager.mMetricsLogger.action(205);
        notificationGuts.resetFalsingCheck();
        StatusBarNotificationPresenter.AnonymousClass2 anonymousClass2 = notificationGutsManager.mOnSettingsClickListener;
        String key = statusBarNotification.getKey();
        anonymousClass2.getClass();
        try {
            anonymousClass2.this$0.mBarService.onNotificationSettingsViewed(key);
        } catch (RemoteException unused) {
        }
        notificationGutsManager.startAppNotificationSettingsActivity(str, i, notificationChannel, expandableNotificationRow);
    }
}
