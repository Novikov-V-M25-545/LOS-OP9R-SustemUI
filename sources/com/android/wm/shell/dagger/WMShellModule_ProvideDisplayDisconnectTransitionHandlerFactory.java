package com.android.wm.shell.dagger;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.DisplayDisconnectTransitionHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDisplayDisconnectTransitionHandlerFactory implements Provider {
    public static Optional provideDisplayDisconnectTransitionHandler(ShellInit shellInit, Transitions transitions) {
        Optional optionalOf;
        if (DesktopExperienceFlags.ENABLE_DISPLAY_DISCONNECT_INTERACTION.isTrue()) {
            DisplayDisconnectTransitionHandler displayDisconnectTransitionHandler = new DisplayDisconnectTransitionHandler();
            displayDisconnectTransitionHandler.transitions = transitions;
            displayDisconnectTransitionHandler.pendingTransitions = new LinkedHashSet();
            DisplayDisconnectTransitionHandler.AnonymousClass1 anonymousClass1 = new DisplayDisconnectTransitionHandler.AnonymousClass1();
            anonymousClass1.this$0 = displayDisconnectTransitionHandler;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, displayDisconnectTransitionHandler);
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(displayDisconnectTransitionHandler);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
