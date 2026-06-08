package kotlinx.coroutines.flow;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DistinctFlowImpl implements Flow {
    public Function2 areEquivalent;
    public Function1 keySelector;
    public Flow upstream;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.DistinctFlowImpl$collect$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $collector;
        public /* synthetic */ Ref$ObjectRef $previousKey;
        public /* synthetic */ DistinctFlowImpl this$0;

        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                kotlin.jvm.internal.Ref$ObjectRef r0 = r8.$previousKey
                kotlinx.coroutines.flow.DistinctFlowImpl r1 = r8.this$0
                boolean r2 = r10 instanceof kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                if (r2 == 0) goto L17
                r2 = r10
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = (kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1 r2 = new kotlinx.coroutines.flow.DistinctFlowImpl$collect$2$emit$1
                r2.<init>(r8, r10)
            L1c:
                java.lang.Object r10 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                r6 = 1
                if (r4 == 0) goto L35
                if (r4 != r6) goto L2d
                kotlin.ResultKt.throwOnFailure(r10)
                return r5
            L2d:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L35:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.jvm.functions.Function1 r10 = r1.keySelector
                java.lang.Object r10 = r10.invoke(r9)
                java.lang.Object r4 = r0.element
                kotlinx.coroutines.internal.Symbol r7 = kotlinx.coroutines.flow.internal.NullSurrogateKt.NULL
                if (r4 == r7) goto L52
                kotlin.jvm.functions.Function2 r1 = r1.areEquivalent
                java.lang.Object r1 = r1.invoke(r4, r10)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                if (r1 != 0) goto L64
            L52:
                r0.element = r10
                kotlinx.coroutines.flow.FlowCollector r8 = r8.$collector
                r10 = 0
                r2.L$0 = r10
                r2.L$1 = r10
                r2.label = r6
                java.lang.Object r8 = r8.emit(r9, r2)
                if (r8 != r3) goto L64
                return r3
            L64:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.DistinctFlowImpl.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = NullSurrogateKt.NULL;
        Flow flow = this.upstream;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.$previousKey = ref$ObjectRef;
        anonymousClass2.$collector = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
