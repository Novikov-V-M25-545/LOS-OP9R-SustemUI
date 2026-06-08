package com.android.systemui.statusbar.core;

import android.content.Context;
import android.os.RemoteException;
import android.view.WindowInsets;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.RegisterStatusBarResult;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.CoreStartable;
import com.android.systemui.InitController;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommandQueueInitializer implements CoreStartable {
    public IStatusBarService barService;
    public CommandQueue commandQueue;
    public Lazy commandQueueCallbacksLazy;
    public Context context;
    public InitController initController;
    public NavigationBarControllerImpl navigationBarController;
    public StatusBarModeRepositoryStore statusBarModeRepository;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StatusBarModePerDisplayRepository statusBarModePerDisplayRepository;
        CommandQueue commandQueue = this.commandQueue;
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("New code path not supported when com.android.systemui.shared.status_bar_connected_displays is disabled.");
        }
        try {
            Map mapRegisterStatusBarForAllDisplays = this.barService.registerStatusBarForAllDisplays(commandQueue);
            mapRegisterStatusBarForAllDisplays.getClass();
            RegisterStatusBarResult registerStatusBarResult = (RegisterStatusBarResult) mapRegisterStatusBarForAllDisplays.get("0");
            if (registerStatusBarResult != null) {
                this.navigationBarController.createNavigationBars(registerStatusBarResult);
                int size = registerStatusBarResult.mIcons.size();
                for (int i = 0; i < size; i++) {
                    commandQueue.setIcon((String) registerStatusBarResult.mIcons.keyAt(i), (StatusBarIcon) registerStatusBarResult.mIcons.valueAt(i));
                }
            }
            for (Map.Entry entry : mapRegisterStatusBarForAllDisplays.entrySet()) {
                String str = (String) entry.getKey();
                RegisterStatusBarResult registerStatusBarResult2 = (RegisterStatusBarResult) entry.getValue();
                int i2 = Integer.parseInt(str);
                if ((registerStatusBarResult2.mTransientBarTypes & WindowInsets.Type.statusBars()) != 0 && (statusBarModePerDisplayRepository = (StatusBarModePerDisplayRepository) this.statusBarModeRepository.forDisplay(i2)) != null) {
                    StateFlowImpl stateFlowImpl = ((StatusBarModePerDisplayRepositoryImpl) statusBarModePerDisplayRepository)._isTransientShown;
                    Boolean bool = Boolean.TRUE;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, bool);
                }
                CommandQueue.Callbacks callbacks = (CommandQueue.Callbacks) this.commandQueueCallbacksLazy.get();
                callbacks.onSystemBarAttributesChanged(i2, registerStatusBarResult2.mAppearance, registerStatusBarResult2.mAppearanceRegions, registerStatusBarResult2.mNavbarColorManagedByIme, registerStatusBarResult2.mBehavior, registerStatusBarResult2.mRequestedVisibleTypes, registerStatusBarResult2.mPackageName, registerStatusBarResult2.mLetterboxDetails);
                callbacks.setImeWindowStatus(i2, registerStatusBarResult2.mImeWindowVis, registerStatusBarResult2.mImeBackDisposition, registerStatusBarResult2.mShowImeSwitcher);
                int i3 = registerStatusBarResult2.mDisabledFlags1;
                int i4 = registerStatusBarResult2.mDisabledFlags2;
                InitController initController = this.initController;
                CommandQueueInitializer$initializeStatusBarForDisplay$1 commandQueueInitializer$initializeStatusBarForDisplay$1 = new CommandQueueInitializer$initializeStatusBarForDisplay$1();
                commandQueueInitializer$initializeStatusBarForDisplay$1.this$0 = this;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$displayId = i2;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$disabledFlags1 = i3;
                commandQueueInitializer$initializeStatusBarForDisplay$1.$disabledFlags2 = i4;
                VarHandle.storeStoreFence();
                initController.addPostInitTask(commandQueueInitializer$initializeStatusBarForDisplay$1);
            }
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }
}
