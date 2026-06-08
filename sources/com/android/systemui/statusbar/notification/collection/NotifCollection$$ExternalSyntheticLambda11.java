package com.android.systemui.statusbar.notification.collection;

import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.notifcollection.BindEntryEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.EntryUpdatedEvent;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda3;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.util.Assert;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda11 implements Runnable {
    public /* synthetic */ NotifCollection f$0;
    public /* synthetic */ StatusBarNotification f$1;
    public /* synthetic */ String f$3;

    @Override // java.lang.Runnable
    public final void run() {
        NotifCollection notifCollection = this.f$0;
        StatusBarNotification statusBarNotification = this.f$1;
        String str = this.f$3;
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        Assert.isMainThread();
        notifCollection.checkForReentrantCall();
        NotificationEntry notificationEntry = (NotificationEntry) ((ArrayMap) notifCollection.mNotificationSet).get(statusBarNotification.getKey());
        if (notificationEntry == null) {
            LogBuffer logBuffer = notifCollectionLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda3(6), null);
            String key = statusBarNotification.getKey();
            String strReplace = key != null ? key.replace("\n", "") : null;
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = strReplace;
            logMessageImpl.str2 = "RemoteInputCoordinator";
            logMessageImpl.str3 = str;
            logBuffer.commit(logMessageObtain);
            return;
        }
        LogBuffer logBuffer2 = notifCollectionLogger.buffer;
        LogLevel logLevel = LogLevel.INFO;
        LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", logLevel, new NotifCollectionLogger$$ExternalSyntheticLambda3(5), null);
        LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
        logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl2.str2 = "RemoteInputCoordinator";
        logMessageImpl2.str3 = str;
        logBuffer2.commit(logMessageObtain2);
        notificationEntry.setSbn(statusBarNotification);
        notifCollection.mEventQueue.add(new BindEntryEvent(notificationEntry, statusBarNotification));
        LogBuffer logBuffer3 = notifCollectionLogger.buffer;
        LogMessage logMessageObtain3 = logBuffer3.obtain("NotifCollection", logLevel, new NotifCollectionLogger$$ExternalSyntheticLambda0(5), null);
        ((LogMessageImpl) logMessageObtain3).str1 = NotificationUtils.logKey(notificationEntry);
        logBuffer3.commit(logMessageObtain3);
        notifCollection.mEventQueue.add(new EntryUpdatedEvent(notificationEntry, UpdateSource.SystemUi));
        notifCollection.dispatchEventsAndRebuildList("updateNotificationInternally");
    }
}
