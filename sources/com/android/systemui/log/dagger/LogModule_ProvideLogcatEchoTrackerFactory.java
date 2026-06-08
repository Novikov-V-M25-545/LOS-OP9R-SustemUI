package com.android.systemui.log.dagger;

import android.os.Build;
import com.android.systemui.log.LogcatEchoTracker;
import com.android.systemui.log.echo.LogcatEchoTrackerDebug;
import com.android.systemui.log.echo.LogcatEchoTrackerProd;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LogModule_ProvideLogcatEchoTrackerFactory implements Provider {
    public static LogcatEchoTracker provideLogcatEchoTracker(Lazy lazy) {
        if (!Build.isDebuggable()) {
            return new LogcatEchoTrackerProd();
        }
        LogcatEchoTrackerDebug logcatEchoTrackerDebug = (LogcatEchoTrackerDebug) lazy.get();
        logcatEchoTrackerDebug.start();
        return logcatEchoTrackerDebug;
    }
}
