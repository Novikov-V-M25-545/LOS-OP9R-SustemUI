package com.android.systemui.statusbar;

import android.app.NotificationChannel;
import android.os.UserHandle;
import com.android.systemui.statusbar.NotificationListener;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListener$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ NotificationListener f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ NotificationChannel f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationListener notificationListener = this.f$0;
        String str = this.f$1;
        UserHandle userHandle = this.f$2;
        NotificationChannel notificationChannel = this.f$3;
        int i = this.f$4;
        Iterator it = notificationListener.mNotificationHandlers.iterator();
        while (it.hasNext()) {
            ((NotificationListener.NotificationHandler) it.next()).onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }
    }
}
