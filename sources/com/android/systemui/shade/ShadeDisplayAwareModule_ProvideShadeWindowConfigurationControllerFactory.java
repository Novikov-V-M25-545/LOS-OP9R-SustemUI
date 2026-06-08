package com.android.systemui.shade;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvideShadeWindowConfigurationControllerFactory implements Provider {
    public static ConfigurationController provideShadeWindowConfigurationController(Context context, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass1 anonymousClass1, ConfigurationController configurationController) {
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            configurationController = anonymousClass1.create(context);
        }
        configurationController.getClass();
        return configurationController;
    }
}
