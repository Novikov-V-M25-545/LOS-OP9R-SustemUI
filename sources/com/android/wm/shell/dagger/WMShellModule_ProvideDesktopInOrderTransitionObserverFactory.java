package com.android.wm.shell.dagger;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopInOrderTransitionObserverFactory implements Provider {
    public static Optional provideDesktopInOrderTransitionObserver(Optional optional, FocusTransitionObserver focusTransitionObserver, Optional optional2, DesktopState desktopState, Optional optional3, Optional optional4, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, Optional optional5) {
        Optional optionalEmpty;
        if (DesktopExperienceFlags.ENABLE_INORDER_TRANSITION_CALLBACKS_FOR_DESKTOP.isTrue() && DesktopExperienceFlags.ENABLE_WINDOWING_TRANSITION_HANDLERS_OBSERVERS.isTrue() && desktopState.canEnterDesktopMode()) {
            DesktopInOrderTransitionObserver desktopInOrderTransitionObserver = new DesktopInOrderTransitionObserver();
            desktopInOrderTransitionObserver.desktopImmersiveController = optional;
            desktopInOrderTransitionObserver.focusTransitionObserver = focusTransitionObserver;
            desktopInOrderTransitionObserver.desksTransitionObserver = optional2;
            desktopInOrderTransitionObserver.desktopImeHandler = optional3;
            desktopInOrderTransitionObserver.desktopBackNavTransitionObserver = optional4;
            desktopInOrderTransitionObserver.desktopModeLoggerTransitionObserver = desktopModeLoggerTransitionObserver;
            desktopInOrderTransitionObserver.displayFocusResolver = optional5;
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopInOrderTransitionObserver);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
