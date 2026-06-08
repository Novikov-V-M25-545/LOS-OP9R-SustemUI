package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopImmersiveController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ DesktopImmersiveController f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopImmersiveController desktopImmersiveController = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$1;
        desktopImmersiveController.addPendingImmersiveTransition(runningTaskInfo.taskId, runningTaskInfo.displayId, DesktopImmersiveController.Direction.EXIT, (IBinder) obj, false);
        return Unit.INSTANCE;
    }
}
