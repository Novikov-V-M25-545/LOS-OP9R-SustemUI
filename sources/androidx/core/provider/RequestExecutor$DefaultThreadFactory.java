package androidx.core.provider;

import android.os.Process;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RequestExecutor$DefaultThreadFactory implements ThreadFactory {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProcessPriorityThread extends Thread {
        public int mPriority;

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(this.mPriority);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        ProcessPriorityThread processPriorityThread = new ProcessPriorityThread(runnable, "fonts-androidx");
        processPriorityThread.mPriority = 10;
        VarHandle.storeStoreFence();
        return processPriorityThread;
    }
}
