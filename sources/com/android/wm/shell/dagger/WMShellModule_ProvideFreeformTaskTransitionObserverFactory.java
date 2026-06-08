package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionObserver$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFreeformTaskTransitionObserverFactory implements Provider {
    public static FreeformTaskTransitionObserver provideFreeformTaskTransitionObserver(ShellInit shellInit, Transitions transitions, Optional optional, WindowDecorViewModel windowDecorViewModel, Optional optional2, FocusTransitionObserver focusTransitionObserver, DesksOrganizer desksOrganizer, Optional optional3, DesktopState desktopState, Optional optional4, Optional optional5, Optional optional6, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver) {
        FreeformTaskTransitionObserver freeformTaskTransitionObserver = new FreeformTaskTransitionObserver();
        freeformTaskTransitionObserver.mTransitionToTaskInfo = new HashMap();
        freeformTaskTransitionObserver.mPendingHiddenTasks = new HashMap();
        freeformTaskTransitionObserver.mTransitions = transitions;
        freeformTaskTransitionObserver.mDesktopImmersiveController = optional;
        freeformTaskTransitionObserver.mWindowDecorViewModel = windowDecorViewModel;
        freeformTaskTransitionObserver.mTaskChangeListener = optional2;
        freeformTaskTransitionObserver.mFocusTransitionObserver = focusTransitionObserver;
        freeformTaskTransitionObserver.mDesksOrganizer = desksOrganizer;
        freeformTaskTransitionObserver.mDesksTransitionObserver = optional3;
        freeformTaskTransitionObserver.mDesktopImeHandler = optional4;
        freeformTaskTransitionObserver.mDesktopBackNavTransitionObserver = optional5;
        freeformTaskTransitionObserver.mDesktopInOrderTransitionObserver = optional6;
        freeformTaskTransitionObserver.mDesktopModeLoggerTransitionObserver = desktopModeLoggerTransitionObserver;
        if (!desktopState.isFreeformEnabled() && !desktopState.overridesShowAppHandle()) {
            VarHandle.storeStoreFence();
            return freeformTaskTransitionObserver;
        }
        FreeformTaskTransitionObserver$$ExternalSyntheticLambda0 freeformTaskTransitionObserver$$ExternalSyntheticLambda0 = new FreeformTaskTransitionObserver$$ExternalSyntheticLambda0();
        freeformTaskTransitionObserver$$ExternalSyntheticLambda0.f$0 = freeformTaskTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(freeformTaskTransitionObserver$$ExternalSyntheticLambda0, freeformTaskTransitionObserver);
        VarHandle.storeStoreFence();
        return freeformTaskTransitionObserver;
    }
}
