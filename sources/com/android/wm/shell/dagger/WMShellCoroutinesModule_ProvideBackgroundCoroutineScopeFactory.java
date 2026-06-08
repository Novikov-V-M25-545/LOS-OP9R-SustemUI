package com.android.wm.shell.dagger;

import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellCoroutinesModule_ProvideBackgroundCoroutineScopeFactory implements Provider {
    public static ContextScope provideBackgroundCoroutineScope(WMShellCoroutinesModule wMShellCoroutinesModule, HandlerContext handlerContext) {
        wMShellCoroutinesModule.getClass();
        return CoroutineScopeKt.CoroutineScope(handlerContext);
    }
}
