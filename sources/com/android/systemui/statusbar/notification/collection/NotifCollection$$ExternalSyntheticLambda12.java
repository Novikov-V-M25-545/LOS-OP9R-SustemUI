package com.android.systemui.statusbar.notification.collection;

import android.os.Handler;
import android.service.notification.StatusBarNotification;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.systemui.dump.LogBufferEulogizer;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionLogger$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda12 {
    public /* synthetic */ NotifCollection f$0;

    public void onEndLifetimeExtension(NotifLifetimeExtender notifLifetimeExtender, NotificationEntry notificationEntry) {
        NotifCollection notifCollection = this.f$0;
        NotifCollectionLogger notifCollectionLogger = notifCollection.mLogger;
        Assert.isMainThread();
        if (notifCollection.mAttached) {
            notifCollection.checkForReentrantCall();
            NotificationEntry entry = notifCollection.getEntry(notificationEntry.key);
            String strLogKey = NotificationUtils.logKey(notificationEntry);
            String str = entry == null ? "null" : notificationEntry == entry ? "same" : "different";
            if (notificationEntry != entry) {
                LogBuffer logBuffer = notifCollectionLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("NotifCollection", LogLevel.WARNING, new NotifCollectionLogger$$ExternalSyntheticLambda0(28), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
                logMessageImpl.str2 = notifLifetimeExtender.getName();
                logMessageImpl.str3 = str;
                logBuffer.commit(logMessageObtain);
            }
            if (!notificationEntry.mLifetimeExtenders.remove(notifLifetimeExtender)) {
                LogBufferEulogizer logBufferEulogizer = notifCollection.mEulogizer;
                IllegalStateException illegalStateException = new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("Cannot end lifetime extension for extender \"", notifLifetimeExtender.getName(), "\" of entry ", strLogKey, " (collection entry is "), str, ")"));
                logBufferEulogizer.record(illegalStateException);
                throw illegalStateException;
            }
            int size = ((ArrayList) notificationEntry.mLifetimeExtenders).size();
            LogBuffer logBuffer2 = notifCollectionLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("NotifCollection", LogLevel.INFO, new NotifCollectionLogger$$ExternalSyntheticLambda0(14), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry);
            logMessageImpl2.str2 = notifLifetimeExtender.getName();
            logMessageImpl2.int1 = size;
            logBuffer2.commit(logMessageObtain2);
            if (((ArrayList) notificationEntry.mLifetimeExtenders).size() <= 0 && notifCollection.tryRemoveNotification(notificationEntry)) {
                notifCollection.dispatchEventsAndRebuildList("onEndLifetimeExtension");
            }
        }
    }

    public void onInternalNotificationUpdate(StatusBarNotification statusBarNotification, String str) {
        NotifCollection notifCollection = this.f$0;
        Handler handler = notifCollection.mMainHandler;
        NotifCollection$$ExternalSyntheticLambda11 notifCollection$$ExternalSyntheticLambda11 = new NotifCollection$$ExternalSyntheticLambda11();
        notifCollection$$ExternalSyntheticLambda11.f$0 = notifCollection;
        notifCollection$$ExternalSyntheticLambda11.f$1 = statusBarNotification;
        notifCollection$$ExternalSyntheticLambda11.f$3 = str;
        VarHandle.storeStoreFence();
        handler.post(notifCollection$$ExternalSyntheticLambda11);
    }
}
