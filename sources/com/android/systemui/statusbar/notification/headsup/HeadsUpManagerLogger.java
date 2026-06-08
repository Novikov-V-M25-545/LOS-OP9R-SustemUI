package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.headsup.RemainingDuration;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpManagerLogger {
    public LogBuffer buffer;

    public final void logAvalancheDelete(String str, String str2, String str3, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str3;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void logAvalancheDuration(String str, RemainingDuration remainingDuration, String str2, String str3) {
        int i;
        if (remainingDuration instanceof RemainingDuration.UpdatedDuration) {
            i = ((RemainingDuration.UpdatedDuration) remainingDuration).duration;
        } else {
            if (!(remainingDuration instanceof RemainingDuration.HideImmediately)) {
                throw new NoWhenBranchMatchedException();
            }
            i = 0;
        }
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(17), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.int1 = i;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str3;
        logBuffer.commit(logMessageObtain);
    }

    public final void logAvalancheStage(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(11), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logBuffer.commit(logMessageObtain);
    }

    public final void logAvalancheUpdate(String str, String str2, String str3, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("HeadsUpManager", LogLevel.INFO, new HeadsUpManagerLogger$$ExternalSyntheticLambda0(13), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str3;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }
}
