package com.android.wm.shell.dagger;

import android.util.ArrayMap;
import android.util.SparseBooleanArray;
import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideTaskStackTransitionObserverFactory implements Provider {
    public static TaskStackTransitionObserver provideTaskStackTransitionObserver(ShellInit shellInit, Lazy lazy, ShellCommandHandler shellCommandHandler, Lazy lazy2) {
        TaskStackTransitionObserver taskStackTransitionObserver = new TaskStackTransitionObserver();
        taskStackTransitionObserver.shellTaskOrganizer = lazy;
        taskStackTransitionObserver.shellCommandHandler = shellCommandHandler;
        taskStackTransitionObserver.transitions = lazy2;
        taskStackTransitionObserver.visibleTasks = new ArrayList();
        new ArrayList();
        taskStackTransitionObserver.taskStackTransitionObserverListeners = new ArrayMap();
        new SparseBooleanArray();
        TaskStackTransitionObserver.AnonymousClass1 anonymousClass1 = new TaskStackTransitionObserver.AnonymousClass1();
        anonymousClass1.$tmp0 = taskStackTransitionObserver;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, taskStackTransitionObserver);
        VarHandle.storeStoreFence();
        return taskStackTransitionObserver;
    }
}
