package com.android.wm.shell.dagger;

import android.R;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.util.SparseIntArray;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentTasksController$$ExternalSyntheticLambda3;
import com.android.wm.shell.recents.RecentsShellCommandHandler;
import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideRecentTasksControllerFactory implements Provider {
    public static Optional provideRecentTasksController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, TaskStackListenerImpl taskStackListenerImpl, ActivityTaskManager activityTaskManager, Optional optional, TaskStackTransitionObserver taskStackTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState) {
        RecentTasksController recentTasksController = null;
        if (context.getResources().getBoolean(R.bool.config_isDesktopModeDevOptionSupported)) {
            RecentTasksController recentTasksController2 = new RecentTasksController();
            RecentTasksController.RecentTasksImpl recentTasksImpl = new RecentTasksController.RecentTasksImpl();
            recentTasksImpl.this$0 = recentTasksController2;
            VarHandle.storeStoreFence();
            recentTasksController2.mImpl = recentTasksImpl;
            recentTasksController2.mTransitionHandler = null;
            recentTasksController2.mSplitTasks = new SparseIntArray();
            recentTasksController2.mTaskSplitBoundsMap = new HashMap();
            recentTasksController2.mVisibleTasks = new ArrayList();
            recentTasksController2.mVisibleTasksMap = new HashMap();
            recentTasksController2.mTmpRemaining = new HashMap();
            recentTasksController2.mTmpDesks = new HashMap();
            recentTasksController2.mContext = context;
            recentTasksController2.mShellController = shellController;
            recentTasksController2.mShellCommandHandler = shellCommandHandler;
            recentTasksController2.mActivityTaskManager = activityTaskManager;
            recentTasksController2.mPcFeatureEnabled = context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
            recentTasksController2.mTaskStackListener = taskStackListenerImpl;
            recentTasksController2.mDesktopUserRepositories = optional;
            recentTasksController2.mTaskStackTransitionObserver = taskStackTransitionObserver;
            recentTasksController2.mMainExecutor = shellExecutor;
            RecentsShellCommandHandler recentsShellCommandHandler = new RecentsShellCommandHandler();
            recentsShellCommandHandler.recentTasksController = recentTasksController2;
            VarHandle.storeStoreFence();
            recentTasksController2.mRecentsShellCommandHandler = recentsShellCommandHandler;
            recentTasksController2.mDesktopState = desktopState;
            RecentTasksController$$ExternalSyntheticLambda3 recentTasksController$$ExternalSyntheticLambda3 = new RecentTasksController$$ExternalSyntheticLambda3();
            recentTasksController$$ExternalSyntheticLambda3.f$0 = recentTasksController2;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(recentTasksController$$ExternalSyntheticLambda3, recentTasksController2);
            VarHandle.storeStoreFence();
            recentTasksController = recentTasksController2;
        }
        Optional optionalOfNullable = Optional.ofNullable(recentTasksController);
        optionalOfNullable.getClass();
        return optionalOfNullable;
    }
}
