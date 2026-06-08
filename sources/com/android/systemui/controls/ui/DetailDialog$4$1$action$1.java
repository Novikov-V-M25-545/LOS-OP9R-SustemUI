package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.R;
import com.android.wm.shell.taskview.TaskView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DetailDialog$4$1$action$1 implements ActivityStarter.OnDismissAction, TaskView.Listener {
    public /* synthetic */ DetailDialog this$0;

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onBackPressedOnTaskRoot(int i) {
        this.this$0.dismiss();
    }

    @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
    public boolean onDismiss() throws PendingIntent.CanceledException {
        DetailDialog detailDialog = this.this$0;
        detailDialog.broadcastSender.closeSystemDialogs();
        detailDialog.pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        return false;
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onInitialized() {
        DetailDialog detailDialog = this.this$0;
        View view = detailDialog.taskViewContainer;
        if (view == null) {
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (view.getWidth() * detailDialog.taskWidthPercentWidth);
        view.setLayoutParams(layoutParams);
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(detailDialog.activityContext, 0, 0);
        activityOptionsMakeCustomAnimation.setPendingIntentBackgroundActivityStartMode(3);
        activityOptionsMakeCustomAnimation.setTaskAlwaysOnTop(true);
        TaskView taskView = detailDialog.taskView;
        taskView.mTaskViewController.startActivity(taskView.mTaskViewTaskController, detailDialog.pendingIntent, detailDialog.fillInIntent, activityOptionsMakeCustomAnimation, ConvenienceExtensionsKt.getBoundsOnScreen(taskView));
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskCreated(int i, ComponentName componentName) {
        ((ViewGroup) this.this$0.requireViewById(R.id.controls_activity_view)).setAlpha(1.0f);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public void onTaskRemovalStarted(int i) {
        this.this$0.taskView.release();
    }
}
