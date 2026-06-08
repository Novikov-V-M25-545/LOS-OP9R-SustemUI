package com.android.app.tracing.coroutines.flow;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowExtKt$traceAs$$inlined$unsafeFlow$1 implements Flow {
    public /* synthetic */ String $name$inlined;
    public /* synthetic */ Flow $this_traceAs$inlined;

    /* JADX INFO: renamed from: com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return FlowExtKt$traceAs$$inlined$unsafeFlow$1.this.collect(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            java.lang.String r0 = r5.$name$inlined
            boolean r1 = r7 instanceof com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r7
            com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1$1 r1 = (com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1$1 r1 = new com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1$1
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L4d
            if (r3 != r4) goto L45
            java.lang.Object r5 = r1.L$6
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$5
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r5 = r1.L$3
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$2
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            java.lang.Object r5 = r1.L$1
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            java.lang.Object r5 = r1.L$0
            kotlinx.coroutines.flow.FlowCollector r5 = (kotlinx.coroutines.flow.FlowCollector) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> Lb2
            goto L9e
        L45:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L4d:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "collect:"
            r7.<init>(r3)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            boolean r3 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled     // Catch: java.lang.Throwable -> Lb2
            if (r3 == 0) goto L6f
            com.android.app.tracing.coroutines.TraceDataThreadLocal r3 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal     // Catch: java.lang.Throwable -> Lb2
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> Lb2
            com.android.app.tracing.coroutines.TraceStorage r3 = (com.android.app.tracing.coroutines.TraceStorage) r3     // Catch: java.lang.Throwable -> Lb2
            if (r3 == 0) goto L6f
            r3.beginCoroutineTrace(r7)     // Catch: java.lang.Throwable -> Lb2
        L6f:
            kotlinx.coroutines.flow.Flow r5 = r5.$this_traceAs$inlined     // Catch: java.lang.Throwable -> Lb2
            com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$1$1$1 r7 = new com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$1$1$1     // Catch: java.lang.Throwable -> Lb2
            r7.<init>()     // Catch: java.lang.Throwable -> Lb2
            r7.$this_traceCoroutine = r6     // Catch: java.lang.Throwable -> Lb2
            r7.$name = r0     // Catch: java.lang.Throwable -> Lb2
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> Lb2
            r6 = 0
            r1.L$0 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$1 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$2 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$3 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$4 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$5 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.L$6 = r6     // Catch: java.lang.Throwable -> Lb2
            r6 = 0
            r1.I$0 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.I$1 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.I$2 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.I$3 = r6     // Catch: java.lang.Throwable -> Lb2
            r1.label = r4     // Catch: java.lang.Throwable -> Lb2
            java.lang.Object r5 = r5.collect(r7, r1)     // Catch: java.lang.Throwable -> Lb2
            if (r5 != r2) goto L9e
            return r2
        L9e:
            boolean r5 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r5 == 0) goto Laf
            com.android.app.tracing.coroutines.TraceDataThreadLocal r5 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r5 = r5.get()
            com.android.app.tracing.coroutines.TraceStorage r5 = (com.android.app.tracing.coroutines.TraceStorage) r5
            if (r5 == 0) goto Laf
            r5.endCoroutineTrace()
        Laf:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        Lb2:
            r5 = move-exception
            boolean r6 = com.android.app.tracing.coroutines.DebugSysProps.coroutineTracingEnabled
            if (r6 == 0) goto Lc4
            com.android.app.tracing.coroutines.TraceDataThreadLocal r6 = com.android.app.tracing.coroutines.TraceContextElementKt.traceThreadLocal
            java.lang.Object r6 = r6.get()
            com.android.app.tracing.coroutines.TraceStorage r6 = (com.android.app.tracing.coroutines.TraceStorage) r6
            if (r6 == 0) goto Lc4
            r6.endCoroutineTrace()
        Lc4:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.app.tracing.coroutines.flow.FlowExtKt$traceAs$$inlined$unsafeFlow$1.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
