package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideRecentsTransitionHandlerFactory implements Provider {
    public static RecentsTransitionHandler provideRecentsTransitionHandler(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, Optional optional, DisplayController displayController, DesksOrganizer desksOrganizer, Optional optional2) {
        RecentTasksController recentTasksController = (RecentTasksController) optional.orElse(null);
        RecentsTransitionHandler recentsTransitionHandler = new RecentsTransitionHandler();
        recentsTransitionHandler.mControllers = new ArrayList();
        recentsTransitionHandler.mStateListeners = new ArrayList();
        recentsTransitionHandler.mFinishTransactionSupplier = null;
        recentsTransitionHandler.mMixers = new ArrayList();
        recentsTransitionHandler.mShellTaskOrganizer = shellTaskOrganizer;
        recentsTransitionHandler.mTransitions = transitions;
        recentsTransitionHandler.mExecutor = transitions.mMainExecutor;
        recentsTransitionHandler.mRecentTasksController = recentTasksController;
        recentsTransitionHandler.mDisplayController = displayController;
        recentsTransitionHandler.mDesksOrganizer = desksOrganizer;
        recentsTransitionHandler.mBubbleController = optional2;
        if (recentTasksController == null) {
            VarHandle.storeStoreFence();
            return recentsTransitionHandler;
        }
        RecentsTransitionHandler$$ExternalSyntheticLambda0 recentsTransitionHandler$$ExternalSyntheticLambda0 = new RecentsTransitionHandler$$ExternalSyntheticLambda0(0);
        recentsTransitionHandler$$ExternalSyntheticLambda0.f$0 = recentsTransitionHandler;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(recentsTransitionHandler$$ExternalSyntheticLambda0, recentsTransitionHandler);
        VarHandle.storeStoreFence();
        return recentsTransitionHandler;
    }
}
