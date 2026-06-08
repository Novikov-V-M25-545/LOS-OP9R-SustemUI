package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.GraphKt;
import com.android.systemui.kairos.internal.InputNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MutableEvents$emit$2$newEmit$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableEvents f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableEvents mutableEvents = this.f$0;
        Object obj2 = this.f$1;
        EvalScope evalScope = (EvalScope) obj;
        InputNode inputNode = mutableEvents.impl;
        inputNode.transactionCache.put(evalScope, obj2);
        if (!GraphKt.scheduleAll(inputNode.downstreamSet, evalScope)) {
            evalScope.scheduleDeactivation(inputNode);
        }
        return Unit.INSTANCE;
    }
}
