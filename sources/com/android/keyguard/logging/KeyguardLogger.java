package com.android.keyguard.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardLogger {
    public LogBuffer buffer;

    public final void log(String str, LogLevel logLevel, String str2, Object obj) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, new KeyguardLogger$$ExternalSyntheticLambda2(8), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str2;
        logMessageImpl.str2 = obj.toString();
        logBuffer.commit(logMessageObtain);
    }

    public final void logBiometricMessage(String str, Integer num, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("KeyguardLog", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(1), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = String.valueOf(num);
        logMessageImpl.str3 = str2;
        logBuffer.commit(logMessageObtain);
    }

    public final void showingUnlockRippleAt(int i, String str, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("AuthRippleController", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.int1 = i;
        logMessageImpl.int2 = i2;
        logMessageImpl.str1 = str;
        logBuffer.commit(logMessageObtain);
    }
}
