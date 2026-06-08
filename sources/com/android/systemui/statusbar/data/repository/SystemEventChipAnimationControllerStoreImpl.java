package com.android.systemui.statusbar.data.repository;

import android.window.DesktopExperienceFlags;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.events.SystemEventChipAnimationController;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemEventChipAnimationControllerStoreImpl extends StatusBarPerDisplayStoreImpl {
    public final DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass176 factory;
    public final Class instanceClass;
    public final StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore;
    public final StatusBarWindowControllerStore statusBarWindowControllerStore;

    public SystemEventChipAnimationControllerStoreImpl(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass176 anonymousClass176, DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, StatusBarWindowControllerStore statusBarWindowControllerStore, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        super(coroutineScope, displayRepositoryImpl);
        this.factory = anonymousClass176;
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepositoryImpl;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
        this.statusBarContentInsetsProviderStore = statusBarContentInsetsProviderStore;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.".toString());
        }
        this.instanceClass = SystemEventChipAnimationController.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarWindowController statusBarWindowController;
        StatusBarContentInsetsProvider statusBarContentInsetsProvider;
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null || (statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(i)) == null || (statusBarContentInsetsProvider = (StatusBarContentInsetsProvider) this.statusBarContentInsetsProviderStore.forDisplay(i)) == null) {
            return null;
        }
        return this.factory.create(displayWindowProperties.context, statusBarWindowController, statusBarContentInsetsProvider);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        ((SystemEventChipAnimationController) obj).stop();
    }
}
