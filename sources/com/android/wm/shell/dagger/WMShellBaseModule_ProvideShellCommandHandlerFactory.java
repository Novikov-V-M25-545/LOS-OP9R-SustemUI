package com.android.wm.shell.dagger;

import com.android.wm.shell.sysui.ShellCommandHandler;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.TreeMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideShellCommandHandlerFactory implements Provider {
    public static ShellCommandHandler provideShellCommandHandler() {
        ShellCommandHandler shellCommandHandler = new ShellCommandHandler();
        shellCommandHandler.mDumpables = new TreeMap();
        shellCommandHandler.mCommands = new TreeMap();
        VarHandle.storeStoreFence();
        return shellCommandHandler;
    }
}
