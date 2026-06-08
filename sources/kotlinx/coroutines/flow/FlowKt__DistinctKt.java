package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class FlowKt__DistinctKt {
    public static final FlowKt__DistinctKt$$ExternalSyntheticLambda0 defaultKeySelector = new FlowKt__DistinctKt$$ExternalSyntheticLambda0();
    public static final FlowKt__DistinctKt$$ExternalSyntheticLambda1 defaultAreEquivalent = new FlowKt__DistinctKt$$ExternalSyntheticLambda1();

    public static final DistinctFlowImpl distinctUntilChangedBy$FlowKt__DistinctKt(Flow flow, Function1 function1, Function2 function2) {
        if (flow instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) flow;
            if (distinctFlowImpl.keySelector == function1 && distinctFlowImpl.areEquivalent == function2) {
                return distinctFlowImpl;
            }
        }
        DistinctFlowImpl distinctFlowImpl2 = new DistinctFlowImpl();
        distinctFlowImpl2.upstream = flow;
        distinctFlowImpl2.keySelector = function1;
        distinctFlowImpl2.areEquivalent = function2;
        VarHandle.storeStoreFence();
        return distinctFlowImpl2;
    }
}
