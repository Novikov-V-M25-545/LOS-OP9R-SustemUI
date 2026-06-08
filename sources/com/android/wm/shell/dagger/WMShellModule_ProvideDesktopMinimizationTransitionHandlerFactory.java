package com.android.wm.shell.dagger;

import android.os.Handler;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopMinimizationTransitionHandlerFactory implements Provider {
    public static DesktopMinimizationTransitionHandler provideDesktopMinimizationTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, DisplayController displayController, Handler handler) {
        DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler = new DesktopMinimizationTransitionHandler();
        desktopMinimizationTransitionHandler.mainExecutor = shellExecutor;
        desktopMinimizationTransitionHandler.animExecutor = shellExecutor2;
        desktopMinimizationTransitionHandler.displayController = displayController;
        desktopMinimizationTransitionHandler.animHandler = handler;
        VarHandle.storeStoreFence();
        return desktopMinimizationTransitionHandler;
    }
}
