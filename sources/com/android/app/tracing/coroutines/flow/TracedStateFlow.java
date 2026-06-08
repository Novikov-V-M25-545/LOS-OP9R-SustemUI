package com.android.app.tracing.coroutines.flow;

import android.os.Trace;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TracedStateFlow extends TracedSharedFlow implements StateFlow {
    public StateFlow flow;
    public String name;

    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        Trace.traceBegin(4096L, "get:" + this.name);
        try {
            return this.flow.getValue();
        } finally {
            Trace.traceEnd(4096L);
        }
    }
}
