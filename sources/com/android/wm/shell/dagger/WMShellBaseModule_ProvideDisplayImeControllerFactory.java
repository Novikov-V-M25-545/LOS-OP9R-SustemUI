package com.android.wm.shell.dagger;

import android.util.SparseArray;
import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayImeController$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideDisplayImeControllerFactory implements Provider {
    public static DisplayImeController provideDisplayImeController(IWindowManager iWindowManager, ShellInit shellInit, DisplayController displayController, DisplayInsetsController displayInsetsController, TransactionPool transactionPool) {
        DisplayImeController displayImeController = new DisplayImeController();
        displayImeController.mImePerDisplay = new SparseArray();
        displayImeController.mPositionProcessors = new ArrayList();
        displayImeController.mWmService = iWindowManager;
        displayImeController.mDisplayController = displayController;
        displayImeController.mDisplayInsetsController = displayInsetsController;
        displayImeController.mTransactionPool = transactionPool;
        DisplayImeController$$ExternalSyntheticLambda0 displayImeController$$ExternalSyntheticLambda0 = new DisplayImeController$$ExternalSyntheticLambda0();
        displayImeController$$ExternalSyntheticLambda0.f$0 = displayImeController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(displayImeController$$ExternalSyntheticLambda0, displayImeController);
        VarHandle.storeStoreFence();
        return displayImeController;
    }
}
