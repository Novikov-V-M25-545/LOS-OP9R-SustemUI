package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.android.wm.shell.R;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellConcurrencyModule_ProvideShellMainHandlerFactory implements Provider {
    public static Handler provideShellMainHandler(Context context, HandlerThread handlerThread, Handler handler) {
        if (context.getResources().getBoolean(R.bool.config_enableShellMainThread)) {
            if (handlerThread == null) {
                handlerThread = new HandlerThread("wmshell.main", -4);
                handlerThread.start();
            }
            if (Build.IS_DEBUGGABLE) {
                handlerThread.getLooper().setTraceTag(32L);
                handlerThread.getLooper().setSlowLogThresholdMs(30L, 30L);
            }
            handler = Handler.createAsync(handlerThread.getLooper());
        }
        handler.getClass();
        return handler;
    }
}
