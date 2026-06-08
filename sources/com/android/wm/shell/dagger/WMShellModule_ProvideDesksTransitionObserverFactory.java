package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesksTransitionObserverFactory implements Provider {
    public static Optional provideDesksTransitionObserver(DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, Transitions transitions, ShellController shellController, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, CoroutineScope coroutineScope, DesktopState desktopState, DesktopModeEventLogger desktopModeEventLogger) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopModeOrShowAppHandle()) {
            DesksTransitionObserver desksTransitionObserver = new DesksTransitionObserver();
            desksTransitionObserver.desktopUserRepositories = desktopUserRepositories;
            desksTransitionObserver.desksOrganizer = desksOrganizer;
            desksTransitionObserver.transitions = transitions;
            desksTransitionObserver.shellController = shellController;
            desksTransitionObserver.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
            desksTransitionObserver.mainScope = coroutineScope;
            desksTransitionObserver.desktopModeEventLogger = desktopModeEventLogger;
            desksTransitionObserver.deskTransitions = new LinkedHashMap();
            desksTransitionObserver.runningDesksTransitions = new LinkedHashMap();
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desksTransitionObserver);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
