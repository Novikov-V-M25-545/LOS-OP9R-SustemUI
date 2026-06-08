package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__LimitKt$take$2$1 implements FlowCollector {
    public /* synthetic */ Ref$IntRef $consumed;
    public /* synthetic */ int $count;
    public /* synthetic */ Object $ownershipMarker;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            kotlinx.coroutines.flow.FlowCollector r0 = r8.$this_flow
            boolean r1 = r10 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            if (r1 == 0) goto L15
            r1 = r10
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r1 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r1 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3a
            if (r3 == r6) goto L36
            if (r3 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            return r4
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r10)
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.Ref$IntRef r10 = r8.$consumed
            int r3 = r10.element
            int r3 = r3 + r6
            r10.element = r3
            int r10 = r8.$count
            r7 = 0
            if (r3 >= r10) goto L55
            r1.L$0 = r7
            r1.label = r6
            java.lang.Object r8 = r0.emit(r9, r1)
            if (r8 != r2) goto L54
            return r2
        L54:
            return r4
        L55:
            java.lang.Object r8 = r8.$ownershipMarker
            r1.L$0 = r7
            r1.label = r5
            kotlinx.coroutines.flow.FlowKt__LimitKt.access$emitAbort$FlowKt__LimitKt(r0, r9, r8, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
