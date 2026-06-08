package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopImeHandlerFactory implements Provider {
    public static Optional provideDesktopImeHandler(Optional optional, FocusTransitionObserver focusTransitionObserver, DisplayImeController displayImeController, Optional optional2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Context context, ShellInit shellInit, DesktopState desktopState) {
        Optional optionalOf;
        if (desktopState.canEnterDesktopMode()) {
            DesktopUserRepositories desktopUserRepositories = (DesktopUserRepositories) optional.get();
            DesktopImeHandler desktopImeHandler = new DesktopImeHandler();
            desktopImeHandler.userRepositories = desktopUserRepositories;
            desktopImeHandler.focusTransitionObserver = focusTransitionObserver;
            desktopImeHandler.shellTaskOrganizer = shellTaskOrganizer;
            desktopImeHandler.displayImeController = displayImeController;
            desktopImeHandler.desktopModeWindowDecorViewModel = optional2;
            desktopImeHandler.displayController = displayController;
            desktopImeHandler.transitions = transitions;
            desktopImeHandler.mainExecutor = shellExecutor;
            desktopImeHandler.animExecutor = shellExecutor2;
            desktopImeHandler.context = context;
            DesktopImeHandler.AnonymousClass1 anonymousClass1 = new DesktopImeHandler.AnonymousClass1(0);
            anonymousClass1.$tmp0 = desktopImeHandler;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopImeHandler);
            desktopImeHandler.taskToImeTarget = new LinkedHashMap();
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(desktopImeHandler);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
