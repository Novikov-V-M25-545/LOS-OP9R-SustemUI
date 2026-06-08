package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.view.Display;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShellDesktopStateImpl implements ShellDesktopState, DesktopState {
    public DesktopState desktopState;
    public DesktopUserRepositories desktopUserRepositories;
    public FocusTransitionObserver focusTransitionObserver;
    public ShellController shellController;
    public ShellTaskOrganizer shellTaskOrganizer;

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean canEnterDesktopMode() {
        return this.desktopState.canEnterDesktopMode();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean canEnterDesktopModeOrShowAppHandle() {
        return this.desktopState.canEnterDesktopModeOrShowAppHandle();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean enableMultipleDesktops() {
        return this.desktopState.enableMultipleDesktops();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean enterDesktopByDefaultOnFreeformDisplay() {
        return this.desktopState.enterDesktopByDefaultOnFreeformDisplay();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean getShouldShowHomeBehindDesktop() {
        return this.desktopState.getShouldShowHomeBehindDesktop();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isDesktopModeSupportedOnDisplay(int i) {
        return this.desktopState.isDesktopModeSupportedOnDisplay(i);
    }

    public final boolean isEligibleWindowDropTarget(int i) {
        if (this.desktopUserRepositories.getProfile(this.shellController.mUserId).getActiveDeskId(i) != null) {
            return true;
        }
        if (!this.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            return false;
        }
        ShellTaskOrganizer shellTaskOrganizer = this.shellTaskOrganizer;
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.focusTransitionObserver.mFocusedTaskOnDisplay.get(i);
        ActivityManager.RunningTaskInfo runningTaskInfo2 = shellTaskOrganizer.getRunningTaskInfo(runningTaskInfo != null ? runningTaskInfo.taskId : -1);
        return runningTaskInfo2 == null || runningTaskInfo2.getActivityType() == 2;
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isFreeformEnabled() {
        return this.desktopState.isFreeformEnabled();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isProjectedMode() {
        return this.desktopState.isProjectedMode();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean overridesShowAppHandle() {
        return this.desktopState.overridesShowAppHandle();
    }

    @Override // com.android.wm.shell.shared.desktopmode.DesktopState
    public final boolean isDesktopModeSupportedOnDisplay(Display display) {
        return this.desktopState.isDesktopModeSupportedOnDisplay(display);
    }
}
