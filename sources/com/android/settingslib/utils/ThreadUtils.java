package com.android.settingslib.utils;

import android.os.Handler;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ThreadUtils {
    public static volatile MoreExecutors.ListeningDecorator sListeningService;
    public static volatile Thread sMainThread;
    public static volatile Handler sMainThreadHandler;

    public static synchronized MoreExecutors.ListeningDecorator getBackgroundExecutor() {
        try {
            if (sListeningService == null) {
                sListeningService = MoreExecutors.listeningDecorator(Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors()));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sListeningService;
    }

    public static ListenableFuture postOnBackgroundThread(Runnable runnable) {
        return getBackgroundExecutor().submit(runnable);
    }
}
