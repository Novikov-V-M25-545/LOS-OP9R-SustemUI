package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import android.os.Handler;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;
import com.android.systemui.util.settings.SecureSettingsImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationSettingsController$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationSettingsController f$0;
    public /* synthetic */ Uri f$1;
    public /* synthetic */ NotificationSettingsController.Listener f$2;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationSettingsController notificationSettingsController = this.f$0;
        Uri uri = this.f$1;
        NotificationSettingsController.Listener listener = this.f$2;
        int userId = ((UserTrackerImpl) notificationSettingsController.mUserTracker).getUserId();
        String stringForUser = ((SecureSettingsImpl) notificationSettingsController.mSecureSettings).getStringForUser(userId, uri == null ? null : uri.getLastPathSegment());
        Handler handler = notificationSettingsController.mMainHandler;
        NotificationSettingsController$$ExternalSyntheticLambda3 notificationSettingsController$$ExternalSyntheticLambda3 = new NotificationSettingsController$$ExternalSyntheticLambda3(0);
        notificationSettingsController$$ExternalSyntheticLambda3.f$0 = listener;
        notificationSettingsController$$ExternalSyntheticLambda3.f$1 = uri;
        notificationSettingsController$$ExternalSyntheticLambda3.f$2 = userId;
        notificationSettingsController$$ExternalSyntheticLambda3.f$3 = stringForUser;
        VarHandle.storeStoreFence();
        handler.post(notificationSettingsController$$ExternalSyntheticLambda3);
    }
}
