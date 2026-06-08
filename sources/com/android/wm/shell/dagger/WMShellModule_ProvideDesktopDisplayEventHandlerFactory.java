package com.android.wm.shell.dagger;

import android.app.KeyguardManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializerImpl;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopDisplayEventHandlerFactory implements Provider {
    public static Optional provideDesktopDisplayEventHandler(ShellInit shellInit, CoroutineScope coroutineScope, ShellController shellController, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, Optional optional, Optional optional2, Optional optional3, DesktopRepositoryInitializerImpl desktopRepositoryInitializerImpl, Optional optional4, DesktopState desktopState, Transitions transitions, KeyguardManager keyguardManager) {
        Optional optionalOf;
        if (desktopState.canEnterDesktopMode()) {
            DesktopUserRepositories desktopUserRepositories = (DesktopUserRepositories) optional.get();
            DesktopTasksController desktopTasksController = (DesktopTasksController) optional2.get();
            DesktopDisplayModeController desktopDisplayModeController = (DesktopDisplayModeController) optional3.get();
            DesktopDisplayEventHandler desktopDisplayEventHandler = new DesktopDisplayEventHandler();
            desktopDisplayEventHandler.mainScope = coroutineScope;
            desktopDisplayEventHandler.shellController = shellController;
            desktopDisplayEventHandler.displayController = displayController;
            desktopDisplayEventHandler.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
            desktopDisplayEventHandler.desksOrganizer = desksOrganizer;
            desktopDisplayEventHandler.desktopRepositoryInitializer = desktopRepositoryInitializerImpl;
            desktopDisplayEventHandler.desktopUserRepositories = desktopUserRepositories;
            desktopDisplayEventHandler.desktopTasksController = desktopTasksController;
            desktopDisplayEventHandler.desktopDisplayModeController = desktopDisplayModeController;
            desktopDisplayEventHandler.desktopState = desktopState;
            desktopDisplayEventHandler.transitions = transitions;
            desktopDisplayEventHandler.keyguardManager = keyguardManager;
            DesktopDisplayEventHandler$$ExternalSyntheticLambda0 desktopDisplayEventHandler$$ExternalSyntheticLambda0 = new DesktopDisplayEventHandler$$ExternalSyntheticLambda0(0);
            desktopDisplayEventHandler$$ExternalSyntheticLambda0.f$0 = desktopDisplayEventHandler;
            VarHandle.storeStoreFence();
            DesktopDisplayEventHandler.OnDisplayAreaChangeListener onDisplayAreaChangeListener = new DesktopDisplayEventHandler.OnDisplayAreaChangeListener();
            onDisplayAreaChangeListener.onDisplayAreaChanged = desktopDisplayEventHandler$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            desktopDisplayEventHandler.onDisplayAreaChangeListener = onDisplayAreaChangeListener;
            desktopDisplayEventHandler.uniqueIdByDisplayId = new LinkedHashMap();
            desktopDisplayEventHandler.oldDpiLayoutByDisplayId = new LinkedHashMap();
            desktopDisplayEventHandler.boundsChangedByDisplayId = new LinkedHashSet();
            desktopDisplayEventHandler.stableBoundsChangedByDisplayId = new LinkedHashSet();
            desktopDisplayEventHandler.displayConfigById = new LinkedHashMap();
            DesktopDisplayEventHandler.AnonymousClass1 anonymousClass1 = new DesktopDisplayEventHandler.AnonymousClass1();
            anonymousClass1.this$0 = desktopDisplayEventHandler;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopDisplayEventHandler);
            VarHandle.storeStoreFence();
            optionalOf = Optional.of(desktopDisplayEventHandler);
        } else {
            optionalOf = Optional.empty();
        }
        optionalOf.getClass();
        return optionalOf;
    }
}
