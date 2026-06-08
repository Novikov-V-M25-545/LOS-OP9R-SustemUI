package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.view.Display;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppHandleAndHeaderVisibilityHelper {
    public DesktopModeCompatPolicy desktopModeCompatPolicy;
    public DesktopState desktopState;
    public DisplayController displayController;
    public SplitScreenController splitScreenController;

    public final boolean allowedForTask(ActivityManager.RunningTaskInfo runningTaskInfo, Display display) {
        DesktopState desktopState = this.desktopState;
        if (runningTaskInfo.getWindowingMode() != 5) {
            SplitScreenController splitScreenController = this.splitScreenController;
            if ((splitScreenController == null || !splitScreenController.isTaskRootOrStageRoot(runningTaskInfo.taskId)) && !this.desktopModeCompatPolicy.shouldDisableDesktopEntryPoints(runningTaskInfo)) {
                boolean z = display.getMinSizeDimensionDp() >= 600.0f;
                if ((desktopState.canEnterDesktopMode() || !desktopState.overridesShowAppHandle() || z) && desktopState.canEnterDesktopModeOrShowAppHandle()) {
                    ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                    if (DesktopWallpaperActivity.Companion.isWallpaperTask(runningTaskInfo) || runningTaskInfo.getWindowingMode() == 2 || runningTaskInfo.getActivityType() != 1 || runningTaskInfo.configuration.windowConfiguration.isAlwaysOnTop()) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
