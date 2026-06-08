package com.android.systemui.qs.logging;

import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSLogger {
    public /* synthetic */ ConstantStringsLoggerImpl $$delegate_0;
    public LogBuffer buffer;
    public LogBuffer configChangedBuffer;

    public static String toStateString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "wrong state" : "active" : "inactive" : "unavailable";
    }

    public final void d(Object obj, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        QSLogger$$ExternalSyntheticLambda10 qSLogger$$ExternalSyntheticLambda10 = new QSLogger$$ExternalSyntheticLambda10();
        qSLogger$$ExternalSyntheticLambda10.f$0 = str;
        VarHandle.storeStoreFence();
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", logLevel, qSLogger$$ExternalSyntheticLambda10, null);
        ((LogMessageImpl) logMessageObtain).str1 = obj.toString();
        logBuffer.commit(logMessageObtain);
    }

    public final void logAllTilesChangeListening(String str, String str2, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(2), null);
        ((LogMessageImpl) logMessageObtain).bool1 = z;
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = str2;
        logBuffer.commit(logMessageObtain);
    }

    public final void logVisibility(int i) {
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(16), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = "QS fragment";
        logMessageImpl.str2 = i != 0 ? i != 4 ? i != 8 ? "undefined" : "GONE" : "INVISIBLE" : "VISIBLE";
        logBuffer.commit(logMessageObtain);
    }
}
