package com.android.systemui.util.concurrency;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUIConcurrencyModule_ProvideBackPanelUiThreadContextFactory implements Provider {
    public static UiThreadContext provideBackPanelUiThreadContext(Looper looper, Handler handler, Executor executor) {
        SysUIConcurrencyModule$$ExternalSyntheticLambda0 sysUIConcurrencyModule$$ExternalSyntheticLambda0 = new SysUIConcurrencyModule$$ExternalSyntheticLambda0();
        AtomicReference atomicReference = new AtomicReference();
        UiThreadContextKt$runWithScissors$1 uiThreadContextKt$runWithScissors$1 = new UiThreadContextKt$runWithScissors$1();
        uiThreadContextKt$runWithScissors$1.$returnedValue = atomicReference;
        uiThreadContextKt$runWithScissors$1.$block = sysUIConcurrencyModule$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        handler.runWithScissors(uiThreadContextKt$runWithScissors$1, 150L);
        Object obj = atomicReference.get();
        obj.getClass();
        UiThreadContext uiThreadContext = new UiThreadContext();
        uiThreadContext.looper = looper;
        uiThreadContext.handler = handler;
        uiThreadContext.executor = executor;
        uiThreadContext.choreographer = (Choreographer) obj;
        VarHandle.storeStoreFence();
        return uiThreadContext;
    }
}
