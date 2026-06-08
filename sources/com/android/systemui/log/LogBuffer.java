package com.android.systemui.log;

import com.android.systemui.common.buffer.RingBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.MessageBuffer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBuffer implements MessageBuffer {
    public RingBuffer buffer;
    public boolean frozen;
    public LogcatEchoTracker logcatEchoTracker;
    public int maxSize;
    public String name;
    public boolean systrace;
    public String systraceTrackName;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.VERBOSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LogLevel.WTF.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public final synchronized void commit(LogMessage logMessage) {
        if (!this.frozen && this.maxSize > 0) {
            echoToDesiredEndpoints(logMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void echoToDesiredEndpoints(com.android.systemui.log.core.LogMessage r8) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.log.LogBuffer.echoToDesiredEndpoints(com.android.systemui.log.core.LogMessage):void");
    }

    public final synchronized void freeze() {
        if (!this.frozen) {
            LogMessage logMessageObtain = obtain("LogBuffer", LogLevel.DEBUG, new LogBuffer$$ExternalSyntheticLambda0(2), null);
            ((LogMessageImpl) logMessageObtain).str1 = this.name;
            commit(logMessageObtain);
            this.frozen = true;
        }
    }

    public final void log(String str, LogLevel logLevel, String str2, Throwable th) {
        LogMessage logMessageObtain = obtain(str, logLevel, new LogBuffer$$ExternalSyntheticLambda0(0), th);
        ((LogMessageImpl) logMessageObtain).str1 = str2;
        commit(logMessageObtain);
    }

    @Override // com.android.systemui.log.core.MessageBuffer
    public final synchronized LogMessage obtain(String str, LogLevel logLevel, Function1 function1, Throwable th) {
        if (!(!this.frozen && this.maxSize > 0)) {
            return LogBufferKt.FROZEN_MESSAGE;
        }
        LogMessageImpl logMessageImpl = (LogMessageImpl) this.buffer.advance();
        logMessageImpl.reset(str, logLevel, System.currentTimeMillis(), function1, th);
        return logMessageImpl;
    }

    public final synchronized void unfreeze() {
        if (this.frozen) {
            this.frozen = false;
            LogMessage logMessageObtain = obtain("LogBuffer", LogLevel.DEBUG, new LogBuffer$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = this.name;
            commit(logMessageObtain);
        }
    }
}
