package com.android.systemui.util.kotlin;

import com.android.systemui.coroutines.TracingKt;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SysUICoroutinesModule_SettingsScopeFactory implements Provider {
    public static ContextScope settingsScope(SysUICoroutinesModule sysUICoroutinesModule, CoroutineDispatcher coroutineDispatcher) {
        sysUICoroutinesModule.getClass();
        CoroutineContext coroutineContextNewTracingContext = TracingKt.newTracingContext("SettingsProxy");
        coroutineDispatcher.getClass();
        return CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(coroutineDispatcher, coroutineContextNewTracingContext));
    }
}
