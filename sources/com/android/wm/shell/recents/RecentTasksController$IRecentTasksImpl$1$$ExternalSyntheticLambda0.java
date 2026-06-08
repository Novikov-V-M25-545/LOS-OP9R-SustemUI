package com.android.wm.shell.recents;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.shared.GroupedTaskInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0 implements SingleInstanceRemoteListener.RemoteCall {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ RecentTasksController$IRecentTasksImpl$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.android.wm.shell.common.SingleInstanceRemoteListener.RemoteCall
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((IRecentTasksListener) obj).onTaskMovedToFront((GroupedTaskInfo) obj2);
                break;
            default:
                ((IRecentTasksListener) obj).onVisibleTasksChanged((GroupedTaskInfo[]) obj2);
                break;
        }
    }
}
