package com.android.systemui.statusbar.notification.row;

import android.database.ContentObserver;
import android.net.Uri;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ NotificationSettingsController f$0;
    public /* synthetic */ Uri f$1;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationSettingsController notificationSettingsController = this.f$0;
        notificationSettingsController.mSecureSettings.registerContentObserverForUserSync(this.f$1, false, (ContentObserver) notificationSettingsController.mContentObserver, ((UserTrackerImpl) notificationSettingsController.mUserTracker).getUserId());
    }
}
