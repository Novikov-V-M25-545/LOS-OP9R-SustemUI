package com.android.app.tracing.coroutines.flow;

import android.os.Trace;
import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class TracedMutableSharedFlow extends TracedSharedFlow implements MutableSharedFlow {
    public final MutableSharedFlow flow;
    public final String name;

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow$emit$1, reason: invalid class name */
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
            return TracedMutableSharedFlow.emit$suspendImpl(TracedMutableSharedFlow.this, null, this);
        }
    }

    public TracedMutableSharedFlow(String str, MutableSharedFlow mutableSharedFlow) {
        super(str, mutableSharedFlow);
        this.name = str;
        this.flow = mutableSharedFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object emit$suspendImpl(com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow r4, java.lang.Object r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow$emit$1 r0 = (com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow$emit$1 r0 = new com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow$emit$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r4 = r0.L$5
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow) r4
            java.lang.Object r4 = r0.L$4
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow) r4
            java.lang.Object r4 = r0.L$3
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r0.L$2
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow) r4
            java.lang.Object r4 = r0.L$0
            com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow r4 = (com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow) r4
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L92
            goto L7e
        L3b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L43:
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = r4.name
            java.lang.String r2 = "emit:"
            java.lang.String r6 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m(r2, r6)
            boolean r2 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> L92
            if (r2 == 0) goto L5f
            com.android.app.tracing.coroutines.TraceDataThreadLocal r2 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> L92
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L92
            com.android.app.tracing.coroutines.TraceStorage r2 = (com.android.app.tracing.coroutines.TraceStorage) r2     // Catch: java.lang.Throwable -> L92
            if (r2 == 0) goto L5f
            r2.beginCoroutineTrace(r6)     // Catch: java.lang.Throwable -> L92
        L5f:
            kotlinx.coroutines.flow.MutableSharedFlow r4 = r4.flow     // Catch: java.lang.Throwable -> L92
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$1 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$2 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$3 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$4 = r6     // Catch: java.lang.Throwable -> L92
            r0.L$5 = r6     // Catch: java.lang.Throwable -> L92
            r6 = 0
            r0.I$0 = r6     // Catch: java.lang.Throwable -> L92
            r0.I$1 = r6     // Catch: java.lang.Throwable -> L92
            r0.I$2 = r6     // Catch: java.lang.Throwable -> L92
            r0.label = r3     // Catch: java.lang.Throwable -> L92
            java.lang.Object r4 = r4.emit(r5, r0)     // Catch: java.lang.Throwable -> L92
            if (r4 != r1) goto L7e
            return r1
        L7e:
            boolean r4 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r4 == 0) goto L8f
            com.android.app.tracing.coroutines.TraceDataThreadLocal r4 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r4 = r4.get()
            com.android.app.tracing.coroutines.TraceStorage r4 = (com.android.app.tracing.coroutines.TraceStorage) r4
            if (r4 == 0) goto L8f
            r4.endCoroutineTrace()
        L8f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L92:
            r4 = move-exception
            boolean r5 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r5 == 0) goto La4
            com.android.app.tracing.coroutines.TraceDataThreadLocal r5 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r5 = r5.get()
            com.android.app.tracing.coroutines.TraceStorage r5 = (com.android.app.tracing.coroutines.TraceStorage) r5
            if (r5 == 0) goto La4
            r5.endCoroutineTrace()
        La4:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow.emit$suspendImpl(com.android.app.tracing.coroutines.flow.TracedMutableSharedFlow, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow, kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        return emit$suspendImpl(this, obj, continuation);
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final StateFlow getSubscriptionCount() {
        Trace.traceBegin(4096L, "subscriptionCount:" + this.name);
        try {
            return this.flow.getSubscriptionCount();
        } finally {
            Trace.traceEnd(4096L);
        }
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final void resetReplayCache() {
        Trace.traceBegin(4096L, "resetReplayCache:" + this.name);
        try {
            this.flow.resetReplayCache();
        } finally {
            Trace.traceEnd(4096L);
        }
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    public final boolean tryEmit(Object obj) {
        Trace.traceBegin(4096L, "tryEmit:" + this.name);
        try {
            return this.flow.tryEmit(obj);
        } finally {
            Trace.traceEnd(4096L);
        }
    }
}
