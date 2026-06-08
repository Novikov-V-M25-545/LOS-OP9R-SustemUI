package com.android.systemui.statusbar.notification.collection.notifcollection;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifCollectionLogger {
    public LogBuffer buffer;

    public final void logBundleDismissal(NotifCollection.BundleDismissalRunnable bundleDismissalRunnable, NotificationEntry notificationEntry, String str) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda0(11), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = bundleDismissalRunnable.mLabel;
        logMessageImpl.str2 = str;
        logMessageImpl.str3 = notificationEntry.key;
        logBuffer.commit(logMessageObtain);
    }

    public final void logFutureDismissalDismissing(NotifCollection.FutureDismissal futureDismissal, String str) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.DEBUG, new NotifCollectionLogger$$ExternalSyntheticLambda3(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = futureDismissal.mLabel;
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logFutureDismissalMismatchedEntry(NotifCollection.FutureDismissal futureDismissal, String str, NotificationEntry notificationEntry) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda3(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = futureDismissal.mLabel;
        logMessageImpl.str2 = str;
        logMessageImpl.str3 = notificationEntry != null ? NotificationUtils.logKey(notificationEntry) : null;
        logBuffer.commit(logMessageObtain);
    }
}
