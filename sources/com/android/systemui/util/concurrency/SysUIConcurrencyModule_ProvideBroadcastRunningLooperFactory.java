package com.android.systemui.util.concurrency;

import android.os.HandlerThread;
import android.os.Looper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUIConcurrencyModule_ProvideBroadcastRunningLooperFactory implements Provider {
    public static Looper provideBroadcastRunningLooper() {
        HandlerThread handlerThread = new HandlerThread("BroadcastRunning", 10);
        handlerThread.start();
        handlerThread.getLooper().setSlowLogThresholdMs(1000L, 1000L);
        Looper looper = handlerThread.getLooper();
        looper.getClass();
        return looper;
    }
}
