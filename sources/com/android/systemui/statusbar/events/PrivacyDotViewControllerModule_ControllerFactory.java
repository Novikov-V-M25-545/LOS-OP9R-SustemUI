package com.android.systemui.statusbar.events;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.policy.ConfigurationController;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PrivacyDotViewControllerModule_ControllerFactory implements Provider {
    public static PrivacyDotViewControllerImpl controller(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass175 anonymousClass175, CoroutineScope coroutineScope, ConfigurationController configurationController, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        return anonymousClass175.create(coroutineScope, configurationController, (StatusBarContentInsetsProvider) statusBarContentInsetsProviderStore.getDefaultDisplay(), 0);
    }
}
