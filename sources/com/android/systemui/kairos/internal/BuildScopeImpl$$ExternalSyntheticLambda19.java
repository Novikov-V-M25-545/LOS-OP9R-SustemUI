package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.EffectScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeImpl$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ CoroutineDispatcher f$0;
    public /* synthetic */ Function2 f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CoroutineDispatcher coroutineDispatcher = this.f$0;
        Function2 function2 = this.f$1;
        BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3 = new BuildScopeImpl$$ExternalSyntheticLambda3(1);
        buildScopeImpl$$ExternalSyntheticLambda3.f$0 = function2;
        buildScopeImpl$$ExternalSyntheticLambda3.f$1 = (EffectScope) obj2;
        buildScopeImpl$$ExternalSyntheticLambda3.f$2 = obj3;
        VarHandle.storeStoreFence();
        ((EvalScope) obj).scheduleDispatchedOutput(coroutineDispatcher, buildScopeImpl$$ExternalSyntheticLambda3);
        return Unit.INSTANCE;
    }
}
