package com.android.wm.shell.taskview;

import android.content.ComponentName;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewTaskController$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ TaskViewTaskController f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ ComponentName f$3;

    @Override // java.lang.Runnable
    public final void run() {
        TaskViewTaskController taskViewTaskController = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        ComponentName componentName = this.f$3;
        if (z) {
            taskViewTaskController.mListener.onTaskCreated(i, componentName);
        }
        if (z && taskViewTaskController.mSurfaceCreated) {
            return;
        }
        taskViewTaskController.mListener.onTaskVisibilityChanged(i, taskViewTaskController.mSurfaceCreated);
    }
}
