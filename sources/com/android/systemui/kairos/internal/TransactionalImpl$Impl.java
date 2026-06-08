package com.android.systemui.kairos.internal;

import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.TransactionalKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.util.HashStringKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TransactionalImpl$Impl {
    public TransactionalKt$$ExternalSyntheticLambda0 block;
    public TransactionCache cache;

    public final String toString() {
        return AbstractResolvableFuture$$ExternalSyntheticOutline0.m(Reflection.getOrCreateKotlinClass(TransactionalImpl$Impl.class).getSimpleName(), "@", HashStringKt.getHashString(this));
    }
}
