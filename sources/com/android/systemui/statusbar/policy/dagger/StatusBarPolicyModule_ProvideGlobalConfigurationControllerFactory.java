package com.android.systemui.statusbar.policy.dagger;

import android.content.Context;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StatusBarPolicyModule_ProvideGlobalConfigurationControllerFactory implements Provider {
    public static ConfigurationControllerImpl provideGlobalConfigurationController(Context context, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass1 anonymousClass1) {
        return anonymousClass1.create(context);
    }
}
