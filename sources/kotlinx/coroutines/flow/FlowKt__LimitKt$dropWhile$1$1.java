package kotlinx.coroutines.flow;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlowKt__LimitKt$dropWhile$1$1 implements FlowCollector {
    public /* synthetic */ Ref$BooleanRef $matched;
    public /* synthetic */ SuspendLambda $predicate;
    public /* synthetic */ FlowCollector $this_flow;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.coroutines.jvm.internal.SuspendLambda, kotlin.jvm.functions.Function2] */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            kotlinx.coroutines.flow.FlowCollector r0 = r10.$this_flow
            kotlin.jvm.internal.Ref$BooleanRef r1 = r10.$matched
            boolean r2 = r12 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            if (r2 == 0) goto L17
            r2 = r12
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r2 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r2 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            r2.<init>(r10, r12)
        L1c:
            java.lang.Object r12 = r2.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 0
            r6 = 3
            r7 = 2
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r9 = 1
            if (r4 == 0) goto L46
            if (r4 == r9) goto L42
            if (r4 == r7) goto L3c
            if (r4 != r6) goto L34
            kotlin.ResultKt.throwOnFailure(r12)
            return r8
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            java.lang.Object r11 = r2.L$0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L65
        L42:
            kotlin.ResultKt.throwOnFailure(r12)
            return r8
        L46:
            kotlin.ResultKt.throwOnFailure(r12)
            boolean r12 = r1.element
            if (r12 == 0) goto L58
            r2.L$0 = r5
            r2.label = r9
            java.lang.Object r10 = r0.emit(r11, r2)
            if (r10 != r3) goto L7a
            goto L79
        L58:
            kotlin.coroutines.jvm.internal.SuspendLambda r10 = r10.$predicate
            r2.L$0 = r11
            r2.label = r7
            java.lang.Object r12 = r10.invoke(r11, r2)
            if (r12 != r3) goto L65
            goto L79
        L65:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r10 = r12.booleanValue()
            if (r10 != 0) goto L7a
            r1.element = r9
            r2.L$0 = r5
            r2.label = r6
            java.lang.Object r10 = r0.emit(r11, r2)
            if (r10 != r3) goto L7a
        L79:
            return r3
        L7a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
