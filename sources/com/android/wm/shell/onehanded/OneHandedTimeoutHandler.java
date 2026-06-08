package com.android.wm.shell.onehanded;

import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedTimeoutHandler {
    public List mListeners;
    public ShellExecutor mMainExecutor;
    public int mTimeout;
    public long mTimeoutMs;
    public OneHandedTimeoutHandler$$ExternalSyntheticLambda0 mTimeoutRunnable;

    public boolean hasScheduledTimeout() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        return ((HandlerExecutor) shellExecutor).mHandler.hasCallbacks(this.mTimeoutRunnable);
    }

    public final void resetTimer() {
        ShellExecutor shellExecutor = this.mMainExecutor;
        OneHandedTimeoutHandler$$ExternalSyntheticLambda0 oneHandedTimeoutHandler$$ExternalSyntheticLambda0 = this.mTimeoutRunnable;
        ((HandlerExecutor) shellExecutor).removeCallbacks(oneHandedTimeoutHandler$$ExternalSyntheticLambda0);
        int i = this.mTimeout;
        if (i == 0 || i == 0) {
            return;
        }
        ((HandlerExecutor) shellExecutor).executeDelayed(oneHandedTimeoutHandler$$ExternalSyntheticLambda0, this.mTimeoutMs);
    }
}
