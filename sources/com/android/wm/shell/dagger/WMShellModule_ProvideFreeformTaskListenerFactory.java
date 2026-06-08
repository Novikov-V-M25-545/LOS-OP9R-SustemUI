package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskListener;
import com.android.wm.shell.freeform.FreeformTaskListener$$ExternalSyntheticLambda3;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideFreeformTaskListenerFactory implements Provider {
    public static FreeformTaskListener provideFreeformTaskListener(ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Optional optional, Optional optional2, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, LaunchAdjacentController launchAdjacentController, WindowDecorViewModel windowDecorViewModel, Optional optional3, DesktopState desktopState) {
        FreeformTaskListener freeformTaskListener = new FreeformTaskListener();
        freeformTaskListener.mTasks = new SparseArray();
        freeformTaskListener.mShellTaskOrganizer = shellTaskOrganizer;
        freeformTaskListener.mWindowDecorationViewModel = windowDecorViewModel;
        freeformTaskListener.mDesktopUserRepositories = optional;
        freeformTaskListener.mDesktopTasksController = optional2;
        freeformTaskListener.mDesktopModeLoggerTransitionObserver = desktopModeLoggerTransitionObserver;
        freeformTaskListener.mLaunchAdjacentController = launchAdjacentController;
        freeformTaskListener.mTaskChangeListener = optional3;
        freeformTaskListener.mDesktopState = desktopState;
        if (!desktopState.isFreeformEnabled() && !desktopState.overridesShowAppHandle()) {
            VarHandle.storeStoreFence();
            return freeformTaskListener;
        }
        FreeformTaskListener$$ExternalSyntheticLambda3 freeformTaskListener$$ExternalSyntheticLambda3 = new FreeformTaskListener$$ExternalSyntheticLambda3();
        freeformTaskListener$$ExternalSyntheticLambda3.f$0 = freeformTaskListener;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(freeformTaskListener$$ExternalSyntheticLambda3, freeformTaskListener);
        VarHandle.storeStoreFence();
        return freeformTaskListener;
    }
}
