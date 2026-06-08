package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.content.ComponentName;
import com.android.wm.shell.taskview.TaskView;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PanelTaskViewController$stateCallback$1 implements TaskView.Listener {
    public /* synthetic */ PanelTaskViewController this$0;

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onBackPressedOnTaskRoot(int i) {
        this.this$0.hide.invoke();
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onInitialized() {
        PanelTaskViewController panelTaskViewController = this.this$0;
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(panelTaskViewController.activityContext, 0, 0);
        activityOptionsMakeCustomAnimation.setTaskAlwaysOnTop(true);
        TaskView taskView = panelTaskViewController.taskView;
        PanelTaskViewController$stateCallback$1$onInitialized$1 panelTaskViewController$stateCallback$1$onInitialized$1 = new PanelTaskViewController$stateCallback$1$onInitialized$1();
        panelTaskViewController$stateCallback$1$onInitialized$1.this$0 = panelTaskViewController;
        panelTaskViewController$stateCallback$1$onInitialized$1.$options = activityOptionsMakeCustomAnimation;
        VarHandle.storeStoreFence();
        taskView.post(panelTaskViewController$stateCallback$1$onInitialized$1);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskCreated(int i, ComponentName componentName) {
        this.this$0.taskView.setAlpha(1.0f);
    }

    @Override // com.android.wm.shell.taskview.TaskView.Listener
    public final void onTaskRemovalStarted(int i) {
        this.this$0.release();
    }
}
