package com.android.systemui.statusbar.data.repository;

import android.content.Context;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarContentInsetsProviderStore extends StatusBarPerDisplayStoreImpl implements StatusBarContentInsetsProviderStore {
    public final PerDisplayRepository displaySubcomponentRepo;
    public final DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass10 factory;
    public final Class instanceClass;
    public final StatusBarConfigurationControllerStore statusBarConfigurationControllerStore;

    public MultiDisplayStatusBarContentInsetsProviderStore(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass10 anonymousClass10, DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, StatusBarConfigurationControllerStore statusBarConfigurationControllerStore, PerDisplayRepository perDisplayRepository) {
        super(coroutineScope, displayRepositoryImpl);
        this.factory = anonymousClass10;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepositoryImpl;
        this.statusBarConfigurationControllerStore = statusBarConfigurationControllerStore;
        this.displaySubcomponentRepo = perDisplayRepository;
        this.instanceClass = StatusBarContentInsetsProvider.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent;
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null) {
            return null;
        }
        Context context = displayWindowProperties.context;
        StatusBarConfigurationController statusBarConfigurationController = (StatusBarConfigurationController) this.statusBarConfigurationControllerStore.forDisplay(i);
        if (statusBarConfigurationController == null || (referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubcomponentRepo.get(i)) == null) {
            return null;
        }
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImplCreate = this.factory.create(context, statusBarConfigurationController, referenceSysUIDisplaySubcomponent.getSysUICutoutProvider());
        statusBarContentInsetsProviderImplCreate.start();
        return statusBarContentInsetsProviderImplCreate;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) ((StatusBarContentInsetsProvider) obj);
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        statusBarContentInsetsProviderImpl.configurationController.removeCallback(statusBarContentInsetsProviderImpl);
        statusBarContentInsetsProviderImpl.dumpManager.unregisterDumpable(statusBarContentInsetsProviderImpl.dumpableName);
        CommandRegistry commandRegistry = statusBarContentInsetsProviderImpl.commandRegistry;
        String str = statusBarContentInsetsProviderImpl.commandName;
        synchronized (commandRegistry) {
            commandRegistry.commandMap.remove(str);
        }
    }
}
