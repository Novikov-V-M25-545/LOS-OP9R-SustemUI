package com.android.systemui.statusbar.notification.collection;

import android.os.RemoteException;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.notifcollection.DismissedByUserStats;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ NotifCollection f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ DismissedByUserStats f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // java.lang.Runnable
    public final void run() {
        NotifCollection notifCollection = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        DismissedByUserStats dismissedByUserStats = this.f$2;
        boolean z = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        try {
            notifCollection.mStatusBarService.onNotificationClear(notificationEntry.mSbn.getPackageName(), notificationEntry.mSbn.getUser().getIdentifier(), notificationEntry.mSbn.getKey(), dismissedByUserStats.dismissalSurface, 1, dismissedByUserStats.notificationVisibility, z);
        } catch (RemoteException e) {
            LogBuffer logBuffer = notifCollection.mLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.WTF, new NotifCollectionLogger$$ExternalSyntheticLambda0(25), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl.int1 = i;
            logMessageImpl.int2 = i2;
            logMessageImpl.str2 = e.toString();
            logBuffer.commit(logMessageObtain);
        }
    }
}
