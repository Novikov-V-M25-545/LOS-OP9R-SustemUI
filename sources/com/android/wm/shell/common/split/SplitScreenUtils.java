package com.android.wm.shell.common.split;

import android.app.ActivityManager;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.internal.util.ArrayUtils;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.StageTaskListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SplitScreenUtils {
    public static WindowContainerToken getNewParentTokenForStage(StageTaskListener stageTaskListener, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        DisplayAreaInfo displayAreaInfo;
        if (!DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue() || stageTaskListener == null || (runningTaskInfo = stageTaskListener.mRootTaskInfo) == null || (displayAreaInfo = rootTaskDisplayAreaOrganizer.getDisplayAreaInfo(runningTaskInfo.displayId)) == null) {
            return null;
        }
        return displayAreaInfo.token;
    }

    public static boolean isLeftRightSplit(int i, Configuration configuration, boolean z) {
        Rect maxBounds = configuration.windowConfiguration.getMaxBounds();
        return isLeftRightSplit(i, z, configuration.smallestScreenWidthDp >= 600, maxBounds.width() >= maxBounds.height());
    }

    public static boolean isValidToSplit(ActivityManager.RunningTaskInfo runningTaskInfo) {
        return runningTaskInfo != null && runningTaskInfo.supportsMultiWindow && ArrayUtils.contains(SplitScreenConstants.CONTROLLED_ACTIVITY_TYPES, runningTaskInfo.getActivityType()) && ArrayUtils.contains(SplitScreenConstants.CONTROLLED_WINDOWING_MODES, runningTaskInfo.getWindowingMode());
    }

    public static int reverseSplitPosition(int i) {
        if (i != 0) {
            return i != 1 ? -1 : 0;
        }
        return 1;
    }

    public static String splitFailureMessage(String str, String str2) {
        return TraceContextElement$$ExternalSyntheticOutline0.m("(", str, ") Splitscreen aborted: ", str2);
    }

    public static boolean isLeftRightSplit(int i, boolean z, boolean z2, boolean z3) {
        return (z && z2 && (i == 0 || !DesktopExperienceFlags.ENABLE_NON_DEFAULT_DISPLAY_SPLIT.isTrue())) ? !z3 : z3;
    }
}
