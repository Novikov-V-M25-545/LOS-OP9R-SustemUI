package com.android.systemui.statusbar.notification;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputControllerLogger {
    public final LogBuffer logBuffer;

    public RemoteInputControllerLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logRemoteInputApplySkipped(String str, String str2, String str3) {
        LogLevel logLevel = LogLevel.DEBUG;
        RemoteInputControllerLogger$$ExternalSyntheticLambda0 remoteInputControllerLogger$$ExternalSyntheticLambda0 = new RemoteInputControllerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("RemoteInputControllerLog", logLevel, remoteInputControllerLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str3;
        logBuffer.commit(logMessageObtain);
    }

    public final void logRemoveRemoteInput(String str, boolean z, boolean z2, boolean z3, boolean z4, String str2, String str3) {
        LogLevel logLevel = LogLevel.DEBUG;
        RemoteInputControllerLogger$$ExternalSyntheticLambda0 remoteInputControllerLogger$$ExternalSyntheticLambda0 = new RemoteInputControllerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("RemoteInputControllerLog", logLevel, remoteInputControllerLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logMessageImpl.str3 = str3;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logMessageImpl.bool3 = z3;
        logMessageImpl.bool4 = z4;
        logBuffer.commit(logMessageObtain);
    }
}
