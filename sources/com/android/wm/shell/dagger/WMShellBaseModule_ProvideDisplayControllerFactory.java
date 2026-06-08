package com.android.wm.shell.dagger;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.util.SparseArray;
import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayChangeController$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.DisplayChangeController.DisplayChangeWindowControllerImpl;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayController$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.DisplayController.DisplayWindowListenerImpl;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideDisplayControllerFactory implements Provider {
    public static DisplayController provideDisplayController(Context context, IWindowManager iWindowManager, ShellInit shellInit, ShellExecutor shellExecutor, DisplayManager displayManager, DesktopState desktopState) {
        DisplayController displayController = new DisplayController();
        displayController.mDisplays = new SparseArray();
        displayController.mDisplayChangedListeners = new ArrayList();
        displayController.mMainExecutor = shellExecutor;
        displayController.mContext = context;
        displayController.mWmService = iWindowManager;
        displayController.mDisplayManager = displayManager;
        displayController.mDesktopState = desktopState;
        DisplayChangeController displayChangeController = new DisplayChangeController();
        displayChangeController.mDisplayChangeListener = new CopyOnWriteArrayList();
        displayChangeController.mDisplayController = displayController;
        displayChangeController.mMainExecutor = shellExecutor;
        displayChangeController.mWmService = iWindowManager;
        displayChangeController.mControllerImpl = displayChangeController.new DisplayChangeWindowControllerImpl();
        DisplayChangeController$$ExternalSyntheticLambda0 displayChangeController$$ExternalSyntheticLambda0 = new DisplayChangeController$$ExternalSyntheticLambda0();
        displayChangeController$$ExternalSyntheticLambda0.f$0 = displayChangeController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayChangeController$$ExternalSyntheticLambda0, displayChangeController);
        VarHandle.storeStoreFence();
        displayController.mChangeController = displayChangeController;
        displayController.mDisplayContainerListener = displayController.new DisplayWindowListenerImpl();
        DisplayController$$ExternalSyntheticLambda0 displayController$$ExternalSyntheticLambda0 = new DisplayController$$ExternalSyntheticLambda0();
        displayController$$ExternalSyntheticLambda0.f$0 = displayController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayController$$ExternalSyntheticLambda0, displayController);
        VarHandle.storeStoreFence();
        return displayController;
    }
}
