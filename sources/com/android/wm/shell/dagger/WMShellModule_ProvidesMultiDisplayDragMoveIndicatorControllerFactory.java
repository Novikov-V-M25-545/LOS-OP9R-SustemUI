package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorSurface;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvidesMultiDisplayDragMoveIndicatorControllerFactory implements Provider {
    public static MultiDisplayDragMoveIndicatorController providesMultiDisplayDragMoveIndicatorController(DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, MultiDisplayDragMoveIndicatorSurface.Factory factory, ShellDesktopState shellDesktopState) {
        MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController = new MultiDisplayDragMoveIndicatorController();
        multiDisplayDragMoveIndicatorController.displayController = displayController;
        multiDisplayDragMoveIndicatorController.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        multiDisplayDragMoveIndicatorController.indicatorSurfaceFactory = factory;
        multiDisplayDragMoveIndicatorController.shellDesktopState = shellDesktopState;
        multiDisplayDragMoveIndicatorController.dragIndicators = new LinkedHashMap();
        VarHandle.storeStoreFence();
        return multiDisplayDragMoveIndicatorController;
    }
}
