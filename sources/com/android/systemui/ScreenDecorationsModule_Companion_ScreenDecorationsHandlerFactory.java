package com.android.systemui;

import android.os.Handler;
import android.os.HandlerThread;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ScreenDecorationsModule_Companion_ScreenDecorationsHandlerFactory implements Provider {
    public static Handler screenDecorationsHandler(ThreadFactoryImpl threadFactoryImpl) {
        HandlerThread handlerThread = new HandlerThread("ScreenDecorations");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }
}
