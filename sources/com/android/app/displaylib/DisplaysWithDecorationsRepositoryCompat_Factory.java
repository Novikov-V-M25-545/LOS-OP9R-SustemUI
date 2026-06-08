package com.android.app.displaylib;

import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryCompat_Factory implements Provider {
    public InstanceFactory bgApplicationScopeProvider;
    public Provider displayRepositoryProvider;

    @Override // javax.inject.Provider
    public final Object get() {
        CoroutineScope coroutineScope = (CoroutineScope) this.bgApplicationScopeProvider.instance;
        DisplaysWithDecorationsRepository displaysWithDecorationsRepository = (DisplaysWithDecorationsRepository) this.displayRepositoryProvider.get();
        DisplaysWithDecorationsRepositoryCompat displaysWithDecorationsRepositoryCompat = new DisplaysWithDecorationsRepositoryCompat();
        displaysWithDecorationsRepositoryCompat.bgApplicationScope = coroutineScope;
        displaysWithDecorationsRepositoryCompat.displayRepository = displaysWithDecorationsRepository;
        displaysWithDecorationsRepositoryCompat.mutex = MutexKt.Mutex(false);
        displaysWithDecorationsRepositoryCompat.displayDecorationListenersWithDispatcher = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        return displaysWithDecorationsRepositoryCompat;
    }
}
