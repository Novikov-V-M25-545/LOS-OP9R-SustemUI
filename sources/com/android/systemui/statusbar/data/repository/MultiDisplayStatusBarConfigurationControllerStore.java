package com.android.systemui.statusbar.data.repository;

import android.window.DesktopExperienceFlags;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarConfigurationControllerStore extends StatusBarPerDisplayStoreImpl implements StatusBarConfigurationControllerStore {
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass1 configurationControllerFactory;
    public final DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepository;
    public final Class instanceClass;

    public MultiDisplayStatusBarConfigurationControllerStore(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DisplayWindowPropertiesRepositoryImpl displayWindowPropertiesRepositoryImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass1 anonymousClass1) {
        super(coroutineScope, displayRepositoryImpl);
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepositoryImpl;
        this.configurationControllerFactory = anonymousClass1;
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.".toString());
        }
        this.instanceClass = StatusBarConfigurationController.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        DisplayWindowProperties displayWindowProperties = this.displayWindowPropertiesRepository.get(i, 2000);
        if (displayWindowProperties == null) {
            return null;
        }
        return this.configurationControllerFactory.create(displayWindowProperties.context);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }
}
