package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BuildScopeImplKt {
    public static final BuildScopeImpl access$reenterBuildScope(EvalScope evalScope, BuildScopeImpl buildScopeImpl, CoroutineScope coroutineScope) {
        NameData nameData = buildScopeImpl.nameData;
        long j = buildScopeImpl.createdEpoch;
        StateScopeImpl stateScopeImpl = buildScopeImpl.stateScope;
        return new BuildScopeImpl(nameData, j, new StateScopeImpl(stateScopeImpl.nameData, stateScopeImpl.createdEpoch, evalScope, stateScopeImpl.deathSignalLazy), coroutineScope);
    }
}
