package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardUpdateMonitorLogger {
    public LogBuffer logBuffer;

    public final void d(String str) {
        this.logBuffer.log("KeyguardUpdateMonitorLog", LogLevel.DEBUG, str, null);
    }

    public final void logException(Exception exc, String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.ERROR;
        KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6 = new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda6();
        keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6.f$0 = str;
        VarHandle.storeStoreFence();
        logBuffer.commit(logBuffer.obtain("KeyguardUpdateMonitorLog", logLevel, keyguardUpdateMonitorLogger$$ExternalSyntheticLambda6, exc));
    }

    public final void logRetryAfterFpErrorWithDelay(int i, String str, int i2) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda3(9), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = i2;
        logMessageImpl.str1 = String.valueOf(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logTrustUsuallyManagedUpdated(int i, String str, boolean z, boolean z2) {
        LogBuffer logBuffer = this.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardUpdateMonitorLog", LogLevel.DEBUG, new KeyguardUpdateMonitorLogger$$ExternalSyntheticLambda1(5), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.bool1 = z;
        logMessageImpl.bool2 = z2;
        logMessageImpl.str1 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void v(String str) {
        this.logBuffer.log("KeyguardUpdateMonitorLog", LogLevel.VERBOSE, str, null);
    }
}
