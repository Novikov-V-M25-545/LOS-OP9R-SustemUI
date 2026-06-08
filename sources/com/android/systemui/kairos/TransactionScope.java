package com.android.systemui.kairos;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface TransactionScope extends KairosScope {
    DeferredValue deferredTransactionScope(Function1 function1);

    Events getNow();

    Object sample(State state);

    Object sample(Transactional transactional);

    DeferredValue sampleDeferred(State state);
}
