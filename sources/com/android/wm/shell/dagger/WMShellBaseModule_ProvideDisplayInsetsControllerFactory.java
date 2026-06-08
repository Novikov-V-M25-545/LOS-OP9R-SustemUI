package com.android.wm.shell.dagger;

import android.util.SparseArray;
import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayInsetsController$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideDisplayInsetsControllerFactory implements Provider {
    public static DisplayInsetsController provideDisplayInsetsController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, ShellExecutor shellExecutor) {
        DisplayInsetsController displayInsetsController = new DisplayInsetsController();
        displayInsetsController.mInsetsPerDisplay = new SparseArray();
        displayInsetsController.mListeners = new SparseArray();
        displayInsetsController.mGlobalListeners = new CopyOnWriteArrayList();
        displayInsetsController.mWmService = iWindowManager;
        displayInsetsController.mDisplayController = displayController;
        displayInsetsController.mMainExecutor = shellExecutor;
        DisplayInsetsController$$ExternalSyntheticLambda0 displayInsetsController$$ExternalSyntheticLambda0 = new DisplayInsetsController$$ExternalSyntheticLambda0();
        displayInsetsController$$ExternalSyntheticLambda0.f$0 = displayInsetsController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayInsetsController$$ExternalSyntheticLambda0, displayInsetsController);
        VarHandle.storeStoreFence();
        return displayInsetsController;
    }
}
