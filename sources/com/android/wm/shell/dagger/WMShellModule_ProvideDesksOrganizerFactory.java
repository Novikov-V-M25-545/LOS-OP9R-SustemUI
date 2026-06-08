package com.android.wm.shell.dagger;

import android.util.SparseArray;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesksOrganizerFactory implements Provider {
    public static RootTaskDesksOrganizer provideDesksOrganizer(ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, LaunchAdjacentController launchAdjacentController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, Optional optional) {
        RootTaskDesksOrganizer rootTaskDesksOrganizer = new RootTaskDesksOrganizer();
        rootTaskDesksOrganizer.shellTaskOrganizer = shellTaskOrganizer;
        rootTaskDesksOrganizer.launchAdjacentController = launchAdjacentController;
        rootTaskDesksOrganizer.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        rootTaskDesksOrganizer.taskChangeListener = optional;
        rootTaskDesksOrganizer.createDeskRootRequests = new ArrayList();
        rootTaskDesksOrganizer.deskRootsByDeskId = new SparseArray();
        rootTaskDesksOrganizer.createDeskMinimizationRootRequests = new ArrayList();
        rootTaskDesksOrganizer.deskMinimizationRootsByDeskId = new LinkedHashMap();
        rootTaskDesksOrganizer.removeDeskRootRequests = new LinkedHashSet();
        rootTaskDesksOrganizer.childLeashes = new SparseArray();
        rootTaskDesksOrganizer.onTaskInfoChangedListeners = new ArrayList();
        if (!DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            VarHandle.storeStoreFence();
            return rootTaskDesksOrganizer;
        }
        RootTaskDesksOrganizer.AnonymousClass1 anonymousClass1 = new RootTaskDesksOrganizer.AnonymousClass1();
        anonymousClass1.$shellCommandHandler = shellCommandHandler;
        anonymousClass1.this$0 = rootTaskDesksOrganizer;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, rootTaskDesksOrganizer);
        VarHandle.storeStoreFence();
        return rootTaskDesksOrganizer;
    }
}
