package com.android.wm.shell.recents;

import android.graphics.Color;
import com.android.systemui.mediaprojection.appselector.data.ShellRecentTaskListProvider$getTasks$2$1;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                RecentTasksController.RecentTasksImpl recentTasksImpl = (RecentTasksController.RecentTasksImpl) this.f$0;
                Color color = (Color) this.f$1;
                RecentsTransitionHandler recentsTransitionHandler = recentTasksImpl.this$0.mTransitionHandler;
                if (recentsTransitionHandler != null) {
                    recentsTransitionHandler.mBackgroundColor = color;
                    break;
                }
                break;
            default:
                ((ShellRecentTaskListProvider$getTasks$2$1) this.f$0).accept((List) this.f$1);
                break;
        }
    }
}
