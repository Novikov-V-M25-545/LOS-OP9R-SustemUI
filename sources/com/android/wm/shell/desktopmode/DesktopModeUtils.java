package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.SystemProperties;
import android.util.Size;
import android.window.DesktopModeFlags;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.internal.policy.DesktopModeCompatUtils;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.RootTaskDesksOrganizer;
import com.android.wm.shell.recents.RecentTasksController;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DesktopModeUtils {
    public static final float DESKTOP_MODE_INITIAL_BOUNDS_SCALE = SystemProperties.getInt("persist.wm.debug.desktop_mode_initial_bounds_scale", 72) / 100.0f;
    public static final int DESKTOP_MODE_LANDSCAPE_APP_PADDING = SystemProperties.getInt("persist.wm.debug.desktop_mode_landscape_app_padding", 25);

    public static final float calculateAspectRatio(TaskInfo taskInfo) {
        Rect appBounds;
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        float f = appCompatTaskInfo.topNonResizableActivityAspectRatio;
        if (f > 0.0f) {
            return f;
        }
        if (appCompatTaskInfo.topActivityAppBounds.isEmpty()) {
            appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
            if (appBounds == null) {
                appBounds = taskInfo.configuration.windowConfiguration.getBounds();
            }
        } else {
            appBounds = taskInfo.appCompatTaskInfo.topActivityAppBounds;
            appBounds.getClass();
        }
        return Math.max(appBounds.height(), appBounds.width()) / Math.min(appBounds.height(), appBounds.width());
    }

    public static final Rect calculateDefaultDesktopTaskBounds(DisplayLayout displayLayout) {
        int i = displayLayout.mWidth;
        float f = DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
        int i2 = (int) (i * f);
        int i3 = displayLayout.mHeight;
        int i4 = (int) (i3 * f);
        int i5 = (i3 - i4) / 2;
        int i6 = (i - i2) / 2;
        return new Rect(i6, i5, i2 + i6, i4 + i5);
    }

    public static Rect calculateInitialBounds$default(DisplayLayout displayLayout, TaskInfo taskInfo, float f, int i, Integer num, int i2) {
        if ((i2 & 4) != 0) {
            f = DESKTOP_MODE_INITIAL_BOUNDS_SCALE;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        if ((i2 & 16) != 0) {
            num = null;
        }
        Rect rect = new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
        float fCalculateAspectRatio = calculateAspectRatio(taskInfo);
        Size size = new Size((int) (rect.width() * f), (int) (rect.height() * f));
        Rect rect2 = new Rect();
        displayLayout.getStableBoundsForDesktopMode(rect2);
        if (taskInfo.appCompatTaskInfo.isUserFullscreenOverrideEnabled() || taskInfo.appCompatTaskInfo.isSystemFullscreenOverrideEnabled()) {
            return positionInScreen(rect2, size);
        }
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        if (activityInfo == null) {
            return positionInScreen(rect2, size);
        }
        int iIntValue = num != null ? num.intValue() : activityInfo.screenOrientation;
        int iComputeConfigOrientation = DesktopModeCompatUtils.computeConfigOrientation(rect2);
        if (iComputeConfigOrientation == 1) {
            int iWidth = rect.width() - (DESKTOP_MODE_LANDSCAPE_APP_PADDING * 2);
            if (!taskInfo.isResizeable || taskInfo.appCompatTaskInfo.hasMinAspectRatioOverride()) {
                size = ActivityInfo.isFixedOrientationLandscape(iIntValue) ? maximizeSizeGivenAspectRatio(taskInfo, new Size(iWidth, size.getHeight()), fCalculateAspectRatio, i, Integer.valueOf(iIntValue)) : maximizeSizeGivenAspectRatio(taskInfo, size, fCalculateAspectRatio, i, Integer.valueOf(iIntValue));
            } else if (ActivityInfo.isFixedOrientationLandscape(iIntValue)) {
                size = new Size(iWidth, taskInfo.appCompatTaskInfo.topActivityAppBounds.height());
            }
        } else if (iComputeConfigOrientation == 2) {
            if (!taskInfo.isResizeable || taskInfo.appCompatTaskInfo.hasMinAspectRatioOverride()) {
                size = maximizeSizeGivenAspectRatio(taskInfo, size, fCalculateAspectRatio, i, Integer.valueOf(iIntValue));
            } else if (ActivityInfo.isFixedOrientationPortrait(iIntValue)) {
                size = new Size(taskInfo.appCompatTaskInfo.topActivityAppBounds.width(), size.getHeight());
            }
        }
        return positionInScreen(rect2, size);
    }

    public static final Rect calculateMaximizeBounds(ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout) {
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        if (runningTaskInfo.isResizeable) {
            return new Rect(rect);
        }
        float fCalculateAspectRatio = calculateAspectRatio(runningTaskInfo);
        Rect appBounds = runningTaskInfo.configuration.windowConfiguration.getAppBounds();
        Size sizeMaximizeSizeGivenAspectRatio = maximizeSizeGivenAspectRatio(runningTaskInfo, new Size(rect.width(), rect.height()), fCalculateAspectRatio, appBounds != null ? appBounds.top - runningTaskInfo.configuration.windowConfiguration.getBounds().top : 0, null);
        int i = rect.left;
        int i2 = rect.top;
        int iHeight = (rect.height() - sizeMaximizeSizeGivenAspectRatio.getHeight()) / 2;
        int iWidth = ((rect.width() - sizeMaximizeSizeGivenAspectRatio.getWidth()) / 2) + i;
        int i3 = i2 + iHeight;
        return new Rect(iWidth, i3, sizeMaximizeSizeGivenAspectRatio.getWidth() + iWidth, sizeMaximizeSizeGivenAspectRatio.getHeight() + i3);
    }

    public static final void cascadeWindow(Context context, RecentTasksController recentTasksController, DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, Rect rect, DisplayLayout displayLayout, int i, Rect rect2) {
        TaskInfo taskInfoFindTaskInBackground;
        Object next;
        Rect rect3;
        if (rect2.isEmpty()) {
            displayLayout.getStableBoundsForDesktopMode(rect2);
        }
        Iterator it = desktopRepository.getExpandedTasksIdsInDeskOrdered(i).iterator();
        while (true) {
            taskInfoFindTaskInBackground = null;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (!desktopRepository.isClosingTask(((Number) next).intValue())) {
                    break;
                }
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            int iIntValue = num.intValue();
            ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(iIntValue);
            if (runningTaskInfo != null) {
                taskInfoFindTaskInBackground = runningTaskInfo;
            } else if (recentTasksController != null) {
                taskInfoFindTaskInBackground = recentTasksController.findTaskInBackground(iIntValue);
            }
            if (taskInfoFindTaskInBackground != null) {
                Rect bounds = taskInfoFindTaskInBackground.configuration.windowConfiguration.getBounds();
                if (!bounds.isEmpty()) {
                    DesktopTaskPositionKt.cascadeWindow(context.getResources(), rect2, bounds, rect);
                } else {
                    if (!(taskInfoFindTaskInBackground instanceof ActivityManager.RecentTaskInfo) || (rect3 = taskInfoFindTaskInBackground.lastNonFullscreenBounds) == null || rect3.isEmpty()) {
                        return;
                    }
                    DesktopTaskPositionKt.cascadeWindow(context.getResources(), rect2, rect3, rect);
                }
            }
        }
    }

    public static final ActivityOptions createActivityOptionsForStartTask(int i, DesksOrganizer desksOrganizer) {
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setLaunchWindowingMode(5);
        activityOptionsMakeBasic.setSplashScreenStyle(1);
        if (i == -1) {
            return activityOptionsMakeBasic;
        }
        Object obj = ((RootTaskDesksOrganizer) desksOrganizer).deskRootsByDeskId.get(i);
        if (obj == null) {
            throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Root not found for desk: ").toString());
        }
        activityOptionsMakeBasic.setLaunchRootTask(((RootTaskDesksOrganizer.DeskRoot) obj).token);
        return activityOptionsMakeBasic;
    }

    public static final int getFreeformCaptionInsets(TaskInfo taskInfo) {
        Rect appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
        if (appBounds != null) {
            return appBounds.top - taskInfo.configuration.windowConfiguration.getBounds().top;
        }
        return 0;
    }

    public static final Rect getInheritedExistingTaskBounds(DesktopRepository desktopRepository, ShellTaskOrganizer shellTaskOrganizer, TaskInfo taskInfo, int i) {
        Integer num;
        if (DesktopModeFlags.INHERIT_TASK_BOUNDS_FOR_TRAMPOLINE_TASK_LAUNCHES.isTrue() && (num = (Integer) CollectionsKt.firstOrNull(desktopRepository.getExpandedTasksIdsInDeskOrdered(i))) != null) {
            ActivityManager.RunningTaskInfo runningTaskInfo = shellTaskOrganizer.getRunningTaskInfo(num.intValue());
            ComponentName componentName = runningTaskInfo != null ? runningTaskInfo.topActivity : null;
            ComponentName componentName2 = taskInfo.topActivity;
            int flags = taskInfo.baseIntent.getFlags();
            ActivityInfo activityInfo = taskInfo.topActivityInfo;
            int i2 = activityInfo != null ? activityInfo.launchMode : 0;
            if (componentName != null && componentName2 != null && Intrinsics.areEqual(componentName.getPackageName(), componentName2.getPackageName()) && taskInfo.userId == runningTaskInfo.userId && ((i2 == 2 || i2 == 3 || i2 == 4) && ((32768 & flags) != 0 || (134217728 & flags) == 0))) {
                return runningTaskInfo.configuration.windowConfiguration.getBounds();
            }
        }
        return null;
    }

    public static final boolean isTaskMaximized(ActivityManager.RunningTaskInfo runningTaskInfo, DisplayLayout displayLayout) {
        Rect rect = new Rect();
        displayLayout.getStableBounds(rect);
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        return runningTaskInfo.isResizeable ? Intrinsics.areEqual(bounds, rect) : bounds.width() == rect.width() || bounds.height() == rect.height();
    }

    public static final Size maximizeSizeGivenAspectRatio(TaskInfo taskInfo, Size size, float f, int i, Integer num) {
        int iCeil;
        double dCeil;
        int height = size.getHeight() - i;
        int width = size.getWidth();
        if (num == null) {
            ActivityInfo activityInfo = taskInfo.topActivityInfo;
            num = activityInfo != null ? Integer.valueOf(activityInfo.screenOrientation) : null;
        }
        int iIntValue = num != null ? num.intValue() : -1;
        Rect appBounds = taskInfo.configuration.windowConfiguration.getAppBounds();
        if (iIntValue != -1 ? ActivityInfo.isFixedOrientationPortrait(iIntValue) : taskInfo.appCompatTaskInfo.isTopActivityLetterboxed() ? taskInfo.appCompatTaskInfo.isTopActivityPillarboxShaped() : appBounds != null ? appBounds.height() > appBounds.width() : ActivityInfo.isFixedOrientationPortrait(taskInfo.configuration.orientation)) {
            iCeil = (int) Math.ceil(height / f);
            if (iCeil > width) {
                dCeil = Math.ceil(width * f);
                height = (int) dCeil;
            }
            width = iCeil;
        } else {
            iCeil = (int) Math.ceil(height * f);
            if (iCeil > width) {
                dCeil = Math.ceil(width / f);
                height = (int) dCeil;
            }
            width = iCeil;
        }
        return new Size(width, height + i);
    }

    public static final Rect positionInScreen(Rect rect, Size size) {
        Rect rect2 = new Rect(0, 0, size.getWidth(), size.getHeight());
        Point point = new Point((rect.width() - rect2.width()) / 2, (int) ((((double) (rect.height() - rect2.height())) * 0.375d) + ((double) rect.top)));
        rect2.offsetTo(point.x, point.y);
        return rect2;
    }
}
