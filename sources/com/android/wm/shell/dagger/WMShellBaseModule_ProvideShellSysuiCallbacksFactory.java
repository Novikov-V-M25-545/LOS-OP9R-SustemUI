package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideShellSysuiCallbacksFactory implements Provider {
    public static ShellController.ShellInterfaceImpl provideShellSysuiCallbacks(ShellController shellController) {
        ShellController.ShellInterfaceImpl shellInterfaceImpl = shellController.mImpl;
        shellInterfaceImpl.getClass();
        return shellInterfaceImpl;
    }
}
