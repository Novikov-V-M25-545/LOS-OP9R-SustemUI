package com.android.wm.shell.dagger.pip;

import android.window.DesktopExperienceFlags;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.desktopmode.DesktopPipTransitionController;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Pip2Module_ProvideDesktopPipTransitionControllerFactory implements Provider {
    public static Optional provideDesktopPipTransitionController(ShellTaskOrganizer shellTaskOrganizer, Optional optional, Optional optional2, PipDesktopState pipDesktopState, DesktopState desktopState) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopMode() && DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue()) {
            DesktopTasksController desktopTasksController = (DesktopTasksController) optional.get();
            DesktopUserRepositories desktopUserRepositories = (DesktopUserRepositories) optional2.get();
            DesktopPipTransitionController desktopPipTransitionController = new DesktopPipTransitionController();
            desktopPipTransitionController.shellTaskOrganizer = shellTaskOrganizer;
            desktopPipTransitionController.desktopTasksController = desktopTasksController;
            desktopPipTransitionController.desktopUserRepositories = desktopUserRepositories;
            desktopPipTransitionController.pipDesktopState = pipDesktopState;
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopPipTransitionController);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
