package com.android.wm.shell.splitscreen;

import android.app.ActivityOptions;
import android.graphics.Rect;
import android.util.ArrayMap;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StageCoordinator$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ActivityOptions activityOptions = (ActivityOptions) obj2;
                if (((BubbleController) obj).hasBubbles()) {
                    activityOptions.setLaunchBounds(new Rect());
                }
                break;
            default:
                ArrayMap arrayMap = (ArrayMap) obj2;
                RecentTasksController recentTasksController = (RecentTasksController) obj;
                for (int size = arrayMap.keySet().size() - 1; size >= 0; size--) {
                    recentTasksController.removeSplitPair(((Integer) arrayMap.keyAt(size)).intValue());
                }
                break;
        }
    }
}
