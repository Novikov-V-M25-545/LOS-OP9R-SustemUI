package com.android.wm.shell.recents;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo[][] f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$0[0] = (ActivityManager.RunningTaskInfo[]) ActivityTaskManager.getInstance().getTasks(this.f$1).toArray(new ActivityManager.RunningTaskInfo[0]);
    }
}
