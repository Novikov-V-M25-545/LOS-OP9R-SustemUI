package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ Flow $this_flattenConcat$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_flattenConcat$inlined;
        FlowKt__MergeKt$flattenConcat$1$1 flowKt__MergeKt$flattenConcat$1$1 = new FlowKt__MergeKt$flattenConcat$1$1();
        flowKt__MergeKt$flattenConcat$1$1.$this_flow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(flowKt__MergeKt$flattenConcat$1$1, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
