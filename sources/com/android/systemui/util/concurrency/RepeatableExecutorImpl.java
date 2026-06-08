package com.android.systemui.util.concurrency;

import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel$onDestroy$1;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RepeatableExecutorImpl implements Executor {
    public DelayableExecutor mExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExecutionToken implements Runnable {
        public ExecutorImpl.ExecutionToken mCancel;
        public SeekBarViewModel$onDestroy$1 mCommand;
        public long mDelay;
        public Object mLock;
        public TimeUnit mUnit;
        public /* synthetic */ RepeatableExecutorImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.mCommand.run();
            synchronized (this.mLock) {
                try {
                    if (this.mCancel != null) {
                        this.mCancel = ((ExecutorImpl) this.this$0.mExecutor).executeDelayed(this, this.mDelay, this.mUnit);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((ExecutorImpl) this.mExecutor).execute(runnable);
    }
}
