package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.OverviewToDesktopTransitionObserver;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideOverviewToDesktopTransitionObserverFactory implements Provider {
    public static OverviewToDesktopTransitionObserver provideOverviewToDesktopTransitionObserver(ShellInit shellInit, Transitions transitions) {
        OverviewToDesktopTransitionObserver overviewToDesktopTransitionObserver = new OverviewToDesktopTransitionObserver();
        overviewToDesktopTransitionObserver.transitions = transitions;
        overviewToDesktopTransitionObserver.transitionToCallback = new LinkedHashMap();
        OverviewToDesktopTransitionObserver.AnonymousClass1 anonymousClass1 = new OverviewToDesktopTransitionObserver.AnonymousClass1();
        anonymousClass1.$tmp0 = overviewToDesktopTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, overviewToDesktopTransitionObserver);
        VarHandle.storeStoreFence();
        return overviewToDesktopTransitionObserver;
    }
}
