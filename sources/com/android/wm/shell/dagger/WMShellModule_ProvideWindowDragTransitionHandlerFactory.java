package com.android.wm.shell.dagger;

import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.WindowDragTransitionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideWindowDragTransitionHandlerFactory implements Provider {
    public static WindowDragTransitionHandler provideWindowDragTransitionHandler(MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController) {
        WindowDragTransitionHandler windowDragTransitionHandler = new WindowDragTransitionHandler();
        windowDragTransitionHandler.multiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        VarHandle.storeStoreFence();
        return windowDragTransitionHandler;
    }
}
