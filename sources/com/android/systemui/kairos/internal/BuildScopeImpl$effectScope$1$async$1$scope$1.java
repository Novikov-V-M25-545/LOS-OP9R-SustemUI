package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.KairosScope;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$effectScope$1$async$1$scope$1 implements CoroutineScope, KairosScope {
    public /* synthetic */ CoroutineScope $$delegate_0;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
