package com.android.systemui.plugins;

import android.content.Context;
import com.android.systemui.plugins.PluginManager;
import dagger.internal.Provider;
import dagger.internal.Providers;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PluginsModule_ProvidesPluginConfigFactory implements Provider {
    private final Provider contextProvider;

    public PluginsModule_ProvidesPluginConfigFactory(Provider provider) {
        this.contextProvider = provider;
    }

    public static PluginsModule_ProvidesPluginConfigFactory create(javax.inject.Provider provider) {
        return new PluginsModule_ProvidesPluginConfigFactory(Providers.asDaggerProvider(provider));
    }

    public static PluginManager.Config providesPluginConfig(Context context) {
        PluginManager.Config configProvidesPluginConfig = PluginsModule.providesPluginConfig(context);
        configProvidesPluginConfig.getClass();
        return configProvidesPluginConfig;
    }

    public static PluginsModule_ProvidesPluginConfigFactory create(Provider provider) {
        return new PluginsModule_ProvidesPluginConfigFactory(provider);
    }

    @Override // javax.inject.Provider
    public PluginManager.Config get() {
        return providesPluginConfig((Context) this.contextProvider.get());
    }
}
