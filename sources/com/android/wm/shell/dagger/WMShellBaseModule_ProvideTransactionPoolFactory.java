package com.android.wm.shell.dagger;

import android.util.Pools;
import com.android.wm.shell.shared.TransactionPool;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideTransactionPoolFactory implements Provider {
    public static TransactionPool provideTransactionPool() {
        TransactionPool transactionPool = new TransactionPool();
        transactionPool.mTransactionPool = new Pools.SynchronizedPool(4);
        VarHandle.storeStoreFence();
        return transactionPool;
    }
}
