package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.notification.NotificationUtils;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackStateLogger {
    public LogBuffer buffer;
    public LogBuffer notificationRenderBuffer;

    public final void animationEnd(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("StackScroll", LogLevel.INFO, new StackStateLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.str2 = str2;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void animationStart(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.notificationRenderBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("StackScroll", LogLevel.INFO, new StackStateLogger$$ExternalSyntheticLambda0(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = NotificationUtils.logKey(str);
        logMessageImpl.str2 = str2;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }
}
