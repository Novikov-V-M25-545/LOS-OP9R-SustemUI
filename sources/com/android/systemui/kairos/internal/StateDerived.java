package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StateDerived extends CachedStateStore {
    public long invalidatedEpoch = Long.MIN_VALUE;
    public long validatedEpoch = Long.MIN_VALUE;
    public Object cache = EmptyCache.INSTANCE;
    public final TransactionCache transactionCache = new TransactionCache();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EmptyCache {
        public static final EmptyCache INSTANCE = new EmptyCache();

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof EmptyCache);
        }

        public final int hashCode() {
            return 2079003090;
        }

        public final String toString() {
            return "EmptyCache";
        }
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public final Pair getCurrentWithEpoch(EvalScope evalScope) {
        StateDerived$$ExternalSyntheticLambda0 stateDerived$$ExternalSyntheticLambda0 = new StateDerived$$ExternalSyntheticLambda0(0);
        stateDerived$$ExternalSyntheticLambda0.f$0 = evalScope;
        stateDerived$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return (Pair) ((Lazy) this.transactionCache.getOrPut(evalScope, stateDerived$$ExternalSyntheticLambda0)).getValue();
    }

    public abstract Pair recalc(EvalScope evalScope);

    @Override // com.android.systemui.kairos.internal.CachedStateStore
    public final void setCacheFromPush(long j, Object obj) {
        this.cache = obj;
        long j2 = j + 1;
        this.validatedEpoch = j2;
        this.invalidatedEpoch = j2;
    }
}
