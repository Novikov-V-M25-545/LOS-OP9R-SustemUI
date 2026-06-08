package com.android.systemui.people.widget;

import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.android.internal.statusbar.NotificationVisibility;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LaunchConversationActivity$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LaunchConversationActivity f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ NotificationVisibility f$4;

    @Override // java.lang.Runnable
    public final void run() {
        LaunchConversationActivity launchConversationActivity = this.f$0;
        String str = this.f$1;
        UserHandle userHandle = this.f$2;
        String str2 = this.f$3;
        NotificationVisibility notificationVisibility = this.f$4;
        int i = LaunchConversationActivity.$r8$clinit;
        launchConversationActivity.getClass();
        try {
            launchConversationActivity.mIStatusBarService.onNotificationClear(str, userHandle.getIdentifier(), str2, 0, 2, notificationVisibility, false);
        } catch (RemoteException e) {
            Log.e("PeopleSpaceLaunchConv", "Exception cancelling notification:" + e);
        }
    }
}
