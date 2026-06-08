package com.android.app.tracing.coroutines.flow;

import android.os.Trace;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class TracedSharedFlow implements SharedFlow {
    public final SharedFlow flow;
    public final String name;

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            TracedSharedFlow.collect$suspendImpl(TracedSharedFlow.this, null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public TracedSharedFlow(String str, SharedFlow sharedFlow) {
        this.name = str;
        this.flow = sharedFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void collect$suspendImpl(com.android.app.tracing.coroutines.flow.TracedSharedFlow r4, kotlinx.coroutines.flow.FlowCollector r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof com.android.app.tracing.coroutines.flow.TracedSharedFlow.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$1 r0 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$1 r0 = new com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L47
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$5
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            java.lang.Object r4 = r0.L$4
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            java.lang.Object r4 = r0.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$2
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            java.lang.Object r4 = r0.L$1
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            java.lang.Object r4 = r0.L$0
            com.android.app.tracing.coroutines.flow.TracedSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedSharedFlow) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L94
            goto L8e
        L47:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = r4.name
            java.lang.String r2 = "collect:"
            java.lang.String r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(r2, r6)
            boolean r2 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto L63
            com.android.app.tracing.coroutines.TraceDataThreadLocal r2 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> L94
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L94
            com.android.app.tracing.coroutines.TraceStorage r2 = (com.android.app.tracing.coroutines.TraceStorage) r2     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto L63
            r2.beginCoroutineTrace(r6)     // Catch: java.lang.Throwable -> L94
        L63:
            kotlinx.coroutines.flow.SharedFlow r6 = r4.flow     // Catch: java.lang.Throwable -> L94
            com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1 r2 = new com.android.app.tracing.coroutines.flow.TracedSharedFlow$collect$2$1     // Catch: java.lang.Throwable -> L94
            r2.<init>()     // Catch: java.lang.Throwable -> L94
            r2.$this_traceCoroutine = r4     // Catch: java.lang.Throwable -> L94
            r2.$collector = r5     // Catch: java.lang.Throwable -> L94
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L94
            r4 = 0
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L94
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L94
            r0.L$2 = r4     // Catch: java.lang.Throwable -> L94
            r0.L$3 = r4     // Catch: java.lang.Throwable -> L94
            r0.L$4 = r4     // Catch: java.lang.Throwable -> L94
            r0.L$5 = r4     // Catch: java.lang.Throwable -> L94
            r4 = 0
            r0.I$0 = r4     // Catch: java.lang.Throwable -> L94
            r0.I$1 = r4     // Catch: java.lang.Throwable -> L94
            r0.I$2 = r4     // Catch: java.lang.Throwable -> L94
            r0.label = r3     // Catch: java.lang.Throwable -> L94
            java.lang.Object r4 = r6.collect(r2, r0)     // Catch: java.lang.Throwable -> L94
            if (r4 != r1) goto L8e
            return
        L8e:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L94
            r4.<init>()     // Catch: java.lang.Throwable -> L94
            throw r4     // Catch: java.lang.Throwable -> L94
        L94:
            r4 = move-exception
            boolean r5 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r5 == 0) goto La6
            com.android.app.tracing.coroutines.TraceDataThreadLocal r5 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r5 = r5.get()
            com.android.app.tracing.coroutines.TraceStorage r5 = (com.android.app.tracing.coroutines.TraceStorage) r5
            if (r5 == 0) goto La6
            r5.endCoroutineTrace()
        La6:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.TracedSharedFlow.collect$suspendImpl(com.android.app.tracing.coroutines.flow.TracedSharedFlow, kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):void");
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        collect$suspendImpl(this, flowCollector, continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlinx.coroutines.flow.SharedFlow
    public final List getReplayCache() {
        Trace.traceBegin(4096L, "replayCache:" + this.name);
        try {
            return this.flow.getReplayCache();
        } finally {
            Trace.traceEnd(4096L);
        }
    }
}
