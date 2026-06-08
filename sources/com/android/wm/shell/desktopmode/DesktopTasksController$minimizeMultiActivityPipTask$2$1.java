package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$minimizeMultiActivityPipTask$2$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $task;
    public /* synthetic */ Object $transition;

    public /* synthetic */ DesktopTasksController$minimizeMultiActivityPipTask$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                IBinder iBinder = (IBinder) this.$transition;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.$task;
                ((DesktopTasksLimiter) obj).addPendingMinimizeChange(iBinder, runningTaskInfo.displayId, runningTaskInfo.taskId, DesktopModeEventLogger$Companion$MinimizeReason.MULTI_ACTIVITY_PIP);
                break;
            default:
                IDesktopTaskListener$Stub$Proxy iDesktopTaskListener$Stub$Proxy = (IDesktopTaskListener$Stub$Proxy) this.$transition;
                DesktopTasksController.IDesktopModeImpl iDesktopModeImpl = (DesktopTasksController.IDesktopModeImpl) this.$task;
                if (iDesktopTaskListener$Stub$Proxy == null) {
                    SingleInstanceRemoteListener singleInstanceRemoteListener = iDesktopModeImpl.remoteListener;
                    (singleInstanceRemoteListener != null ? singleInstanceRemoteListener : null).unregister();
                } else {
                    SingleInstanceRemoteListener singleInstanceRemoteListener2 = iDesktopModeImpl.remoteListener;
                    (singleInstanceRemoteListener2 != null ? singleInstanceRemoteListener2 : null).register(iDesktopTaskListener$Stub$Proxy);
                }
                break;
        }
    }
}
