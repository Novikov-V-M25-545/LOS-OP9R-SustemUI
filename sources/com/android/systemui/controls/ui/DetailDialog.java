package com.android.systemui.controls.ui;

import android.app.Activity;
import android.app.Dialog;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.taskview.TaskView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DetailDialog extends Dialog {
    public Context activityContext;
    public ActivityStarter activityStarter;
    public BroadcastSender broadcastSender;
    public Intent fillInIntent;
    public KeyguardStateController keyguardStateController;
    public PendingIntent pendingIntent;
    public DetailDialog$4$1$action$1 stateCallback;
    public TaskView taskView;
    public View taskViewContainer;
    public float taskWidthPercentWidth;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.DetailDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements View.OnApplyWindowInsetsListener {
        public static final AnonymousClass5 INSTANCE = new AnonymousClass5();

        @Override // android.view.View.OnApplyWindowInsetsListener
        public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            view.setPadding(paddingLeft, insets.top, paddingRight, insets.bottom);
            return WindowInsets.CONSUMED;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        if (isShowing()) {
            TaskView taskView = this.taskView;
            Boolean boolValueOf = null;
            taskView.mTaskViewController.removeTaskView(taskView.mTaskViewTaskController, null);
            Context context = this.activityContext;
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isFinishing() || activity.isDestroyed());
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return;
            }
            super.dismiss();
        }
    }

    public static /* synthetic */ void getStateCallback$annotations() {
    }
}
