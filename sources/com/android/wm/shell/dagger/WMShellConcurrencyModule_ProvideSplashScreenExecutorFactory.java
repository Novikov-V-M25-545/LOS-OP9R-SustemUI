package com.android.wm.shell.dagger;

import android.os.HandlerThread;
import com.android.wm.shell.common.HandlerExecutor;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellConcurrencyModule_ProvideSplashScreenExecutorFactory implements Provider {
    public static HandlerExecutor provideSplashScreenExecutor() {
        HandlerThread handlerThread = new HandlerThread("wmshell.splashscreen", -10);
        handlerThread.start();
        return new HandlerExecutor(handlerThread.getThreadHandler(), 0);
    }
}
