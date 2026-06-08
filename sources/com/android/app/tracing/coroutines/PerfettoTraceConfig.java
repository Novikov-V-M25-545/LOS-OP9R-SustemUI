package com.android.app.tracing.coroutines;

import android.os.PerfettoTrace;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PerfettoTraceConfig {
    public static final PerfettoTrace.Category COROUTINE_CATEGORY;

    static {
        PerfettoTrace.Category category = new PerfettoTrace.Category("cc");
        COROUTINE_CATEGORY = category;
        PerfettoTrace.register(false);
        category.register();
    }
}
