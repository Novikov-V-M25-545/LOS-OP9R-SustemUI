package com.android.wm.shell.common;

import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShellExecutor extends Executor {
    default void executeBlocking(Runnable runnable) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ShellExecutor$$ExternalSyntheticLambda0 shellExecutor$$ExternalSyntheticLambda0 = new ShellExecutor$$ExternalSyntheticLambda0();
        shellExecutor$$ExternalSyntheticLambda0.f$0 = runnable;
        shellExecutor$$ExternalSyntheticLambda0.f$1 = countDownLatch;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) this).execute(shellExecutor$$ExternalSyntheticLambda0);
        countDownLatch.await(2, timeUnit);
    }
}
