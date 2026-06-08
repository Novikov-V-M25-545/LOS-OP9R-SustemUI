package com.android.systemui.util.concurrency;

import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RepeatableExecutorImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ RepeatableExecutorImpl.ExecutionToken f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RepeatableExecutorImpl.ExecutionToken executionToken = this.f$0;
        synchronized (executionToken.mLock) {
            try {
                ExecutorImpl.ExecutionToken executionToken2 = executionToken.mCancel;
                if (executionToken2 != null) {
                    executionToken2.run();
                    executionToken.mCancel = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
