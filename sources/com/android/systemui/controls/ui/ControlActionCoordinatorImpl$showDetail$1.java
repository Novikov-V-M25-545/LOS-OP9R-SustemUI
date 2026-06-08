package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.controls.ui.DetailDialog;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import com.android.wm.shell.taskview.TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Consumer;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlActionCoordinatorImpl$showDetail$1 implements Runnable {
    public /* synthetic */ ControlViewHolder $cvh;
    public /* synthetic */ PendingIntent $pendingIntent;
    public /* synthetic */ ControlActionCoordinatorImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$showDetail$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ List $activities;
        public /* synthetic */ ControlViewHolder $cvh;
        public /* synthetic */ PendingIntent $pendingIntent;
        public /* synthetic */ ControlActionCoordinatorImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlActionCoordinatorImpl$showDetail$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01091 implements Consumer {
            public /* synthetic */ ControlViewHolder $cvh;
            public /* synthetic */ PendingIntent $pendingIntent;
            public /* synthetic */ ControlActionCoordinatorImpl this$0;

            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                TaskView taskView = (TaskView) obj;
                ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
                ControlActionCoordinatorImpl controlActionCoordinatorImpl2 = this.this$0;
                Context context = controlActionCoordinatorImpl2.activityContext;
                if (context == null) {
                    context = null;
                }
                BroadcastSender broadcastSender = controlActionCoordinatorImpl2.broadcastSender;
                taskView.getClass();
                PendingIntent pendingIntent = this.$pendingIntent;
                ControlViewHolder controlViewHolder = this.$cvh;
                ControlActionCoordinatorImpl controlActionCoordinatorImpl3 = this.this$0;
                KeyguardStateController keyguardStateController = controlActionCoordinatorImpl3.keyguardStateController;
                ActivityStarter activityStarter = controlActionCoordinatorImpl3.activityStarter;
                DetailDialog detailDialog = new DetailDialog(context, R.style.Theme_SystemUI_Dialog_Control_DetailPanel);
                detailDialog.activityContext = context;
                detailDialog.broadcastSender = broadcastSender;
                detailDialog.taskView = taskView;
                detailDialog.pendingIntent = pendingIntent;
                detailDialog.keyguardStateController = keyguardStateController;
                detailDialog.activityStarter = activityStarter;
                detailDialog.taskWidthPercentWidth = context.getResources().getFloat(R.dimen.controls_task_view_width_percentage);
                Intent intent = new Intent();
                intent.putExtra("controls.DISPLAY_IN_PANEL", true);
                intent.addFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
                intent.addFlags(134217728);
                detailDialog.fillInIntent = intent;
                DetailDialog$4$1$action$1 detailDialog$4$1$action$1 = new DetailDialog$4$1$action$1();
                detailDialog$4$1$action$1.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                detailDialog.stateCallback = detailDialog$4$1$action$1;
                Window window = detailDialog.getWindow();
                if (window != null) {
                    window.addFlags(32);
                }
                Window window2 = detailDialog.getWindow();
                if (window2 != null) {
                    window2.addPrivateFlags(536870912);
                }
                detailDialog.setContentView(R.layout.controls_detail_dialog);
                detailDialog.taskViewContainer = detailDialog.requireViewById(R.id.control_task_view_container);
                View viewRequireViewById = detailDialog.requireViewById(R.id.control_detail_root);
                DetailDialog$1$1 detailDialog$1$1 = new DetailDialog$1$1(0);
                detailDialog$1$1.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                viewRequireViewById.setOnClickListener(detailDialog$1$1);
                ViewGroup viewGroup = (ViewGroup) detailDialog.requireViewById(R.id.controls_activity_view);
                viewGroup.addView(taskView);
                viewGroup.setAlpha(0.0f);
                ImageView imageView = (ImageView) detailDialog.requireViewById(R.id.control_detail_close);
                DetailDialog$1$1 detailDialog$1$12 = new DetailDialog$1$1(1);
                detailDialog$1$12.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                imageView.setOnClickListener(detailDialog$1$12);
                ImageView imageView2 = (ImageView) detailDialog.requireViewById(R.id.control_detail_open_in_app);
                DetailDialog$1$1 detailDialog$1$13 = new DetailDialog$1$1(2);
                detailDialog$1$13.this$0 = detailDialog;
                VarHandle.storeStoreFence();
                imageView2.setOnClickListener(detailDialog$1$13);
                Window window3 = detailDialog.getWindow();
                if (window3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                window3.getDecorView().setOnApplyWindowInsetsListener(DetailDialog.AnonymousClass5.INSTANCE);
                if (ScreenDecorationsUtils.supportsRoundedCornersOnWindows(detailDialog.getContext().getResources())) {
                    taskView.setCornerRadius(detailDialog.getContext().getResources().getDimensionPixelSize(R.dimen.controls_activity_view_corner_radius));
                }
                taskView.setListener(controlViewHolder.uiExecutor, detailDialog$4$1$action$1);
                VarHandle.storeStoreFence();
                ControlActionCoordinatorImpl controlActionCoordinatorImpl4 = this.this$0;
                ControlActionCoordinatorImpl$showDetail$1$1$1$1$1 controlActionCoordinatorImpl$showDetail$1$1$1$1$1 = new ControlActionCoordinatorImpl$showDetail$1$1$1$1$1();
                controlActionCoordinatorImpl$showDetail$1$1$1$1$1.this$0 = controlActionCoordinatorImpl4;
                VarHandle.storeStoreFence();
                detailDialog.setOnDismissListener(controlActionCoordinatorImpl$showDetail$1$1$1$1$1);
                detailDialog.show();
                controlActionCoordinatorImpl.dialog = detailDialog;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$activities.isEmpty() || !this.this$0.taskViewFactory.isPresent()) {
                this.$cvh.setErrorStatus();
                return;
            }
            TaskViewFactoryController.TaskViewFactoryImpl taskViewFactoryImpl = (TaskViewFactoryController.TaskViewFactoryImpl) this.this$0.taskViewFactory.get();
            ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
            Context context = controlActionCoordinatorImpl.context;
            DelayableExecutor delayableExecutor = controlActionCoordinatorImpl.uiExecutor;
            PendingIntent pendingIntent = this.$pendingIntent;
            ControlViewHolder controlViewHolder = this.$cvh;
            C01091 c01091 = new C01091();
            c01091.this$0 = controlActionCoordinatorImpl;
            c01091.$pendingIntent = pendingIntent;
            c01091.$cvh = controlViewHolder;
            VarHandle.storeStoreFence();
            ShellExecutor shellExecutor = taskViewFactoryImpl.this$0.mShellExecutor;
            TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 = new TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0();
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$0 = taskViewFactoryImpl;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$1 = context;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$2 = delayableExecutor;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$3 = c01091;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<ResolveInfo> listQueryIntentActivities = this.this$0.context.getPackageManager().queryIntentActivities(this.$pendingIntent.getIntent(), 65536);
        ControlActionCoordinatorImpl controlActionCoordinatorImpl = this.this$0;
        DelayableExecutor delayableExecutor = controlActionCoordinatorImpl.uiExecutor;
        ControlViewHolder controlViewHolder = this.$cvh;
        PendingIntent pendingIntent = this.$pendingIntent;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$activities = listQueryIntentActivities;
        anonymousClass1.this$0 = controlActionCoordinatorImpl;
        anonymousClass1.$cvh = controlViewHolder;
        anonymousClass1.$pendingIntent = pendingIntent;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
    }
}
