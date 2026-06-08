package com.android.wm.shell.dagger;

import android.os.Handler;
import android.view.SurfaceControl;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeMoveToDisplayTransitionHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideMoveToDisplayTransitionHandlerFactory implements Provider {
    public static DesktopModeMoveToDisplayTransitionHandler provideMoveToDisplayTransitionHandler(InteractionJankMonitor interactionJankMonitor, Handler handler, DisplayController displayController) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        DesktopModeMoveToDisplayTransitionHandler desktopModeMoveToDisplayTransitionHandler = new DesktopModeMoveToDisplayTransitionHandler();
        desktopModeMoveToDisplayTransitionHandler.animationTransaction = transaction;
        desktopModeMoveToDisplayTransitionHandler.interactionJankMonitor = interactionJankMonitor;
        desktopModeMoveToDisplayTransitionHandler.shellMainHandler = handler;
        desktopModeMoveToDisplayTransitionHandler.displayController = displayController;
        VarHandle.storeStoreFence();
        return desktopModeMoveToDisplayTransitionHandler;
    }
}
