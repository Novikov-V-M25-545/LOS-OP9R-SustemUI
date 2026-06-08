package com.android.wm.shell.taskview;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewTaskController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTaskController f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ TaskViewTaskController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TaskViewTaskController taskViewTaskController = this.f$0;
                taskViewTaskController.mListener.onTaskRemovalStarted(this.f$1);
                break;
            default:
                TaskViewTaskController taskViewTaskController2 = this.f$0;
                taskViewTaskController2.mListener.onBackPressedOnTaskRoot(this.f$1);
                break;
        }
    }
}
