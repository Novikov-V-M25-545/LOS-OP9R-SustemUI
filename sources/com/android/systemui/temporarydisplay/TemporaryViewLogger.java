package com.android.systemui.temporarydisplay;

import android.view.View;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TemporaryViewLogger {
    public final LogBuffer buffer;
    public final String tag;

    public TemporaryViewLogger(LogBuffer logBuffer, String str) {
        this.buffer = logBuffer;
        this.tag = str;
    }

    public final void logViewAdditionDelayed(TemporaryViewInfo temporaryViewInfo) {
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(6);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = temporaryViewInfo.getPriority().name();
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewExpiration(TemporaryViewInfo temporaryViewInfo) {
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(5);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = temporaryViewInfo.getPriority().name();
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewRemovalIgnored(String str, String str2) {
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(9);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str2;
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewRemovedFromWindowManager(TemporaryViewInfo temporaryViewInfo, View view, boolean z) {
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(3);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = view.getClass().getName();
        logMessageImpl.int1 = System.identityHashCode(view);
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
    }

    public final void logViewUpdate(TemporaryViewInfo temporaryViewInfo) {
        LogLevel logLevel = LogLevel.DEBUG;
        TemporaryViewLogger$$ExternalSyntheticLambda0 temporaryViewLogger$$ExternalSyntheticLambda0 = new TemporaryViewLogger$$ExternalSyntheticLambda0(8);
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(this.tag, logLevel, temporaryViewLogger$$ExternalSyntheticLambda0, null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = temporaryViewInfo.getId();
        logMessageImpl.str2 = temporaryViewInfo.getWindowTitle();
        logMessageImpl.str3 = temporaryViewInfo.getPriority().name();
        logBuffer.commit(logMessageObtain);
    }
}
