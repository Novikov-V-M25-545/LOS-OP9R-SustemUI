package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda6 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TransitionInfo.Change f$0;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        TransitionInfo.Change change = this.f$0;
        DesktopTaskChangeListener desktopTaskChangeListener = (DesktopTaskChangeListener) obj;
        switch (i) {
            case 0:
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (!desktopTaskChangeListener.desktopState.isDesktopModeSupportedOnDisplay(taskInfo.displayId) && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                    DesktopTaskChangeListener.logD("onTaskClosing for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(taskInfo.taskId), Integer.valueOf(taskInfo.displayId));
                    break;
                } else {
                    DesktopRepository profile = desktopTaskChangeListener.desktopUserRepositories.getProfile(taskInfo.userId);
                    boolean zIsFreeform = taskInfo.isFreeform();
                    boolean zIsActiveTask = profile.isActiveTask(taskInfo.taskId);
                    DesktopTaskChangeListener.logD("onTaskClosing for taskId=%d, displayId=%d userId=%s currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(taskInfo.taskId), Integer.valueOf(taskInfo.displayId), Integer.valueOf(taskInfo.userId), Integer.valueOf(desktopTaskChangeListener.shellController.mUserId), Integer.valueOf(taskInfo.parentTaskId), Boolean.valueOf(zIsFreeform), Boolean.valueOf(zIsActiveTask));
                    if (zIsActiveTask) {
                        boolean zIsMinimizedTask = profile.isMinimizedTask(taskInfo.taskId);
                        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue()) {
                            desktopTaskChangeListener.removeTask(profile, taskInfo.taskId, true);
                            desktopTaskChangeListener.removeTask(profile, taskInfo.taskId, false);
                        } else {
                            desktopTaskChangeListener.removeTask(profile, taskInfo.taskId, true);
                            if (!zIsMinimizedTask) {
                                desktopTaskChangeListener.removeTask(profile, taskInfo.taskId, false);
                            } else {
                                profile.updateTask(taskInfo.configuration.windowConfiguration.getBounds(), taskInfo.displayId, taskInfo.taskId, false);
                            }
                        }
                        break;
                    }
                }
                break;
            case 1:
                desktopTaskChangeListener.onTaskMovingToBack(change.getTaskInfo());
                break;
            case 2:
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                DesktopRepository profile2 = desktopTaskChangeListener.desktopUserRepositories.getProfile(taskInfo2.userId);
                boolean zIsFreeform2 = taskInfo2.isFreeform();
                boolean zIsActiveTask2 = profile2.isActiveTask(taskInfo2.taskId);
                DesktopTaskChangeListener.logD("onTaskOpening for taskId=%d, displayId=%d userId=%s currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(taskInfo2.taskId), Integer.valueOf(taskInfo2.displayId), Integer.valueOf(taskInfo2.userId), Integer.valueOf(desktopTaskChangeListener.shellController.mUserId), Integer.valueOf(taskInfo2.parentTaskId), Boolean.valueOf(zIsFreeform2), Boolean.valueOf(zIsActiveTask2));
                if (!zIsFreeform2 && zIsActiveTask2) {
                    desktopTaskChangeListener.removeTask(profile2, taskInfo2.taskId, false);
                    break;
                } else if (!desktopTaskChangeListener.desktopState.isDesktopModeSupportedOnDisplay(taskInfo2.displayId) && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                    DesktopTaskChangeListener.logD("onTaskOpening for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(taskInfo2.taskId), Integer.valueOf(taskInfo2.displayId));
                    break;
                } else if (zIsFreeform2 && !zIsActiveTask2) {
                    ComponentName componentName = DesktopWallpaperActivity.wallpaperActivityComponent;
                    if (!DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo2)) {
                        profile2.addTask(taskInfo2.configuration.windowConfiguration.getBounds(), taskInfo2.displayId, taskInfo2.taskId, taskInfo2.isVisible);
                    } else {
                        DesktopTaskChangeListener.logE(new Object[0]);
                    }
                    break;
                }
                break;
            case 3:
                ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                if (!desktopTaskChangeListener.desktopState.isDesktopModeSupportedOnDisplay(taskInfo3.displayId) && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                    DesktopTaskChangeListener.logD("onTaskMovingToFront for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(taskInfo3.taskId), Integer.valueOf(taskInfo3.displayId));
                } else {
                    DesktopRepository profile3 = desktopTaskChangeListener.desktopUserRepositories.getProfile(taskInfo3.userId);
                    boolean zIsFreeform3 = taskInfo3.isFreeform();
                    boolean zIsActiveTask3 = profile3.isActiveTask(taskInfo3.taskId);
                    DesktopTaskChangeListener.logD("onTaskMovingToFront for taskId=%d, displayId=%d userId=%s currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(taskInfo3.taskId), Integer.valueOf(taskInfo3.displayId), Integer.valueOf(taskInfo3.userId), Integer.valueOf(desktopTaskChangeListener.shellController.mUserId), Integer.valueOf(taskInfo3.parentTaskId), Boolean.valueOf(zIsFreeform3), Boolean.valueOf(zIsActiveTask3));
                    if (!zIsFreeform3 && zIsActiveTask3) {
                        desktopTaskChangeListener.removeTask(profile3, taskInfo3.taskId, false);
                    }
                    if (zIsFreeform3) {
                        ComponentName componentName2 = DesktopWallpaperActivity.wallpaperActivityComponent;
                        if (!DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo3)) {
                            profile3.addTask(taskInfo3.configuration.windowConfiguration.getBounds(), taskInfo3.displayId, taskInfo3.taskId, taskInfo3.isVisible);
                        } else {
                            DesktopTaskChangeListener.logE(new Object[0]);
                        }
                    }
                }
                break;
            default:
                ActivityManager.RunningTaskInfo taskInfo4 = change.getTaskInfo();
                DesktopRepository profile4 = desktopTaskChangeListener.desktopUserRepositories.getProfile(taskInfo4.userId);
                boolean zIsFreeform4 = taskInfo4.isFreeform();
                boolean zIsActiveTask4 = profile4.isActiveTask(taskInfo4.taskId);
                if (desktopTaskChangeListener.desktopState.isDesktopModeSupportedOnDisplay(taskInfo4.displayId) || !DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
                    DesktopTaskChangeListener.logD("onTaskChanging for taskId=%d, displayId=%d userId=%s currentUserId=%d parentTaskId=%d isFreeform=%b isActive=%b", Integer.valueOf(taskInfo4.taskId), Integer.valueOf(taskInfo4.displayId), Integer.valueOf(taskInfo4.userId), Integer.valueOf(desktopTaskChangeListener.shellController.mUserId), Integer.valueOf(taskInfo4.parentTaskId), Boolean.valueOf(zIsFreeform4), Boolean.valueOf(zIsActiveTask4));
                    if (!zIsFreeform4 && zIsActiveTask4) {
                        desktopTaskChangeListener.removeTask(profile4, taskInfo4.taskId, false);
                    } else if (zIsFreeform4) {
                        ComponentName componentName3 = DesktopWallpaperActivity.wallpaperActivityComponent;
                        if (!DesktopWallpaperActivity.Companion.isWallpaperTask(taskInfo4)) {
                            profile4.addTask(taskInfo4.configuration.windowConfiguration.getBounds(), taskInfo4.displayId, taskInfo4.taskId, taskInfo4.isVisible);
                        } else {
                            DesktopTaskChangeListener.logE(new Object[0]);
                        }
                    }
                    break;
                } else {
                    DesktopTaskChangeListener.logD("onTaskChanging for taskId=%d, displayId=%d - desktop not supported", Integer.valueOf(taskInfo4.taskId), Integer.valueOf(taskInfo4.displayId));
                    if (DesktopExperienceFlags.MOVE_TO_NEXT_DISPLAY_SHORTCUT_WITH_PROJECTED_MODE.isTrue() && !zIsFreeform4 && zIsActiveTask4) {
                        DesktopTaskChangeListener.logD("Removing previous desktop task moved to non-desktop display", Integer.valueOf(taskInfo4.taskId), Integer.valueOf(taskInfo4.displayId));
                        desktopTaskChangeListener.removeTask(profile4, taskInfo4.taskId, false);
                        break;
                    }
                }
                break;
        }
    }
}
