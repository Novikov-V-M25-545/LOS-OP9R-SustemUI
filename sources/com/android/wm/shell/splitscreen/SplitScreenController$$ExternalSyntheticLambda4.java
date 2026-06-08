package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.window.WindowContainerToken;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda4 implements Function {
    public /* synthetic */ ComponentName f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WindowContainerToken f$2;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ComponentName componentName = this.f$0;
        int i = this.f$1;
        WindowContainerToken windowContainerToken = this.f$2;
        RecentTasksController recentTasksController = (RecentTasksController) obj;
        if (componentName == null) {
            recentTasksController.getClass();
            return null;
        }
        List recentTasks = recentTasksController.mActivityTaskManager.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i2 = 0; i2 < recentTasks.size(); i2++) {
            ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) recentTasks.get(i2);
            if (!recentTaskInfo.isVisible && !recentTaskInfo.token.equals(windowContainerToken) && componentName.equals(recentTaskInfo.baseIntent.getComponent()) && i == recentTaskInfo.userId) {
                return recentTaskInfo;
            }
        }
        return null;
    }
}
