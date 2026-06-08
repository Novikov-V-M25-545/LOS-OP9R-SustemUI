package com.android.systemui.statusbar.notification.row;

import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PromotedNotificationInfo$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PromotedNotificationInfo f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ StatusBarNotification f$2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PromotedNotificationInfo promotedNotificationInfo = this.f$0;
        String str = this.f$1;
        StatusBarNotification statusBarNotification = this.f$2;
        int i = PromotedNotificationInfo.$r8$clinit;
        promotedNotificationInfo.getClass();
        try {
            promotedNotificationInfo.mNotificationManager.setCanBePromoted(str, statusBarNotification.getUid(), false, true);
            PackageDemotionInteractor packageDemotionInteractor = promotedNotificationInfo.mPackageDemotionInteractor;
            statusBarNotification.getUid();
            packageDemotionInteractor.getClass();
            promotedNotificationInfo.mGutsContainer.closeControls(view, true);
            promotedNotificationInfo.mUiEventLogger.logWithInstanceId(NotificationControlsEvent.NOTIFICATION_DEMOTION_COMMIT, statusBarNotification.getUid(), str, statusBarNotification.getInstanceId());
        } catch (RemoteException e) {
            Log.e("PromotedNotifInfoGuts", "Couldn't revoke live update permission", e);
        }
    }
}
