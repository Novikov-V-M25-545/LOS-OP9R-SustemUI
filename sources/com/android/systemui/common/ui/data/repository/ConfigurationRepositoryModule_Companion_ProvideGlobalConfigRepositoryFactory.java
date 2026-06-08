package com.android.systemui.common.ui.data.repository;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConfigurationRepositoryModule_Companion_ProvideGlobalConfigRepositoryFactory implements Provider {
    public static ConfigurationRepositoryImpl provideGlobalConfigRepository(Context context, ConfigurationController configurationController, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass5 anonymousClass5) {
        return anonymousClass5.create(context, configurationController);
    }
}
