package kotlinx.coroutines.flow.internal;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SafeCollector_commonKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SafeCollector f$0;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001d  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
        /*
            r2 = this;
            kotlinx.coroutines.flow.internal.SafeCollector r2 = r2.f$0
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            kotlin.coroutines.CoroutineContext$Element r4 = (kotlin.coroutines.CoroutineContext.Element) r4
            kotlin.coroutines.CoroutineContext$Key r0 = r4.getKey()
            kotlin.coroutines.CoroutineContext r2 = r2.collectContext
            kotlin.coroutines.CoroutineContext$Element r2 = r2.get(r0)
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.Key.$$INSTANCE
            if (r0 == r1) goto L20
            if (r4 == r2) goto L1d
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L34
        L1d:
            int r3 = r3 + 1
            goto L34
        L20:
            kotlinx.coroutines.Job r2 = (kotlinx.coroutines.Job) r2
            kotlinx.coroutines.Job r4 = (kotlinx.coroutines.Job) r4
        L24:
            r0 = 0
            if (r4 != 0) goto L29
            r4 = r0
            goto L30
        L29:
            if (r4 != r2) goto L2c
            goto L30
        L2c:
            boolean r1 = r4 instanceof kotlinx.coroutines.internal.ScopeCoroutine
            if (r1 != 0) goto L5e
        L30:
            if (r4 != r2) goto L39
            if (r2 != 0) goto L1d
        L34:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            return r2
        L39:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ", expected child of "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r2 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
        L5e:
            kotlinx.coroutines.internal.ScopeCoroutine r4 = (kotlinx.coroutines.internal.ScopeCoroutine) r4
            kotlinx.atomicfu.AtomicRef r4 = r4._parentHandle
            java.lang.Object r4 = r4.value
            kotlinx.coroutines.ChildHandle r4 = (kotlinx.coroutines.ChildHandle) r4
            if (r4 == 0) goto L6d
            kotlinx.coroutines.Job r4 = r4.getParent()
            goto L24
        L6d:
            r4 = r0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.SafeCollector_commonKt$$ExternalSyntheticLambda0.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
