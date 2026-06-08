package com.android.wm.shell.recents;

import com.android.wm.shell.shared.GroupedTaskInfo;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ GroupedTaskInfo[][] f$3;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f$3[0] = (GroupedTaskInfo[]) ((RecentTasksController) obj).getRecentTasks(this.f$0, this.f$1, this.f$2).toArray(new GroupedTaskInfo[0]);
    }
}
