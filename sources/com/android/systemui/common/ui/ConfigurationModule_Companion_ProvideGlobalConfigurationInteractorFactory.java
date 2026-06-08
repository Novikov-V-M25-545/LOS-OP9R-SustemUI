package com.android.systemui.common.ui;

import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConfigurationModule_Companion_ProvideGlobalConfigurationInteractorFactory implements Provider {
    public static ConfigurationInteractorImpl provideGlobalConfigurationInteractor(ConfigurationRepository configurationRepository) {
        return new ConfigurationInteractorImpl(configurationRepository);
    }
}
