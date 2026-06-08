package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ RecentTasksController f$0;

    @Override // java.lang.Runnable
    public final void run() {
        RecentTasksController recentTasksController = this.f$0;
        ShellController shellController = recentTasksController.mShellController;
        RecentTasksController$$ExternalSyntheticLambda4 recentTasksController$$ExternalSyntheticLambda4 = new RecentTasksController$$ExternalSyntheticLambda4();
        recentTasksController$$ExternalSyntheticLambda4.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface("com.android.wm.shell.recents.IRecentTasks", recentTasksController$$ExternalSyntheticLambda4, recentTasksController);
        ShellCommandHandler shellCommandHandler = recentTasksController.mShellCommandHandler;
        RecentTasksController$$ExternalSyntheticLambda5 recentTasksController$$ExternalSyntheticLambda5 = new RecentTasksController$$ExternalSyntheticLambda5();
        recentTasksController$$ExternalSyntheticLambda5.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(recentTasksController$$ExternalSyntheticLambda5, recentTasksController);
        shellCommandHandler.addCommandCallback("recents", recentTasksController.mRecentsShellCommandHandler, recentTasksController);
        recentTasksController.mUserId = ActivityManager.getCurrentUser();
        Optional optional = recentTasksController.mDesktopUserRepositories;
        RecentTasksController$$ExternalSyntheticLambda6 recentTasksController$$ExternalSyntheticLambda6 = new RecentTasksController$$ExternalSyntheticLambda6(0);
        recentTasksController$$ExternalSyntheticLambda6.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        optional.ifPresent(recentTasksController$$ExternalSyntheticLambda6);
        recentTasksController.mTaskStackListener.addListener(recentTasksController);
        TaskStackTransitionObserver taskStackTransitionObserver = recentTasksController.mTaskStackTransitionObserver;
        ShellExecutor shellExecutor = recentTasksController.mMainExecutor;
        taskStackTransitionObserver.taskStackTransitionObserverListeners.put(recentTasksController, shellExecutor);
        KeyguardManager keyguardManager = (KeyguardManager) recentTasksController.mContext.getSystemService(KeyguardManager.class);
        RecentTasksController$$ExternalSyntheticLambda7 recentTasksController$$ExternalSyntheticLambda7 = new RecentTasksController$$ExternalSyntheticLambda7();
        recentTasksController$$ExternalSyntheticLambda7.f$0 = recentTasksController;
        VarHandle.storeStoreFence();
        keyguardManager.addKeyguardLockedStateListener(shellExecutor, recentTasksController$$ExternalSyntheticLambda7);
    }
}
