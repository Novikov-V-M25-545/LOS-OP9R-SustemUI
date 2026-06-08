package com.android.systemui.plugins;

import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginsModule_ProvideClassLoaderFactory implements Provider {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class InstanceHolder {
        static final PluginsModule_ProvideClassLoaderFactory INSTANCE = new PluginsModule_ProvideClassLoaderFactory();

        private InstanceHolder() {
        }
    }

    public static PluginsModule_ProvideClassLoaderFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ClassLoader provideClassLoader() {
        ClassLoader classLoaderProvideClassLoader = PluginsModule.provideClassLoader();
        classLoaderProvideClassLoader.getClass();
        return classLoaderProvideClassLoader;
    }

    @Override // javax.inject.Provider
    public ClassLoader get() {
        return provideClassLoader();
    }
}
