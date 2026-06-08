package com.android.wm.shell.splitscreen;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda13 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecentTasksController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        RecentTasksController recentTasksController = this.f$0;
        Integer num = (Integer) obj;
        switch (i) {
            case 0:
                recentTasksController.removeSplitPair(num.intValue());
                break;
            default:
                recentTasksController.removeSplitPair(num.intValue());
                break;
        }
    }
}
