package com.android.keyguard.logging;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrimLogger {
    public static final String TAG;
    public LogBuffer buffer;

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(ScrimLogger.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
    }

    public final void d(String str, String str2, Object obj) {
        String strM = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(str, "::", TAG);
        LogLevel logLevel = LogLevel.DEBUG;
        LogBuffer logBuffer = this.buffer;
        LogMessage logMessageObtain = logBuffer.obtain(strM, logLevel, new ScrimLogger$$ExternalSyntheticLambda0(), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str2;
        logMessageImpl.str2 = obj.toString();
        logBuffer.commit(logMessageObtain);
    }
}
