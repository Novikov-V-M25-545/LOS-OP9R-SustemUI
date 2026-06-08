package androidx.room;

import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransactionExecutor implements Executor {
    public Runnable active;
    public Executor executor;
    public Object syncLock;
    public ArrayDeque tasks;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.syncLock) {
            ArrayDeque arrayDeque = this.tasks;
            TransactionExecutor$$ExternalSyntheticLambda0 transactionExecutor$$ExternalSyntheticLambda0 = new TransactionExecutor$$ExternalSyntheticLambda0();
            transactionExecutor$$ExternalSyntheticLambda0.f$0 = runnable;
            transactionExecutor$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            arrayDeque.offer(transactionExecutor$$ExternalSyntheticLambda0);
            if (this.active == null) {
                scheduleNext();
            }
        }
    }

    public final void scheduleNext() {
        synchronized (this.syncLock) {
            Object objPoll = this.tasks.poll();
            Runnable runnable = (Runnable) objPoll;
            this.active = runnable;
            if (objPoll != null) {
                this.executor.execute(runnable);
            }
        }
    }
}
