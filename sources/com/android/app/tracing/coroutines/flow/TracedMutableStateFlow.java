package com.android.app.tracing.coroutines.flow;

import android.os.Trace;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TracedMutableStateFlow extends TracedMutableSharedFlow implements MutableStateFlow {
    public MutableStateFlow flow;
    public String name;

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final boolean compareAndSet(Object obj, Object obj2) {
        Trace.traceBegin(4096L, "compareAndSet:" + this.name);
        try {
            return this.flow.compareAndSet(obj, obj2);
        } finally {
            Trace.traceEnd(4096L);
        }
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow, kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        Trace.traceBegin(4096L, "get:" + this.name);
        try {
            return this.flow.getValue();
        } finally {
            Trace.traceEnd(4096L);
        }
    }

    @Override // kotlinx.coroutines.flow.MutableStateFlow
    public final void setValue(Object obj) {
        Trace.traceBegin(4096L, "updateState:" + this.name);
        try {
            this.flow.setValue(obj);
        } finally {
            Trace.traceEnd(4096L);
        }
    }
}
