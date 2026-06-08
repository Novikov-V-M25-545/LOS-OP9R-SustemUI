package com.android.systemui.plugins;

import android.content.Context;
import android.content.pm.PackageManager;
import dagger.internal.Provider;
import dagger.internal.Providers;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginEnablerImpl_Factory implements Provider {
    private final Provider hostContextProvider;
    private final Provider packageManagerProvider;

    public PluginEnablerImpl_Factory(Provider provider, Provider provider2) {
        this.hostContextProvider = provider;
        this.packageManagerProvider = provider2;
    }

    public static PluginEnablerImpl_Factory create(javax.inject.Provider provider, javax.inject.Provider provider2) {
        return new PluginEnablerImpl_Factory(Providers.asDaggerProvider(provider), Providers.asDaggerProvider(provider2));
    }

    public static PluginEnablerImpl newInstance(Context context, PackageManager packageManager) {
        return new PluginEnablerImpl(context, packageManager);
    }

    public static PluginEnablerImpl_Factory create(Provider provider, Provider provider2) {
        return new PluginEnablerImpl_Factory(provider, provider2);
    }

    @Override // javax.inject.Provider
    public PluginEnablerImpl get() {
        return newInstance((Context) this.hostContextProvider.get(), (PackageManager) this.packageManagerProvider.get());
    }
}
