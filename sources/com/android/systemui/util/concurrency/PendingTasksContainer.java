package com.android.systemui.util.concurrency;

import android.os.Trace;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PendingTasksContainer {
    public volatile AtomicReference completionCallback;
    public volatile AtomicInteger pendingTasksCount;

    /* JADX INFO: renamed from: com.android.systemui.util.concurrency.PendingTasksContainer$registerTask$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $name;
        public /* synthetic */ PendingTasksContainer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable;
            Trace.endAsyncSection("PendingTasksContainer#" + this.$name, 0);
            if (this.this$0.pendingTasksCount.decrementAndGet() != 0 || (runnable = (Runnable) this.this$0.completionCallback.getAndSet(null)) == null) {
                return;
            }
            runnable.run();
        }
    }

    public final AnonymousClass1 registerTask(String str) {
        this.pendingTasksCount.incrementAndGet();
        Trace.beginAsyncSection("PendingTasksContainer#".concat(str), 0);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$name = str;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
