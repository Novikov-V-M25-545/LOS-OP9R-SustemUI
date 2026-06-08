package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayAwareConfigurationRepositoryFactory implements Provider {
    public static ConfigurationRepository provideShadeDisplayAwareConfigurationRepository(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass5 anonymousClass5, ConfigurationController configurationController, Context context, ConfigurationRepository configurationRepository) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            configurationRepository = anonymousClass5.create(context, configurationController);
        }
        configurationRepository.getClass();
        return configurationRepository;
    }
}
