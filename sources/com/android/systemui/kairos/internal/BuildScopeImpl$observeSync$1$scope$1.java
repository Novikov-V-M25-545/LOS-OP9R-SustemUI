package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.EffectScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.util.NameData;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl$observeSync$1$scope$1 implements TransactionScope, EffectScope {
    public /* synthetic */ EvalScope $$delegate_0;
    public /* synthetic */ EffectScope $$delegate_1;

    @Override // com.android.systemui.kairos.EffectScope
    public final Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameData nameData, Function2 function2) {
        return this.$$delegate_1.launch(coroutineContext, coroutineStart, nameData, function2);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(State state) {
        return this.$$delegate_0.sample(state);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(State state) {
        return this.$$delegate_0.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(Transactional transactional) {
        return this.$$delegate_0.sample(transactional);
    }
}
