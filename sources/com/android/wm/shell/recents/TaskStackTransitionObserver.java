package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.os.IBinder;
import android.util.ArrayMap;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskStackTransitionObserver implements Transitions.TransitionObserver, ShellTaskOrganizer.TaskVanishedListener {
    public ShellCommandHandler shellCommandHandler;
    public Lazy shellTaskOrganizer;
    public ArrayMap taskStackTransitionObserverListeners;
    public Lazy transitions;
    public List visibleTasks;

    /* JADX INFO: renamed from: com.android.wm.shell.recents.TaskStackTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ TaskStackTransitionObserver $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            TaskStackTransitionObserver taskStackTransitionObserver = this.$tmp0;
            ((ShellTaskOrganizer) taskStackTransitionObserver.shellTaskOrganizer.get()).addTaskVanishedListener(taskStackTransitionObserver);
            ShellCommandHandler shellCommandHandler = taskStackTransitionObserver.shellCommandHandler;
            TaskStackTransitionObserver$onInit$1 taskStackTransitionObserver$onInit$1 = new TaskStackTransitionObserver$onInit$1();
            taskStackTransitionObserver$onInit$1.$tmp0 = taskStackTransitionObserver;
            VarHandle.storeStoreFence();
            shellCommandHandler.addDumpCallback(taskStackTransitionObserver$onInit$1, taskStackTransitionObserver);
            ((Transitions) taskStackTransitionObserver.transitions.get()).registerObserver(taskStackTransitionObserver);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        ActivityManager.RunningTaskInfo taskInfo;
        if (DesktopModeFlags.ENABLE_TASK_STACK_OBSERVER_IN_SHELL.isTrue()) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                if ((change.getFlags() & 2) == 0 && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId != -1) {
                    if (TransitionUtil.isOpeningType(change.getMode())) {
                        for (Map.Entry entry : this.taskStackTransitionObserverListeners.entrySet()) {
                            RecentTasksController recentTasksController = (RecentTasksController) entry.getKey();
                            Executor executor = (Executor) entry.getValue();
                            TaskStackTransitionObserver$notifyOnTaskChanged$1$1 taskStackTransitionObserver$notifyOnTaskChanged$1$1 = new TaskStackTransitionObserver$notifyOnTaskChanged$1$1(1);
                            taskStackTransitionObserver$notifyOnTaskChanged$1$1.$listener = recentTasksController;
                            taskStackTransitionObserver$notifyOnTaskChanged$1$1.$taskInfo = taskInfo;
                            VarHandle.storeStoreFence();
                            executor.execute(taskStackTransitionObserver$notifyOnTaskChanged$1$1);
                        }
                        return;
                    }
                    if (change.getMode() == 6) {
                        for (Map.Entry entry2 : this.taskStackTransitionObserverListeners.entrySet()) {
                            RecentTasksController recentTasksController2 = (RecentTasksController) entry2.getKey();
                            Executor executor2 = (Executor) entry2.getValue();
                            TaskStackTransitionObserver$notifyOnTaskChanged$1$1 taskStackTransitionObserver$notifyOnTaskChanged$1$12 = new TaskStackTransitionObserver$notifyOnTaskChanged$1$1(0);
                            taskStackTransitionObserver$notifyOnTaskChanged$1$12.$listener = recentTasksController2;
                            taskStackTransitionObserver$notifyOnTaskChanged$1$12.$taskInfo = taskInfo;
                            VarHandle.storeStoreFence();
                            executor2.execute(taskStackTransitionObserver$notifyOnTaskChanged$1$12);
                        }
                    }
                }
            }
        }
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskVanishedListener
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }
}
