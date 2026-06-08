package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.GraphKt;
import com.android.systemui.kairos.internal.InputNode;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoalescingMutableEvents$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CoalescingMutableEvents f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CoalescingMutableEvents coalescingMutableEvents = this.f$0;
        EvalScope evalScope = (EvalScope) obj;
        AtomicReference atomicReference = coalescingMutableEvents.storage;
        Boolean bool = Boolean.FALSE;
        CoalescingMutableEvents$$ExternalSyntheticLambda1 coalescingMutableEvents$$ExternalSyntheticLambda1 = new CoalescingMutableEvents$$ExternalSyntheticLambda1(1);
        coalescingMutableEvents$$ExternalSyntheticLambda1.f$0 = coalescingMutableEvents;
        VarHandle.storeStoreFence();
        Lazy lazy = (Lazy) ((Pair) atomicReference.getAndSet(new Pair(bool, LazyKt__LazyJVMKt.lazy(coalescingMutableEvents$$ExternalSyntheticLambda1)))).component2();
        InputNode inputNode = coalescingMutableEvents.impl;
        inputNode.transactionCache.put(evalScope, lazy.getValue());
        if (!GraphKt.scheduleAll(inputNode.downstreamSet, evalScope)) {
            evalScope.scheduleDeactivation(inputNode);
        }
        return Unit.INSTANCE;
    }
}
