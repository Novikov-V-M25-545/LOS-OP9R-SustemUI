package com.android.systemui.statusbar.notification.interruption;

import android.os.SystemClock;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerLogger;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerLogger$$ExternalSyntheticLambda0;
import com.android.systemui.util.time.impl.SystemClockImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeekPackageSnoozedSuppressor extends VisualInterruptionFilter {
    public HeadsUpManager headsUpManager;

    @Override // com.android.systemui.statusbar.notification.interruption.VisualInterruptionFilter
    public final boolean shouldSuppress(NotificationEntry notificationEntry) {
        if (notificationEntry.mSbn.getNotification().fullScreenIntent != null) {
            return false;
        }
        HeadsUpManager headsUpManager = this.headsUpManager;
        String packageName = notificationEntry.mSbn.getPackageName();
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) headsUpManager;
        HeadsUpManagerLogger headsUpManagerLogger = headsUpManagerImpl.mLogger;
        String str = headsUpManagerImpl.mUser + "," + packageName;
        Long l = (Long) headsUpManagerImpl.mSnoozedPackages.get(str);
        if (l != null) {
            long jLongValue = l.longValue();
            ((SystemClockImpl) headsUpManagerImpl.mSystemClock).getClass();
            if (jLongValue > SystemClock.elapsedRealtime()) {
                LogBuffer logBuffer = headsUpManagerLogger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(3), null);
                ((LogMessageImpl) logMessageObtain).str1 = str;
                logBuffer.commit(logMessageObtain);
                return true;
            }
            LogBuffer logBuffer2 = headsUpManagerLogger.buffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(28), null);
            ((LogMessageImpl) logMessageObtain2).str1 = str;
            logBuffer2.commit(logMessageObtain2);
            headsUpManagerImpl.mSnoozedPackages.remove(str);
        }
        return false;
    }
}
