package com.android.systemui.kairos.internal;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.TransactionStore;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.InitializedLazyImpl;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateSource extends CachedStateStore {
    public Lazy _current;
    public final NameData nameData;
    public final TransactionCache transactionCache;
    public NodeConnection upstreamConnection;
    public long writeEpoch;

    public StateSource(Lazy lazy, NameData nameData) {
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.transactionCache = new TransactionCache();
        this._current = lazy;
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public final Pair getCurrentWithEpoch(EvalScope evalScope) {
        Object objM2298get66F5WcU;
        TransactionCache transactionCache = this.transactionCache;
        if (transactionCache.epoch < evalScope.getEpoch()) {
            transactionCache.epoch = evalScope.getEpoch();
            objM2298get66F5WcU = new Pair(this._current.getValue(), Long.valueOf(this.writeEpoch));
            TransactionStore transactionStore = evalScope.getTransactionStore();
            int size = transactionStore.storage.size();
            transactionStore.storage.add(objM2298get66F5WcU);
            TransactionStore.Key key = new TransactionStore.Key();
            key.index = size;
            VarHandle.storeStoreFence();
            transactionCache.key = key;
        } else {
            TransactionStore transactionStore2 = evalScope.getTransactionStore();
            TransactionStore.Key key2 = transactionCache.key;
            key2.getClass();
            objM2298get66F5WcU = transactionStore2.m2298get66F5WcU(key2.index);
        }
        return (Pair) objM2298get66F5WcU;
    }

    @Override // com.android.systemui.kairos.internal.CachedStateStore
    public final void setCacheFromPush(long j, Object obj) {
        this._current = new InitializedLazyImpl(obj);
        this.writeEpoch = j + 1;
    }

    public final String toString() {
        Lazy lazy = this._current;
        long j = this.writeEpoch;
        StringBuilder sb = new StringBuilder("StateImpl(nameTag=");
        sb.append(this.nameData);
        sb.append(", current=");
        sb.append(lazy);
        sb.append(", writeEpoch=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
    }
}
