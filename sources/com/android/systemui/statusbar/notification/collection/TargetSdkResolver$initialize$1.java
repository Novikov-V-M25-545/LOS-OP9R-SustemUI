package com.android.systemui.statusbar.notification.collection;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.phone.CentralSurfaces;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TargetSdkResolver$initialize$1 implements NotifCollectionListener {
    public /* synthetic */ TargetSdkResolver this$0;

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
    public final void onEntryBind(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
        ApplicationInfo applicationInfo;
        TargetSdkResolver targetSdkResolver = this.this$0;
        targetSdkResolver.getClass();
        ApplicationInfo applicationInfo2 = (ApplicationInfo) statusBarNotification.getNotification().extras.getParcelable("android.appInfo", ApplicationInfo.class);
        if (applicationInfo2 == null) {
            try {
                applicationInfo = CentralSurfaces.getPackageManagerForUser(statusBarNotification.getUser().getIdentifier(), targetSdkResolver.context).getApplicationInfo(statusBarNotification.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TargetSdkResolver", "Failed looking up ApplicationInfo for " + statusBarNotification.getPackageName(), e);
                applicationInfo = null;
            }
            applicationInfo2 = applicationInfo;
        }
        notificationEntry.targetSdk = applicationInfo2 != null ? applicationInfo2.targetSdkVersion : 0;
    }
}
