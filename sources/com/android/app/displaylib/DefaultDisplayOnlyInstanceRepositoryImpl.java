package com.android.app.displaylib;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultDisplayOnlyInstanceRepositoryImpl implements PerDisplayRepository {
    public final String debugName;
    public final PerDisplayInstanceProvider instanceProvider;
    public final Lazy lazyDefaultDisplayInstanceDelegate;

    public DefaultDisplayOnlyInstanceRepositoryImpl(String str, PerDisplayInstanceProvider perDisplayInstanceProvider) {
        this.debugName = str;
        this.instanceProvider = perDisplayInstanceProvider;
        DefaultDisplayOnlyInstanceRepositoryImpl$$ExternalSyntheticLambda0 defaultDisplayOnlyInstanceRepositoryImpl$$ExternalSyntheticLambda0 = new DefaultDisplayOnlyInstanceRepositoryImpl$$ExternalSyntheticLambda0();
        defaultDisplayOnlyInstanceRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lazyDefaultDisplayInstanceDelegate = LazyKt__LazyJVMKt.lazy(defaultDisplayOnlyInstanceRepositoryImpl$$ExternalSyntheticLambda0);
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public final Object get(int i) {
        return this.lazyDefaultDisplayInstanceDelegate.getValue();
    }

    @Override // com.android.app.displaylib.PerDisplayRepository
    public final String getDebugName() {
        return this.debugName;
    }
}
