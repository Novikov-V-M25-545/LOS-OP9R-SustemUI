package com.android.wm.shell.dagger;

import android.window.DesktopModeFlags;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideSystemModalsTransitionHandlerFactory implements Provider {
    public static Optional provideSystemModalsTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopState desktopState) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopMode() && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_MODALS_POLICY.isTrue() && DesktopModeFlags.ENABLE_DESKTOP_SYSTEM_DIALOGS_TRANSITIONS.isTrue()) {
            SystemModalsTransitionHandler systemModalsTransitionHandler = new SystemModalsTransitionHandler();
            systemModalsTransitionHandler.mainExecutor = shellExecutor;
            systemModalsTransitionHandler.animExecutor = shellExecutor2;
            systemModalsTransitionHandler.transitions = transitions;
            systemModalsTransitionHandler.desktopUserRepositories = desktopUserRepositories;
            systemModalsTransitionHandler.desktopModeCompatPolicy = desktopModeCompatPolicy;
            systemModalsTransitionHandler.showingSystemModalsIds = new LinkedHashSet();
            SystemModalsTransitionHandler.AnonymousClass1 anonymousClass1 = new SystemModalsTransitionHandler.AnonymousClass1(0);
            anonymousClass1.this$0 = systemModalsTransitionHandler;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, systemModalsTransitionHandler);
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(systemModalsTransitionHandler);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
