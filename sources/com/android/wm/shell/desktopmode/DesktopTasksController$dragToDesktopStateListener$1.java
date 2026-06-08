package com.android.wm.shell.desktopmode;

import com.android.wm.shell.desktopmode.DesktopTasksController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$dragToDesktopStateListener$1 {
    public /* synthetic */ DesktopTasksController this$0;

    public final void removeVisualIndicator() {
        DesktopTasksController desktopTasksController = this.this$0;
        DesktopModeVisualIndicator desktopModeVisualIndicator = desktopTasksController.visualIndicator;
        if (desktopModeVisualIndicator != null) {
            DesktopTasksController.AnonymousClass1 anonymousClass1 = new DesktopTasksController.AnonymousClass1(1);
            anonymousClass1.this$0 = desktopTasksController;
            VarHandle.storeStoreFence();
            desktopModeVisualIndicator.mVisualIndicatorViewContainer.fadeOutIndicator(desktopModeVisualIndicator.mDisplayController.getDisplayLayout(desktopModeVisualIndicator.mTaskInfo.displayId), desktopModeVisualIndicator.mCurrentType, anonymousClass1, desktopModeVisualIndicator.mTaskInfo.displayId, desktopModeVisualIndicator.mSnapEventHandler);
        }
    }
}
