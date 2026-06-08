package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.app.TaskInfo;
import com.android.wm.shell.common.ComponentUtils;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda12 implements Predicate {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ String f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        String str = this.f$1;
        ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) obj;
        if (recentTaskInfo.taskId == runningTaskInfo.taskId) {
            return false;
        }
        return str != null && str.equals(ComponentUtils.getPackageName(((TaskInfo) recentTaskInfo).baseIntent));
    }
}
