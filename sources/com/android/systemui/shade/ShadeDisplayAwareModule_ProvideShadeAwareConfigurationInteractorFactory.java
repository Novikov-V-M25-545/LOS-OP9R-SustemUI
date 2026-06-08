package com.android.systemui.shade;

import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeAwareConfigurationInteractorFactory implements Provider {
    public static ConfigurationInteractor provideShadeAwareConfigurationInteractor(ConfigurationRepository configurationRepository, ConfigurationInteractor configurationInteractor) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            configurationInteractor = new ConfigurationInteractorImpl(configurationRepository);
        }
        configurationInteractor.getClass();
        return configurationInteractor;
    }
}
