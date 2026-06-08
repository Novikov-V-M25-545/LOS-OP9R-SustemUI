package com.android.wm.shell.dagger;

import android.animation.RectEvaluator;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopImmersiveController$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopImmersiveControllerFactory implements Provider {
    public static Optional provideDesktopImmersiveController(ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellCommandHandler shellCommandHandler, DesktopState desktopState) {
        Optional optionalEmpty;
        if (desktopState.canEnterDesktopModeOrShowAppHandle()) {
            DesktopImmersiveController$$ExternalSyntheticLambda0 desktopImmersiveController$$ExternalSyntheticLambda0 = new DesktopImmersiveController$$ExternalSyntheticLambda0();
            DesktopImmersiveController desktopImmersiveController = new DesktopImmersiveController();
            desktopImmersiveController.transitions = transitions;
            desktopImmersiveController.desktopUserRepositories = desktopUserRepositories;
            desktopImmersiveController.displayController = displayController;
            desktopImmersiveController.shellTaskOrganizer = shellTaskOrganizer;
            desktopImmersiveController.shellCommandHandler = shellCommandHandler;
            desktopImmersiveController.transactionSupplier = desktopImmersiveController$$ExternalSyntheticLambda0;
            desktopImmersiveController.pendingImmersiveTransitions = new ArrayList();
            desktopImmersiveController.rectEvaluator = new RectEvaluator();
            DesktopImmersiveController.AnonymousClass2 anonymousClass2 = new DesktopImmersiveController.AnonymousClass2();
            anonymousClass2.this$0 = desktopImmersiveController;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass2, desktopImmersiveController);
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopImmersiveController);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
