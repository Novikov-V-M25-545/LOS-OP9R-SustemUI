package com.android.systemui.util.concurrency;

import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUIConcurrencyModule_ProvideBackgroundRepeatableExecutorFactory implements Provider {
    public static RepeatableExecutorImpl provideBackgroundRepeatableExecutor(DelayableExecutor delayableExecutor) {
        RepeatableExecutorImpl repeatableExecutorImpl = new RepeatableExecutorImpl();
        repeatableExecutorImpl.mExecutor = delayableExecutor;
        VarHandle.storeStoreFence();
        return repeatableExecutorImpl;
    }
}
