package kotlinx.coroutines.flow;

import kotlinx.coroutines.internal.SystemPropsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class FlowKt__MergeKt {
    public static final int DEFAULT_CONCURRENCY = (int) SystemPropsKt.systemProp("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);
}
