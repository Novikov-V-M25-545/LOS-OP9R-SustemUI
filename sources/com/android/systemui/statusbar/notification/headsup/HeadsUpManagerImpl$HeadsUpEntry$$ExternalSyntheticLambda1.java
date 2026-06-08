package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow;
        switch (this.$r8$classId) {
            case 0:
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$0;
                NotificationEntry notificationEntry = (NotificationEntry) this.f$1;
                if (((Boolean) headsUpEntry.this$0.mTrackingHeadsUp.getValue()).booleanValue()) {
                    headsUpEntry.this$0.mEntriesToRemoveAfterExpand.add(notificationEntry);
                    LogBuffer logBuffer = headsUpEntry.this$0.mLogger.buffer;
                    LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.VERBOSE, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(7), null);
                    ((LogMessageImpl) logMessageObtain).str1 = NotificationUtils.logKey(notificationEntry);
                    logBuffer.commit(logMessageObtain);
                } else if (headsUpEntry.this$0.mVisualStabilityProvider.isReorderingAllowed || ((expandableNotificationRow = notificationEntry.row) != null && expandableNotificationRow.showingPulsing())) {
                    headsUpEntry.this$0.removeEntry(notificationEntry.key, "createRemoveRunnable");
                }
                break;
            default:
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.f$0;
                String str = (String) this.f$1;
                ExecutorImpl.ExecutionToken executionToken = headsUpEntry2.mCancelRemoveRunnable;
                boolean z = executionToken != null;
                if (z) {
                    executionToken.run();
                    headsUpEntry2.mCancelRemoveRunnable = null;
                }
                if (z) {
                    HeadsUpManagerLogger headsUpManagerLogger = headsUpEntry2.this$0.mLogger;
                    NotificationEntry notificationEntry2 = headsUpEntry2.mEntry;
                    LogBuffer logBuffer2 = headsUpManagerLogger.buffer;
                    LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(9), null);
                    String strLogKey = notificationEntry2 != null ? NotificationUtils.logKey(notificationEntry2) : null;
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain2;
                    logMessageImpl.str1 = strLogKey;
                    logMessageImpl.str2 = str;
                    logBuffer2.commit(logMessageObtain2);
                }
                break;
        }
    }
}
