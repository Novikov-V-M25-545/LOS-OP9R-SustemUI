package com.android.wm.shell.dagger;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.data.persistence.DesktopPersistentRepository;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopRepositoryInitializerFactory implements Provider {
    public static DesktopRepositoryInitializerImpl provideDesktopRepositoryInitializer(DesktopPersistentRepository desktopPersistentRepository, CoroutineScope coroutineScope, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController) {
        DesktopRepositoryInitializerImpl desktopRepositoryInitializerImpl = new DesktopRepositoryInitializerImpl();
        desktopRepositoryInitializerImpl.persistentRepository = desktopPersistentRepository;
        desktopRepositoryInitializerImpl.mainCoroutineScope = coroutineScope;
        desktopRepositoryInitializerImpl.desktopConfig = desktopConfig;
        desktopRepositoryInitializerImpl.desktopState = desktopState;
        desktopRepositoryInitializerImpl.displayController = displayController;
        desktopRepositoryInitializerImpl.deskRecreationFactory = new DesktopRepositoryInitializerImpl.DefaultDeskRecreationFactory();
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        desktopRepositoryInitializerImpl._isInitialized = stateFlowImplMutableStateFlow;
        desktopRepositoryInitializerImpl.isInitialized = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        return desktopRepositoryInitializerImpl;
    }
}
