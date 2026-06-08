package com.android.systemui.utils.coroutines.flow;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class LatestConflatedKt {
    public static final Flow flatMapLatestConflated(Flow flow, Function2 function2) {
        return FlowKt.buffer$default(FlowKt.transformLatest(flow, new LatestConflatedKt$flatMapLatestConflated$$inlined$flatMapLatest$1(null, function2)), -1, 2);
    }

    public static final Flow mapLatestConflated(Flow flow, Function2 function2) {
        return FlowKt.buffer$default(FlowKt.mapLatest(flow, function2), -1, 2);
    }
}
