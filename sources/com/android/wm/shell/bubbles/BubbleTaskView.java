package com.android.wm.shell.bubbles;

import com.android.wm.shell.taskview.TaskView;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleTaskView {
    public BubbleTaskViewListener delegateListener;
    public boolean isCreated;
    public BubbleTaskView$listener$1 listener;
    public Lazy splitScreenController;
    public int taskId;
    public TaskView taskView;

    public final TaskView.Listener getListener() {
        return this.listener;
    }
}
