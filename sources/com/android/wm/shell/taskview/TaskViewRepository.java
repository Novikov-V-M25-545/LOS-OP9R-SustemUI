package com.android.wm.shell.taskview;

import android.graphics.Rect;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskViewRepository {
    public ArrayList mTaskViews;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskViewState {
        public Rect mBounds;
        public WeakReference mTaskView;
        public boolean mVisible;
    }

    public final TaskViewState byTaskView(TaskViewTaskController taskViewTaskController) {
        int iFindAndPrune = findAndPrune(taskViewTaskController);
        if (iFindAndPrune < 0) {
            return null;
        }
        return (TaskViewState) this.mTaskViews.get(iFindAndPrune);
    }

    public final int findAndPrune(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mTaskViews.size() - 1; size >= 0; size--) {
            TaskViewTaskController taskViewTaskController2 = (TaskViewTaskController) ((TaskViewState) this.mTaskViews.get(size)).mTaskView.get();
            if (taskViewTaskController2 == null) {
                this.mTaskViews.remove(size);
            } else if (taskViewTaskController2 == taskViewTaskController) {
                return size;
            }
        }
        return -1;
    }

    public final void remove(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3605252749967674623L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        int iFindAndPrune = findAndPrune(taskViewTaskController);
        if (iFindAndPrune < 0) {
            return;
        }
        this.mTaskViews.remove(iFindAndPrune);
    }
}
