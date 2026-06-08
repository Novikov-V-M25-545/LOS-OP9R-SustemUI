package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CachedNode implements PullNode {
    public NameData nameData;
    public TransactionCache transactionCache;
    public PullNode upstream;

    @Override // com.android.systemui.kairos.internal.PullNode
    public final Object getPushEvent(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        CachedNode$getPushEvent$2$deferred$2$1 cachedNode$getPushEvent$2$deferred$2$1 = new CachedNode$getPushEvent$2$deferred$2$1(0);
        cachedNode$getPushEvent$2$deferred$2$1.$evalScope = evalScope;
        cachedNode$getPushEvent$2$deferred$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        return ((Lazy) transactionCache.getOrPut(evalScope, cachedNode$getPushEvent$2$deferred$2$1)).getValue();
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
