package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.common.ui.ConfigurationState;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeDisplayAwareConfigurationStateFactory implements Provider {
    public static ConfigurationState provideShadeDisplayAwareConfigurationState(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass92 anonymousClass92, ConfigurationController configurationController, Context context, ConfigurationState configurationState) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            configurationState = anonymousClass92.create(context, configurationController);
        }
        configurationState.getClass();
        return configurationState;
    }
}
