package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.desktopmode.CloseDesktopTaskTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopModeDragAndDropTransitionHandler;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.ClientFullscreenRequestTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopMixedTransitionHandlerFactory implements Provider {
    public static Optional provideDesktopMixedTransitionHandler(Transitions transitions, FreeformTaskTransitionHandler freeformTaskTransitionHandler, CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler, ClientFullscreenRequestTransitionHandler clientFullscreenRequestTransitionHandler, Optional optional, DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, Optional optional2, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesktopState desktopState, Optional optional3, DeskSwitchTransitionHandler deskSwitchTransitionHandler) {
        Optional optionalOf;
        if (desktopState.canEnterDesktopMode() || desktopState.overridesShowAppHandle()) {
            DesktopImmersiveController desktopImmersiveController = (DesktopImmersiveController) optional.get();
            DesksTransitionObserver desksTransitionObserver = (DesksTransitionObserver) optional3.get();
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = new DesktopMixedTransitionHandler();
            desktopMixedTransitionHandler.transitions = transitions;
            desktopMixedTransitionHandler.freeformTaskTransitionHandler = freeformTaskTransitionHandler;
            desktopMixedTransitionHandler.closeDesktopTaskTransitionHandler = closeDesktopTaskTransitionHandler;
            desktopMixedTransitionHandler.desktopImmersiveController = desktopImmersiveController;
            desktopMixedTransitionHandler.clientFullscreenRequestTransitionHandler = clientFullscreenRequestTransitionHandler;
            desktopMixedTransitionHandler.desktopMinimizationTransitionHandler = desktopMinimizationTransitionHandler;
            desktopMixedTransitionHandler.desktopModeDragAndDropTransitionHandler = desktopModeDragAndDropTransitionHandler;
            desktopMixedTransitionHandler.systemModalsTransitionHandler = optional2;
            desktopMixedTransitionHandler.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
            desktopMixedTransitionHandler.desksTransitionObserver = desksTransitionObserver;
            desktopMixedTransitionHandler.deskSwitchTransitionHandler = deskSwitchTransitionHandler;
            DesktopMixedTransitionHandler.AnonymousClass1 anonymousClass1 = new DesktopMixedTransitionHandler.AnonymousClass1();
            anonymousClass1.this$0 = desktopMixedTransitionHandler;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopMixedTransitionHandler);
            desktopMixedTransitionHandler.pendingMixedTransitions = new ArrayList();
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(desktopMixedTransitionHandler);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
