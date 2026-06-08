package kotlinx.coroutines.flow;

import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__TransformKt$runningFold$1$1 implements FlowCollector {
    public /* synthetic */ Ref$ObjectRef $accumulator;
    public /* synthetic */ Function3 $operation;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        if (r7.emit(r8, r1) == r2) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = r7.$accumulator
            boolean r1 = r9 instanceof kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1
            if (r1 == 0) goto L15
            r1 = r9
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1 r1 = (kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1 r1 = new kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1$emit$1
            r1.<init>(r7, r9)
        L1a:
            java.lang.Object r9 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L3d
            if (r3 == r5) goto L35
            if (r3 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L65
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r8 = r1.L$1
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.functions.Function3 r9 = r7.$operation
            java.lang.Object r3 = r0.element
            r1.L$0 = r6
            r1.L$1 = r0
            r1.label = r5
            java.lang.Object r9 = r9.invoke(r3, r8, r1)
            if (r9 != r2) goto L51
            goto L64
        L51:
            r8 = r0
        L52:
            r8.element = r9
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_flow
            java.lang.Object r8 = r0.element
            r1.L$0 = r6
            r1.L$1 = r6
            r1.label = r4
            java.lang.Object r7 = r7.emit(r8, r1)
            if (r7 != r2) goto L65
        L64:
            return r2
        L65:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
