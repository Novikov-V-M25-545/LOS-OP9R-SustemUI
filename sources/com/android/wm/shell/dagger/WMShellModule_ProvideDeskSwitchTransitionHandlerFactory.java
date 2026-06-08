package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDeskSwitchTransitionHandlerFactory implements Provider {
    public static DeskSwitchTransitionHandler provideDeskSwitchTransitionHandler(Context context, DesktopUserRepositories desktopUserRepositories, DesktopState desktopState, Transitions transitions, DisplayController displayController) {
        DeskSwitchTransitionHandler$$ExternalSyntheticLambda0 deskSwitchTransitionHandler$$ExternalSyntheticLambda0 = new DeskSwitchTransitionHandler$$ExternalSyntheticLambda0();
        DeskSwitchTransitionHandler deskSwitchTransitionHandler = new DeskSwitchTransitionHandler();
        deskSwitchTransitionHandler.context = context;
        deskSwitchTransitionHandler.desktopUserRepositories = desktopUserRepositories;
        deskSwitchTransitionHandler.desktopState = desktopState;
        deskSwitchTransitionHandler.transitions = transitions;
        deskSwitchTransitionHandler.displayController = displayController;
        deskSwitchTransitionHandler.transactionProvider = deskSwitchTransitionHandler$$ExternalSyntheticLambda0;
        deskSwitchTransitionHandler.pendingTransitions = new LinkedHashMap();
        VarHandle.storeStoreFence();
        return deskSwitchTransitionHandler;
    }
}
