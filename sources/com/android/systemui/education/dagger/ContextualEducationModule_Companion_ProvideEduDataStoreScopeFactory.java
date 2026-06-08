package com.android.systemui.education.dagger;

import com.android.systemui.coroutines.TracingKt;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContextualEducationModule_Companion_ProvideEduDataStoreScopeFactory implements Provider {
    public static ContextScope provideEduDataStoreScope(CoroutineDispatcher coroutineDispatcher) {
        SupervisorJobImpl supervisorJobImplSupervisorJob$default = SupervisorKt.SupervisorJob$default();
        coroutineDispatcher.getClass();
        return CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(coroutineDispatcher, supervisorJobImplSupervisorJob$default).plus(TracingKt.newTracingContext("EduDataStoreScope")));
    }
}
