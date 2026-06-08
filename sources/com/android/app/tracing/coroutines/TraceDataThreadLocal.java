package com.android.app.tracing.coroutines;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceDataThreadLocal extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        if (!DebugSysProps.coroutineTracingEnabled) {
            return null;
        }
        TraceStorage traceStorage = new TraceStorage();
        traceStorage.data = null;
        traceStorage.contIndex = -1;
        traceStorage.openSliceCount = new byte[4];
        traceStorage.continuationIds = new int[4];
        return traceStorage;
    }
}
