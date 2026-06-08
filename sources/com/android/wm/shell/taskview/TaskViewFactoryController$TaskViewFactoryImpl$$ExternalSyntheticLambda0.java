package com.android.wm.shell.taskview;

import android.content.Context;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TaskViewFactoryController.TaskViewFactoryImpl f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ Executor f$2;
    public /* synthetic */ Consumer f$3;

    @Override // java.lang.Runnable
    public final void run() {
        TaskViewFactoryController.TaskViewFactoryImpl taskViewFactoryImpl = this.f$0;
        Context context = this.f$1;
        Executor executor = this.f$2;
        Consumer consumer = this.f$3;
        TaskViewFactoryController taskViewFactoryController = taskViewFactoryImpl.this$0;
        TaskViewTransitions taskViewTransitions = taskViewFactoryController.mTaskViewController;
        TaskView taskView = new TaskView(context, taskViewTransitions, new TaskViewTaskController(context, taskViewFactoryController.mTaskOrganizer, taskViewTransitions));
        TaskViewFactoryController$$ExternalSyntheticLambda0 taskViewFactoryController$$ExternalSyntheticLambda0 = new TaskViewFactoryController$$ExternalSyntheticLambda0();
        taskViewFactoryController$$ExternalSyntheticLambda0.f$0 = consumer;
        taskViewFactoryController$$ExternalSyntheticLambda0.f$1 = taskView;
        VarHandle.storeStoreFence();
        executor.execute(taskViewFactoryController$$ExternalSyntheticLambda0);
    }
}
