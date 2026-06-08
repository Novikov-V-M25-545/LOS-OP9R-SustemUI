package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopModeLoggerTransitionObserverFactory implements Provider {
    public static DesktopModeLoggerTransitionObserver provideDesktopModeLoggerTransitionObserver(ShellInit shellInit, DesktopModeEventLogger desktopModeEventLogger, Optional optional, DesktopState desktopState, DesksOrganizer desksOrganizer) {
        DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver = new DesktopModeLoggerTransitionObserver();
        desktopModeLoggerTransitionObserver.desktopModeEventLogger = desktopModeEventLogger;
        desktopModeLoggerTransitionObserver.desktopTasksLimiter = optional;
        desktopModeLoggerTransitionObserver.desksOrganizer = desksOrganizer;
        if (desktopState.canEnterDesktopMode()) {
            DesktopModeLoggerTransitionObserver.AnonymousClass1 anonymousClass1 = new DesktopModeLoggerTransitionObserver.AnonymousClass1();
            anonymousClass1.$tmp0 = desktopModeLoggerTransitionObserver;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(anonymousClass1, desktopModeLoggerTransitionObserver);
        }
        desktopModeLoggerTransitionObserver.visibleFreeformTaskChanges = new SparseArray();
        desktopModeLoggerTransitionObserver.tasksSavedForRecents = new SparseArray();
        VarHandle.storeStoreFence();
        return desktopModeLoggerTransitionObserver;
    }
}
