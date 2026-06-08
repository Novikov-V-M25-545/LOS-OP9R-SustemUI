package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeferScopeImpl implements DeferScope {
    public ArrayDeque deferrals;

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final void deferAction(Function0 function0) {
        this.deferrals.addLast(function0);
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final Lazy deferAsync(Function0 function0) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, function0);
        ArrayDeque arrayDeque = this.deferrals;
        DeferScopeImpl$$ExternalSyntheticLambda0 deferScopeImpl$$ExternalSyntheticLambda0 = new DeferScopeImpl$$ExternalSyntheticLambda0();
        deferScopeImpl$$ExternalSyntheticLambda0.f$0 = lazy;
        VarHandle.storeStoreFence();
        arrayDeque.addLast(deferScopeImpl$$ExternalSyntheticLambda0);
        return lazy;
    }

    public final void drainDeferrals() {
        ArrayDeque arrayDeque = this.deferrals;
        while (!arrayDeque.isEmpty()) {
            ((Function0) arrayDeque.removeFirst()).invoke();
        }
    }
}
