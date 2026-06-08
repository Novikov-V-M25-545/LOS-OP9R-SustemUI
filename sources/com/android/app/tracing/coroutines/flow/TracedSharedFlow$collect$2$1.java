package com.android.app.tracing.coroutines.flow;

import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TracedSharedFlow$collect$2$1 implements FlowCollector {
    public /* synthetic */ FlowCollector $collector;
    public /* synthetic */ TracedSharedFlow $this_traceCoroutine;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1$emit$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1$emit$1 r0 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1$emit$1 r0 = new com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1$emit$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r4 = r0.L$4
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            java.lang.Object r4 = r0.L$3
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            java.lang.Object r4 = r0.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$1
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L8e
            goto L7a
        L37:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r6 = r4.$this_traceCoroutine
            java.lang.String r6 = r6.name
            java.lang.String r2 = "emit:"
            java.lang.String r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(r2, r6)
            kotlinx.coroutines.flow.FlowCollector r4 = r4.$collector
            boolean r2 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> L8e
            if (r2 == 0) goto L5f
            com.android.app.tracing.coroutines.TraceDataThreadLocal r2 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L8e
            com.android.app.tracing.coroutines.TraceStorage r2 = (com.android.app.tracing.coroutines.TraceStorage) r2     // Catch: java.lang.Throwable -> L8e
            if (r2 == 0) goto L5f
            r2.beginCoroutineTrace(r6)     // Catch: java.lang.Throwable -> L8e
        L5f:
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L8e
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L8e
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L8e
            r0.L$3 = r6     // Catch: java.lang.Throwable -> L8e
            r0.L$4 = r6     // Catch: java.lang.Throwable -> L8e
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L8e
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L8e
            r0.I$2 = r6     // Catch: java.lang.Throwable -> L8e
            r0.label = r3     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r4 = r4.emit(r5, r0)     // Catch: java.lang.Throwable -> L8e
            if (r4 != r1) goto L7a
            return r1
        L7a:
            boolean r4 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r4 == 0) goto L8b
            com.android.app.tracing.coroutines.TraceDataThreadLocal r4 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r4 = r4.get()
            com.android.app.tracing.coroutines.TraceStorage r4 = (com.android.app.tracing.coroutines.TraceStorage) r4
            if (r4 == 0) goto L8b
            r4.endCoroutineTrace()
        L8b:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L8e:
            r4 = move-exception
            boolean r5 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r5 == 0) goto La0
            com.android.app.tracing.coroutines.TraceDataThreadLocal r5 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r5 = r5.get()
            com.android.app.tracing.coroutines.TraceStorage r5 = (com.android.app.tracing.coroutines.TraceStorage) r5
            if (r5 == 0) goto La0
            r5.endCoroutineTrace()
        La0:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
