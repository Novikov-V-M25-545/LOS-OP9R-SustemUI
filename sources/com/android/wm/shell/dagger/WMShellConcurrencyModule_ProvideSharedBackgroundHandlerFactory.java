package com.android.wm.shell.dagger;

import android.os.Handler;
import android.os.HandlerThread;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellConcurrencyModule_ProvideSharedBackgroundHandlerFactory implements Provider {
    public static Handler provideSharedBackgroundHandler() {
        HandlerThread handlerThread = new HandlerThread("wmshell.background", 10);
        handlerThread.start();
        Handler threadHandler = handlerThread.getThreadHandler();
        threadHandler.getClass();
        return threadHandler;
    }
}
