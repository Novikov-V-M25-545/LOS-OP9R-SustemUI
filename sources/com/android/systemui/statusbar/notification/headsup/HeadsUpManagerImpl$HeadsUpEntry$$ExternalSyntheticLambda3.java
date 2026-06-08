package com.android.systemui.statusbar.notification.headsup;

import android.os.SystemClock;
import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.util.time.impl.SystemClockImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$0;
        boolean z = this.f$1;
        String str = this.f$2;
        boolean z2 = this.f$3;
        NotificationEntry notificationEntry = headsUpEntry.mEntry;
        if (notificationEntry == null) {
            Log.wtf("BaseHeadsUpManager", "#updateEntry called with null mEntry; returning early");
            return;
        }
        LogBuffer logBuffer = headsUpEntry.this$0.mLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(15), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(notificationEntry);
        logMessageImpl.bool1 = z;
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
        ((SystemClockImpl) headsUpEntry.this$0.mSystemClock).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z2) {
            if (headsUpEntry.mPinnedStatus.getValue() == PinnedStatus.PinnedByUser) {
                headsUpEntry.mEarliestRemovalTime = ((long) headsUpEntry.this$0.mMinimumDisplayTimeForUserInitiated) + jElapsedRealtime;
            } else {
                headsUpEntry.mEarliestRemovalTime = ((long) headsUpEntry.this$0.mMinimumDisplayTimeDefault) + jElapsedRealtime;
            }
        }
        if (z) {
            headsUpEntry.mPostTime = Math.max(headsUpEntry.mPostTime, jElapsedRealtime);
        }
    }
}
