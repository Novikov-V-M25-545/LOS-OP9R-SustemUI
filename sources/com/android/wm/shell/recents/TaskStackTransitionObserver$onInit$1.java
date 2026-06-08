package com.android.wm.shell.recents;

import android.app.ActivityManager;
import java.io.PrintWriter;
import java.util.StringJoiner;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskStackTransitionObserver$onInit$1 implements BiConsumer {
    public /* synthetic */ TaskStackTransitionObserver $tmp0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        TaskStackTransitionObserver taskStackTransitionObserver = this.$tmp0;
        taskStackTransitionObserver.getClass();
        printWriter.println(str + "TaskStackTransitionObserver:");
        if (taskStackTransitionObserver.visibleTasks.isEmpty()) {
            printWriter.println(str + "  visibleTasks=[]");
            return;
        }
        StringJoiner stringJoiner = new StringJoiner(",\n\t", "[\n\t", "\n]");
        for (ActivityManager.RunningTaskInfo runningTaskInfo : taskStackTransitionObserver.visibleTasks) {
            stringJoiner.add("id=" + runningTaskInfo.taskId + " cmp=" + runningTaskInfo.baseIntent.getComponent());
        }
        printWriter.println(str + "  visibleTasks=" + stringJoiner);
    }
}
