package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.crashhandling.ShellCrashHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideShellCrashHandlerFactory implements Provider {
    public static ShellCrashHandler provideShellCrashHandler(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, HomeIntentProvider homeIntentProvider, DesktopState desktopState, Optional optional, ShellInit shellInit) {
        ShellCrashHandler shellCrashHandler = new ShellCrashHandler();
        shellCrashHandler.shellTaskOrganizer = shellTaskOrganizer;
        shellCrashHandler.homeIntentProvider = homeIntentProvider;
        shellCrashHandler.desktopState = desktopState;
        ShellCrashHandler.AnonymousClass1 anonymousClass1 = new ShellCrashHandler.AnonymousClass1();
        anonymousClass1.$tmp0 = shellCrashHandler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, shellCrashHandler);
        VarHandle.storeStoreFence();
        return shellCrashHandler;
    }
}
