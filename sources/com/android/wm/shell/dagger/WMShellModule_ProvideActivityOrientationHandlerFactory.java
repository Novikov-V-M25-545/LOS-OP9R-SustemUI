package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideActivityOrientationHandlerFactory implements Provider {
    public static Optional provideActivityOrientationHandler(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, TaskStackListenerImpl taskStackListenerImpl, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, DesktopState desktopState) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopMode()) {
            DesktopActivityOrientationChangeHandler desktopActivityOrientationChangeHandler = new DesktopActivityOrientationChangeHandler();
            desktopActivityOrientationChangeHandler.shellTaskOrganizer = shellTaskOrganizer;
            desktopActivityOrientationChangeHandler.taskStackListener = taskStackListenerImpl;
            desktopActivityOrientationChangeHandler.resizeHandler = toggleResizeDesktopTaskTransitionHandler;
            desktopActivityOrientationChangeHandler.desktopUserRepositories = desktopUserRepositories;
            desktopActivityOrientationChangeHandler.displayController = displayController;
            if (desktopState.canEnterDesktopMode()) {
                DesktopActivityOrientationChangeHandler.AnonymousClass1 anonymousClass1 = new DesktopActivityOrientationChangeHandler.AnonymousClass1();
                anonymousClass1.this$0 = desktopActivityOrientationChangeHandler;
                VarHandle.storeStoreFence();
                shellInit.addInitCallback(anonymousClass1, desktopActivityOrientationChangeHandler);
            }
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopActivityOrientationChangeHandler);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
