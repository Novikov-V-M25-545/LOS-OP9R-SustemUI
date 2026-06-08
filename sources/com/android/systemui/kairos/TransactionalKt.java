package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.TransactionCache;
import com.android.systemui.kairos.internal.TransactionalImpl$Impl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TransactionalKt {
    public static final Transactional transactionally(Function1 function1) {
        TransactionalKt$$ExternalSyntheticLambda0 transactionalKt$$ExternalSyntheticLambda0 = new TransactionalKt$$ExternalSyntheticLambda0();
        transactionalKt$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        TransactionalImpl$Impl transactionalImpl$Impl = new TransactionalImpl$Impl();
        transactionalImpl$Impl.block = transactionalKt$$ExternalSyntheticLambda0;
        transactionalImpl$Impl.cache = new TransactionCache();
        VarHandle.storeStoreFence();
        StateInit stateInitStateOf = StateKt.stateOf(transactionalImpl$Impl);
        Transactional transactional = new Transactional();
        transactional.impl = stateInitStateOf;
        VarHandle.storeStoreFence();
        return transactional;
    }
}
