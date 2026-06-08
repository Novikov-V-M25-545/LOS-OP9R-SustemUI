package com.android.wm.shell.windowdecor.common;

import android.app.ActivityManager;
import android.graphics.Point;
import android.graphics.Rect;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopMenuPositionUtilityKt {
    public static final Point calculateMenuPosition(SplitScreenController splitScreenController, ActivityManager.RunningTaskInfo runningTaskInfo, int i, int i2, int i3, int i4, int i5, boolean z) {
        if (runningTaskInfo.isFreeform()) {
            Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
            return z ? new Point(bounds.right - i5, bounds.top + i) : new Point(bounds.left, bounds.top + i);
        }
        Point point = new Point(((i4 / 2) + i2) - (i5 / 2), i3);
        if (runningTaskInfo.getWindowingMode() == 1) {
            return new Point(point.x, point.y + i);
        }
        int splitPosition = splitScreenController.getSplitPosition(runningTaskInfo.taskId);
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        splitScreenController.getRefStageBounds(rect, rect2);
        if (splitScreenController.isLeftRightSplit()) {
            return new Point((splitPosition == 1 ? rect2.left : 0) + point.x, point.y + i);
        }
        return new Point(point.x, point.y + (splitPosition == 1 ? rect2.top : 0) + i);
    }
}
