package com.android.systemui.util.kotlin;

import dagger.internal.Provider;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUICoroutinesModule_NotifInflationCoroutineDispatcherFactory implements Provider {
    public static CoroutineDispatcher notifInflationCoroutineDispatcher(SysUICoroutinesModule sysUICoroutinesModule, Executor executor) {
        sysUICoroutinesModule.getClass();
        return ExecutorsKt.from(executor);
    }
}
