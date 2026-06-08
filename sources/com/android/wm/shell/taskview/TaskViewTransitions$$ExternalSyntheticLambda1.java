package com.android.wm.shell.taskview;

import android.graphics.Rect;
import android.os.Binder;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTransitions;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ TaskViewTaskController f$2;

    public /* synthetic */ TaskViewTransitions$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TaskViewTransitions taskViewTransitions = this.f$0;
                taskViewTransitions.mPending.add(new TaskViewTransitions.PendingTransition(2, (WindowContainerTransaction) this.f$1, this.f$2, null));
                taskViewTransitions.startNextTransition();
                break;
            case 1:
                TaskViewTransitions taskViewTransitions2 = this.f$0;
                TaskViewTaskController taskViewTaskController = this.f$2;
                Rect rect = (Rect) this.f$1;
                TaskViewRepository.TaskViewState taskViewStateByTaskView = taskViewTransitions2.mTaskViewRepo.byTaskView(taskViewTaskController);
                if (taskViewStateByTaskView != null && !Objects.equals(rect, taskViewStateByTaskView.mBounds)) {
                    taskViewStateByTaskView.mBounds.set(rect);
                    if (!taskViewStateByTaskView.mVisible) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5399041754011612420L, 0, null);
                        }
                    } else if (taskViewTransitions2.mPending.isEmpty()) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6169439557173130620L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(rect));
                        }
                        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                        windowContainerTransaction.setBounds(taskViewTaskController.mTaskInfo.token, rect);
                        taskViewTransitions2.mPending.add(new TaskViewTransitions.PendingTransition(6, windowContainerTransaction, taskViewTaskController, null));
                        taskViewTransitions2.startNextTransition();
                    } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -796792461735677080L, 0, null);
                    }
                } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1344002058568911331L, 0, null);
                }
                break;
            default:
                this.f$0.mTaskOrganizer.setPendingLaunchCookieListener((Binder) this.f$1, this.f$2);
                break;
        }
    }
}
