package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PullNodesKt {
    public static final PullNodesKt$special$$inlined$EventsImplCheap$1 neverImpl = new PullNodesKt$special$$inlined$EventsImplCheap$1();

    public static final PullNodesKt$cached$$inlined$EventsImplCheap$1 cached(EventsImpl eventsImpl, NameData nameData) {
        TransactionCache transactionCache = new TransactionCache();
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1();
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$this_cached$inlined = eventsImpl;
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$nameData$inlined = nameData;
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$key$inlined = transactionCache;
        VarHandle.storeStoreFence();
        return pullNodesKt$cached$$inlined$EventsImplCheap$1;
    }
}
