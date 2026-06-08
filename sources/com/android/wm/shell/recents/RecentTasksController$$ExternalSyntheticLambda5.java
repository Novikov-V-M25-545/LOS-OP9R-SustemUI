package com.android.wm.shell.recents;

import android.app.ActivityManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda5 implements BiConsumer {
    public /* synthetic */ RecentTasksController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        RecentTasksController recentTasksController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        recentTasksController.getClass();
        String str2 = str + "  ";
        printWriter.println(str + "RecentTasksController");
        printWriter.println(str + " mListener=" + recentTasksController.mListener);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("Tasks:");
        printWriter.println(sb.toString());
        ArrayList recentTasks = recentTasksController.getRecentTasks(Integer.MAX_VALUE, 2, ActivityManager.getCurrentUser());
        for (int i = 0; i < recentTasks.size(); i++) {
            printWriter.println(str2 + recentTasks.get(i));
        }
    }
}
