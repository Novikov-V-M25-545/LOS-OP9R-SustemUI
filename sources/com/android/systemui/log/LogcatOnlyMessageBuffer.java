package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.MessageBuffer;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogcatOnlyMessageBuffer implements MessageBuffer {
    public final ArrayDeque messages = new ArrayDeque(4);
    public final LogLevel targetLogLevel;

    public LogcatOnlyMessageBuffer(LogLevel logLevel) {
        this.targetLogLevel = logLevel;
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public final void commit(LogMessage logMessage) {
        if (logMessage.getLevel().compareTo(this.targetLogLevel) >= 0) {
            logMessage.getLevel().getLogcatFunc().invoke(logMessage.getTag(), (String) logMessage.getMessagePrinter().invoke(logMessage), logMessage.getException());
        }
        if (logMessage instanceof LogMessageImpl) {
            ((LogMessageImpl) logMessage).reset("UnknownTag", LogLevel.DEBUG, 0L, LogMessageImplKt.DEFAULT_PRINTER, null);
            synchronized (this.messages) {
                ArrayDeque arrayDeque = this.messages;
                if (arrayDeque.size < 4) {
                    arrayDeque.addLast(logMessage);
                }
            }
        }
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public final LogMessage obtain(String str, LogLevel logLevel, Function1 function1, Throwable th) {
        LogMessageImpl logMessageImpl;
        synchronized (this.messages) {
            ArrayDeque arrayDeque = this.messages;
            logMessageImpl = (LogMessageImpl) (arrayDeque.isEmpty() ? null : arrayDeque.removeFirst());
        }
        if (logMessageImpl == null) {
            LogLevel logLevel2 = LogLevel.DEBUG;
            LogMessageImplKt$$ExternalSyntheticLambda0 logMessageImplKt$$ExternalSyntheticLambda0 = LogMessageImplKt.DEFAULT_PRINTER;
            logMessageImpl = new LogMessageImpl();
            logMessageImpl.level = logLevel2;
            logMessageImpl.tag = "UnknownTag";
            logMessageImpl.timestamp = 0L;
            logMessageImpl.messagePrinter = logMessageImplKt$$ExternalSyntheticLambda0;
            logMessageImpl.exception = null;
            logMessageImpl.str1 = null;
            logMessageImpl.str2 = null;
            logMessageImpl.str3 = null;
            logMessageImpl.int1 = 0;
            logMessageImpl.int2 = 0;
            logMessageImpl.long1 = 0L;
            logMessageImpl.long2 = 0L;
            logMessageImpl.double1 = 0.0d;
            logMessageImpl.bool1 = false;
            logMessageImpl.bool2 = false;
            logMessageImpl.bool3 = false;
            logMessageImpl.bool4 = false;
            logMessageImpl.bool5 = false;
        }
        LogMessageImpl logMessageImpl2 = logMessageImpl;
        logMessageImpl2.reset(str, logLevel, System.currentTimeMillis(), function1, th);
        return logMessageImpl2;
    }
}
