package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LogBuffer$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LogLevel logLevel = LogLevel.DEBUG;
        LogMessageImpl logMessageImpl = new LogMessageImpl();
        logMessageImpl.level = logLevel;
        logMessageImpl.tag = "UnknownTag";
        logMessageImpl.timestamp = 0L;
        logMessageImpl.messagePrinter = LogMessageImplKt.DEFAULT_PRINTER;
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
        return logMessageImpl;
    }
}
