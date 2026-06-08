package com.android.wm.shell.dagger;

import android.app.ActivityManager;
import android.window.DesktopModeFlags;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopTasksLimiter;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopTasksLimiterFactory implements Provider {
    public static Optional provideDesktopTasksLimiter(Transitions transitions, DesktopUserRepositories desktopUserRepositories, ShellTaskOrganizer shellTaskOrganizer, DesksOrganizer desksOrganizer, DesktopConfig desktopConfig, DesktopState desktopState, Optional optional) {
        Optional optionalEmpty;
        int iIntValue;
        if (desktopState.canEnterDesktopMode() && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_TASK_LIMIT.isTrue()) {
            int i = ((DesktopConfigImpl) desktopConfig).maxTaskLimit;
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = (DesktopMixedTransitionHandler) optional.get();
            Integer numValueOf = i <= 0 ? null : Integer.valueOf(i);
            DesktopTasksLimiter desktopTasksLimiter = new DesktopTasksLimiter();
            desktopTasksLimiter.transitions = transitions;
            desktopTasksLimiter.desktopUserRepositories = desktopUserRepositories;
            desktopTasksLimiter.shellTaskOrganizer = shellTaskOrganizer;
            desktopTasksLimiter.desksOrganizer = desksOrganizer;
            desktopTasksLimiter.desktopMixedTransitionHandler = desktopMixedTransitionHandler;
            desktopTasksLimiter.maxTasksLimit = numValueOf;
            DesktopTasksLimiter.MinimizeTransitionObserver minimizeTransitionObserver = new DesktopTasksLimiter.MinimizeTransitionObserver();
            minimizeTransitionObserver.this$0 = desktopTasksLimiter;
            minimizeTransitionObserver.pendingTaskLimitTransitionTokens = new LinkedHashMap();
            minimizeTransitionObserver.pendingTransitionTokensAndTasks = new LinkedHashMap();
            minimizeTransitionObserver.activeTransitionTokensAndTasks = new LinkedHashMap();
            minimizeTransitionObserver.pendingUnminimizeTransitionTokensAndTasks = new LinkedHashMap();
            minimizeTransitionObserver.activeUnminimizeTransitionTokensAndTasks = new LinkedHashMap();
            VarHandle.storeStoreFence();
            desktopTasksLimiter.minimizeTransitionObserver = minimizeTransitionObserver;
            DesktopTasksLimiter.LeftoverMinimizedTasksRemover leftoverMinimizedTasksRemover = new DesktopTasksLimiter.LeftoverMinimizedTasksRemover();
            leftoverMinimizedTasksRemover.this$0 = desktopTasksLimiter;
            VarHandle.storeStoreFence();
            if (numValueOf != null && (iIntValue = numValueOf.intValue()) <= 0) {
                throw new IllegalArgumentException(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(iIntValue, "DesktopTasksLimiter: maxTasksLimit should be greater than 0. Current value: ", ".").toString());
            }
            transitions.registerObserver(minimizeTransitionObserver);
            desktopTasksLimiter.userId = ActivityManager.getCurrentUser();
            desktopUserRepositories.getCurrent().activeTasksListeners.add(leftoverMinimizedTasksRemover);
            if (numValueOf != null) {
                DesktopTasksLimiter.logV("Starting limiter with a maximum of %d tasks", numValueOf);
            } else {
                DesktopTasksLimiter.logV("Starting limiter without the task limit", new Object[0]);
            }
            VarHandle.storeStoreFence();
            optionalEmpty = Optional.of(desktopTasksLimiter);
        } else {
            optionalEmpty = Optional.empty();
        }
        optionalEmpty.getClass();
        return optionalEmpty;
    }
}
