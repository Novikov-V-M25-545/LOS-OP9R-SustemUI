package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.pm.ActivityInfo;
import com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda5 implements Consumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ActivityInfo activityInfo;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.f$1;
        DesktopActivityOrientationChangeHandler desktopActivityOrientationChangeHandler = (DesktopActivityOrientationChangeHandler) obj;
        desktopActivityOrientationChangeHandler.getClass();
        ActivityInfo activityInfo2 = runningTaskInfo2.topActivityInfo;
        if (activityInfo2 == null || (activityInfo = runningTaskInfo.topActivityInfo) == null) {
            return;
        }
        int i = activityInfo.screenOrientation;
        int i2 = activityInfo2.screenOrientation;
        if (i != i2) {
            desktopActivityOrientationChangeHandler.handleActivityOrientationChange(runningTaskInfo2.taskId, i2);
        }
    }
}
