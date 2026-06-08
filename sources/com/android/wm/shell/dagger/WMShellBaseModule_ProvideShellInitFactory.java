package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideShellInitFactory implements Provider {
    public static ShellInit provideShellInit() {
        return new ShellInit();
    }
}
