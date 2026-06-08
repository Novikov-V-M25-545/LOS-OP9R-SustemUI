package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.TransactionStore;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransactionCache {
    public long epoch = Long.MIN_VALUE;
    public TransactionStore.Key key;

    public final Object getCurrentValue(EvalScope evalScope) {
        if (this.epoch == evalScope.getEpoch()) {
            TransactionStore transactionStore = evalScope.getTransactionStore();
            TransactionStore.Key key = this.key;
            key.getClass();
            return transactionStore.m2298get66F5WcU(key.index);
        }
        throw new IllegalStateException(("no value for " + this.key + " in this transaction").toString());
    }

    public final Object getOrPut(EvalScope evalScope, Function0 function0) {
        if (this.epoch >= evalScope.getEpoch()) {
            TransactionStore transactionStore = evalScope.getTransactionStore();
            TransactionStore.Key key = this.key;
            key.getClass();
            return transactionStore.m2298get66F5WcU(key.index);
        }
        this.epoch = evalScope.getEpoch();
        Object objInvoke = function0.invoke();
        TransactionStore transactionStore2 = evalScope.getTransactionStore();
        int size = transactionStore2.storage.size();
        transactionStore2.storage.add(objInvoke);
        TransactionStore.Key key2 = new TransactionStore.Key();
        key2.index = size;
        VarHandle.storeStoreFence();
        this.key = key2;
        return objInvoke;
    }

    public final void put(EvalScope evalScope, Object obj) {
        this.epoch = evalScope.getEpoch();
        TransactionStore transactionStore = evalScope.getTransactionStore();
        int size = transactionStore.storage.size();
        transactionStore.storage.add(obj);
        TransactionStore.Key key = new TransactionStore.Key();
        key.index = size;
        VarHandle.storeStoreFence();
        this.key = key;
    }
}
