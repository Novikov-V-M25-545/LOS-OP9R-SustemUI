package com.android.wm.shell.windowdecor.extension;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.view.WindowInsets;
import android.window.DesktopModeFlags;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TaskInfoKt {
    public static final boolean getRequestingImmersive(TaskInfo taskInfo) {
        return (taskInfo.requestedVisibleTypes & WindowInsets.Type.statusBars()) == 0;
    }

    public static final boolean isDragResizable(TaskInfo taskInfo, boolean z) {
        if (z) {
            return false;
        }
        return DesktopModeFlags.ENABLE_WINDOWING_SCALED_RESIZING.isTrue() ? taskInfo.isFreeform() : taskInfo.isFreeform() && taskInfo.isResizeable;
    }

    public static final boolean isLightCaptionBarAppearance(TaskInfo taskInfo) {
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        return ((taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0) & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0;
    }

    public static final boolean isMultiWindow(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 6;
    }

    public static final boolean isTransparentCaptionBarAppearance(TaskInfo taskInfo) {
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        return ((taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0) & 128) != 0;
    }
}
