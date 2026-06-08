package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpManagerImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$4;

    public /* synthetic */ HeadsUpManagerImpl$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
                String str = (String) this.f$1;
                String str2 = (String) this.f$2;
                boolean z = this.f$3;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$4;
                LogBuffer logBuffer = headsUpManagerImpl.mLogger.buffer;
                LogLevel logLevel = LogLevel.INFO;
                HeadsUpManagerLogger$$ExternalSyntheticLambda7 headsUpManagerLogger$$ExternalSyntheticLambda7 = new HeadsUpManagerLogger$$ExternalSyntheticLambda7(1);
                headsUpManagerLogger$$ExternalSyntheticLambda7.f$0 = z;
                VarHandle.storeStoreFence();
                LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", logLevel, headsUpManagerLogger$$ExternalSyntheticLambda7, null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.str1 = NotificationUtils.logKey(str);
                logMessageImpl.str2 = str2;
                logMessageImpl.bool1 = z;
                logBuffer.commit(logMessageObtain);
                if (headsUpEntry != null) {
                    NotificationEntry notificationEntry = headsUpEntry.mEntry;
                    Objects.requireNonNull(notificationEntry);
                    notificationEntry.mIsDemoted = true;
                    headsUpManagerImpl.mHeadsUpEntryMap.remove(str);
                    headsUpManagerImpl.onEntryRemoved(headsUpEntry, str2);
                    headsUpEntry.cancelAutoRemovalCallbacks("removeEntry");
                    break;
                }
                break;
            default:
                HeadsUpManagerImpl headsUpManagerImpl2 = this.f$0;
                NotificationEntry notificationEntry2 = (NotificationEntry) this.f$1;
                boolean z2 = this.f$3;
                HeadsUpManagerImpl.HeadsUpEntry headsUpEntry2 = this.f$4;
                PinnedStatus pinnedStatus = (PinnedStatus) this.f$2;
                LogBuffer logBuffer2 = headsUpManagerImpl2.mLogger.buffer;
                LogMessage logMessageObtain2 = logBuffer2.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(22), null);
                LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                logMessageImpl2.str1 = NotificationUtils.logKey(notificationEntry2);
                logMessageImpl2.bool1 = z2;
                logBuffer2.commit(logMessageObtain2);
                headsUpManagerImpl2.mHeadsUpEntryMap.put(notificationEntry2.key, headsUpEntry2);
                headsUpManagerImpl2.onEntryAdded(headsUpEntry2, pinnedStatus);
                headsUpManagerImpl2.updateNotificationInternal(notificationEntry2.key, pinnedStatus);
                notificationEntry2.interruption = true;
                break;
        }
    }
}
