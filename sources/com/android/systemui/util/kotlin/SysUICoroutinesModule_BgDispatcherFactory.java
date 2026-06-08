package com.android.systemui.util.kotlin;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlinx.coroutines.ExecutorCoroutineDispatcherImpl;
import kotlinx.coroutines.ThreadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUICoroutinesModule_BgDispatcherFactory implements Provider {
    public static ExecutorCoroutineDispatcherImpl bgDispatcher(SysUICoroutinesModule sysUICoroutinesModule) {
        sysUICoroutinesModule.getClass();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors < 1) {
            throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(iAvailableProcessors, "Expected at least one thread, but ", " specified").toString());
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        ThreadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1 threadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1 = new ThreadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1();
        threadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1.$nThreads = iAvailableProcessors;
        threadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1.$threadNo = atomicInteger;
        VarHandle.storeStoreFence();
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(iAvailableProcessors, threadPoolDispatcherKt__ThreadPoolDispatcherKt$newFixedThreadPoolContext$executor$1);
        scheduledExecutorServiceNewScheduledThreadPool.getClass();
        return new ExecutorCoroutineDispatcherImpl(scheduledExecutorServiceNewScheduledThreadPool);
    }
}
