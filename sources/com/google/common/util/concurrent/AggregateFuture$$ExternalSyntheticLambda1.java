package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AggregateFuture$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ CollectionFuture$ListFuture f$0;
    public /* synthetic */ ImmutableCollection f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.decrementCountAndMaybeComplete(this.f$1);
    }
}
