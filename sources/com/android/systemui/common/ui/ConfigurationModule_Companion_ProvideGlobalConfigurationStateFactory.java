package com.android.systemui.common.ui;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ConfigurationModule_Companion_ProvideGlobalConfigurationStateFactory implements Provider {
    public static ConfigurationStateImpl provideGlobalConfigurationState(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass92 anonymousClass92, ConfigurationController configurationController, Context context) {
        return anonymousClass92.create(context, configurationController);
    }
}
