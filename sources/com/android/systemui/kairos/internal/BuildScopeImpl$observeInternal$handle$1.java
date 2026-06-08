package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$observeInternal$handle$1 implements DisposableHandle {
    public /* synthetic */ AtomicReference $subRef;
    public /* synthetic */ BuildScopeImpl this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        Maybe maybe = (Maybe) this.$subRef.getAndSet(Maybe.Absent.INSTANCE);
        if (maybe != null) {
            BuildScopeImpl buildScopeImpl = this.this$0;
            if (maybe instanceof Maybe.Present) {
                Network network = buildScopeImpl.getNetwork();
                BuildScopeImpl$$ExternalSyntheticLambda11 buildScopeImpl$$ExternalSyntheticLambda11 = new BuildScopeImpl$$ExternalSyntheticLambda11(1);
                buildScopeImpl$$ExternalSyntheticLambda11.f$0 = maybe;
                VarHandle.storeStoreFence();
                network.transaction(buildScopeImpl$$ExternalSyntheticLambda11);
            }
        }
    }
}
