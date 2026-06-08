package com.android.systemui.controls.ui;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import com.android.wm.shell.taskview.TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$createPanelView$1 implements Runnable {
    public /* synthetic */ Object $container;
    public /* synthetic */ Object $pendingIntent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ControlsUiControllerImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$createPanelView$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ FrameLayout $container;
        public /* synthetic */ PendingIntent $pendingIntent;
        public /* synthetic */ ControlsUiControllerImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.controls.ui.ControlsUiControllerImpl$createPanelView$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final /* synthetic */ class C01101 extends FunctionReferenceImpl implements Function0 {
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ((Runnable) this.receiver).run();
                return Unit.INSTANCE;
            }
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            TaskView taskView = (TaskView) obj;
            ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
            Context context = controlsUiControllerImpl.activityContext;
            if (context == null) {
                context = null;
            }
            DelayableExecutor delayableExecutor = controlsUiControllerImpl.uiExecutor;
            PendingIntent pendingIntent = this.$pendingIntent;
            pendingIntent.getClass();
            taskView.getClass();
            Runnable runnable = this.this$0.onDismiss;
            C01101 c01101 = new C01101(0, runnable == null ? null : runnable, Runnable.class, "run", "run()V", 0);
            PanelTaskViewController panelTaskViewController = new PanelTaskViewController();
            panelTaskViewController.activityContext = context;
            panelTaskViewController.pendingIntent = pendingIntent;
            panelTaskViewController.taskView = taskView;
            panelTaskViewController.hide = c01101;
            taskView.setAlpha(0.0f);
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.addFlags(134217728);
            panelTaskViewController.fillInIntent = intent;
            PanelTaskViewController$stateCallback$1 panelTaskViewController$stateCallback$1 = new PanelTaskViewController$stateCallback$1();
            panelTaskViewController$stateCallback$1.this$0 = panelTaskViewController;
            VarHandle.storeStoreFence();
            VarHandle.storeStoreFence();
            this.$container.addView(taskView);
            taskView.setListener(delayableExecutor, panelTaskViewController$stateCallback$1);
            controlsUiControllerImpl.taskViewController = panelTaskViewController;
        }
    }

    public /* synthetic */ ControlsUiControllerImpl$createPanelView$1(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TaskViewFactoryController.TaskViewFactoryImpl taskViewFactoryImpl = (TaskViewFactoryController.TaskViewFactoryImpl) this.this$0.taskViewFactory.get();
                ControlsUiControllerImpl controlsUiControllerImpl = this.this$0;
                Context context = controlsUiControllerImpl.activityContext;
                Context context2 = context != null ? context : null;
                DelayableExecutor delayableExecutor = controlsUiControllerImpl.uiExecutor;
                PendingIntent pendingIntent = (PendingIntent) this.$pendingIntent;
                FrameLayout frameLayout = (FrameLayout) this.$container;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = controlsUiControllerImpl;
                anonymousClass1.$pendingIntent = pendingIntent;
                anonymousClass1.$container = frameLayout;
                VarHandle.storeStoreFence();
                ShellExecutor shellExecutor = taskViewFactoryImpl.this$0.mShellExecutor;
                TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 = new TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0();
                taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$0 = taskViewFactoryImpl;
                taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$1 = context2;
                taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$2 = delayableExecutor;
                taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$3 = anonymousClass1;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0);
                break;
            default:
                ViewGroup viewGroup = this.this$0.parent;
                (viewGroup != null ? viewGroup : null).removeAllViews();
                if (((ArrayList) ((List) this.$pendingIntent)).size() > 0) {
                    ((FunctionReferenceImpl) this.$container).invoke((List) this.$pendingIntent);
                }
                break;
        }
    }
}
