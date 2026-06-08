package com.android.systemui.statusbar.data.repository;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.display.data.repository.DisplayRepositoryImpl;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightBarControllerStoreImpl extends StatusBarPerDisplayStoreImpl {
    public final PerDisplayRepository displayScopeRepository;
    public final PerDisplayRepository displaySubComponentRepository;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass15 factory;
    public final Class instanceClass;
    public final StatusBarModeRepositoryStore statusBarModeRepositoryStore;

    public LightBarControllerStoreImpl(CoroutineScope coroutineScope, DisplayRepositoryImpl displayRepositoryImpl, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass15 anonymousClass15, PerDisplayRepository perDisplayRepository, StatusBarModeRepositoryStore statusBarModeRepositoryStore, PerDisplayRepository perDisplayRepository2) {
        super(coroutineScope, displayRepositoryImpl);
        this.factory = anonymousClass15;
        this.displayScopeRepository = perDisplayRepository;
        this.statusBarModeRepositoryStore = statusBarModeRepositoryStore;
        this.displaySubComponentRepository = perDisplayRepository2;
        this.instanceClass = LightBarControllerImpl.class;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        CoroutineScope coroutineScope;
        ReferenceSysUIDisplaySubcomponent referenceSysUIDisplaySubcomponent = (ReferenceSysUIDisplaySubcomponent) this.displaySubComponentRepository.get(i);
        if (referenceSysUIDisplaySubcomponent == null) {
            return null;
        }
        DarkIconDispatcher darkIconDispatcher = referenceSysUIDisplaySubcomponent.getDarkIconDispatcher();
        StatusBarModePerDisplayRepository statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) this.statusBarModeRepositoryStore.forDisplay(i);
        if (statusBarModePerDisplayRepository == null || (coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i)) == null) {
            return null;
        }
        LightBarControllerImpl lightBarControllerImplCreate = this.factory.create(i, coroutineScope, darkIconDispatcher, statusBarModePerDisplayRepository);
        lightBarControllerImplCreate.start();
        return lightBarControllerImplCreate;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) obj;
        lightBarControllerImpl.mDumpManager.unregisterDumpable(lightBarControllerImpl.mDumpableName);
        ((BatteryControllerImpl) lightBarControllerImpl.mBatteryController).removeCallback(lightBarControllerImpl);
        lightBarControllerImpl.mNavModeController.removeListener(lightBarControllerImpl);
    }
}
