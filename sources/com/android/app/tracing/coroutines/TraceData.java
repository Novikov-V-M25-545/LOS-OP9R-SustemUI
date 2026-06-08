package com.android.app.tracing.coroutines;

import java.util.ArrayDeque;
import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TraceData {
    public ArrayDeque slices;
    public boolean strictMode;

    public final void strictModeCheck() {
        if (this.strictMode) {
            TraceStorage traceStorage = (TraceStorage) TraceContextElementKt.traceThreadLocal.get();
            if ((traceStorage != null ? traceStorage.data : null) != this) {
                throw new ConcurrentModificationException("TraceData should only be accessed using the ThreadLocal: CURRENT_TRACE.get(). Accessing TraceData by other means, such as through the TraceContextElement's property may lead to concurrent modification.");
            }
        }
    }
}
