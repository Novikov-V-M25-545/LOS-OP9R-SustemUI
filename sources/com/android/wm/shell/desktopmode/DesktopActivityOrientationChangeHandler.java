package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.TaskStackListenerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopActivityOrientationChangeHandler {
    public DesktopUserRepositories desktopUserRepositories;
    public DisplayController displayController;
    public ToggleResizeDesktopTaskTransitionHandler resizeHandler;
    public ShellTaskOrganizer shellTaskOrganizer;
    public TaskStackListenerImpl taskStackListener;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopActivityOrientationChangeHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopActivityOrientationChangeHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopActivityOrientationChangeHandler desktopActivityOrientationChangeHandler = this.this$0;
            TaskStackListenerImpl taskStackListenerImpl = desktopActivityOrientationChangeHandler.taskStackListener;
            DesktopActivityOrientationChangeHandler$onInit$1 desktopActivityOrientationChangeHandler$onInit$1 = new DesktopActivityOrientationChangeHandler$onInit$1();
            desktopActivityOrientationChangeHandler$onInit$1.this$0 = desktopActivityOrientationChangeHandler;
            VarHandle.storeStoreFence();
            taskStackListenerImpl.addListener(desktopActivityOrientationChangeHandler$onInit$1);
        }
    }

    public final void handleActivityOrientationChange(int i, int i2) {
        Rect bounds;
        int iHeight;
        int iWidth;
        DisplayLayout displayLayout;
        ActivityManager.RunningTaskInfo runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null || !this.desktopUserRepositories.getCurrent().isAnyDeskActive(runningTaskInfo.displayId) || !runningTaskInfo.isFreeform() || runningTaskInfo.isResizeable || (iWidth = bounds.width()) == (iHeight = (bounds = runningTaskInfo.configuration.windowConfiguration.getBounds()).height())) {
            return;
        }
        char c = iWidth > iHeight ? (char) 2 : (char) 1;
        if (!((c == 1 && ActivityInfo.isFixedOrientationLandscape(i2)) || (c == 2 && ActivityInfo.isFixedOrientationPortrait(i2))) || (displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId)) == null) {
            return;
        }
        Rect appBounds = runningTaskInfo.configuration.windowConfiguration.getAppBounds();
        Rect rectCalculateInitialBounds$default = DesktopModeUtils.calculateInitialBounds$default(displayLayout, runningTaskInfo, 0.0f, appBounds != null ? appBounds.top - runningTaskInfo.configuration.windowConfiguration.getBounds().top : 0, Integer.valueOf(i2), 4);
        int iCenterX = bounds.centerX() - (rectCalculateInitialBounds$default.width() / 2);
        int iWidth2 = rectCalculateInitialBounds$default.width() + iCenterX;
        int i3 = bounds.top;
        ToggleResizeDesktopTaskTransitionHandler.startTransition$default(this.resizeHandler, new WindowContainerTransaction().setBounds(runningTaskInfo.token, new Rect(iCenterX, i3, iWidth2, rectCalculateInitialBounds$default.height() + i3)), null, 6);
    }
}
