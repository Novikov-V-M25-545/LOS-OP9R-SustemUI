package com.android.wm.shell.recents;

import com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider$getTasks$2$1;
import com.android.wm.shell.recents.RecentTasksController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ RecentTasksController.RecentTasksImpl f$0;
    public /* synthetic */ int f$3;
    public /* synthetic */ Executor f$4;
    public /* synthetic */ ShellRecentTaskListProvider$getTasks$2$1 f$5;

    @Override // java.lang.Runnable
    public final void run() {
        RecentTasksController.RecentTasksImpl recentTasksImpl = this.f$0;
        int i = this.f$3;
        Executor executor = this.f$4;
        ShellRecentTaskListProvider$getTasks$2$1 shellRecentTaskListProvider$getTasks$2$1 = this.f$5;
        ArrayList recentTasks = recentTasksImpl.this$0.getRecentTasks(Integer.MAX_VALUE, 2, i);
        RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2(1);
        recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$0 = shellRecentTaskListProvider$getTasks$2$1;
        recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2.f$1 = recentTasks;
        VarHandle.storeStoreFence();
        executor.execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2);
    }
}
