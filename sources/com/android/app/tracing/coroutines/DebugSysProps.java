package com.android.app.tracing.coroutines;

import android.os.SystemProperties;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DebugSysProps {
    public static final boolean coroutineTracingEnabled = SystemProperties.getBoolean("persist.debug.coroutine_tracing", false);
    public static final boolean stackWalkerAlwaysEnabled = SystemProperties.getBoolean("persist.debug.coroutine_tracing.walk_stack", true);
    public static final boolean continuationCountingAlwaysEnabled = SystemProperties.getBoolean("persist.debug.coroutine_tracing.count_continuations", false);
}
