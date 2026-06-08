package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_withIndex$inlined;

    public /* synthetic */ FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                Flow flow = this.$this_withIndex$inlined;
                FlowKt__TransformKt$withIndex$1$1 flowKt__TransformKt$withIndex$1$1 = new FlowKt__TransformKt$withIndex$1$1();
                flowKt__TransformKt$withIndex$1$1.$this_flow = flowCollector;
                flowKt__TransformKt$withIndex$1$1.$index = ref$IntRef;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(flowKt__TransformKt$withIndex$1$1, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow2 = this.$this_withIndex$inlined;
                FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2 flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2 = new FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2();
                flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(flowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
