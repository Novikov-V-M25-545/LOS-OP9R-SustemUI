package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PerDisplayCoroutineScopeRepositoryModule_ProvideDisplayCoroutineScopeRepositoryFactory implements Provider {
    public static PerDisplayInstanceRepositoryImpl provideDisplayCoroutineScopeRepository(PerDisplayInstanceRepositoryImpl.Factory factory, DisplayScopeRepositoryInstanceProvider displayScopeRepositoryInstanceProvider) {
        return factory.create("CoroutineScopePerDisplayRepo", displayScopeRepositoryInstanceProvider, null, false);
    }
}
