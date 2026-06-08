package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$setSnapEventHandler$1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ DesktopTasksController$setSnapEventHandler$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DesktopTasksLimiter desktopTasksLimiter = (DesktopTasksLimiter) obj;
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = ((DesktopTasksController) this.this$0).snapEventHandler;
                if (desktopModeWindowDecorViewModel == null) {
                    desktopModeWindowDecorViewModel = null;
                }
                desktopTasksLimiter.snapEventHandler = desktopModeWindowDecorViewModel;
                break;
            case 1:
                DesktopTasksController desktopTasksController = (DesktopTasksController) obj;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.this$0;
                desktopTasksController.getClass();
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(runningTaskInfo.token, new Rect());
                if (!DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
                    windowContainerTransaction.setWindowingMode(runningTaskInfo.token, 0);
                }
                desktopTasksController.shellTaskOrganizer.applyTransaction(windowContainerTransaction);
                break;
            default:
                DesktopTasksController.removeAllDesks$default((DesktopTasksController) obj, DesktopModeEventLogger$Companion$WhenMappings.$EnumSwitchMapping$0[((DesktopModeTransitionSource) this.this$0).ordinal()] == 4 ? DesktopModeEventLogger$Companion$ExitReason.RECENTS_DISMISS : DesktopModeEventLogger$Companion$ExitReason.UNKNOWN_EXIT);
                break;
        }
    }
}
