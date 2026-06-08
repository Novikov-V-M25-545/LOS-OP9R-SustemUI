package com.android.wm.shell.dagger;

import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.SyncTransactionQueue$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.TransactionPool;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideSyncTransactionQueueFactory implements Provider {
    public static SyncTransactionQueue provideSyncTransactionQueue(TransactionPool transactionPool, ShellExecutor shellExecutor) {
        SyncTransactionQueue syncTransactionQueue = new SyncTransactionQueue();
        syncTransactionQueue.mQueue = new ArrayList();
        syncTransactionQueue.mInFlight = null;
        syncTransactionQueue.mRunnables = new ArrayList();
        SyncTransactionQueue$$ExternalSyntheticLambda0 syncTransactionQueue$$ExternalSyntheticLambda0 = new SyncTransactionQueue$$ExternalSyntheticLambda0();
        syncTransactionQueue$$ExternalSyntheticLambda0.f$0 = syncTransactionQueue;
        VarHandle.storeStoreFence();
        syncTransactionQueue.mOnReplyTimeout = syncTransactionQueue$$ExternalSyntheticLambda0;
        syncTransactionQueue.mTransactionPool = transactionPool;
        syncTransactionQueue.mMainExecutor = shellExecutor;
        VarHandle.storeStoreFence();
        return syncTransactionQueue;
    }
}
