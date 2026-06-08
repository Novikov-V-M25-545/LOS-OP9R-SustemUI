package com.android.systemui.util.kotlin;

import java.lang.invoke.VarHandle;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BooleanFlowOperators {
    public static final Flow allOf(Flow... flowArr) {
        Flow[] flowArr2 = (Flow[]) CollectionsKt.toList(ArraysKt.asIterable(flowArr)).toArray(new Flow[0]);
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(1);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flowArr2;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(booleanFlowOperators$not$$inlined$map$1);
    }

    public static final Flow any(Iterable iterable) {
        Flow[] flowArr = (Flow[]) CollectionsKt.toList(iterable).toArray(new Flow[0]);
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(2);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flowArr;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(booleanFlowOperators$not$$inlined$map$1);
    }

    public static final BooleanFlowOperators$not$$inlined$map$1 not(Flow flow) {
        BooleanFlowOperators$not$$inlined$map$1 booleanFlowOperators$not$$inlined$map$1 = new BooleanFlowOperators$not$$inlined$map$1(0);
        booleanFlowOperators$not$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        return booleanFlowOperators$not$$inlined$map$1;
    }
}
