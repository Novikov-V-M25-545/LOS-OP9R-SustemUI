package com.android.wm.shell.dagger;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DisplayFocusResolver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDisplayFocusResolverFactory implements Provider {
    public static Optional provideDisplayFocusResolver(Transitions transitions, FocusTransitionObserver focusTransitionObserver, DesktopState desktopState, Optional optional, Optional optional2) {
        Optional optionalEmpty;
        if (optional.isPresent() && optional2.isPresent() && desktopState.canEnterDesktopMode() && DesktopExperienceFlags.ENABLE_MULTI_DISPLAY_HOME_FOCUS_BUG_FIX.isTrue()) {
            DesktopUserRepositories desktopUserRepositories = (DesktopUserRepositories) optional.get();
            DesktopTasksController desktopTasksController = (DesktopTasksController) optional2.get();
            DisplayFocusResolver displayFocusResolver = new DisplayFocusResolver();
            displayFocusResolver.transitions = transitions;
            displayFocusResolver.focusTransitionObserver = focusTransitionObserver;
            displayFocusResolver.desktopUserRepositories = desktopUserRepositories;
            displayFocusResolver.desktopTasksController = desktopTasksController;
            displayFocusResolver.userId = -1;
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(displayFocusResolver);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
