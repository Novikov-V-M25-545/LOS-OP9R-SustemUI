package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.android.wm.shell.taskview.TaskView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PanelTaskViewController {
    public Context activityContext;
    public Intent fillInIntent;
    public Function0 hide;
    public PendingIntent pendingIntent;
    public TaskView taskView;

    public final void release() {
        this.taskView.release();
    }
}
