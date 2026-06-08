package com.android.wm.shell.taskview;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.window.WindowContainerTransaction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TaskViewTransitions$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TaskViewTransitions f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ ActivityOptions f$3;
    public /* synthetic */ TaskViewTaskController f$4;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TaskViewTransitions taskViewTransitions = this.f$0;
                PendingIntent pendingIntent = (PendingIntent) this.f$1;
                Intent intent = (Intent) this.f$2;
                ActivityOptions activityOptions = this.f$3;
                TaskViewTaskController taskViewTaskController = this.f$4;
                taskViewTransitions.getClass();
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.sendPendingIntent(pendingIntent, intent, activityOptions.toBundle());
                taskViewTransitions.startTaskView(windowContainerTransaction, taskViewTaskController, activityOptions.getLaunchCookie());
                break;
            default:
                TaskViewTransitions taskViewTransitions2 = this.f$0;
                Context context = (Context) this.f$1;
                ShortcutInfo shortcutInfo = (ShortcutInfo) this.f$2;
                ActivityOptions activityOptions2 = this.f$3;
                TaskViewTaskController taskViewTaskController2 = this.f$4;
                taskViewTransitions2.getClass();
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                windowContainerTransaction2.startShortcut(context.getPackageName(), shortcutInfo, activityOptions2.toBundle());
                taskViewTransitions2.startTaskView(windowContainerTransaction2, taskViewTaskController2, activityOptions2.getLaunchCookie());
                break;
        }
    }
}
