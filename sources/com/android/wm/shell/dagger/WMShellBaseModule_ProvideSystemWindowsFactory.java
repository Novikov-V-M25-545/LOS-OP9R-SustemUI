package com.android.wm.shell.dagger;

import android.os.RemoteException;
import android.util.Slog;
import android.util.SparseArray;
import android.view.IWindowManager;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SystemWindows;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideSystemWindowsFactory implements Provider {
    public static SystemWindows provideSystemWindows(DisplayController displayController, IWindowManager iWindowManager) {
        SystemWindows systemWindows = new SystemWindows();
        systemWindows.mPerDisplay = new SparseArray();
        systemWindows.mViewRoots = new HashMap();
        SystemWindows.AnonymousClass1 anonymousClass1 = new SystemWindows.AnonymousClass1();
        anonymousClass1.this$0 = systemWindows;
        VarHandle.storeStoreFence();
        systemWindows.mDisplayListener = anonymousClass1;
        systemWindows.mWmService = iWindowManager;
        systemWindows.mDisplayController = displayController;
        displayController.addDisplayWindowListener(anonymousClass1);
        try {
            iWindowManager.openSession(new SystemWindows.AnonymousClass2());
            VarHandle.storeStoreFence();
            return systemWindows;
        } catch (RemoteException e) {
            Slog.e("SystemWindows", "Unable to create layer", e);
            VarHandle.storeStoreFence();
            return systemWindows;
        }
    }
}
