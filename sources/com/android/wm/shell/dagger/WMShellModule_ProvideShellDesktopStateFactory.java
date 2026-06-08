package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopStateImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideShellDesktopStateFactory implements Provider {
    public static ShellDesktopStateImpl provideShellDesktopState(DesktopState desktopState, DesktopUserRepositories desktopUserRepositories, FocusTransitionObserver focusTransitionObserver, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer) {
        ShellDesktopStateImpl shellDesktopStateImpl = new ShellDesktopStateImpl();
        shellDesktopStateImpl.desktopState = desktopState;
        shellDesktopStateImpl.desktopUserRepositories = desktopUserRepositories;
        shellDesktopStateImpl.focusTransitionObserver = focusTransitionObserver;
        shellDesktopStateImpl.shellController = shellController;
        shellDesktopStateImpl.shellTaskOrganizer = shellTaskOrganizer;
        VarHandle.storeStoreFence();
        return shellDesktopStateImpl;
    }
}
