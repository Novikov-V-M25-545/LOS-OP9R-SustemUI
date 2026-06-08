package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface DelayableExecutor extends Executor {
    default ExecutorImpl.ExecutionToken executeDelayed(Runnable runnable, long j) {
        return ((ExecutorImpl) this).executeDelayed(runnable, j, TimeUnit.MILLISECONDS);
    }
}
