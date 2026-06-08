package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.window.TransitionInfo;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitTransitionModifier$anySplitChangesToFront$1 implements Predicate {
    public /* synthetic */ StageTaskListener $mainStage;
    public /* synthetic */ StageTaskListener $sideStage;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i;
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        boolean zIsOpeningMode = TransitionUtil.isOpeningMode(change.getMode());
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return zIsOpeningMode && (taskInfo != null && ((i = taskInfo.parentTaskId) == this.$mainStage.mRootTaskInfo.taskId || i == this.$sideStage.mRootTaskInfo.taskId));
    }
}
