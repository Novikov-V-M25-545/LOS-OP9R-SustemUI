package com.android.wm.shell.bubbles;

import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.taskview.TaskViewTaskController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ BubbleTransitions.ConvertFromBubble f$0;
    public /* synthetic */ TaskViewTaskController f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleTransitions.ConvertFromBubble convertFromBubble = this.f$0;
        TaskViewTaskController taskViewTaskController = this.f$1;
        convertFromBubble.getClass();
        taskViewTaskController.notifyTaskRemovalStarted(taskViewTaskController.mTaskInfo);
        convertFromBubble.mBubble.setPreparingTransition(null);
        convertFromBubble.this$0.mBubbleData.setExpanded(false);
    }
}
