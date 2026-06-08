package com.android.systemui.dump;

import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogBufferFreezer {
    public DumpManager dumpManager;
    public DelayableExecutor executor;
    public long freezeDuration;
    public ExecutorImpl.ExecutionToken pendingToken;
}
