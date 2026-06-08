package com.android.systemui.statusbar.core;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarInitializerStore extends StatusBarPerDisplayStoreImpl implements StatusBarInitializerStore {
    public PerDisplayRepository displaySubComponentRepository;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass147 factory;
    public Class instanceClass;
    public StatusBarConfigurationControllerStore statusBarConfigurationControllerStore;
    public StatusBarModeRepositoryStore statusBarModeRepositoryStore;
    public StatusBarWindowControllerStore statusBarWindowControllerStore;

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarModePerDisplayRepository statusBarModePerDisplayRepository;
        StatusBarConfigurationController statusBarConfigurationController;
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent;
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(i);
        if (statusBarWindowController == null || (statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) this.statusBarModeRepositoryStore.forDisplay(i)) == null || (statusBarConfigurationController = (StatusBarConfigurationController) this.statusBarConfigurationControllerStore.forDisplay(i)) == null || (referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubComponentRepository.get(i)) == null) {
            return null;
        }
        return this.factory.create(statusBarWindowController, statusBarModePerDisplayRepository, statusBarConfigurationController, referenceSysUIDisplaySubcomponent.getStatusBarFragmentProvider(), referenceSysUIDisplaySubcomponent.getStatusBarRootFactory(), referenceSysUIDisplaySubcomponent.getHomeStatusBarComponentFactory());
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        StatusBarInitializerImpl statusBarInitializerImpl = (StatusBarInitializerImpl) ((StatusBarInitializer) obj);
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        HomeStatusBarComponent homeStatusBarComponent = statusBarInitializerImpl.component;
        if (homeStatusBarComponent == null) {
            return;
        }
        Iterator it = statusBarInitializerImpl.lifecycleListeners.iterator();
        while (it.hasNext()) {
            ((StatusBarInitializer.StatusBarViewLifecycleListener) it.next()).onStatusBarViewDestroyed(homeStatusBarComponent);
        }
    }
}
