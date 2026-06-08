package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import dagger.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleTaskStackListener implements TaskStackListenerCallback {
    public BubbleController bubbleController;
    public BubbleData bubbleData;
    public Lazy splitScreenController;

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        int i = runningTaskInfo.taskId;
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleTaskStackListener.onActivityRestartAttempt(): taskId=%d", new Object[]{Integer.valueOf(i)});
        BubbleData bubbleData = this.bubbleData;
        Bubble bubbleInStackWithTaskId = bubbleData.getBubbleInStackWithTaskId(i);
        if (bubbleInStackWithTaskId == null || BubbleUtils.isBubbleToSplit(runningTaskInfo, this.splitScreenController)) {
            return;
        }
        if (runningTaskInfo.getActivityType() == 1 && this.bubbleController.shouldBeAppBubble(runningTaskInfo)) {
            return;
        }
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, "selectAndExpandInStackBubble - taskId=%d selecting matching bubble=%s", new Object[]{Integer.valueOf(runningTaskInfo.taskId), bubbleInStackWithTaskId.mKey});
        bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithTaskId);
    }

    @Override // com.android.wm.shell.common.TaskStackListenerCallback
    public final void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.taskId;
        ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, "BubbleTaskStackListener.onTaskMovedToFront(): taskId=%d", new Object[]{Integer.valueOf(i)});
        this.bubbleData.getBubbleInStackWithTaskId(i);
    }
}
