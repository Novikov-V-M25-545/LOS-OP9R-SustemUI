package com.android.systemui.statusbar.window;

import android.util.Log;
import android.window.DesktopExperienceFlags;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarWindowControllerStore extends StatusBarPerDisplayStoreImpl implements StatusBarWindowControllerStore {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass8 controllerFactory;
    public final DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public final Class instanceClass;
    public final StatusBarConfigurationControllerStore statusBarConfigurationControllerStore;
    public final StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore;

    public MultiDisplayStatusBarWindowControllerStore(CoroutineScope coroutineScope, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass8 anonymousClass8, DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, StatusBarConfigurationControllerStore statusBarConfigurationControllerStore, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore, DisplayRepositoryImpl displayRepositoryImpl) {
        super(coroutineScope, displayRepositoryImpl);
        this.controllerFactory = anonymousClass8;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepositoryImpl;
        this.statusBarConfigurationControllerStore = statusBarConfigurationControllerStore;
        this.statusBarContentInsetsProviderStore = statusBarContentInsetsProviderStore;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.".toString());
        }
        this.instanceClass = StatusBarWindowController.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarConfigurationController statusBarConfigurationController;
        StatusBarContentInsetsProvider statusBarContentInsetsProvider;
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null || (statusBarConfigurationController = (StatusBarConfigurationController) this.statusBarConfigurationControllerStore.forDisplay(i)) == null || (statusBarContentInsetsProvider = (StatusBarContentInsetsProvider) this.statusBarContentInsetsProviderStore.forDisplay(i)) == null) {
            return null;
        }
        return this.controllerFactory.create(displayWindowProperties.context, displayWindowProperties.windowManager, statusBarConfigurationController, statusBarContentInsetsProvider, i);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = (StatusBarWindowControllerImpl) ((StatusBarWindowController) obj);
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        try {
            statusBarWindowControllerImpl.mWindowManager.removeView(statusBarWindowControllerImpl.mStatusBarWindowView);
        } catch (IllegalArgumentException e) {
            Log.e("StatusBarWindowController", "Failed to remove View from WindowManager. View was not attached", e);
        }
        StatusBarConfigurationController statusBarConfigurationController = statusBarWindowControllerImpl.mStatusBarConfigurationController;
        StatusBarWindowControllerImpl.AnonymousClass1 anonymousClass1 = statusBarWindowControllerImpl.mConfigurationListener;
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback((ConfigurationController.ConfigurationListener) anonymousClass1);
    }
}
