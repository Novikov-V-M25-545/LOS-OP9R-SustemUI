package com.android.wm.shell.desktopmode;

import android.app.TaskInfo;
import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ DesktopModeEventLogger$Companion$ExitReason f$1;
    public /* synthetic */ DesktopTasksController f$2;
    public /* synthetic */ TaskInfo f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        DesktopModeEventLogger$Companion$ExitReason desktopModeEventLogger$Companion$ExitReason = this.f$1;
        DesktopTasksController desktopTasksController = this.f$2;
        TaskInfo taskInfo = this.f$3;
        IBinder iBinder = (IBinder) obj;
        if (function1 != null) {
            function1.invoke(iBinder);
        }
        if (desktopModeEventLogger$Companion$ExitReason == DesktopModeEventLogger$Companion$ExitReason.CLIENT_REQUEST_ENTER_FULLSCREEN) {
            int i = taskInfo.taskId;
            DesktopMixedTransitionHandler desktopMixedTransitionHandler = desktopTasksController.desktopMixedTransitionHandler;
            DesktopMixedTransitionHandler.PendingMixedTransition.ClientEnterFullscreenFromDesktop clientEnterFullscreenFromDesktop = new DesktopMixedTransitionHandler.PendingMixedTransition.ClientEnterFullscreenFromDesktop();
            clientEnterFullscreenFromDesktop.transition = iBinder;
            clientEnterFullscreenFromDesktop.fromDesktopTask = i;
            VarHandle.storeStoreFence();
            desktopMixedTransitionHandler.pendingMixedTransitions.add(clientEnterFullscreenFromDesktop);
        }
        return Unit.INSTANCE;
    }
}
