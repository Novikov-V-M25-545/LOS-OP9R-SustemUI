package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualInterruptionDecisionLogger {
    public LogBuffer buffer;

    public final void logFullScreenIntentDecision(NotificationEntry notificationEntry, VisualInterruptionDecisionProvider.FullScreenIntentDecision fullScreenIntentDecision, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", z ? LogLevel.WARNING : LogLevel.DEBUG, new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(4), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.bool1 = fullScreenIntentDecision.getShouldInterrupt();
        logMessageImpl.bool2 = fullScreenIntentDecision.getWouldInterruptWithoutDnd();
        logMessageImpl.str1 = fullScreenIntentDecision.getLogReason();
        logMessageImpl.str2 = NotificationUtils.logKey(notificationEntry);
        logBuffer.commit(logMessageObtain);
    }
}
