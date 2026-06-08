package com.android.systemui.coroutines;

import com.android.app.tracing.coroutines.DebugSysProps;
import com.android.app.tracing.coroutines.TraceContextElement;
import com.android.app.tracing.coroutines.TraceContextElementKt;
import com.android.app.tracing.coroutines.TraceDataThreadLocal;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class TracingKt {
    public static final CoroutineContext newTracingContext(String str) {
        TracingKt$$ExternalSyntheticLambda0 tracingKt$$ExternalSyntheticLambda0 = new TracingKt$$ExternalSyntheticLambda0();
        TraceDataThreadLocal traceDataThreadLocal = TraceContextElementKt.traceThreadLocal;
        return DebugSysProps.coroutineTracingEnabled ? new TraceContextElement(str, true, DebugSysProps.continuationCountingAlwaysEnabled, DebugSysProps.stackWalkerAlwaysEnabled, tracingKt$$ExternalSyntheticLambda0, null, null, -1) : EmptyCoroutineContext.INSTANCE;
    }
}
