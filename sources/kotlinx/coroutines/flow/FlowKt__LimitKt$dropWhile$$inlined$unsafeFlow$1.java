package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__LimitKt$dropWhile$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ SuspendLambda $predicate$inlined;
    public /* synthetic */ Flow $this_dropWhile$inlined;

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        Flow flow = this.$this_dropWhile$inlined;
        SuspendLambda suspendLambda = this.$predicate$inlined;
        FlowKt__LimitKt$dropWhile$1$1 flowKt__LimitKt$dropWhile$1$1 = new FlowKt__LimitKt$dropWhile$1$1();
        flowKt__LimitKt$dropWhile$1$1.$matched = ref$BooleanRef;
        flowKt__LimitKt$dropWhile$1$1.$this_flow = flowCollector;
        flowKt__LimitKt$dropWhile$1$1.$predicate = suspendLambda;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(flowKt__LimitKt$dropWhile$1$1, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
