package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayChangeController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda1 implements DisplayChangeController.OnDisplayChangingListener {
    public /* synthetic */ DesktopModeWindowDecorViewModel f$0;

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.f$0;
        for (int i4 = 0; i4 < desktopModeWindowDecorViewModel.mWindowDecorByTaskId.size(); i4++) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.valueAt(i4);
            if (windowDecorationWrapper != null) {
                ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
                if (i == taskInfo.displayId && i2 % 2 != i3 % 2) {
                    Rect validDragArea = windowDecorationWrapper.getValidDragArea();
                    if (validDragArea == null) {
                        return;
                    }
                    Rect rect = new Rect(taskInfo.configuration.windowConfiguration.getBounds());
                    if (DragPositioningCallbackUtility.snapTaskBoundsIfNecessary(rect, validDragArea)) {
                        windowContainerTransaction.setBounds(taskInfo.token, rect);
                    }
                }
            }
        }
    }
}
