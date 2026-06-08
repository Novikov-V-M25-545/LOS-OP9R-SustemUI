package com.android.systemui.statusbar.data.repository;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.events.PrivacyDotViewController;
import com.android.systemui.statusbar.events.PrivacyDotViewControllerImpl;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayPrivacyDotViewControllerStore extends StatusBarPerDisplayStoreImpl implements PrivacyDotViewControllerStore {
    public final StatusBarContentInsetsProviderStore contentInsetsProviderStore;
    public final PerDisplayRepository displayScopeRepository;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass175 factory;
    public final Class instanceClass;
    public final StatusBarConfigurationControllerStore statusBarConfigurationControllerStore;

    public MultiDisplayPrivacyDotViewControllerStore(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass175 anonymousClass175, PerDisplayRepository perDisplayRepository, StatusBarConfigurationControllerStore statusBarConfigurationControllerStore, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        super(coroutineScope, displayRepositoryImpl);
        this.factory = anonymousClass175;
        this.displayScopeRepository = perDisplayRepository;
        this.statusBarConfigurationControllerStore = statusBarConfigurationControllerStore;
        this.contentInsetsProviderStore = statusBarContentInsetsProviderStore;
        this.instanceClass = PrivacyDotViewController.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarContentInsetsProvider statusBarContentInsetsProvider;
        CoroutineScope coroutineScope;
        StatusBarConfigurationController statusBarConfigurationController = (StatusBarConfigurationController) this.statusBarConfigurationControllerStore.forDisplay(i);
        if (statusBarConfigurationController == null || (statusBarContentInsetsProvider = (StatusBarContentInsetsProvider) this.contentInsetsProviderStore.forDisplay(i)) == null || (coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i)) == null) {
            return null;
        }
        return this.factory.create(coroutineScope, statusBarConfigurationController, statusBarContentInsetsProvider, i);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        PrivacyDotViewControllerImpl privacyDotViewControllerImpl = (PrivacyDotViewControllerImpl) ((PrivacyDotViewController) obj);
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        ((StatusBarContentInsetsProviderImpl) privacyDotViewControllerImpl.contentInsetsProvider).removeCallback(privacyDotViewControllerImpl.insetsChangedListener);
        privacyDotViewControllerImpl.configurationController.removeCallback(privacyDotViewControllerImpl.configurationListener);
        privacyDotViewControllerImpl.stateController.removeCallback(privacyDotViewControllerImpl.statusBarStateListener);
    }
}
