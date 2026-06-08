package com.android.wm.shell.taskview;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.window.WindowContainerToken;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface TaskViewController {
    void registerTaskView(TaskViewTaskController taskViewTaskController);

    void removeTaskView(TaskViewTaskController taskViewTaskController, WindowContainerToken windowContainerToken);

    void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect);

    void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z);

    void startActivity(TaskViewTaskController taskViewTaskController, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, Rect rect);

    void startShortcutActivity(TaskViewTaskController taskViewTaskController, ShortcutInfo shortcutInfo, ActivityOptions activityOptions, Rect rect);

    void unregisterTaskView(TaskViewTaskController taskViewTaskController);
}
