package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda10 implements View.OnClickListener {
    public /* synthetic */ NotificationGutsManager f$0;
    public /* synthetic */ StatusBarNotification f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        NotificationGutsManager notificationGutsManager = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        notificationGutsManager.getClass();
        try {
            notificationGutsManager.mNotificationManager.setCanBePromoted(statusBarNotification.getPackageName(), statusBarNotification.getUid(), false, true);
            PackageDemotionInteractor packageDemotionInteractor = notificationGutsManager.mPackageDemotionInteractor;
            statusBarNotification.getPackageName();
            statusBarNotification.getUid();
            packageDemotionInteractor.getClass();
            notificationGutsManager.mUiEventLogger.log(NotificationControlsEvent.NOTIFICATION_DEMOTION_COMMIT);
        } catch (RemoteException e) {
            Log.e("NotificationGutsManager", "Couldn't revoke live update permission", e);
        }
    }
}
