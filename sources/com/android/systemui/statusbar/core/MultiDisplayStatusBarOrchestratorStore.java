package com.android.systemui.statusbar.core;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractor;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractorImpl;
import com.android.systemui.statusbar.domain.interactor.StatusBarIconRefreshInteractorImpl$configurationListener$1;
import com.android.systemui.statusbar.phone.AutoHideController;
import com.android.systemui.statusbar.phone.AutoHideControllerStore;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStatePerDisplayRepository;
import com.android.systemui.statusbar.window.data.repository.StatusBarWindowStateRepositoryStoreImpl;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayStatusBarOrchestratorStore extends StatusBarPerDisplayStoreImpl {
    public AutoHideControllerStore autoHideControllerStore;
    public PerDisplayRepository displayScopeRepository;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass171 factory;
    public StatusBarInitializerStore initializerStore;
    public Class instanceClass;
    public PerDisplayRepository statusBarIconRefreshInteractor;
    public StatusBarModeRepositoryStore statusBarModeRepositoryStore;
    public StatusBarWindowControllerStore statusBarWindowControllerStore;
    public StatusBarWindowStateRepositoryStoreImpl statusBarWindowStateRepositoryStore;

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Object createInstanceForDisplay(int i) {
        StatusBarInitializer statusBarInitializer;
        StatusBarWindowController statusBarWindowController;
        AutoHideController autoHideController;
        CoroutineScope coroutineScope;
        StatusBarIconRefreshInteractor statusBarIconRefreshInteractor;
        StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepositoryCreate;
        StatusBarWindowStatePerDisplayRepository statusBarWindowStatePerDisplayRepository;
        StatusBarModePerDisplayRepository statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) this.statusBarModeRepositoryStore.forDisplay(i);
        if (statusBarModePerDisplayRepository == null || (statusBarInitializer = (StatusBarInitializer) this.initializerStore.forDisplay(i)) == null || (statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(i)) == null || (autoHideController = (AutoHideController) this.autoHideControllerStore.forDisplay(i)) == null || (coroutineScope = (CoroutineScope) this.displayScopeRepository.get(i)) == null || (statusBarIconRefreshInteractor = (StatusBarIconRefreshInteractor) this.statusBarIconRefreshInteractor.get(i)) == null) {
            return null;
        }
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass171 anonymousClass171 = this.factory;
        StatusBarWindowStateRepositoryStoreImpl statusBarWindowStateRepositoryStoreImpl = this.statusBarWindowStateRepositoryStore;
        synchronized (statusBarWindowStateRepositoryStoreImpl.repositoryCache) {
            try {
                WeakReference weakReference = (WeakReference) statusBarWindowStateRepositoryStoreImpl.repositoryCache.get(Integer.valueOf(i));
                if (weakReference == null || (statusBarWindowStatePerDisplayRepositoryCreate = (StatusBarWindowStatePerDisplayRepository) weakReference.get()) == null) {
                    statusBarWindowStatePerDisplayRepositoryCreate = statusBarWindowStateRepositoryStoreImpl.factory.create(i);
                    statusBarWindowStateRepositoryStoreImpl.repositoryCache.put(Integer.valueOf(i), new WeakReference(statusBarWindowStatePerDisplayRepositoryCreate));
                }
                statusBarWindowStatePerDisplayRepository = statusBarWindowStatePerDisplayRepositoryCreate;
            } catch (Throwable th) {
                throw th;
            }
        }
        return anonymousClass171.create(i, coroutineScope, statusBarWindowStatePerDisplayRepository, statusBarModePerDisplayRepository, statusBarInitializer, statusBarWindowController, statusBarIconRefreshInteractor, autoHideController);
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final Class getInstanceClass() {
        return this.instanceClass;
    }

    @Override // com.android.systemui.statusbar.data.repository.StatusBarPerDisplayStoreImpl
    public final void onDisplayRemovalAction(Object obj) {
        StatusBarOrchestrator statusBarOrchestrator = (StatusBarOrchestrator) obj;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        statusBarOrchestrator.dumpManager.unregisterDumpable(statusBarOrchestrator.dumpableName);
        StatusBarIconRefreshInteractorImpl statusBarIconRefreshInteractorImpl = (StatusBarIconRefreshInteractorImpl) statusBarOrchestrator.statusBarIconRefreshInteractor;
        StatusBarConfigurationController statusBarConfigurationController = statusBarIconRefreshInteractorImpl.statusBarConfigurationController;
        StatusBarIconRefreshInteractorImpl$configurationListener$1 statusBarIconRefreshInteractorImpl$configurationListener$1 = statusBarIconRefreshInteractorImpl.configurationListener;
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback((ConfigurationController.ConfigurationListener) statusBarIconRefreshInteractorImpl$configurationListener$1);
        Job job = statusBarOrchestrator.startJob;
        if (job != null) {
            job.cancel(null);
        }
        statusBarOrchestrator.startJob = null;
    }
}
